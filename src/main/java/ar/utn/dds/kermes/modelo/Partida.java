package ar.utn.dds.kermes.modelo;

import jakarta.persistence.*;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

@Entity
@Table(name = "partida")
public class Partida {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // UNIQUE - si la terminal reenvía la misma partida se rechaza por base
    @Column(name = "codigo_local", nullable = false, unique = true, updatable = false)
    private UUID codigoLocal;

    @Embedded
    private JugadorRef jugador;

    @ManyToOne(optional = false)
    @JoinColumn(name = "terminal_id", nullable = false)
    private Terminal terminal;

    @ManyToOne(optional = false)
    @JoinColumn(name = "juego_id", nullable = false)
    private Juego juego;

    @Column(nullable = false)
    private LocalDateTime inicio;

    @Column(nullable = false)
    private LocalDateTime fin;

    @Column(nullable = false)
    private Integer puntaje;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private ResultadoPartida resultado;

    @Enumerated(EnumType.STRING)
    @Column(name = "estado_sync", nullable = false, length = 20)
    private EstadoSincronizacion estadoSync;

    // con Set crea la PK compuesta (partida_id, logro_id)
    @ManyToMany
    @JoinTable(name = "partida_logro",
            joinColumns = @JoinColumn(name = "partida_id"),
            inverseJoinColumns = @JoinColumn(name = "logro_id"))
    private Set<Logro> logros = new HashSet<>();
}
