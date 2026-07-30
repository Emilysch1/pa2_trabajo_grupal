package uce.edu.ec.infraestructure.repository;

import io.quarkus.hibernate.orm.panache.PanacheRepositoryBase;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.transaction.Transactional;
import uce.edu.ec.domain.model.Doctor;

@ApplicationScoped
@Transactional
public class DoctorRepositoryImpl implements PanacheRepositoryBase<Doctor, Integer> {

}
