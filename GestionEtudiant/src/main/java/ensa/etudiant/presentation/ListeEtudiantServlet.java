package ensa.etudiant.presentation;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import ensa.etudiant.metier.EtudiantMetier;
import ensa.etudiant.metier.IEtudiantMetier;
import ensa.etudiant.model.Etudiant;
import java.util.List;

public class ListeEtudiantServlet extends HttpServlet {

	// création d'un objet de la couche métier
    private IEtudiantMetier metier = new EtudiantMetier();
    
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
 
        
        // appel de la couche métier
        List<Etudiant> liste = metier.displayList();
        
        // mise à jour de la requête
        req.setAttribute("MaListe", liste);
        
        // redirection vers la vue listEtudiantView.jsp par exemple
        req.getRequestDispatcher("views/listEtudiantsView.jsp").forward(req, resp);
    }
}