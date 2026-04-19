package br.com.ies.matriculas.ui;

import java.util.List;

public final class FilterOptions {

  public static final List<String> ESTADOS = List.of(
    "Paraná",
    "Rio Grande Do Sul",
    "Santa Catarina"
  );

  public static final List<String> MODALIDADES = List.of("EaD", "Presencial");

  public static final List<String> CATEGORIAS = List.of(
    "Especial",
    "Privada Com Fins Lucrativos",
    "Privada Sem Fins Lucrativos",
    "Pública Estadual",
    "Pública Federal",
    "Pública Municipal"
  );

  public static final List<String> GRAUS = List.of(
    "Bacharelado",
    "Licenciatura",
    "Nan",
    "Tecnológico"
  );

  public static final List<String> ORGANIZACOES = List.of(
    "Centro Universitário",
    "Faculdade",
    "Instituto Federal De Educação, Ciência E Tecnologia",
    "Universidade"
  );

  public static final List<Integer> ANOS = List.of(
    2022,
    2021,
    2020,
    2019,
    2018,
    2017,
    2016,
    2015,
    2014
  );

  private FilterOptions() {}
}
