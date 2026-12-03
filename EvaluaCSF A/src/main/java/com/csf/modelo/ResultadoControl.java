package com.csf.modelo;

import com.csf.util.ValidacionException;

/** Resultado de evaluar un control dentro de una evaluación (niveles, prioridad, responsable, presupuesto y plan). */
public class ResultadoControl {
    private int idResultado;
    private int idEvaluacion;
    private int idControl;
    private String codigo;
    private String descripcion;
    private int idProceso;
    private int idPolitica;
    private int idDocumentacion;
    private int idAutomatizacion;
    private int prioridad;
    private String servicio;
    private String responsable;
    private String accion;
    private String notas;
    private boolean evaluado;
    private final double[] presupuesto = new double[5];
    private final String[] plan = new String[5];

    public ResultadoControl() {
        java.util.Arrays.fill(plan, "");
    }

    public int getIdResultado() { return idResultado; }
    public void setIdResultado(int v) { this.idResultado = v; }
    public int getIdEvaluacion() { return idEvaluacion; }
    public void setIdEvaluacion(int v) { this.idEvaluacion = v; }
    public int getIdControl() { return idControl; }
    public void setIdControl(int v) { this.idControl = v; }
    public String getCodigo() { return codigo; }
    public void setCodigo(String v) { this.codigo = v; }
    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String v) { this.descripcion = v; }
    public int getIdProceso() { return idProceso; }
    public void setIdProceso(int v) { this.idProceso = v; }
    public int getIdPolitica() { return idPolitica; }
    public void setIdPolitica(int v) { this.idPolitica = v; }
    public int getIdDocumentacion() { return idDocumentacion; }
    public void setIdDocumentacion(int v) { this.idDocumentacion = v; }
    public int getIdAutomatizacion() { return idAutomatizacion; }
    public void setIdAutomatizacion(int v) { this.idAutomatizacion = v; }
    public int getPrioridad() { return prioridad; }
    public void setPrioridad(int v) { this.prioridad = v; }
    public String getServicio() { return servicio; }
    public void setServicio(String v) { this.servicio = v; }
    public String getResponsable() { return responsable; }
    public void setResponsable(String v) { this.responsable = v; }
    public String getAccion() { return accion; }
    public void setAccion(String v) { this.accion = v; }
    public String getNotas() { return notas; }
    public void setNotas(String v) { this.notas = v; }
    public boolean isEvaluado() { return evaluado; }
    public void setEvaluado(boolean v) { this.evaluado = v; }
    public double[] getPresupuesto() { return presupuesto; }
    public String[] getPlan() { return plan; }

    public void validarEvaluacion() {
        if (prioridad < 0 || prioridad > 10) throw new ValidacionException("La prioridad debe estar entre 0 y 10");
        if (idProceso <= 0 || idPolitica <= 0 || idDocumentacion <= 0 || idAutomatizacion <= 0)
            throw new ValidacionException("Elija un nivel en las cuatro dimensiones");
    }

    public void validarPlan() {
        for (double m : presupuesto) if (m < 0) throw new ValidacionException("El presupuesto no puede ser negativo");
    }
}
