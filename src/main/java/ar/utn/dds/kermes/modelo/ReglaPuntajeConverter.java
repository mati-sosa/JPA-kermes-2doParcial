package ar.utn.dds.kermes.modelo;

import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

@Converter
public class ReglaPuntajeConverter implements AttributeConverter<ReglaPuntaje, String> {

    @Override
    public String convertToDatabaseColumn(ReglaPuntaje regla) {
        if (regla == null) return null;
        if (regla instanceof PorTiempo) return "POR_TIEMPO";
        if (regla instanceof PorAciertos) return "POR_ACIERTOS";
        if (regla instanceof PorNivel) return "POR_NIVEL";
        throw new IllegalArgumentException("Regla desconocida");
    }

    @Override
    public ReglaPuntaje convertToEntityAttribute(String codigo) {
        if (codigo == null) return null;
        switch (codigo) {
            case "POR_TIEMPO":
                return new PorTiempo();
            case "POR_ACIERTOS":
                return new PorAciertos();
            case "POR_NIVEL":
                return new PorNivel();
            default:
                throw new IllegalArgumentException("Regla desconocida: " + codigo);
        }
    }
}
