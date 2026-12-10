package com.example.cc.filter;

import com.example.cc.model.Client;
import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;

/**
 * Filtre de garde vendeur (F6) sur /vente.
 */
@WebFilter("/vente")
public class AuthFiltre implements Filter {

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {
        HttpServletRequest req = (HttpServletRequest) request;
        HttpServletResponse resp = (HttpServletResponse) response;

        HttpSession session = req.getSession(false);
        Client utilisateur = (session != null) ? (Client) session.getAttribute("utilisateur") : null;

        if (utilisateur == null) {
            req.getSession(true).setAttribute("flashErr", "Connexion vendeur requise pour enregistrer une vente.");
            resp.sendRedirect(req.getContextPath() + "/auth");
            return;
        }

        if (!"VENDEUR".equals(utilisateur.getRole())) {
            session.setAttribute("flashErr", "Accès refusé : seul un vendeur peut effectuer une vente.");
            resp.sendRedirect(req.getContextPath() + "/vitrine");
            return;
        }

        chain.doFilter(request, response);
    }
}
