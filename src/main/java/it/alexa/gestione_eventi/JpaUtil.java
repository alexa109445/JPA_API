package it.alexa.gestione_eventi;

import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class JpaUtil {

    private static final EntityManagerFactory emf =
            Persistence.createEntityManagerFactory("gestione_eventi");

    public static EntityManagerFactory getEntityManagerFactory() {
        return emf;
    }
}
