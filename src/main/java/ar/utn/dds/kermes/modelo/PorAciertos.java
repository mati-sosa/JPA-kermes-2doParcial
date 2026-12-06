package ar.utn.dds.kermes.modelo;

public class PorAciertos implements ReglaPuntaje {

    // 100 puntos por respuesta correcta a modo de ejemplo
    @Override
    public Integer calcular(Integer segundos, Integer aciertos, Integer nivel) {
        return aciertos * 100;
    }
}
