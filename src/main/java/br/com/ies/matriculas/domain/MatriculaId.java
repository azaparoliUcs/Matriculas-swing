package br.com.ies.matriculas.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.Serializable;

@Embeddable
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode
public class MatriculaId implements Serializable {

  private static final long serialVersionUID = 1L;

  @Column(name = "curso_id")
  private Long cursoId;

  @Column(name = "ano")
  private Integer ano;
}
