package model;

import java.util.Date;

public class Patient {
    private int patient_id;
    private String patient_nom;
    private String patient_prenom;
    private Date patient_naissance;
    private int patient_genre;
    private String patient_adresse;
    private String patient_telephone;
    private String patient_email;
    private String patient_profession;


    public Patient() {
    }

    

    public Patient(int patient_id, String patient_nom, String patient_prenom, Date patient_naissance, int patient_genre,
            String patient_adresse, String patient_telephone, String patient_email, String patient_profession) {
        this.patient_id = patient_id;
        this.patient_nom = patient_nom;
        this.patient_prenom = patient_prenom;
        this.patient_naissance = patient_naissance;
        this.patient_genre = patient_genre;
        this.patient_adresse = patient_adresse;
        this.patient_telephone = patient_telephone;
        this.patient_email = patient_email;
        this.patient_profession = patient_profession;
    }



    public int getPatient_id() {
        return patient_id;
    }
    public void setPatient_id(int patient_id) {
        this.patient_id = patient_id;
    }

    public String getPatient_nom() {
        return patient_nom;
    }
    public void setPatient_nom(String patient_nom) {
        this.patient_nom = patient_nom;
    }

    public String getPatient_prenom() {
        return patient_prenom;
    }
    public void setPatient_prenom(String patient_prenom) {
        this.patient_prenom = patient_prenom;
    }

    public Date getPatient_naissance() {
        return patient_naissance;
    }
    public void setPatient_naissance(Date patient_naissance) {
        this.patient_naissance = patient_naissance;
    }

    public int getPatient_genre() {
        return patient_genre;
    }
    public void setPatient_genre(int patient_genre) {
        this.patient_genre = patient_genre;
    }

    public String getPatient_adresse() {
        return patient_adresse;
    }
    public void setPatient_adresse(String patient_adresse) {
        this.patient_adresse = patient_adresse;
    }

    public String getPatient_telephone() {
        return patient_telephone;
    }
    public void setPatient_telephone(String patient_telephone) {
        this.patient_telephone = patient_telephone;
    }

    public String getPatient_email() {
        return patient_email;
    }
    public void setPatient_email(String patient_email) {
        this.patient_email = patient_email;
    }

    public String getPatient_profession() {
        return patient_profession;
    }
    public void setPatient_profession(String patient_profession) {
        this.patient_profession = patient_profession;
    }
    
}