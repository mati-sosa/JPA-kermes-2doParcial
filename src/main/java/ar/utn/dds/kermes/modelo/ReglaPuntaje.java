package ar.utn.dds.kermes.modelo;

// strategy para cada juego
public interface ReglaPuntaje {

    Integer calcular(Integer segundos, Integer aciertos, Integer nivel);
}
