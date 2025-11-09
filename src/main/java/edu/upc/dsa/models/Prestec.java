package edu.upc.dsa.models;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.annotations.ApiModelProperty;

import java.time.LocalDate;

public class Prestec {
    private String idPrestec;
    private String idLector;
    private String isbnLlibre;

    @ApiModelProperty(value = "Exemplars disponibles (només lectura)", readOnly = true)
    private String dataPrestec;
    @ApiModelProperty(value = "Exemplars disponibles (només lectura)", readOnly = true)
    private String dataDevolucio;
    @ApiModelProperty(value = "Exemplars disponibles (només lectura)", readOnly = true)
    private String estat;
    public Prestec() {}
    public Prestec(String idPrestec, String idLector, String isbnLlibre,
                   String dataPrestec, String dataDevolucio, String estat) {
        this.idPrestec = idPrestec;
        this.idLector = idLector;
        this.isbnLlibre = isbnLlibre;
        this.dataPrestec = dataPrestec;
        this.dataDevolucio = dataDevolucio;
        this.estat = estat;
    }
    public String getIdPrestec() {return idPrestec;}
    public String getIdLector() {return idLector;}
    public String getIsbnLlibre() {return isbnLlibre;}
    public String getDataPrestec() {return dataPrestec;}
    public String getDataDevolucio() {return dataDevolucio;}
    public String getEstat() {return estat;}
    public void setIdPrestec(String idPrestec) {
        this.idPrestec = idPrestec;
    }
    public void setIdLector(String idLector) {
        this.idLector = idLector;
    }
    public void setIsbnLlibre(String isbnLlibre) {
        this.isbnLlibre = isbnLlibre;
    }
    public void setDataPrestec(String dataPrestec) {
        this.dataPrestec = dataPrestec;
    }
    public void setDataDevolucio(String dataDevolucio) {
        this.dataDevolucio = dataDevolucio;
    }
    public void setEstat(String estat) {
        this.estat = estat;
    }

    @Override
    public String toString() {
        return "Prestec{" + idPrestec + " - Lector:" + idLector + " - Llibre:" + isbnLlibre + "}";
    }
}
