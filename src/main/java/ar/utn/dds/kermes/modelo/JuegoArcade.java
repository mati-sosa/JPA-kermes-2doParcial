package ar.utn.dds.kermes.modelo;

import jakarta.persistence.*;

@Entity
@Table(name = "juego_arcade")
@PrimaryKeyJoinColumn(name = "juego_id")
public class JuegoArcade extends Juego {

    @Column(nullable = false)
    private Integer vidas;

    @Column(name = "velocidad_inicial", nullable = false)
    private Double velocidadInicial;
}
