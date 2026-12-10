package com.example.cc.dao;

import com.example.cc.model.Vehicule;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import java.util.List;

/**
 * DAO pour la gestion des véhicules (vitrine, recherche, vente).
 */
public class VehiculeDAO {

    /**
     * Retourne les véhicules non vendus pour la vitrine (JPQL).
     */
    public List<Vehicule> findDisponibles() {
        EntityManager em = JpaUtil.getEntityManager();
        try {
            return em.createQuery(
                    "SELECT v FROM Vehicule v WHERE v.vendu = false ORDER BY v.id",
                    Vehicule.class)
                    .getResultList();
        } finally {
            em.close();
        }
    }

    public Vehicule findById(Long id) {
        EntityManager em = JpaUtil.getEntityManager();
        try {
            return em.find(Vehicule.class, id);
        } finally {
            em.close();
        }
    }

    public long count() {
        EntityManager em = JpaUtil.getEntityManager();
        try {
            return em.createQuery("SELECT COUNT(v) FROM Vehicule v", Long.class)
                    .getSingleResult();
        } finally {
            em.close();
        }
    }

    public void persist(Vehicule vehicule) {
        EntityManager em = JpaUtil.getEntityManager();
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            em.persist(vehicule);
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

    /**
     * Marque un véhicule comme vendu via merge().
     * Effectue un rollback() et retourne false si le véhicule est introuvable ou déjà vendu.
     */
    public boolean vendre(Long vehiculeId) {
        EntityManager em = JpaUtil.getEntityManager();
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            Vehicule vehicule = em.find(Vehicule.class, vehiculeId);
            if (vehicule == null || vehicule.isVendu()) {
                tx.rollback();
                return false;
            }
            vehicule.setVendu(true);
            em.merge(vehicule);
            tx.commit();
            return true;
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
