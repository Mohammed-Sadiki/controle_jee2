package com.example.cc.servlet;

import com.example.cc.dao.EssaiDAO;
import com.example.cc.model.Client;
import com.example.cc.model.Essai;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.List;

/**
 * Contrôleur des demandes d'essai (F2 : POST /essai avec PRG) et consultation (F3 : GET /mes-essais).
 */
@WebServlet(urlPatterns = {"/essai", "/mes-essais"})
public class EssaiServlet extends HttpServlet {

    private final EssaiDAO essaiDAO = new EssaiDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        HttpSession session = req.getSession(false);
        Client utilisateur = (session != null) ? (Client) session.getAttribute("utilisateur") : null;

        if (utilisateur == null) {
            req.getSession(true).setAttribute("flashErr", "Veuillez vous connecter pour consulter vos essais.");
            resp.sendRedirect(req.getContextPath() + "/auth");
            return;
        }

        List<Essai> essais = "VENDEUR".equals(utilisateur.getRole())
                ? essaiDAO.findAll()
                : essaiDAO.findByClient(utilisateur.getId());

        req.setAttribute("essais", essais);
        req.getRequestDispatcher("/WEB-INF/essais.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws IOException {
        HttpSession session = req.getSession(false);
        Client utilisateur = (session != null) ? (Client) session.getAttribute("utilisateur") : null;

        if (utilisateur == null) {
            req.getSession(true).setAttribute("flashErr", "Veuillez vous connecter pour demander un essai.");
            resp.sendRedirect(req.getContextPath() + "/auth");
            return;
        }

        String vehiculeIdParam = req.getParameter("vehiculeId");
        String dateParam = req.getParameter("dateEssai");

        try {
            Long vehiculeId = Long.parseLong(vehiculeIdParam);
            LocalDate dateEssai = LocalDate.parse(dateParam);

            boolean cree = essaiDAO.creerEssai(utilisateur.getId(), vehiculeId, dateEssai);
            if (cree) {
                session.setAttribute("flashOk", "Demande d'essai enregistrée pour le " + dateEssai + ".");
            } else {
                session.setAttribute("flashErr", "Impossible de réserver cet essai (véhicule indisponible).");
            }
        } catch (NumberFormatException | DateTimeParseException | NullPointerException e) {
            session.setAttribute("flashErr", "Paramètres d'essai invalides.");
        }

        // Pattern PRG : redirection vers /mes-essais après POST
        resp.sendRedirect(req.getContextPath() + "/mes-essais");
    }
}
