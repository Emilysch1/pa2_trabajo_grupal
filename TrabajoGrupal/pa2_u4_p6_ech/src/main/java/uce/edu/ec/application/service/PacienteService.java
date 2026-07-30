package uce.edu.ec.application.service;

import java.util.List;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import uce.edu.ec.application.interceptor.MedirTiempo;
import uce.edu.ec.domain.model.Paciente;
import uce.edu.ec.infraestructure.repository.PacienteRepositoryImpl;

@ApplicationScoped
@Transactional
public class PacienteService {

    @Inject
    private PacienteRepositoryImpl pacienteRepositoryImpl;

    public List<Paciente> buscarPorTodos() {
        return this.pacienteRepositoryImpl.findAll().list();
    }

    public Paciente buscarPorId(Integer id) {
        return this.pacienteRepositoryImpl.findById(id);
    }

    @MedirTiempo
    public void guardar(Paciente paciente) {
        String nombreHilo = Thread.currentThread().getName();
        System.out.println("Nombre del pacienteService: " + nombreHilo);
        System.out.println("Id:" + Thread.currentThread().threadId());
        this.pacienteRepositoryImpl.persist(paciente);
    }

    public void eliminar(Integer id) {
        this.pacienteRepositoryImpl.delete(this.buscarPorId(id));
    }

    public void actualizar(Paciente pacienteA, Integer id) {
        Paciente pacienteBase = this.buscarPorId(id);
        pacienteBase.setCedula(pacienteA.getCedula());
        pacienteBase.setNombre(pacienteA.getNombre());
        pacienteBase.setFechaNacimiento(pacienteA.getFechaNacimiento());
        pacienteBase.setTelefono(pacienteA.getTelefono());

    }

}
