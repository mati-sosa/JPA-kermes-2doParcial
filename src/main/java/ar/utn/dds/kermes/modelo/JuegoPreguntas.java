package ar.utn.dds.kermes.modelo;

import jakarta.persistence.*;

@Entity
@Table(name = "juego_preguntas")
@PrimaryKeyJoinColumn(name = "juego_id")
public class JuegoPreguntas extends Juego {

    @Column(name = "cantidad_preguntas", nullable = false)
    private Integer cantidadPreguntas;

    @Column(name = "segundos_por_pregunta", nullable = false)
    private Integer segundosPorPregunta;
}
