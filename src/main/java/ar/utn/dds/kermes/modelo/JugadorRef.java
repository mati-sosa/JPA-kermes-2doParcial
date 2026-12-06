package ar.utn.dds.kermes.modelo;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;

// no tiene tabla propia, sus campos son columnas de partida
@Embeddable
public class JugadorRef {

    // Referencia lógica
    @Column(name = "jugador_pasaporte_id", nullable = false)
    private Long pasaporteId;

    @Column(name = "jugador_codigo_qr", nullable = false)
    private String codigoQR;

    @Column(name = "jugador_apodo", nullable = false)
    private String apodo;
}
