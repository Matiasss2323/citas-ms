package cl.matias.citas.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import cl.matias.citas.model.Cita;

@Repository
public interface CitaRepository extends JpaRepository<Cita, Long> {

}
