package co.sena.cimm.adso.vacunacion_spring.model;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;

@Entity
@Table(name = "vacunas",
       uniqueConstraints = @UniqueConstraint(columnNames = {"lote", "nombre"}))
public class Vacuna {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 100)
    private String nombre;

    @Column(nullable = false, length = 50)
    private String lote;

    @Column(nullable = false, length = 100)
    private String laboratorio;

    @Column(name = "fecha_vencimiento", nullable = false)
    private LocalDate fechaVencimiento;

    public Vacuna() {}

    public boolean estaVencida() {
        return LocalDate.now().isAfter(fechaVencimiento);
    }

    public long diasParaVencer() {
    if (estaVencida()) return 0;
    return java.time.temporal.ChronoUnit.DAYS.between(LocalDate.now(), fechaVencimiento);
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getNombre() { return nombre; }
    public void setNombre(String n) { this.nombre = n; }
    public String getLote() { return lote; }
    public void setLote(String l) { this.lote = l; }
    public String getLaboratorio() { return laboratorio; }
    public void setLaboratorio(String l) { this.laboratorio = l; }
    public LocalDate getFechaVencimiento() { return fechaVencimiento; }
    public void setFechaVencimiento(LocalDate f) { this.fechaVencimiento = f; }
}