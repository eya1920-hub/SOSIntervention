package com.example.sosintervention;

import java.util.Locale;

public class Expert {
    private String nom;
    private String specialite;
    private double tarifHoraire; //TARIF  EN DT/HR
    private String telephone;
    private String email;
    private double latitude;
    private double longitude;
    private boolean estDisponible;// TRUE SI DISPO
    private int iconeResId; // reference lel icone fel drawable
    private float note; // attribut zedtou ena mr bech yrati les experts selon les avis des clts(les etoiles wakt nodkhlou l google maps w nalkawhomp)

    // hetha l constructeur mteena  parametré
    public Expert(String nom, String specialite, double tarifHoraire, String telephone,
                  String email, double latitude, double longitude,
                  boolean estDisponible, int iconeResId, float note) {
        this.nom = nom;
        this.specialite = specialite;
        this.tarifHoraire = tarifHoraire;
        this.telephone = telephone;
        this.email = email;
        this.latitude = latitude;
        this.longitude = longitude;
        this.estDisponible = estDisponible;
        this.iconeResId = iconeResId;
        this.note = note;
    }

    // GETTTTERS LI BECH NAJMOU NAKRAW BIHOM LES VALEURS DES CHAPMS  DE L EXPERT
    public String getNom() { return nom; }
    public String getSpecialite() { return specialite; }
    public double getTarifHoraire() { return tarifHoraire; }
    public String getTelephone() { return telephone; }
    public String getEmail() { return email; }
    public double getLatitude() { return latitude; }
    public double getLongitude() { return longitude; }
    public boolean isEstDisponible() { return estDisponible; }
    public int getIconeResId() { return iconeResId; }
    public float getNote() { return note; }

    // W ATHOUMA  SETTTERS AU CAS OU HABINA NBADLOU VAL (MODIFCATION)
    public void setNom(String nom) { this.nom = nom; }
    public void setSpecialite(String specialite) { this.specialite = specialite; }
    public void setTarifHoraire(double tarifHoraire) { this.tarifHoraire = tarifHoraire; }
    public void setTelephone(String telephone) { this.telephone = telephone; }
    public void setEmail(String email) { this.email = email; }
    public void setLatitude(double latitude) { this.latitude = latitude; }
    public void setLongitude(double longitude) { this.longitude = longitude; }
    public void setEstDisponible(boolean estDisponible) { this.estDisponible = estDisponible; }
    public void setIconeResId(int iconeResId) { this.iconeResId = iconeResId; }
    public void setNote(float note) { this.note = note; }

    //  METH1 formaterMontant : THATHER  MT SELON LA FORMAT DEMANDEE , ex 90 -> "90 DT", 37.5 -> "37,5 DT"
    public static String formaterMontant(double montant) {
        if (montant == Math.floor(montant)) {
            return String.format(Locale.FRANCE, "%.0f DT", montant);
        }
        return String.format(Locale.FRANCE, "%.1f DT", montant);
    }

    // METH 2 formaterTarif : THATHER TARIFHORAIRE  SELON LA FORMAT DEMANDEE, ex 45 -> "45 DT/h"
    public static String formaterTarif(double tarif) {
        return formaterMontant(tarif) + "/h";
    }

}