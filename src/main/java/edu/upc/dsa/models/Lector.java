package edu.upc.dsa.models;



public class Lector {
    private String idLector;
    private String nom;
    private String cognoms;
    private String dni;
    private String dataNaixement;
    private String llocNaixement;
    private String adreca;
    public Lector() {
    }
    public Lector(String idLector, String nom, String cognoms, String dni, String dataNaixement, String llocNaixement, String adreca) {
        this.idLector = idLector;
        this.nom=nom;
        this.cognoms=cognoms;
        this.dni=dni;
        this.dataNaixement=dataNaixement;
        this.llocNaixement=llocNaixement;
        this.adreca=adreca;
    }
    public String getIdLector() {return idLector;}
    public String getNom() {return nom;}
    public String getCognoms() {return cognoms;}
    public String getDni() {return dni;}
    public String getDataNaixement() {return dataNaixement;}
    public String getLlocNaixement() {return llocNaixement;}
    public String getAdreca() {return adreca;}
    public void setIdLector(String idLector) {this.idLector = idLector;}
    public void setNom(String nom) {this.nom = nom;}
    public void setCognoms(String cognoms) {this.cognoms = cognoms;}
    public void setDni(String dni) {this.dni = dni;}

    public void setAdreca(String adreca) {
        this.adreca = adreca;
    }

    public void setDataNaixement(String dataNaixement) {
        this.dataNaixement = dataNaixement;
    }

    public void setLlocNaixement(String llocNaixement) {
        this.llocNaixement = llocNaixement;
    }

    @Override
    public String toString() {
        return "Lector {" + idLector + " - " + nom + " " + cognoms + " " + dni + " "+ dataNaixement + " " + llocNaixement+ " " + adreca + "}";
    }
}
