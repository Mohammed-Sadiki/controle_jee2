package com.example.cc.dao;

import com.example.cc.model.Client;
import com.example.cc.model.Essai;
import com.example.cc.model.Vehicule;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import java.time.LocalDate;
import java.util.List;

/**
 * DAO pour les demandes d'essai de véhicules.
 */
public class EssaiDAO {

    /**
     * Enregistre une demande d'essai dans une transaction explicite via persist().
     */
    public boolean creerEssai(Long clientId, Long vehiculeId, LocalDate dateEssai) {
        EntityManager em = JpaUtil.getEntityManager();
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            Client client = em.find(Client.class, clientId);
            Vehicule vehicule = em.find(Vehicule.class, vehiculeId);
            if (client == null || vehicule == null || vehicule.isVendu()) {
                tx.rollback();
                return false;
            }
            Essai essai = new Essai(dateEssai, "PLANIFIE", vehicule, client);
            em.persist(essai);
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

    /**
     * Retourne les essais d'un client donné (avec JOIN FETCH pour éviter le lazy loading hors session).
     */
    public List<Essai> findByClient(Long clientId) {
        EntityManager em = JpaUtil.getEntityManager();
        try {
            return em.createQuery(
                    "SELECT e FROM Essai e JOIN FETCH e.vehicule JOIN FETCH e.client "
                            + "WHERE e.client.id = :clientId ORDER BY e.dateEssai DESC",
                    Essai.class)
                    .setParameter("clientId", clientId)
                    .getResultList();
        } finally {
            em.close();
        }
    }

    /**
     * Retourne tous les essais (utile pour le vendeur).
     */
    public List<Essai> findAll() {
        EntityManager em = JpaUtil.getEntityManager();
        try {
            return em.createQuery(
                    "SELECT e FROM Essai e JOIN FETCH e.vehicule JOIN FETCH e.client "
                            + "ORDER BY e.dateEssai DESC",
                    Essai.class)
                    .getResultList();
        } finally {
            em.close();
        }
    }
}
