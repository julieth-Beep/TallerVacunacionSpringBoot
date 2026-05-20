package co.sena.cimm.adso.vacunacion_spring.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import co.sena.cimm.adso.vacunacion_spring.model.Paciente;

@Repository
public interface PacienteRepository extends JpaRepository<Paciente, Long> {

    Optional<Paciente> findByDocumento(String documento);

    List<Paciente> findByNombresContainingIgnoreCaseOrApellidosContainingIgnoreCase(
        String nombres, String apellidos
    );

    @org.springframework.data.jpa.repository.Query(
        "SELECT p FROM Paciente p WHERE p.documento = :doc"
    )
    Optional<Paciente> buscarPorDocumento(
        @org.springframework.data.repository.query.Param("doc") String doc
    );
}