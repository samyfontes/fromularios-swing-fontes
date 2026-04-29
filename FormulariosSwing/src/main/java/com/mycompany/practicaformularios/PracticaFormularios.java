package com.mycompany.practicaformularios;

import javax.swing.SwingUtilities;
import Vista.VistaFormulario;
import Controlador.Controlador;

public class PracticaFormularios {

    public static void main(String[] args) {
        // Asegura que la GUI se cree en el hilo de despacho de eventos
        SwingUtilities.invokeLater(() -> {
            // Instancia la vista
            VistaFormulario view = new VistaFormulario();
            // Conecta la vista con el controlador
            new Controlador(view);
            // Muestra la ventana
            view.setVisible(true);
        });
    }
}
