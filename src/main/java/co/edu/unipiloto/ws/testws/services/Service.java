package co.edu.unipiloto.ws.testws.services;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.ws.rs.Consumes;
import javax.ws.rs.GET;
import javax.ws.rs.POST;
import javax.ws.rs.Path;
import javax.ws.rs.PathParam;
import javax.ws.rs.Produces;
import javax.ws.rs.core.MediaType;

@Path("personas")
public class Service {

    private static Map<Integer, Persona> persons = new HashMap<Integer, Persona>();

    static {
        for (int i = 1; i <= 3; i++) {
            Persona p = new Persona(i, "Persona " + i, 20 + i);
            persons.put(p.getId(), p);
        }
        // "Adicionar una nueva Persona a la lista"
        Persona pNuevo = new Persona(11, "Nueva Persona", 25);
        persons.put(pNuevo.getId(), pNuevo);
    }

    @GET
    @Produces(MediaType.APPLICATION_XML)
    public List<Persona> getAllPersonsInXML() {
        return new ArrayList<Persona>(persons.values());
    }

    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public List<Persona> getAllPersonsInJSON() {
        return new ArrayList<Persona>(persons.values());
    }

    @GET
    @Path("/{id}")
    @Produces(MediaType.APPLICATION_XML)
    public Persona getPersonByIdXML(@PathParam("id") int id) {
        return persons.get(id);
    }

    @GET
    @Path("/json/{id}")
    @Produces(MediaType.APPLICATION_JSON)
    public Persona getPersonByIdJSON(@PathParam("id") int id) {
        return persons.get(id);
    }

    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Persona addPerson(Persona p) {
        // Aseguramos que el salario se calcule al crear la persona desde JSON
        p.setEdad(p.getEdad()); 
        persons.put(p.getId(), p);
        return p;
    }

    // Adicionar un nuevo servicio REST que permita conocer el salario promedio en formato XML
    @GET
    @Path("/salarioPromedio")
    @Produces(MediaType.APPLICATION_XML)
    public String getSalarioPromedio() {
        if (persons.isEmpty()) {
            return "<resultado><promedio>0</promedio></resultado>";
        }
        double sum = 0;
        for (Persona p : persons.values()) {
            sum += p.getSalario();
        }
        double promedio = sum / persons.size();
        return "<resultado><promedio>" + promedio + "</promedio></resultado>";
    }

    // Adicionar un servicio REST para mostrar la suma de los salarios de las personas en formato JSON
    @GET
    @Path("/sumaSalarios")
    @Produces(MediaType.APPLICATION_JSON)
    public String getSumaSalarios() {
        double sum = 0;
        for (Persona p : persons.values()) {
            sum += p.getSalario();
        }
        return "{\"suma\": " + sum + "}";
    }
}
