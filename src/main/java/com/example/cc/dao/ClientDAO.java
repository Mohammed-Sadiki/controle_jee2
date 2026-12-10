package com.example.cc.dao;

import com.example.cc.model.Client;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.NoResultException;

/**
 * DAO pour l'authentification et la gestion des clients/vendeurs.
 */
public class ClientDAO {

    /**
     * Authentifie un client ou vendeur par email et mot de passe via getSingleResult().
     */
    public Client authenticate(String email, String motDePasse) {
        EntityManager em = JpaUtil.getEntityManager();
        try {
            return em.createQuery(
                    "SELECT c FROM Client c WHERE c.email = :email AND c.motDePasse = :mdp",
                    Client.class)
                    .setParameter("email", email)
                    .setParameter("mdp", motDePasse)
                    .getSingleResult();
        } catch (NoResultException e) {
            return null;
        } finally {
            em.close();
        }
    }

    public Client findById(Long id) {
        EntityManager em = JpaUtil.getEntityManager();
        try {
            return em.find(Client.class, id);
        } finally {
            em.close();
        }
    }

    public long count() {
        EntityManager em = JpaUtil.getEntityManager();
        try {
            return em.createQuery("SELECT COUNT(c) FROM Client c", Long.class)
                    .getSingleResult();
        } finally {
            em.close();
        }
    }

    public void persist(Client client) {
        EntityManager em = JpaUtil.getEntityManager();
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            em.persist(client);
            tx.commit();
        } catch (RuntimeException e) {
            if (tx.isActive()) {
                tx.rollback();
            }
            throw e;
        } finally {
            em.close();
        }
    }
}
