package ar.utn.dds.kermes.modelo;

public class PorTiempo implements ReglaPuntaje {

    // cuanto menos tarda, más puntos - a modo de ejemplo
    @Override
    public Integer calcular(Integer segundos, Integer aciertos, Integer nivel) {
        return Math.max(0, 1000 - segundos * 10);
    }
}
