package com.csf.servicio;

import com.csf.dao.ConsultaDAO;
import com.csf.modelo.Evaluacion;
import com.csf.modelo.Tier;
import com.csf.util.Formato;
import com.csf.util.NegocioException;
import com.csf.util.Tabla;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Path;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.sf.jasperreports.engine.JRException;
import net.sf.jasperreports.engine.JasperCompileManager;
import net.sf.jasperreports.engine.JasperExportManager;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.JasperReport;
import net.sf.jasperreports.engine.data.JRMapCollectionDataSource;

/** Informe de la evaluación. Único formato de exportación: PDF generado con JasperReports (plantilla reportes/informe.jrxml). */
public class ReporteService {
    private final ConsultaDAO consultaDAO = new ConsultaDAO();
    private final EvaluacionService evaluacionService = new EvaluacionService();

    /**
     * Genera el PDF de la evaluación.
     * @param grafico imagen del gráfico de madurez por función (la entrega la pantalla de resumen)
     */
    public void exportarPdf(int id, Path destino, BufferedImage grafico) throws NegocioException {
        Evaluacion e = evaluacionService.obtener(id);
        Object[] g = consultaDAO.global(id);
        double global = ((Number) g[0]).doubleValue();
        Tabla funciones = consultaDAO.resumenFunciones(id);
        Tabla detalle = consultaDAO.detalleInforme(id);

        Map<String, Object> p = new HashMap<>();
        p.put("EVALUACION", e.getNombre());
        p.put("ORGANIZACION", e.getOrganizacion());
        p.put("RESPONSABLE", e.getResponsable());
        p.put("FECHA", e.getFecha().toString());
        p.put("ESTADO", e.getEstado());
        p.put("GLOBAL", Formato.porcentaje(global));
        p.put("NIVEL_GLOBAL", "Nivel " + String.format(java.util.Locale.US, "%.1f", ((Number) g[1]).doubleValue()) + " de 4");
        p.put("NIVEL_OBJETIVO", Tier.desdeNumero((Integer) g[3]).toString());
        p.put("AVANCE", String.format(java.util.Locale.US, "%.1f %% (%d de %d controles)", ((Number) g[2]).doubleValue(), (Integer) g[4], (Integer) g[5]));
        p.put("GENERADO", LocalDate.now() + " por " + Sesion.getUsuario().getNombre());
        p.put("GRAFICO", grafico);

        // Encabezado de cada grupo: «GV — Gobernar · 67.3 % · Nivel 3»
        Map<String, String> titulo = new HashMap<>();
        for (Object[] f : funciones.filas()) {
            double pf = f[2] == null ? 0 : ((Number) f[2]).doubleValue();
            int nivel = f[3] == null ? 1 : ((Number) f[3]).intValue();
            titulo.put(String.valueOf(f[0]), f[0] + " — " + f[1] + "   ·   " + Formato.porcentaje(pf) + "   ·   Nivel " + nivel);
        }
        List<Map<String, ?>> filas = new ArrayList<>();
        for (Object[] r : detalle.filas()) {
            Map<String, Object> m = new HashMap<>();
            m.put("funcion", titulo.get(String.valueOf(r[0])));
            m.put("codigo", String.valueOf(r[1]));
            m.put("descripcion", String.valueOf(r[2]));
            m.put("proceso", String.valueOf(r[3]));
            m.put("politica", String.valueOf(r[4]));
            m.put("documentacion", String.valueOf(r[5]));
            m.put("automatizacion", String.valueOf(r[6]));
            m.put("puntaje", Formato.porcentaje(((Number) r[7]).doubleValue()));
            filas.add(m);
        }
        try (InputStream in = ReporteService.class.getResourceAsStream("/reportes/informe.jrxml")) {
            if (in == null) throw new NegocioException("No se encontró la plantilla del informe (reportes/informe.jrxml).");
            JasperReport plantilla = JasperCompileManager.compileReport(in);
            JasperPrint hoja = JasperFillManager.fillReport(plantilla, p, new JRMapCollectionDataSource(filas));
            JasperExportManager.exportReportToPdfFile(hoja, destino.toString());
        } catch (JRException | IOException ex) {
            throw new NegocioException("No se pudo generar el informe PDF: " + ex.getMessage());
        }
    }
}
