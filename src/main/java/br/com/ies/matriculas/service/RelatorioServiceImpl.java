package br.com.ies.matriculas.service;

import br.com.ies.matriculas.dto.MatriculasPorAnoDto;
import br.com.ies.matriculas.dto.RankingCursoDto;
import br.com.ies.matriculas.dto.RankingIesDto;
import br.com.ies.matriculas.persistence.RelatorioRepository;

import java.util.List;
import java.util.Objects;

public class RelatorioServiceImpl implements RelatorioService {

  private final RelatorioRepository relatorioRepository;

  public RelatorioServiceImpl(RelatorioRepository relatorioRepository) {
    this.relatorioRepository = Objects.requireNonNull(relatorioRepository, "relatorioRepository");
  }

  @Override
  public List<MatriculasPorAnoDto> totaisPorAno(
    String modalidade,
    String estado,
    String categoria,
    String grau,
    String organizacao
  ) {
    return relatorioRepository.totaisPorAno(modalidade, estado, categoria, grau, organizacao);
  }

  @Override
  public List<RankingCursoDto> rankingCursos(
    String modalidade,
    String estado,
    String categoria,
    String grau,
    String organizacao,
    int ano,
    int top
  ) {
    return relatorioRepository.rankingCursos(modalidade, estado, categoria, grau, organizacao, ano, top);
  }

  @Override
  public List<RankingIesDto> rankingIes(
    String modalidade,
    String estado,
    String categoria,
    String grau,
    String organizacao,
    int ano,
    int top
  ) {
    return relatorioRepository.rankingIes(modalidade, estado, categoria, grau, organizacao, ano, top);
  }
}
