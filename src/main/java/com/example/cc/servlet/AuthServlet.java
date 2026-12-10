package com.example.cc.servlet;

import com.example.cc.dao.ClientDAO;
import com.example.cc.model.Client;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;

/**
 * Contrôleur d'authentification (F5) pour client et vendeur.
 */
@WebServlet("/auth")
public class AuthServlet extends HttpServlet {

    private final ClientDAO clientDAO = new ClientDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String action = req.getParameter("action");
        if ("logout".equals(action)) {
            HttpSession session = req.getSession(false);
            if (session != null) {
                session.invalidate();
            }
            resp.sendRedirect(req.getContextPath() + "/vitrine");
            return;
        }
        req.getRequestDispatcher("/WEB-INF/login.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws IOException {
        String email = req.getParameter("email");
        String motDePasse = req.getParameter("motDePasse");

        Client utilisateur = clientDAO.authenticate(email, motDePasse);
        HttpSession session = req.getSession(true);

        if (utilisateur == null) {
            session.setAttribute("flashErr", "Email ou mot de passe incorrect.");
            resp.sendRedirect(req.getContextPath() + "/auth");
            return;
        }

        session.setAttribute("utilisateur", utilisateur);
        session.setAttribute("flashOk", "Bienvenue " + utilisateur.getNom() + ".");
        resp.sendRedirect(req.getContextPath() + "/vitrine");
    }
}
