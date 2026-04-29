package Controlador;

import Modelo.ModeloFormulario;
import Vista.VistaFormulario;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JOptionPane;


public class Controlador implements ActionListener {
    private VistaFormulario vista;
    private ModeloFormulario modelo;

    public Controlador(VistaFormulario vista) {
        this.vista = vista;
        this.modelo = new ModeloFormulario();

        
        this.vista.btnValidar.addActionListener(this);
        this.vista.btnLimpiar.addActionListener(this);
        this.vista.btnCerrar.addActionListener(this);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        Object src = e.getSource();
        if (src == vista.btnValidar) {
            validarDatos();
        } else if (src == vista.btnLimpiar) {
            limpiarFormulario();
        } else if (src == vista.btnCerrar) {
            cerrarAplicacion();
        }
    }

    private void validarDatos() {
        
        modelo.setNombre(vista.tfNombre.getText());
        modelo.setApellido(vista.tfApellido.getText());
        modelo.setDni(vista.tfDNI.getText());
        modelo.setPasaporte(vista.tfPasaporte.getText());
        modelo.setTelefono(vista.tfTelefono.getText());
        modelo.setCodigoPostal(vista.tfCP.getText());
        modelo.setDomicilio(vista.tfDomicilio.getText());

        String errores = modelo.resumenErrores();
        if (errores.isEmpty()) {
            JOptionPane.showMessageDialog(vista,
                "¡Datos válidos!\n" +
                "Nombre: " + modelo.getNombre() + "\n" +
                "Apellido: " + modelo.getApellido(),
                "Éxito",
                JOptionPane.INFORMATION_MESSAGE
            );
        } else {
            JOptionPane.showMessageDialog(vista,
                "Se encontraron errores en el formulario:\n" + errores,
                "Errores de validación",
                JOptionPane.ERROR_MESSAGE
            );
        }
    }

    private void limpiarFormulario() {
        vista.tfNombre.setText("");
        vista.tfApellido.setText("");
        vista.tfDNI.setText("");
        vista.tfPasaporte.setText("");
        vista.tfTelefono.setText("");
        vista.tfCP.setText("");
        vista.tfDomicilio.setText("");
    }

    private void cerrarAplicacion() {
        int opcion = JOptionPane.showConfirmDialog(vista,
            "¿Seguro que desea cerrar la aplicación?", "Confirmar salida",
            JOptionPane.YES_NO_OPTION);
        if (opcion == JOptionPane.YES_OPTION) {
            System.exit(0);
        }
    }
}

