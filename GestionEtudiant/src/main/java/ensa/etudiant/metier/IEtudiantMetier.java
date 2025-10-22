package ensa.etudiant.metier;
import ensa.etudiant.model.Etudiant;
import java.util.List;

public interface IEtudiantMetier {
	Etudiant searchEtudiantByCNI(String cni);
	List<Etudiant> displayList();
}
