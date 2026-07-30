package uce.edu.ec.web.resource;

import java.util.List;

import jakarta.inject.Inject;
import jakarta.ws.rs.DELETE;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.PUT;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import uce.edu.ec.application.service.DoctorService;
import uce.edu.ec.domain.model.Doctor;

@Path("/doctor")
public class DoctorResources {

    @Inject
    private DoctorService doctorService;

    @Path("/porId/{id1}")
    @GET
    public Doctor buscarPorId(@PathParam("id1") Integer id) {
        return this.doctorService.buscarPorId(id);
    }

    @Path("/todos")
    @GET
    public List<Doctor> buscarPorTodos() {
        return this.doctorService.buscarPorTodos();
    }

    @Path("/buscarPorespecialidad/{especialidad}")
    @GET
    public List<Doctor> buscarPorEspecialidad(String especialidad) {
        return this.doctorService.buscarPorEspecialidad(especialidad);
    }

    @Path("/guardar")
    @POST
    public void guardar(Doctor doctor) {
        this.doctorService.guardar(doctor);
    }

    @Path("/actualizar/{id1}")
    @PUT
    public void actualizar(Doctor doctorA, @PathParam("id1") Integer id) {
        this.doctorService.actualizar(doctorA, id);
    }

    @Path("/eliminar/{id1}")
    @DELETE
    public void eliminar(@PathParam("id1") Integer id) {
        this.doctorService.eliminar(id);
    }
}
