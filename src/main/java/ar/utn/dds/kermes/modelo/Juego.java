package ar.utn.dds.kermes.modelo;

import jakarta.persistence.*;

@Entity
@Table(name = "juego")
@Inheritance(strategy = InheritanceType.JOINED)
public abstract class Juego {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String nombre;

    @Column(name = "nombre_stand", nullable = false)
    private String nombreStand;

    @Column(name = "color_hex", nullable = false, length = 7)
    private String colorHex;

    @Column(name = "puntaje_maximo", nullable = false)
    private Integer puntajeMaximo;

    // La estrategia no tiene datos
    @Convert(converter = ReglaPuntajeConverter.class)
    @Column(name = "regla_puntaje", nullable = false, length = 20)
    private ReglaPuntaje regla;
}
