package edu.upc.dsa.models;
import io.swagger.annotations.ApiModelProperty;
import com.fasterxml.jackson.annotation.JsonProperty;

public class Llibre {

    private String idLlibre;
    private String isbn;
    private String titol;
    private String editorial;
    private int anyPublicacio;
    private int numeroEdicio;
    private String autor;
    private String tematica;

    @ApiModelProperty(value = "Exemplars disponibles (només lectura)", readOnly = true)

    private int exemplarsDisponibles;

    public Llibre(){

    }
    public Llibre(String idLlibre, String isbn, String titol, String editorial,  int anyPublicacio, int numeroEdicio, String autor, String tematica) {
        this.idLlibre = idLlibre;
        this.isbn = isbn;
        this.titol = titol;
        this.editorial = editorial;
        this.anyPublicacio = anyPublicacio;
        this.numeroEdicio = numeroEdicio;
        this.autor = autor;
        this.tematica = tematica;
    }
    public String getIdLlibre() {return idLlibre;}
    public String getIsbn() {return isbn;}
    public String getTitol() {return titol;}
    public String getEditorial() {return editorial;}
    public int getAnyPublicacio() {return anyPublicacio;}
    public int getNumeroEdicio() {return numeroEdicio;}
    public String getAutor() {return autor;}
    public String getTematica() {return tematica;}
    public void setIdLlibre(String idLlibre) {
        this.idLlibre = idLlibre;
    }
    public void setIsbn(String isbn) {this.isbn = isbn;}
    public void setTitol(String titol) {this.titol = titol;}
    public void setEditorial(String editorial) {this.editorial = editorial;}

    public void setAnyPublicacio(int anyPublicacio) {
        this.anyPublicacio = anyPublicacio;
    }
    public void setNumeroEdicio(int numeroEdicio) {this.numeroEdicio = numeroEdicio;}
    public void setAutor(String autor) {this.autor = autor;}
    public void setTematica(String tematica) {this.tematica = tematica;}
    public int getExemplarsDisponibles() { return exemplarsDisponibles; }
    public void setExemplarsDisponibles(int exemplarsDisponibles) {
        this.exemplarsDisponibles = exemplarsDisponibles;
    }

    @Override
    public String toString() {
        return "Llibre{" + idLlibre + " - " + titol + " (" + isbn + ")}";
    }
}
