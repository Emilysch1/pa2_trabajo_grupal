package uce.edu.ec.web.resource;

import java.util.List;

import jakarta.inject.Inject;
import jakarta.ws.rs.DELETE;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.PUT;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import uce.edu.ec.application.service.HistorialMedicoService;
import uce.edu.ec.domain.model.HistorialMedico;

@Path("/historial_medico")
public class HistorialMedicoResources {

    @Inject
    private HistorialMedicoService historialMedicoService;

    @Path("/porId/{id1}")
    @GET
    public HistorialMedico buscarPorId(@PathParam("id1") Integer id) {
        return this.historialMedicoService.buscarPorId(id);
    }

    @Path("/todos")
    @GET
    public List<HistorialMedico> buscarPorTodos() {
        return this.historialMedicoService.buscarPorTodos();
    }

    @Path("/guardar")
    @POST
    public void guardar(HistorialMedico historialMedico) {
        this.historialMedicoService.guardar(historialMedico);
    }

    @Path("/actualizar/{id1}")
    @PUT
    public void actualizar(HistorialMedico historialMedicoA, @PathParam("id1") Integer id) {
        this.historialMedicoService.actualizar(historialMedicoA, id);
    }

    @Path("/eliminar/{id1}")
    @DELETE
    public void eliminar(@PathParam("id1") Integer id) {
        this.historialMedicoService.eliminar(id);
    }
}
