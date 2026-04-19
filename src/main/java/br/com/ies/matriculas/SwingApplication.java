package br.com.ies.matriculas;

import br.com.ies.matriculas.controller.RelatorioController;
import br.com.ies.matriculas.persistence.JpaUtil;
import br.com.ies.matriculas.ui.RelatorioFrame;

import javax.swing.SwingUtilities;

public class SwingApplication {

  public static void main(String[] args) {
    SwingUtilities.invokeLater(() -> {
      RelatorioController relatorioController = new RelatorioController();
      RelatorioFrame frame = new RelatorioFrame(relatorioController);
      frame.setVisible(true);
    });

    Runtime.getRuntime().addShutdownHook(new Thread(JpaUtil::shutdown));
  }
}
