package uce.edu.ec.web.resource;

import java.util.List;

import jakarta.inject.Inject;
import jakarta.ws.rs.DELETE;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.PUT;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import uce.edu.ec.application.service.CitaMedicaService;
import uce.edu.ec.domain.model.CitaMedica;

@Path("/cita_medica")
public class CitaMedicaResources {

    @Inject
    private CitaMedicaService citaMedicaService;

    @Path("/porId/{id1}")
    @GET
    public CitaMedica buscarPorId(@PathParam("id1") Integer id) {
        return this.citaMedicaService.buscarPorId(id);
    }

    @Path("/todos")
    @GET
    public List<CitaMedica> buscarTodos() {
        return this.citaMedicaService.buscarPorTodos();
    }

    @Path("/guardar")
    @POST
    public void guardar(CitaMedica citaMedica) {
        this.citaMedicaService.guardar(citaMedica);
    }

    @Path("/actualizar/{id1}")
    @PUT
    public void actualizar(CitaMedica citaMedicaA, @PathParam("id1") Integer id) {
        this.citaMedicaService.actualizar(citaMedicaA, id);
    }

    @Path("/eliminar/{id1}")
    @DELETE
    public void eliminar(@PathParam("id1") Integer id) {
        this.citaMedicaService.eliminar(id);
    }
}
