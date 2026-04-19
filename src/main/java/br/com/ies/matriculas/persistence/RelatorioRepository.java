package br.com.ies.matriculas.persistence;

import br.com.ies.matriculas.dto.MatriculasPorAnoDto;
import br.com.ies.matriculas.dto.RankingCursoDto;
import br.com.ies.matriculas.dto.RankingIesDto;

import java.util.List;

public interface RelatorioRepository {

  List<MatriculasPorAnoDto> totaisPorAno(
    String modalidade,
    String estado,
    String categoria,
    String grau,
    String organizacao
  );

  List<RankingCursoDto> rankingCursos(
    String modalidade,
    String estado,
    String categoria,
    String grau,
    String organizacao,
    int ano,
    int top
  );

  List<RankingIesDto> rankingIes(
    String modalidade,
    String estado,
    String categoria,
    String grau,
    String organizacao,
    int ano,
    int top
  );
}
