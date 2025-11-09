package edu.upc.dsa;
import edu.upc.dsa.models.*;

import org.apache.log4j.LogManager;
import org.apache.log4j.Logger;

import java.time.LocalDate;
import java.util.*;

public class BibliotecaManagerImpl implements BibliotecaManager {
    private static BibliotecaManagerImpl instance;
    private static final Logger logger = LogManager.getLogger(BibliotecaManagerImpl.class);
    private Map<String, Lector> lectors;
    private Map<String, Llibre> llibresCatalogats;
    private Stack<Llibre> magatzem; // simulació de munts
    private List<Prestec> prestecs;


    private BibliotecaManagerImpl() {
        this.lectors = new HashMap<>();
        this.llibresCatalogats = new HashMap<>();
        this.magatzem = new Stack<>();
        this.prestecs = new ArrayList<>();
    }
    public static BibliotecaManager getInstance() {
        if (instance==null) instance = new BibliotecaManagerImpl();
        return instance;
    }
    @Override
    public void afegirLector(Lector lector) {
        logger.info("Inici afegir Lector: " +lector.toString());
        lectors.put(lector.getIdLector(), lector);
        logger.info("Final afegirLector. Total lectors: " + lectors.size());
    }

    @Override
    public void emmagatzemarLlibre(Llibre llibre) {
        logger.info("Inici emmagatzemar Llibre:" + llibre.getTitol());
        magatzem.push(llibre);
        logger.info("Llibre emmagatzemat. Total llibres en magatzem: " + magatzem.size());
    }

    @Override
    public void catalogarLlibre() {
        logger.info("Inici catalogarLlibre");
        if (magatzem.isEmpty()) {
            logger.error("No hi ha llibres pendents de catalogar!");
            throw new IllegalStateException("Magatzem buit");
        }
        Llibre llibre = magatzem.pop();
        logger.info("S'ha extret ultim llibre de magatzem" + llibre.getTitol());
        Llibre existent = llibresCatalogats.get(llibre.getIsbn());
        if (existent != null) {
            existent.setExemplarsDisponibles(existent.getExemplarsDisponibles() + 1);
            logger.info("Incrementats exemplars de " +existent.getTitol() +": "+existent.getExemplarsDisponibles());
        }else{
            llibre.setExemplarsDisponibles(1);
            llibresCatalogats.put(llibre.getIsbn(), llibre);
            logger.info("Nou llibre catalogat: " + llibre.toString());
        }
    }
    @Override
    public void prestarLlibre(String idPrestec, String idLector, String isbn) {
        logger.info("Inici prestarLlibre: lector= "+idLector+" ;isbn: " + isbn);

        Lector lector = lectors.get(idLector);
        if (lector == null) {
            logger.error("Lector amb id no trobat :" +idLector);
            throw new IllegalArgumentException("Lector no trobat");
        }

        Llibre llibre = llibresCatalogats.get(isbn);
        if (llibre == null) {
            logger.error("Llibre amb ISBN no trobat o no catalogat: " +isbn);
            throw new IllegalArgumentException("Llibre no catalogat");
        }

        if (llibre.getExemplarsDisponibles() <= 0) {
            logger.error("No hi ha exemplars disponibles del llibre " +llibre.getTitol());
            throw new IllegalStateException("Sense exemplars disponibles");
        }
        llibre.setExemplarsDisponibles(llibre.getExemplarsDisponibles() - 1);
        String dataPrestec = java.time.LocalDate.now().toString();
        String dataDevolucio = java.time.LocalDate.now().plusDays(14).toString();

        Prestec prestec = new Prestec(idPrestec, idLector, isbn, dataPrestec, dataDevolucio, "En tràmit");
        prestecs.add(prestec);

        logger.info("Préstec creat: "+ prestec.toString());
    }

    @Override
    public List<Prestec> consultarPrestecsLector(String idLector) {
        logger.info("Inici consultar PrestecsLector: " + idLector);
        List<Prestec> result = new ArrayList<>();

        for (Prestec p : prestecs) {
            if (p.getIdLector().equals(idLector)) {
                result.add(p);
            }
        }

        logger.info("Final consultarPrestecsLector. Préstecs trobats: " + result.size());
        return result;
    }
    public void clear() {
        lectors.clear();
        llibresCatalogats.clear();
        prestecs.clear();
        magatzem.clear();
        logger.info("Sistema gestion cleared");
    }
    public Map<String, Lector> getLectors() {
        return lectors;
    }

    public Map<String, Llibre> getLlibresCatalogats() {
        return llibresCatalogats;
    }

    public Stack<Llibre> getMagatzem() {
        return magatzem;
    }

    public List<Prestec> getPrestecs() {
        return prestecs;
    }
    public Lector getLector(String idLector) {
        return lectors.get(idLector);
    }
}


