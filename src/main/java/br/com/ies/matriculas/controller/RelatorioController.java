package br.com.ies.matriculas.controller;

import br.com.ies.matriculas.model.RelatorioModel;
import br.com.ies.matriculas.model.RelatorioObserver;
import java.util.Objects;

public class RelatorioController {

  private final RelatorioModel relatorioModel;

  public RelatorioController() {
    this(new RelatorioModel());
  }

  public RelatorioController(RelatorioModel relatorioModel) {
    this.relatorioModel = Objects.requireNonNull(relatorioModel, "relatorioModel");
  }

  public void addObserver(RelatorioObserver observer) {
    relatorioModel.addObserver(observer);
  }

  public void removeObserver(RelatorioObserver observer) {
    relatorioModel.removeObserver(observer);
  }

  public void carregarTotais(
    String modalidade,
    String estado,
    String categoria,
    String grau,
    String organizacao
  ) {
    relatorioModel.carregarTotais(modalidade, estado, categoria, grau, organizacao);
  }

  public void carregarRankingCursos(
    String modalidade,
    String estado,
    String categoria,
    String grau,
    String organizacao,
    int ano,
    int top
  ) {
    relatorioModel.carregarRankingCursos(modalidade, estado, categoria, grau, organizacao, ano, top);
  }

  public void carregarRankingIes(
    String modalidade,
    String estado,
    String categoria,
    String grau,
    String organizacao,
    int ano,
    int top
  ) {
    relatorioModel.carregarRankingIes(modalidade, estado, categoria, grau, organizacao, ano, top);
  }
}
