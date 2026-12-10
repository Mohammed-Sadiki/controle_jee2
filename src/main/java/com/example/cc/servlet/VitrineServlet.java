package com.example.cc.servlet;

import com.example.cc.dao.VehiculeDAO;
import com.example.cc.model.Vehicule;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

/**
 * Contrôleur de la vitrine (F1) : affiche les véhicules disponibles (non vendus).
 */
@WebServlet("/vitrine")
public class VitrineServlet extends HttpServlet {

    private final VehiculeDAO vehiculeDAO = new VehiculeDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        List<Vehicule> vehicules = vehiculeDAO.findDisponibles();
        req.setAttribute("vehicules", vehicules);
        req.getRequestDispatcher("/WEB-INF/vitrine.jsp").forward(req, resp);
    }
}
