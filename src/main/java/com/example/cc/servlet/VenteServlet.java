package com.example.cc.servlet;

import com.example.cc.dao.VehiculeDAO;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;

/**
 * Contrôleur de vente (F4) : marque un véhicule comme vendu ou refuse la double vente (rollback).
 */
@WebServlet("/vente")
public class VenteServlet extends HttpServlet {

    private final VehiculeDAO vehiculeDAO = new VehiculeDAO();

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws IOException {
        HttpSession session = req.getSession(true);
        String vehiculeIdParam = req.getParameter("vehiculeId");

        try {
            Long vehiculeId = Long.parseLong(vehiculeIdParam);
            boolean vendu = vehiculeDAO.vendre(vehiculeId);
            if (vendu) {
                session.setAttribute("flashOk", "Véhicule #" + vehiculeId + " vendu avec succès.");
            } else {
                session.setAttribute("flashErr",
                        "Vente refusée : le véhicule #" + vehiculeId + " est déjà vendu ou introuvable (rollback).");
            }
        } catch (NumberFormatException | NullPointerException e) {
            session.setAttribute("flashErr", "Identifiant de véhicule invalide.");
        }

        resp.sendRedirect(req.getContextPath() + "/vitrine");
    }
}
