package edu.upc.dsa.services;


import edu.upc.dsa.BibliotecaManager;
import edu.upc.dsa.BibliotecaManagerImpl;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiResponse;
import io.swagger.annotations.ApiResponses;

import javax.ws.rs.*;
import javax.ws.rs.core.GenericEntity;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;
import java.util.Date;
import java.util.List;
import edu.upc.dsa.models.*;


@Api(value = "/Operaciones", description = "Endpoint to SistemaGestion Service")
@Path("/Operaciones")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public class SistemaGestionService {

    private BibliotecaManager bibliotecaManager;

    public SistemaGestionService() {
        this.bibliotecaManager = BibliotecaManagerImpl.getInstance();
        if (bibliotecaManager.getLectors().isEmpty()) {
            Llibre llibre1 = new Llibre("Llibre 1", "12312312", "El Capital", "Planeta", 1902, 1, "Karl Marx", "Politica i Filosofia");
            Llibre llibre2 = new Llibre("Llibre 2", "12312441", "La noia de tren", "Banal", 1988, 5, "Maria Teresa de Calcuta", "Fantasia i Ficció");
            Lector lector1 = new Lector("Lector 1", "Arnau", "Munte Masdeu", "49534006X", "10/10/10", "Sant Feliu de Llobregat", "Comte Vilardaga");
            Lector lector2 = new Lector("Lector 2", "Pep", "Colominas Pujal", "12345678X", "10/10/10", "Barcelona", "Avinguda Meridiana 133");
            this.bibliotecaManager.afegirLector(lector1);
            this.bibliotecaManager.afegirLector(lector2);
            this.bibliotecaManager.emmagatzemarLlibre(llibre1);
            this.bibliotecaManager.emmagatzemarLlibre(llibre2);
            this.bibliotecaManager.catalogarLlibre();
            this.bibliotecaManager.catalogarLlibre();

            this.bibliotecaManager.prestarLlibre("1", lector1.getIdLector(), llibre1.getIsbn());
            this.bibliotecaManager.prestarLlibre("2", lector2.getIdLector(), llibre2.getIsbn());


        }
    }

    @POST
    @ApiOperation(value = "Afegir nou lector", notes = "1a")
    @ApiResponses(value = {
            @ApiResponse(code = 201, message = "Lector creat correctament", response = Lector.class),
            @ApiResponse(code = 200, message = "Lector actualitzat correctament", response = Lector.class),
            @ApiResponse(code = 400, message = "Falten camps obligatoris"),
            @ApiResponse(code = 500, message = "Error intern del servidor")
    })
    @Path("/lector")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Response newLector(Lector lector) {
        System.out.println("===> JSON rebut: " + lector);
        System.out.println("===> nom: " + lector.getNom());
        System.out.println("===> dni: " + lector.getDni());
        // Validació bàsica
        if (lector == null ||
                lector.getIdLector() == null || lector.getNom() == null ||
                lector.getCognoms() == null || lector.getDni() == null ||
                lector.getDataNaixement() == null || lector.getLlocNaixement() == null ||
                lector.getAdreca() == null) {
            return Response.status(400).entity("Falten camps obligatoris").build();
        }

        try {
            Lector existent = bibliotecaManager.getLectors().get(lector.getIdLector());
            if (existent != null) {
                // Actualitzar lector existent
                bibliotecaManager.afegirLector(lector);
                return Response.status(200).entity(lector).build();
            } else {
                // Crear nou lector
                bibliotecaManager.afegirLector(lector);
                return Response.status(201).entity(lector).build();
            }
        } catch (Exception e) {
            return Response.status(500).entity("Error intern: " + e.getMessage()).build();
        }
    }

    @POST
    @ApiOperation(value = "crear nou llibre", notes = "asdasd")
    @ApiResponses(value = {
            @ApiResponse(code = 201, message = "Successful, creat", response = Llibre.class),
            @ApiResponse(code = 500, message = "Server Error"),
            @ApiResponse(code = 404, message = "Llibre no pot crearpo"),
            //@ApiResponse(code = 409, message = "Add parameters")
    })
    @Path("/llibres")
    @Consumes(MediaType.APPLICATION_JSON)
    public Response crearLlibre(Llibre llibre) {
        if (llibre.getIdLlibre() == null || llibre.getIsbn() == null || llibre.getTitol() == null || llibre.getAnyPublicacio() == 0 || llibre.getAutor() == null || llibre.getEditorial() == null || llibre.getNumeroEdicio() == 0 || llibre.getTematica() == null) {
            return Response.status(500).entity(llibre).build();
        }
        try {
            bibliotecaManager.emmagatzemarLlibre(llibre);
            return Response.status(201).entity(llibre).build(); //creat
        } catch (Exception e) {
            return Response.status(500).entity("Error intern en crear llibre: " + e.getMessage()).build();
        }
    }

    @POST
    @ApiOperation(value = "Catalogar el següent llibre del magatzem", notes = "Mou el següent llibre del magatzem al catàleg")
    @ApiResponses(value = {
            @ApiResponse(code = 201, message = "Llibre catalogat correctament"),
            @ApiResponse(code = 404, message = "No hi ha llibres al magatzem"),
            @ApiResponse(code = 500, message = "Error intern del servidor")
    })
    @Path("/llibres/magatzem")
    @Produces(MediaType.APPLICATION_JSON)
    public Response catalogarLlibre() {
        try {
            // comprovem si hi ha llibres al magatzem
            if (((BibliotecaManagerImpl) bibliotecaManager).getMagatzem().isEmpty()) {
                return Response.status(404).entity("No hi ha llibres al magatzem per catalogar.").build();
            }

            // cridem el mètode (void)
            bibliotecaManager.catalogarLlibre();

            return Response.status(201)
                    .entity("S'ha catalogat correctament el següent llibre del magatzem.")
                    .build();

        } catch (Exception e) {
            return Response.status(500)
                    .entity("Error intern en catalogar llibre: " + e.getMessage())
                    .build();
        }
    }

    @POST
    @ApiOperation(value = "Prestar un llibre a un lector", notes = "Crea un préstec automàticament amb data actual i devolució a 14 dies")
    @ApiResponses(value = {
            @ApiResponse(code = 201, message = "Llibre prestat correctament", response = Prestec.class),
            @ApiResponse(code = 400, message = "Falten dades o són incorrectes"),
            @ApiResponse(code = 404, message = "Lector o llibre no trobat"),
            @ApiResponse(code = 409, message = "Sense exemplars disponibles"),
            @ApiResponse(code = 500, message = "Error intern del servidor")
    })
    @Path("/prestecs")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Response prestarLlibre(Prestec prestec) {
        try {
            if (prestec == null || prestec.getIdLector() == null || prestec.getIsbnLlibre() == null) {
                return Response.status(400).entity("Cal indicar l'ID del lector i l'ISBN del llibre.").build();
            }
            Lector lector = bibliotecaManager.getLectors().get(prestec.getIdLector());
            if (lector == null) {
                return Response.status(404).entity("Lector amb ID '" + prestec.getIdLector() + "' no trobat.").build();
            }
            Llibre llibre = ((BibliotecaManagerImpl) bibliotecaManager).getLlibresCatalogats().get(prestec.getIsbnLlibre());
            if (llibre == null) {
                return Response.status(404).entity("Llibre amb ISBN '" + prestec.getIsbnLlibre() + "' no trobat al catàleg.").build();
            }

            if (llibre.getExemplarsDisponibles() <= 0) {
                return Response.status(409)
                        .entity("No hi ha exemplars disponibles del llibre '" + llibre.getTitol() + "'.")
                        .build();
            }

            String dataPrestec = java.time.LocalDate.now().toString();
            String dataDevolucio = java.time.LocalDate.now().plusDays(14).toString();
            String idPrestec = "P" + (int) (Math.random() * 10000);

            Prestec nouPrestec = new Prestec(idPrestec, prestec.getIdLector(), prestec.getIsbnLlibre(), dataPrestec, dataDevolucio, "En tràmit");

            bibliotecaManager.prestarLlibre(idPrestec, prestec.getIdLector(), prestec.getIsbnLlibre());

            return Response.status(201).entity(nouPrestec).build();

        } catch (Exception e) {
            return Response.status(500).entity("Error intern en prestar el llibre: " + e.getMessage()).build();
        }
    }


    @GET
    @ApiOperation(value = "get Prestecs realitzats per lector", notes = "asdasd")
    @ApiResponses(value = {
            @ApiResponse(code = 200, message = "Llista de préstecs retornada correctament", response = Prestec.class, responseContainer = "List"),
            @ApiResponse(code = 404, message = "Lector no trobat o sense préstecs"),
            @ApiResponse(code = 500, message = "Error intern del servidor")
    })
    @Path("/prestecs/{idLector}")
    @Produces(MediaType.APPLICATION_JSON)
    public Response getPrestecsLector(@PathParam("idLector") String idLector) {
        try {
            if (idLector == null) {
                return Response.status(400).entity("Has d’indicar un idLector vàlid.").build();
            }

            Lector lector = bibliotecaManager.getLectors().get(idLector);
            if (lector == null) {
                return Response.status(404).entity("No s’ha trobat cap lector amb ID: " + idLector).build();
            }

            List<Prestec> prestecs = bibliotecaManager.consultarPrestecsLector(idLector);

            if (prestecs == null || prestecs.isEmpty()) {
                return Response.status(404).entity("El lector amb ID '" + idLector + "' no té préstecs registrats.").build();
            }

            GenericEntity<List<Prestec>> entity = new GenericEntity<List<Prestec>>(prestecs) {
            };
            return Response.status(200).entity(entity).build();

        } catch (Exception e) {
            return Response.status(500).entity("Error al consultar els préstecs del lector: " + e.getMessage()).build();
        }
    }
}