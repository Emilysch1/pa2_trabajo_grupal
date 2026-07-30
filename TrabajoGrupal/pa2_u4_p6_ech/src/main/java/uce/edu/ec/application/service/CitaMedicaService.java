package uce.edu.ec.application.service;

import java.util.List;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import uce.edu.ec.application.interceptor.MedirTiempo;
import uce.edu.ec.domain.model.CitaMedica;
import uce.edu.ec.domain.model.Doctor;
import uce.edu.ec.domain.model.Paciente;
import uce.edu.ec.infraestructure.repository.CitaMedicaRepositoryImpl;
import uce.edu.ec.infraestructure.repository.DoctorRepositoryImpl;
import uce.edu.ec.infraestructure.repository.PacienteRepositoryImpl;

@ApplicationScoped
@Transactional
public class CitaMedicaService {

    @Inject
    private CitaMedicaRepositoryImpl citaMedicaRepositoryImpl;
    @Inject
    private PacienteRepositoryImpl pacienteRepositoryImpl;
    @Inject
    private DoctorRepositoryImpl doctorRepositoryImpl;

    public List<CitaMedica> buscarPorTodos() {
        return this.citaMedicaRepositoryImpl.findAll().list();
    }

    public CitaMedica buscarPorId(Integer id) {
        return this.citaMedicaRepositoryImpl.findById(id);
    }

    @MedirTiempo
    public void guardar(CitaMedica citaMedica) {
        String nombreHilo = Thread.currentThread().getName();
        System.out.println("Nombre citaMedicaService: " + nombreHilo);
        System.out.println("Id:" + Thread.currentThread().threadId());
        Paciente paciente = this.pacienteRepositoryImpl.findById(citaMedica.getPaciente().getId());
        citaMedica.setPaciente(paciente);
        Doctor doctor = this.doctorRepositoryImpl.findById(citaMedica.getDoctor().getId());
        citaMedica.setDoctor(doctor);
        this.citaMedicaRepositoryImpl.persist(citaMedica);
    }

    public void eliminar(Integer id) {
        this.citaMedicaRepositoryImpl.delete(this.buscarPorId(id));
    }

    public void actualizar(CitaMedica citaMedicaA, Integer id) {
        CitaMedica citaMedicaBase = this.buscarPorId(id);
        Paciente paciente = this.pacienteRepositoryImpl.findById(citaMedicaA.getPaciente().getId());
        Doctor doctor = this.doctorRepositoryImpl.findById(citaMedicaA.getDoctor().getId());
        citaMedicaBase.setFechahora(citaMedicaA.getFechahora());
        citaMedicaBase.setEstado(citaMedicaA.getEstado());
        citaMedicaBase.setMotivo(citaMedicaA.getMotivo());
        citaMedicaBase.setPaciente(paciente);
        citaMedicaBase.setDoctor(doctor);
    }

}
