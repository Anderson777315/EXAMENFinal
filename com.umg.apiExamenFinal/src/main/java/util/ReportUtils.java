
package util;
import net.sf.jasperreports.engine.*;
import net.sf.jasperreports.view.JasperViewer;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.util.Map;
import net.sf.jasperreports.engine.util.JRLoader;
import net.sf.jasperreports.engine.JasperCompileManager;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.JasperReport;
import net.sf.jasperreports.view.JasperViewer;

public class ReportUtils {
    // ⚠ CAMBIA estos datos por los de tu base de datos Neon
   
    // ReportUtils.java
private static final String JDBC_URL =
  "jdbc:postgresql://ep-odd-star-afhpqyow-pooler.c-2.us-west-2.aws.neon.tech:5432/neondb";
private static final String JDBC_USER = "neondb_owner";
private static final String JDBC_PASS = "npg_3tdQAh5lmIBx";


    private static Connection getConnection() throws Exception {
        Class.forName("org.postgresql.Driver");
        return DriverManager.getConnection(JDBC_URL, JDBC_USER, JDBC_PASS);
    }

 public static void showReport(String resourcePath, Map<String, Object> params) throws Exception {
    // Log básico para saber qué estás intentando abrir
    System.out.println("[ReportUtils] resourcePath = " + resourcePath);

    // Verifica que exista el recurso en el classpath:
    try (InputStream probe = ReportUtils.class.getResourceAsStream(resourcePath)) {
        System.out.println("[ReportUtils] exists? " + (probe != null));
        if (probe == null) {
            throw new IllegalArgumentException("No se encontró en classpath: " + resourcePath +
                " (¿está en src/main/resources/ ... ? Hiciste Clean & Build?)");
        }
    }

    try (Connection cn = getConnection()) {
        JasperReport report;

        if (resourcePath.endsWith(".jasper")) {
            // Cargar binario .jasper
            try (InputStream in = ReportUtils.class.getResourceAsStream(resourcePath)) {
                report = (JasperReport) net.sf.jasperreports.engine.util.JRLoader.loadObject(in);
            }
        } else if (resourcePath.endsWith(".jrxml")) {
            // Compilar .jrxml
            try (InputStream jrxml = ReportUtils.class.getResourceAsStream(resourcePath)) {
                // Si tu JRXML fue hecho con 7.x y usas 7.0.3, no hace falta; si molesta la validación, descomenta:
                // System.setProperty("net.sf.jasperreports.xml.validation", "false");
                report = net.sf.jasperreports.engine.JasperCompileManager.compileReport(jrxml);
            }
        } else {
            throw new IllegalArgumentException("Extensión no soportada: " + resourcePath +
                " (usa .jasper o .jrxml)");
        }

        JasperPrint jp = net.sf.jasperreports.engine.JasperFillManager.fillReport(report, params, cn);
        net.sf.jasperreports.view.JasperViewer viewer = new net.sf.jasperreports.view.JasperViewer(jp, false);
        viewer.setTitle("Detalle de Ventas");
        viewer.setVisible(true);
    } catch (Exception e) {
        // Muestra la causa real en consola
        e.printStackTrace();
        // y propaga un mensaje legible en el diálogo
        throw new RuntimeException("No se pudo cargar/compilar el reporte (" + resourcePath + "): "
                + (e.getMessage() == null ? e.getClass().getName() : e.getMessage()), e);
    }
}
}
