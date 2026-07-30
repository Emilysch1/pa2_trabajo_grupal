package uce.edu.ec.application.service;

import java.util.List;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import uce.edu.ec.application.interceptor.MedirTiempo;
import uce.edu.ec.domain.model.Especialidad;
import uce.edu.ec.infraestructure.repository.EspecialidadRepositoryImpl;

@ApplicationScoped
@Transactional
public class EspecialidadService {

    @Inject
    private EspecialidadRepositoryImpl especialidadRepositoryImpl;

    public List<Especialidad> buscarPorTodos() {
        return this.especialidadRepositoryImpl.findAll().list();
    }

    public Especialidad buscarPorId(Integer id) {
        return this.especialidadRepositoryImpl.findById(id);
    }

    @MedirTiempo
    public void guardar(Especialidad especialidad) {
        String nombreHilo = Thread.currentThread().getName();
        System.out.println("Nombre de EspecialidadService: " + nombreHilo);
        System.out.println("Id:" + Thread.currentThread().threadId());
        this.especialidadRepositoryImpl.persist(especialidad);
    }

    public void eliminar(Integer id) {
        this.especialidadRepositoryImpl.delete(this.buscarPorId(id));
    }

    public void actualizar(Especialidad especialidadA, Integer id) {
        Especialidad especialidadBase = this.buscarPorId(id);
        especialidadBase.setNombre(especialidadA.getNombre());
        especialidadBase.setDescripcion(especialidadA.getDescripcion());

    }

}
