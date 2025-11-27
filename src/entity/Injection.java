package entity;

import java.time.LocalDate;

public class Injection extends Medicament {
    private String nom_commercial;
    private int code;
    private int prix;
    private LocalDate date_expiration;
    private int stock;
    private String laboratoire;
    private String type_auguille;
    private String indication;

    public Injection(String nom_commercial,int code,int prix,LocalDate date_expiration,int stock,String laboratoire,String type_auguille, String indication
    ) {
        this.nom_commercial =nom_commercial;
        this.code = code;
        this.prix = prix;
        this.date_expiration = date_expiration;
        this.stock = stock;
        this.laboratoire = laboratoire;
        this.type_auguille = type_auguille;
        this.indication = indication;
    }
    public Injection(){}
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
    public void setType_auguille(String type_auguille) {
        this.type_auguille = type_auguille;
    }
    public void setIndication(String indication) {
        this.indication = indication;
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
    public String getType_auguille() {
        return type_auguille;
    }
    public String getIndication() {
        return indication;
    }

}

