package uce.edu.ec.application.service;

import java.util.List;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import uce.edu.ec.application.interceptor.MedirTiempo;
import uce.edu.ec.domain.model.Doctor;
import uce.edu.ec.domain.model.Especialidad;
import uce.edu.ec.infraestructure.repository.DoctorRepositoryImpl;
import uce.edu.ec.infraestructure.repository.EspecialidadRepositoryImpl;

@ApplicationScoped
@Transactional
public class DoctorService {

    @Inject
    private DoctorRepositoryImpl doctorRepositoryImpl;
    @Inject
    private EspecialidadRepositoryImpl especialidadRepositoryImpl;

    public List<Doctor> buscarPorTodos() {
        return doctorRepositoryImpl.findAll().list();
    }

    public Doctor buscarPorId(Integer id) {
        return doctorRepositoryImpl.findById(id);
    }

    @MedirTiempo
    public void guardar(Doctor doctor) {
        String nombreHilo = Thread.currentThread().getName();
        System.out.println("Nombre del doctorService: " + nombreHilo);
        System.out.println("Id:" + Thread.currentThread().threadId());
        Especialidad especialidad = this.especialidadRepositoryImpl.findById(doctor.getEspecialidad().getId());
        doctor.setEspecialidad(especialidad);
        this.doctorRepositoryImpl.persist(doctor);
    }

    public void eliminar(Integer id) {
        this.doctorRepositoryImpl.delete(this.buscarPorId(id));
    }

    public void actualizar(Doctor doctorA, Integer id) {
        Doctor doctorBase = this.buscarPorId(id);
        doctorBase.setNombre(doctorA.getNombre());
        doctorBase.setLicencia(doctorA.getLicencia());
        doctorBase.setTelefono(doctorA.getTelefono());
        doctorBase.setEspecialidad(doctorA.getEspecialidad());

    }
}
