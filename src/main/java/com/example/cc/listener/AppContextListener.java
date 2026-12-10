package com.example.cc.listener;

import com.example.cc.dao.ClientDAO;
import com.example.cc.dao.JpaUtil;
import com.example.cc.dao.VehiculeDAO;
import com.example.cc.model.Client;
import com.example.cc.model.Vehicule;
import jakarta.servlet.ServletContextEvent;
import jakarta.servlet.ServletContextListener;
import jakarta.servlet.annotation.WebListener;

/**
 * Initialise des données de démonstration au démarrage et ferme l'EntityManagerFactory à l'arrêt.
 */
@WebListener
public class AppContextListener implements ServletContextListener {

    @Override
    public void contextInitialized(ServletContextEvent sce) {
        VehiculeDAO vehiculeDAO = new VehiculeDAO();
        if (vehiculeDAO.count() == 0) {
            vehiculeDAO.persist(new Vehicule("Renault", "Clio V", 2025, 195000, true));
            vehiculeDAO.persist(new Vehicule("Peugeot", "208", 2025, 210000, true));
            vehiculeDAO.persist(new Vehicule("Dacia", "Duster", 2022, 145000, false));
            vehiculeDAO.persist(new Vehicule("Volkswagen", "Golf 8", 2021, 225000, false));
        }

        ClientDAO clientDAO = new ClientDAO();
        if (clientDAO.count() == 0) {
            clientDAO.persist(new Client("Ali Client", "client@concession.ma", "client123", "0600000001", "CLIENT"));
            clientDAO.persist(new Client("Sara Vendeuse", "vendeur@concession.ma", "vendeur123", "0600000002", "VENDEUR"));
        }
    }

    @Override
    public void contextDestroyed(ServletContextEvent sce) {
        JpaUtil.closeFactory();
    }
}
