package ensa.etudiant.dao;
import java.util.List;

import ensa.etudiant.model.Etudiant;

public interface IEtudiantDao {
	Etudiant selectEtudiantByCNI(String cni);
	List<Etudiant> getList();
}
