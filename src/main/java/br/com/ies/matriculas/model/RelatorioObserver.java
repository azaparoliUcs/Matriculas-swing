package br.com.ies.matriculas.model;

import br.com.ies.matriculas.dto.MatriculasPorAnoDto;
import br.com.ies.matriculas.dto.RankingCursoDto;
import br.com.ies.matriculas.dto.RankingIesDto;

import java.util.List;

public interface RelatorioObserver {

  default void onTotaisAtualizados(List<MatriculasPorAnoDto> dados) {}

  default void onRankingCursosAtualizado(List<RankingCursoDto> dados) {}

  default void onRankingIesAtualizado(List<RankingIesDto> dados) {}
}
