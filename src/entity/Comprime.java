package entity;

import java.time.LocalDate;
public class Comprime  extends Medicament{

    private int dose;
    private int nombre_comprime;
    private LocalDate date_expiration;
    private String nom_comprime;
    private String couleur;
    private String nom_commercial;
    private int code;
    private int prix;
    private int stock;
    private String laboratoire;

    public Comprime(String nom_commercial,int code,int prix,LocalDate date_expiration,int stock,String laboratoire,int nombre_comprime,String nom_comprime,String couleur,int dose
    ) {
        this.nom_commercial =nom_commercial;
        this.code = code;
        this.prix = prix;
        this.date_expiration = date_expiration;
        this.stock = stock;
        this.laboratoire = laboratoire;
        this.code = code;
        this.nombre_comprime =  nombre_comprime;
        this.nom_comprime = nom_comprime;
    }
    public Comprime(){}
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
    public void setDose(int dose) {
        this.dose = dose;
    }
    public void setNombre_comprime(int nombre_comprime) {
        this.nombre_comprime = nombre_comprime;
    }
    public  void setNom_comprime(String nom_comprime) {
        this.nombre_comprime = nombre_comprime;
    }
    public void setCouleur(String couleur) {
        this.couleur = couleur;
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
    public String getNom_comprime() {
        return nom_comprime;
    }
    public int getNombre_comprime() {
        return nombre_comprime;
    }
    public int getDose() {
        return dose;
    }
    public String getCouleur() {
        return couleur;
    }

}



