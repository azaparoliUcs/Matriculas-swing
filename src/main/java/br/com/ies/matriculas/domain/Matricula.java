package br.com.ies.matriculas.domain;

import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.MapsId;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "matriculas")
@Getter
@Setter
@NoArgsConstructor
public class Matricula {

  @EmbeddedId
  private MatriculaId id = new MatriculaId();

  @ManyToOne(fetch = FetchType.LAZY)
  @MapsId("cursoId")
  @JoinColumn(name = "curso_id")
  private Curso curso;

  private Integer total;
}
