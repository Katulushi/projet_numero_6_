package dao;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import entity.Medicament;

import java.io.*;
import java.lang.reflect.Type;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
public class MedicamentGsonRepository implements MedicamentRepository{
    private final String filename;
    private final Gson gson = new Gson();

    private final Type listType = new  TypeToken<ArrayList >() {}.getType();
    private  List<Medicament> medicaments;

    public MedicamentGsonRepository(){
        this.filename = "medicament.gson";

    }

    @Override
    public void save(List<Medicament> medicaments) {
        try(FileWriter writer = new FileWriter(filename)) {
            gson.toJson(medicaments, writer);
        }catch (IOException e){
            throw new RuntimeException("Erreur lors de la sauvegarde!");
        }
    }

    @Override
    public List<Medicament> load() {
        try(FileReader reader = new FileReader(filename)) {
            Type type = new TypeToken<List<Medicament>>(){}.getType();
            return gson.fromJson(reader, type);
        }catch (IOException e){
            throw new RuntimeException("Erreur lors du chargement!");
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