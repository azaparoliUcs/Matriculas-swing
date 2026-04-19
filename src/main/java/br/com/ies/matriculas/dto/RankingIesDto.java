package br.com.ies.matriculas.dto;

public record RankingIesDto(
  String ies,
  String sigla,
  String cidade,
  String estado,
  String organizacao,
  String categoria,
  long matriculas
) {}
