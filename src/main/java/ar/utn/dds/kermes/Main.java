package ar.utn.dds.kermes;

import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class Main {

    public static void main(String[] args) {
        // hibernate lee las anotaciones de las clases
        // y crea las tablas (los CREATE TABLE salen en los logs)
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("kermes");

        System.out.println("Tablas creadas");

        emf.close();
    }
}
