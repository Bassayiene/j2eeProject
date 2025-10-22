package ensa.etudiant.dao;
import java.util.List;
import java.util.ArrayList;

import ensa.etudiant.model.Etudiant;

public class EtudiantDao implements IEtudiantDao {
    @Override
    public Etudiant selectEtudiantByCNI(String cni) {
        return new Etudiant("Nour El Yakine", cni);
    }
    
    @Override
    public List<Etudiant> getList() {
    	List<Etudiant> liste = new ArrayList<>();
    	liste.add(new Etudiant("Youssef El Kinani", "123"));
    	liste.add(new Etudiant("Ayrour Mohamed", "456"));
    	liste.add(new Etudiant("Belarbi Mahdi", "789"));
    	
    	return liste;
    }
}
