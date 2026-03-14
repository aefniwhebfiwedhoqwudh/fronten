public class Main {
    public static void main(String[] args) {
        VistaReportes vista = new VistaReportes();
        new ControladorReportes(vista);
        vista.setVisible(true);
    }
}