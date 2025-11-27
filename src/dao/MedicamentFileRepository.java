package dao;
import entity.Medicament;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.List;


public class MedicamentFileRepository implements MedicamentRepository {
    String filename;
    public MedicamentFileRepository (String filename){
        this.filename=filename;
    }
    @Override
    public void save(List<Medicament> animaux) {
        try {
            ObjectOutputStream enregistreurObjet;
            FileOutputStream enregistreuFichier=new FileOutputStream(filename);
            enregistreurObjet=new ObjectOutputStream(enregistreuFichier);
            enregistreurObjet.writeObject(animaux);


        } catch (Exception e) {
            throw new RuntimeException(e);
        }


    }



    @Override
    public List<Medicament> load() {
        try {
            ObjectInputStream chargeur;
            FileInputStream chargeurFichier=new FileInputStream(filename);
            chargeur=new ObjectInputStream(chargeurFichier);
            List<Medicament>animaux=(List<Medicament>) chargeur.readObject();
            return animaux;


        } catch (Exception e) {
            throw new RuntimeException(e);
        }




    }


    @Override
    public void ajouter(Medicament medicament) {

    }

    @Override
    public List<Medicament> liste() {
        return List.of();
    }

    @Override
    public void supprimer(Medicament medicament) {

    }
}