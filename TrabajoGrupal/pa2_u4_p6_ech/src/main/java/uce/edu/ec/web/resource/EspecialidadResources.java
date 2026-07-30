package uce.edu.ec.web.resource;

import java.util.List;

import jakarta.inject.Inject;
import jakarta.ws.rs.DELETE;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.PUT;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import uce.edu.ec.application.service.EspecialidadService;
import uce.edu.ec.domain.model.Especialidad;

@Path("/especialidad")
public class EspecialidadResources {

    @Inject
    private EspecialidadService especialidadService;

    @Path("/porId/{id1}")
    @GET
    public Especialidad buscarPorId(@PathParam("id1") Integer id) {
        return this.especialidadService.buscarPorId(id);
    }

    @Path("/todos")
    @GET
    public List<Especialidad> buscarPorTodos() {
        return this.especialidadService.buscarPorTodos();
    }

    @Path("/guardar")
    @POST
    public void guardar(Especialidad especialidad) {
        this.especialidadService.guardar(especialidad);
    }

    @Path("/actualizar/{id1}")
    @PUT
    public void actualizar(Especialidad especialidadA, @PathParam("id1") Integer id) {
        this.especialidadService.actualizar(especialidadA, id);
    }

    @Path("/eliminar/{id1}")
    @DELETE
    public void eliminar(@PathParam("id1") Integer id) {
        this.especialidadService.eliminar(id);
    }
}
