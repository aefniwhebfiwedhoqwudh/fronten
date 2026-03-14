import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Scanner;

public class ControladorReportes implements ActionListener {
    private VistaReportes vista;

    public ControladorReportes(VistaReportes vista) {
        this.vista = vista;
        
        this.vista.btnGuardar.addActionListener(this);
        this.vista.btnMostrar.addActionListener(this);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == vista.btnGuardar) {
            enviarDatosAlServidor(); 
        } else if (e.getSource() == vista.btnMostrar) {
            cargarDatosDesdeServidor(); 
        }
    }

    private void enviarDatosAlServidor() {
        try {
            URL url = new URL("http://localhost:3000/reportes");
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("POST");
            conn.setRequestProperty("Content-Type", "application/json; utf-8");
            conn.setDoOutput(true);

            
            String jsonInputString = String.format(
                "{\"id\": %s, \"titulo\": \"%s\", \"descripcion\": \"%s\", \"fecha\": \"%s\"}",
                vista.txtId.getText(), 
                vista.txtTitulo.getText(), 
                vista.txtDescripcion.getText(), 
                vista.txtFecha.getText()
            );

            try (OutputStream os = conn.getOutputStream()) {
                byte[] input = jsonInputString.getBytes("utf-8");
                os.write(input, 0, input.length);
            }

            if (conn.getResponseCode() == 201) {
                System.out.println("Reporte guardado con éxito en memoria");
                limpiarCampos();
            }
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    private void cargarDatosDesdeServidor() {
        try {
            URL url = new URL("http://localhost:3000/reportes");
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("GET");

            StringBuilder respuestaJson = new StringBuilder();
            Scanner scanner = new Scanner(conn.getInputStream());
            while (scanner.hasNext()) {
                respuestaJson.append(scanner.nextLine());
            }
            scanner.close();

            vista.modeloTabla.setRowCount(0); 
            String rawData = respuestaJson.toString();
            
            if (rawData.equals("[]")) return;

            rawData = rawData.substring(1, rawData.length() - 1);
            String[] reportes = rawData.split("\\},");

            for (String reporteStr : reportes) {
                String limpio = reporteStr.replace("{", "").replace("}", "").replace("\"", "");
                String[] atributos = limpio.split(",");
                
                Object[] fila = new Object[4];
                for (String attr : atributos) {
                    String[] par = attr.split(":");
                    if (par.length < 2) continue;
                    
                    String clave = par[0].trim();
                    String valor = par[1].trim();

                    if (clave.equals("id")) fila[0] = valor;
                    else if (clave.equals("titulo")) fila[1] = valor;
                    else if (clave.equals("descripcion")) fila[2] = valor;
                    else if (clave.equals("fecha")) fila[3] = valor;
                }
                vista.modeloTabla.addRow(fila); 
            }
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    private void limpiarCampos() {
        vista.txtId.setText("");
        vista.txtTitulo.setText("");
        vista.txtDescripcion.setText("");
        vista.txtFecha.setText("");
    }
}