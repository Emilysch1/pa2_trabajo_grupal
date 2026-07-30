package uce.edu.ec.application.service;

import java.util.List;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import uce.edu.ec.application.interceptor.MedirTiempo;
import uce.edu.ec.domain.model.HistorialMedico;
import uce.edu.ec.domain.model.Paciente;
import uce.edu.ec.infraestructure.repository.HistorialMedicoRepositoryImpl;
import uce.edu.ec.infraestructure.repository.PacienteRepositoryImpl;

@ApplicationScoped
@Transactional
public class HistorialMedicoService {

    @Inject
    private HistorialMedicoRepositoryImpl historialMedicoRepositoryImpl;

    @Inject
    private PacienteRepositoryImpl pacienteRepositoryImpl;

    public List<HistorialMedico> buscarPorTodos() {
        return this.historialMedicoRepositoryImpl.findAll().list();
    }

    public HistorialMedico buscarPorId(Integer id) {
        return this.historialMedicoRepositoryImpl.findById(id);
    }

    @MedirTiempo
    public void guardar(HistorialMedico historialMedico) {
        String nombreHilo = Thread.currentThread().getName();
        System.out.println("Nombre del HistorialMedicoService: " + nombreHilo);
        System.out.println("Id:" + Thread.currentThread().threadId());
        Paciente paciente = this.pacienteRepositoryImpl.findById(historialMedico.getPaciente().getId());
        historialMedico.setPaciente(paciente);
        this.historialMedicoRepositoryImpl.persist(historialMedico);
    }

    public void eliminar(Integer id) {
        this.historialMedicoRepositoryImpl.delete(this.buscarPorId(id));
    }

    public void actualizar(HistorialMedico historialMedicoA, Integer id) {
        HistorialMedico historialMedicoBase = this.buscarPorId(id);
        Paciente paciente = this.pacienteRepositoryImpl.findById(historialMedicoA.getPaciente().getId());
        historialMedicoBase.setGrupoSanguineo(historialMedicoA.getGrupoSanguineo());
        historialMedicoBase.setAlergias(historialMedicoA.getAlergias());
        historialMedicoBase.setAntecedentes(historialMedicoA.getAntecedentes());
        historialMedicoBase.setPaciente(paciente);
    }
}
