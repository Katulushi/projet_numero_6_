package entity;
import com.google.gson.Gson;

import java.time.LocalDate;


public  abstract class Medicament {
    private String nom_commercial;
    private int code;
    private int prix;
    private LocalDate date_expiration;
    private int stock;
    private String laboratoire;

    public Medicament(String nom_commercial,int code,int prix,LocalDate date_expiration,int stock,String laboratoire
    ) {
      this.nom_commercial =nom_commercial;
      this.code = code;
      this.prix = prix;
      this.date_expiration = date_expiration;
      this.stock = stock;
      this.laboratoire = laboratoire;
    }
    public Medicament(){}


    public void setNom_commercial(String nom_commercial) {
        this.nom_commercial = nom_commercial;
    }
    public void setCode(int code) {
        this.code = code;
    }
    public void setPrix(int prix) {
        this.prix = prix;
    }
    public void setDate_expiration(LocalDate date_expiration) {
        this.date_expiration = date_expiration;
    }
    public void setStock(int stock) {
        this.stock = stock;
    }
    public void setLaboratoire(String laboratoire) {
        this.laboratoire = laboratoire;
    }
    public String getNom_commercial() {
        return nom_commercial;
    }
    public int getCode () {
        return code;
    }
    public int getPrix () {
        return prix;
    }

    public LocalDate getDate_expiration() {
        return date_expiration;
    }
    public int getStock () {
        return stock;
    }
    public String getLaboratoire () {
        return laboratoire;
    }

}

