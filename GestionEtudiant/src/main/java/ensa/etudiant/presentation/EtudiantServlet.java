package ensa.etudiant.presentation;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import ensa.etudiant.metier.EtudiantMetier;
import ensa.etudiant.metier.IEtudiantMetier;
import ensa.etudiant.model.Etudiant;

public class EtudiantServlet extends HttpServlet {
    // création d'un objet de la couche métier
    private IEtudiantMetier metier = new EtudiantMetier();
    
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        
        // récupération du cni à partir du formulaire
        String cni = req.getParameter("cniForm");
        
        // appel de la couche métier
        Etudiant etudiant = metier.searchEtudiantByCNI(cni);
        
        // mise à jour de la requête
        req.setAttribute("MonEtudiant", etudiant);
        
        // redirection vers une vue EtudiantView.jsp par exemple
        req.getRequestDispatcher("views/etudiantView.jsp").forward(req, resp);
    }
}