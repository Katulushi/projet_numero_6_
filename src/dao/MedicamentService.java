package dao;

import entity.Medicament;

import java.util.ArrayList;
import java.util.List;

public class MedicamentService {
    private List<Medicament> liste = new ArrayList<Medicament>();
    public void ajouter(Medicament m){liste.add(m);}

    public void afficher(){
        if ( liste.isEmpty()) {
            System.out.println("aucun medicament n'est enregistre .");
        }else  {
            for (Medicament m :  liste) {
                System.out.println(
                        m.getCode() + "-"+m.getNom_commercial() +"" +
                                " | prix : "+m.getPrix() +
                                " | stock :"+m.getStock()
                );
            }
        }
    }

    public void modifierPrix(int codeModif, int nouveauPrix) {
    }

    public void supprimer(int codeSup) {
    }
}
