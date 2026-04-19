package br.com.ies.matriculas.ui.panels;

import br.com.ies.matriculas.controller.RelatorioController;
import br.com.ies.matriculas.dto.RankingIesDto;
import br.com.ies.matriculas.model.RelatorioObserver;
import br.com.ies.matriculas.ui.FilterOptions;
import br.com.ies.matriculas.ui.observer.UiRefreshObserver;
import br.com.ies.matriculas.ui.observer.UiRefreshPublisher;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.SwingUtilities;
import javax.swing.SwingWorker;
import javax.swing.table.DefaultTableModel;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.text.NumberFormat;
import java.util.List;
import java.util.Locale;
import java.util.Objects;

public class IesPanel extends JPanel implements RelatorioTab, UiRefreshObserver, RelatorioObserver {

  private static final String TAB_ID = "ies";

  private final RelatorioController relatorioController;
  private final JComboBox<String> modalidadeCombo;
  private final JComboBox<Integer> anoCombo;
  private final DefaultTableModel tableModel;
  private final JButton buscarButton;
  private final JButton limparButton;
  private final NumberFormat numberFormat = NumberFormat.getNumberInstance(new Locale("pt", "BR"));

  public IesPanel(UiRefreshPublisher refreshPublisher, RelatorioController relatorioController) {
    this.relatorioController = Objects.requireNonNull(relatorioController, "relatorioController");
    setLayout(new BorderLayout(0, 12));
    setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));
    refreshPublisher.register(this);
    this.relatorioController.addObserver(this);

    JPanel filtrosGrid = new JPanel(new GridLayout(0, 3, 12, 8));
    modalidadeCombo = createComboBox("Todas as modalidades", FilterOptions.MODALIDADES);
    anoCombo = new JComboBox<>(FilterOptions.ANOS.toArray(new Integer[0]));

    filtrosGrid.add(field("Modalidade", modalidadeCombo));
    filtrosGrid.add(field("Ano de referência", anoCombo));

    JPanel actionPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
    buscarButton = new JButton("Buscar");
    limparButton = new JButton("Limpar");
    actionPanel.add(limparButton);
    actionPanel.add(buscarButton);

    JPanel filtroContainer = new JPanel(new BorderLayout());
    filtroContainer.add(filtrosGrid, BorderLayout.CENTER);
    filtroContainer.add(actionPanel, BorderLayout.SOUTH);

    add(filtroContainer, BorderLayout.NORTH);

    tableModel = new DefaultTableModel(
      new String[] {"#", "Instituição", "Sigla", "Cidade/UF", "Organização", "Categoria", "Matrículas"},
      0
    ) {
      @Override
      public boolean isCellEditable(int row, int column) {
        return false;
      }
    };
    JTable table = new JTable(tableModel);
    table.setFillsViewportHeight(true);
    add(new JScrollPane(table), BorderLayout.CENTER);

    buscarButton.addActionListener(event -> buscar());
    limparButton.addActionListener(event -> {
      resetFilters();
      buscar();
    });
  }

  @Override
  public void loadDefault() {
    resetFilters();
    buscar();
  }

  @Override
  public void onRefreshRequested(String tabId) {
    if (TAB_ID.equals(tabId)) {
      buscar();
    }
  }

  private void buscar() {
    setLoading(true);
    String modalidade = selectedValue(modalidadeCombo);
    int ano = (int) anoCombo.getSelectedItem();

    new SwingWorker<Void, Void>() {
      @Override
      protected Void doInBackground() {
        relatorioController.carregarRankingIes(modalidade, null, null, null, null, ano, 20);
        return null;
      }

      @Override
      protected void done() {
        try {
          get();
        } catch (Exception ex) {
          tableModel.setRowCount(0);
          setEmptyRow("Erro ao buscar dados. Verifique a conexão.");
          JOptionPane.showMessageDialog(
            IesPanel.this,
            "Não foi possível carregar os dados. Confira o banco e os filtros.",
            "Erro",
            JOptionPane.ERROR_MESSAGE
          );
        } finally {
          setLoading(false);
        }
      }
    }.execute();
  }

  @Override
  public void onRankingIesAtualizado(List<RankingIesDto> dados) {
    Runnable atualizarTabela = () -> {
      tableModel.setRowCount(0);
      if (dados.isEmpty()) {
        setEmptyRow("Nenhum dado encontrado para os filtros selecionados.");
      } else {
        int posicao = 1;
        for (RankingIesDto item : dados) {
          String cidadeUf = item.cidade() == null || item.estado() == null
            ? "—"
            : item.cidade() + " / " + item.estado();
          tableModel.addRow(new Object[] {
            posicao++,
            item.ies(),
            item.sigla(),
            cidadeUf,
            item.organizacao() == null ? "—" : item.organizacao(),
            item.categoria() == null ? "—" : item.categoria(),
            numberFormat.format(item.matriculas())
          });
        }
      }
    };

    if (SwingUtilities.isEventDispatchThread()) {
      atualizarTabela.run();
    } else {
      SwingUtilities.invokeLater(atualizarTabela);
    }
  }

  private void resetFilters() {
    modalidadeCombo.setSelectedIndex(0);
    anoCombo.setSelectedIndex(0);
  }

  private void setLoading(boolean loading) {
    buscarButton.setEnabled(!loading);
    limparButton.setEnabled(!loading);
  }

  private void setEmptyRow(String message) {
    tableModel.addRow(new Object[] { message, "", "", "", "", "", "" });
  }

  private JPanel field(String label, JComboBox<?> comboBox) {
    JPanel panel = new JPanel(new BorderLayout(0, 4));
    panel.add(new JLabel(label), BorderLayout.NORTH);
    panel.add(comboBox, BorderLayout.CENTER);
    return panel;
  }

  private JComboBox<String> createComboBox(String placeholder, List<String> values) {
    JComboBox<String> combo = new JComboBox<>();
    combo.putClientProperty("placeholder", placeholder);
    combo.addItem(placeholder);
    values.forEach(combo::addItem);
    return combo;
  }

  private String selectedValue(JComboBox<String> combo) {
    Object placeholder = combo.getClientProperty("placeholder");
    String value = (String) combo.getSelectedItem();
    if (value == null || value.equals(placeholder)) {
      return null;
    }
    return value;
  }
}
