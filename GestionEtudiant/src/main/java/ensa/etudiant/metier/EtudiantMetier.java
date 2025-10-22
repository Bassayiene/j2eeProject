package ensa.etudiant.metier;
import ensa.etudiant.model.Etudiant;
import java.util.List;
import java.util.ArrayList;

import ensa.etudiant.dao.EtudiantDao;
import ensa.etudiant.dao.IEtudiantDao;

public class EtudiantMetier implements IEtudiantMetier {
    IEtudiantDao e_dao = new EtudiantDao(); 
    @Override
    public Etudiant searchEtudiantByCNI(String cni) {
        return e_dao.selectEtudiantByCNI(cni);
    }
    
    @Override
    public List<Etudiant> displayList(){
    	return e_dao.getList();
    }
    
}
