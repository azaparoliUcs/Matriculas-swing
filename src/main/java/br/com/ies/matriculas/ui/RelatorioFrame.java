package br.com.ies.matriculas.ui;

import br.com.ies.matriculas.controller.RelatorioController;
import br.com.ies.matriculas.ui.panels.CursosPanel;
import br.com.ies.matriculas.ui.panels.IesPanel;
import br.com.ies.matriculas.ui.panels.TotaisPanel;
import br.com.ies.matriculas.ui.observer.UiRefreshPublisher;

import javax.swing.JFrame;
import javax.swing.JTabbedPane;
import javax.swing.SwingUtilities;
import java.awt.BorderLayout;
import java.util.Objects;

public class RelatorioFrame extends JFrame {

  private static final String TAB_TOTAIS = "totais";
  private static final String TAB_CURSOS = "cursos";
  private static final String TAB_IES = "ies";

  private final TotaisPanel totaisPanel;
  private final CursosPanel cursosPanel;
  private final IesPanel iesPanel;
  private final UiRefreshPublisher refreshPublisher = new UiRefreshPublisher();
  private final RelatorioController relatorioController;

  public RelatorioFrame(RelatorioController relatorioController) {
    super("Relatórios - Matrículas IES");
    this.relatorioController = Objects.requireNonNull(relatorioController, "relatorioController");
    setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    setSize(1100, 720);
    setLocationRelativeTo(null);

    totaisPanel = new TotaisPanel(refreshPublisher, this.relatorioController);
    cursosPanel = new CursosPanel(refreshPublisher, this.relatorioController);
    iesPanel = new IesPanel(refreshPublisher, this.relatorioController);

    JTabbedPane tabbedPane = new JTabbedPane();
    tabbedPane.addTab("Matrículas por Ano", totaisPanel);
    tabbedPane.addTab("Top 10 Cursos", cursosPanel);
    tabbedPane.addTab("Ranking IES", iesPanel);

    tabbedPane.addChangeListener(event -> {
      int index = tabbedPane.getSelectedIndex();
      if (index == 0) {
        refreshPublisher.notifyRefresh(TAB_TOTAIS);
      } else if (index == 1) {
        refreshPublisher.notifyRefresh(TAB_CURSOS);
      } else if (index == 2) {
        refreshPublisher.notifyRefresh(TAB_IES);
      }
    });

    setLayout(new BorderLayout());
    add(tabbedPane, BorderLayout.CENTER);

    SwingUtilities.invokeLater(() -> refreshPublisher.notifyRefresh(TAB_TOTAIS));
  }
}
