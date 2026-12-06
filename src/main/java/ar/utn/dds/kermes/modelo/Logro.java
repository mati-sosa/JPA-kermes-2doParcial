package ar.utn.dds.kermes.modelo;

import jakarta.persistence.*;

@Entity
@Table(name = "logro")
public class Logro {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String nombre;

    private String descripcion;

    @Column(name = "puntos_extra", nullable = false)
    private Integer puntosExtra;
}
