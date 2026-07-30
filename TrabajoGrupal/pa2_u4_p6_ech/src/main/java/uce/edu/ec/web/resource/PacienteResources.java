package uce.edu.ec.web.resource;

import java.util.List;

import jakarta.inject.Inject;
import jakarta.ws.rs.DELETE;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.PUT;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import uce.edu.ec.application.service.PacienteService;
import uce.edu.ec.domain.model.Paciente;

@Path("/paciente")
public class PacienteResources {

    @Inject
    private PacienteService pacienteService;

    @Path("/porId/{id1}")
    @GET
    public Paciente buscarPorId(@PathParam("id1") Integer id) {
        return this.pacienteService.buscarPorId(id);
    }

    @Path("/todos")
    @GET
    public List<Paciente> buscarPorTodos() {
        return this.pacienteService.buscarPorTodos();
    }

    @Path("/guardar")
    @POST
    public void guardar(Paciente paciente) {
        this.pacienteService.guardar(paciente);
    }

    @Path("/actualizar/{id1}")
    @PUT
    public void actualizar(Paciente pacienteA, @PathParam("id1") Integer id) {
        this.pacienteService.actualizar(pacienteA, id);
    }

    @Path("/eliminar/{id1}")
    @DELETE
    public void eliminar(@PathParam("id1") Integer id) {
        this.pacienteService.eliminar(id);
    }

}
