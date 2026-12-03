package com.csf.modelo;

import com.csf.util.ValidacionException;
import java.time.LocalDate;

public class Evaluacion {
    private int idEvaluacion;
    private String nombre;
    private String organizacion;
    private String responsable;
    private LocalDate fecha;
    private int anioInicio;
    private int tierObjetivo;
    private String estado;
    private String notas;

    public Evaluacion() {
    }

    public Evaluacion(int idEvaluacion, String nombre, String organizacion, String responsable, LocalDate fecha,
                      int anioInicio, int tierObjetivo, String estado, String notas) {
        this.idEvaluacion = idEvaluacion;
        this.nombre = nombre;
        this.organizacion = organizacion;
        this.responsable = responsable;
        this.fecha = fecha;
        this.anioInicio = anioInicio;
        this.tierObjetivo = tierObjetivo;
        this.estado = estado;
        this.notas = notas;
    }

    public int getIdEvaluacion() { return idEvaluacion; }
    public void setIdEvaluacion(int idEvaluacion) { this.idEvaluacion = idEvaluacion; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public String getOrganizacion() { return organizacion; }
    public void setOrganizacion(String organizacion) { this.organizacion = organizacion; }
    public String getResponsable() { return responsable; }
    public void setResponsable(String responsable) { this.responsable = responsable; }
    public LocalDate getFecha() { return fecha; }
    public void setFecha(LocalDate fecha) { this.fecha = fecha; }
    public int getAnioInicio() { return anioInicio; }
    public void setAnioInicio(int anioInicio) { this.anioInicio = anioInicio; }
    public int getTierObjetivo() { return tierObjetivo; }
    public void setTierObjetivo(int tierObjetivo) { this.tierObjetivo = tierObjetivo; }
    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }
    public String getNotas() { return notas; }
    public void setNotas(String notas) { this.notas = notas; }

    public boolean estaCerrada() { return "Cerrada".equals(estado); }

    public void validar() {
        if (nombre == null || nombre.isBlank()) throw new ValidacionException("El nombre de la evaluación es obligatorio");
        if (organizacion == null || organizacion.isBlank()) throw new ValidacionException("La organización es obligatoria");
        if (responsable == null || responsable.isBlank()) throw new ValidacionException("El responsable es obligatorio");
        if (fecha == null) throw new ValidacionException("La fecha es obligatoria (formato aaaa-mm-dd)");
        if (anioInicio < 2000 || anioInicio > 2100) throw new ValidacionException("El año inicial debe estar entre 2000 y 2100");
        if (tierObjetivo < 1 || tierObjetivo > 4) throw new ValidacionException("El nivel objetivo debe ser de 1 a 4");
    }

    @Override public String toString() { return nombre; }
}
