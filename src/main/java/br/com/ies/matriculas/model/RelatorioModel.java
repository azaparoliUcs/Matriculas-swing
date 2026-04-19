package br.com.ies.matriculas.model;

import br.com.ies.matriculas.dto.MatriculasPorAnoDto;
import br.com.ies.matriculas.dto.RankingCursoDto;
import br.com.ies.matriculas.dto.RankingIesDto;
import br.com.ies.matriculas.persistence.RelatorioDao;
import br.com.ies.matriculas.service.RelatorioService;
import br.com.ies.matriculas.service.RelatorioServiceImpl;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class RelatorioModel {

  private final RelatorioService relatorioService;
  private final List<RelatorioObserver> observers = new ArrayList<>();

  public RelatorioModel() {
    this(new RelatorioServiceImpl(new RelatorioDao()));
  }

  public RelatorioModel(RelatorioService relatorioService) {
    this.relatorioService = Objects.requireNonNull(relatorioService, "relatorioService");
  }

  public void addObserver(RelatorioObserver observer) {
    observers.add(Objects.requireNonNull(observer, "observer"));
  }

  public void removeObserver(RelatorioObserver observer) {
    observers.remove(observer);
  }

  public void carregarTotais(
    String modalidade,
    String estado,
    String categoria,
    String grau,
    String organizacao
  ) {
    List<MatriculasPorAnoDto> dados =
      relatorioService.totaisPorAno(modalidade, estado, categoria, grau, organizacao);
    notifyTotais(dados);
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
    List<RankingCursoDto> dados =
      relatorioService.rankingCursos(modalidade, estado, categoria, grau, organizacao, ano, top);
    notifyRankingCursos(dados);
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
    List<RankingIesDto> dados =
      relatorioService.rankingIes(modalidade, estado, categoria, grau, organizacao, ano, top);
    notifyRankingIes(dados);
  }

  private void notifyTotais(List<MatriculasPorAnoDto> dados) {
    for (RelatorioObserver observer : observers) {
      observer.onTotaisAtualizados(dados);
    }
  }

  private void notifyRankingCursos(List<RankingCursoDto> dados) {
    for (RelatorioObserver observer : observers) {
      observer.onRankingCursosAtualizado(dados);
    }
  }

  private void notifyRankingIes(List<RankingIesDto> dados) {
    for (RelatorioObserver observer : observers) {
      observer.onRankingIesAtualizado(dados);
    }
  }
}
