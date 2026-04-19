package br.com.ies.matriculas.persistence;

import br.com.ies.matriculas.dto.MatriculasPorAnoDto;
import br.com.ies.matriculas.dto.RankingCursoDto;
import br.com.ies.matriculas.dto.RankingIesDto;
import jakarta.persistence.EntityManager;

import java.util.List;

public class RelatorioDao implements RelatorioRepository {

  @Override
  public List<MatriculasPorAnoDto> totaisPorAno(
    String modalidade,
    String estado,
    String categoria,
    String grau,
    String organizacao
  ) {
    String estadoNormalizado = normalizeEstado(estado);
    String jpql = """
      select new br.com.ies.matriculas.desktop.dto.MatriculasPorAnoDto(m.id.ano, sum(m.total))
      from Matricula m
      join m.curso c
      join c.ies i
      where (:modalidade is null or c.modalidade = :modalidade)
        and (:grau is null or c.grau = :grau)
        and (:categoria is null or i.categoria = :categoria)
        and (:organizacao is null or i.organizacao = :organizacao)
        and (:estado is null or i.estado = :estado)
      group by m.id.ano
      order by m.id.ano
      """;
    EntityManager em = JpaUtil.newEntityManager();
    try {
      return em.createQuery(jpql, MatriculasPorAnoDto.class)
        .setParameter("modalidade", modalidade)
        .setParameter("estado", estadoNormalizado)
        .setParameter("categoria", categoria)
        .setParameter("grau", grau)
        .setParameter("organizacao", organizacao)
        .getResultList();
    } finally {
      em.close();
    }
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
    String estadoNormalizado = normalizeEstado(estado);
    String jpql = """
      select new br.com.ies.matriculas.desktop.dto.RankingCursoDto(
        c.nome,
        c.grau,
        sum(m.total)
      )
      from Matricula m
      join m.curso c
      join c.ies i
      where m.id.ano = :ano
        and (:modalidade is null or c.modalidade = :modalidade)
        and (:grau is null or c.grau = :grau)
        and (:categoria is null or i.categoria = :categoria)
        and (:organizacao is null or i.organizacao = :organizacao)
        and (:estado is null or i.estado = :estado)
      group by c.nome, c.grau
      order by sum(m.total) desc
      """;
    EntityManager em = JpaUtil.newEntityManager();
    try {
      return em.createQuery(jpql, RankingCursoDto.class)
        .setParameter("modalidade", modalidade)
        .setParameter("estado", estadoNormalizado)
        .setParameter("categoria", categoria)
        .setParameter("grau", grau)
        .setParameter("organizacao", organizacao)
        .setParameter("ano", ano)
        .setMaxResults(top)
        .getResultList();
    } finally {
      em.close();
    }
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
    String estadoNormalizado = normalizeEstado(estado);
    String jpql = """
      select new br.com.ies.matriculas.desktop.dto.RankingIesDto(
        i.nome,
        i.sigla,
        i.cidade,
        i.estado,
        i.organizacao,
        i.categoria,
        sum(m.total)
      )
      from Matricula m
      join m.curso c
      join c.ies i
      where m.id.ano = :ano
        and (:modalidade is null or c.modalidade = :modalidade)
        and (:grau is null or c.grau = :grau)
        and (:categoria is null or i.categoria = :categoria)
        and (:organizacao is null or i.organizacao = :organizacao)
        and (:estado is null or i.estado = :estado)
      group by i.id, i.nome, i.sigla, i.cidade, i.estado, i.organizacao, i.categoria
      order by sum(m.total) desc
      """;
    EntityManager em = JpaUtil.newEntityManager();
    try {
      return em.createQuery(jpql, RankingIesDto.class)
        .setParameter("modalidade", modalidade)
        .setParameter("estado", estadoNormalizado)
        .setParameter("categoria", categoria)
        .setParameter("grau", grau)
        .setParameter("organizacao", organizacao)
        .setParameter("ano", ano)
        .setMaxResults(top)
        .getResultList();
    } finally {
      em.close();
    }
  }

  private String normalizeEstado(String estado) {
    if (estado == null || estado.isBlank()) {
      return null;
    }
    return estado.toUpperCase();
  }
}
