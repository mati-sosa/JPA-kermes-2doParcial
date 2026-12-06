package ar.utn.dds.kermes.modelo;

public class PorNivel implements ReglaPuntaje {

    //250 puntos por nivel alcanzado a modo de ejemplo
    @Override
    public Integer calcular(Integer segundos, Integer aciertos, Integer nivel) {
        return nivel * 250;
    }
}
