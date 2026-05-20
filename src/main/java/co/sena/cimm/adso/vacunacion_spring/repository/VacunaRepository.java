package co.sena.cimm.adso.vacunacion_spring.repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import co.sena.cimm.adso.vacunacion_spring.model.Vacuna;

@Repository
public interface VacunaRepository extends JpaRepository<Vacuna, Long> {

    Optional<Vacuna> findByLoteAndNombre(String lote, String nombre);

    List<Vacuna> findByFechaVencimientoAfter(LocalDate fecha);

    List<Vacuna> findByLaboratorio(String laboratorio);
}