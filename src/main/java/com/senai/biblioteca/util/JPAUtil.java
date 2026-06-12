package com.senai.biblioteca.util;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

public class JPAUtil {
    private static EntityManagerFactory emf;

    private JPAUtil() {
    }

    public static EntityManager getEntityManager() {
        try {
            if (emf == null || !emf.isOpen()) {
                emf = Persistence.createEntityManagerFactory("bibliotecaPU");
            }
            return emf.createEntityManager();
        } catch (RuntimeException e) {
            throw new IllegalStateException("Falha ao conectar no banco MySQL. Confira se o MySQL esta ligado, se o banco biblioteca_digital existe e se usuario/senha estao corretos no persistence.xml.", e);
        }
    }
}
