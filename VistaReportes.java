
import java.awt.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class VistaReportes extends JFrame {
    public JTextField txtId = new JTextField(10);
    public JTextField txtTitulo = new JTextField(20);
    public JTextField txtDescripcion = new JTextField(20);
    public JTextField txtFecha = new JTextField(10);
    
    public JButton btnGuardar = new JButton("Guardar");
    public JButton btnMostrar = new JButton("Mostrar Reportes");
    public JButton btnActualizar = new JButton("Actualizar");
    public JButton btnEliminar = new JButton("Eliminar");
    
    public JTable tabla = new JTable();
    public DefaultTableModel modeloTabla = new DefaultTableModel();

    public VistaReportes() {
        setTitle("Administración de Reportes - Tabla 33");
        setSize(600, 400);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

      
        JPanel pnlCampos = new JPanel(new GridLayout(5, 2));
        pnlCampos.add(new JLabel("ID:")); pnlCampos.add(txtId);
        pnlCampos.add(new JLabel("Título:")); pnlCampos.add(txtTitulo);
        pnlCampos.add(new JLabel("Descripción:")); pnlCampos.add(txtDescripcion);
        pnlCampos.add(new JLabel("Fecha (YYYY-MM-DD):")); pnlCampos.add(txtFecha);
        
        
        JPanel pnlBotones = new JPanel();
        pnlBotones.add(btnGuardar); pnlBotones.add(btnMostrar);
        pnlBotones.add(btnActualizar); pnlBotones.add(btnEliminar);

        
        modeloTabla.addColumn("ID");
        modeloTabla.addColumn("Título");
        modeloTabla.addColumn("Descripción");
        modeloTabla.addColumn("Fecha");
        tabla.setModel(modeloTabla);

        add(pnlCampos, BorderLayout.NORTH);
        add(new JScrollPane(tabla), BorderLayout.CENTER);
        add(pnlBotones, BorderLayout.SOUTH);
    }
}