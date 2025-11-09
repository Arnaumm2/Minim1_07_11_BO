package edu.upc.dsa;

import edu.upc.dsa.models.*;
import java.util.List;
import java.util.Map;

public interface BibliotecaManager {
    void afegirLector(Lector lector);

    void emmagatzemarLlibre(Llibre llibre);

    void catalogarLlibre();

    void prestarLlibre(String idPrestec, String idLector, String isbnLlibre);

    List<Prestec> consultarPrestecsLector(String idLector);
    void clear();
    Lector getLector(String idLector);
    Map<String, Lector> getLectors();

}
