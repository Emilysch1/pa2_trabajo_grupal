package uce.edu.ec.infraestructure.repository;

import io.quarkus.hibernate.orm.panache.PanacheRepositoryBase;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.transaction.Transactional;
import uce.edu.ec.domain.model.Especialidad;

@ApplicationScoped
@Transactional
public class EspecialidadRepositoryImpl implements PanacheRepositoryBase<Especialidad, Integer> {

}
