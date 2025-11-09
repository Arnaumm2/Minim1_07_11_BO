package edu;

import edu.models.*;
import java.util.List;
import java.util.Map;

public interface BibliotecaManager {
    void afegirLector(Lector lector);

    void emmagatzemarLlibre(Llibre llibre);

    void catalogarLlibre();

    void prestarLlibre(String idPrestec, String idLector, String idLlibre);

    List<Prestec> consultarPrestecsLector(String idLector);
    void clear();
    Lector getLector(String idLector);
    Map<String, Lector> getLectors();

}
