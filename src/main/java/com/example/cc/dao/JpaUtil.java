package com.example.cc.dao;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

/**
 * Utilitaire centralisant l'accès à l'EntityManagerFactory JPA.
 */
public final class JpaUtil {

    private static final String PERSISTENCE_UNIT = "concessionnairePU";
    private static volatile EntityManagerFactory emf;

    private JpaUtil() {
    }

    public static EntityManager getEntityManager() {
        if (emf == null) {
            synchronized (JpaUtil.class) {
                if (emf == null) {
                    emf = Persistence.createEntityManagerFactory(PERSISTENCE_UNIT);
                }
            }
        }
        return emf.createEntityManager();
    }

    public static void closeFactory() {
        if (emf != null && emf.isOpen()) {
            emf.close();
            emf = null;
        }
    }
}
