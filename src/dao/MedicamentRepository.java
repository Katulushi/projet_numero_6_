package dao;
import entity.Medicament;
import java.util.List;


public interface MedicamentRepository {
    void save(List<Medicament> animaux);

    List<Medicament> load();

    void ajouter(Medicament medicament);
    List<Medicament> liste();
    void supprimer(Medicament medicament);

}
