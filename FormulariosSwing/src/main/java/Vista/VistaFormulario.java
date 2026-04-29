package Vista;

import javax.swing.*;
import java.awt.*;

public class VistaFormulario extends javax.swing.JFrame {

    public VistaFormulario() {
        initComponents();
    }

    private void initComponents() {
        jPanel = new JPanel();
        jLabel1 = new JLabel();
        lblNombre = new JLabel();
        lblApellido = new JLabel();
        lblDNI = new JLabel();
        lblPasaporte = new JLabel();
        lblTelefono = new JLabel();
        lblCodigoPostal = new JLabel();
        lblDomicilio = new JLabel();

        tfNombre = new JTextField();
        tfApellido = new JTextField();
        tfDNI = new JTextField();
        tfPasaporte = new JTextField();
        tfTelefono = new JTextField();
        tfCP = new JTextField();
        tfDomicilio = new JTextField();

        btnValidar = new JButton("✅ Validar");
        btnLimpiar = new JButton("🧹 Limpiar");
        btnCerrar = new JButton("❌ Cerrar");

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        // Estilo general
        jPanel.setBackground(new Color(45, 45, 45));

        Font labelFont = new Font("Segoe UI", Font.BOLD, 13);
        Color labelColor = new Color(240, 240, 240);
        Color fieldBg = new Color(255, 255, 255);
        Color fieldFg = new Color(30, 30, 30);

        jLabel1.setFont(new Font("Segoe UI", Font.BOLD, 20));
        jLabel1.setForeground(new Color(102, 204, 255));
        jLabel1.setHorizontalAlignment(SwingConstants.CENTER);
        jLabel1.setText("CARGA DE CONTACTO");

        JLabel[] labels = { lblNombre, lblApellido, lblDNI, lblPasaporte, lblTelefono, lblCodigoPostal, lblDomicilio };
        for (JLabel label : labels) {
            label.setFont(labelFont);
            label.setForeground(labelColor);
        }

        lblNombre.setText("Nombre:");
        lblApellido.setText("Apellido:");
        lblDNI.setText("DNI:");
        lblPasaporte.setText("Pasaporte:");
        lblTelefono.setText("Teléfono:");
        lblCodigoPostal.setText("Código Postal:");
        lblDomicilio.setText("Domicilio:");

        JTextField[] fields = { tfNombre, tfApellido, tfDNI, tfPasaporte, tfTelefono, tfCP, tfDomicilio };
        for (JTextField field : fields) {
            field.setBackground(fieldBg);
            field.setForeground(fieldFg);
            field.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        }

        // Botones estilizados
        btnValidar.setBackground(new Color(0, 153, 76));
        btnValidar.setForeground(Color.WHITE);
        btnLimpiar.setBackground(new Color(0, 120, 215));
        btnLimpiar.setForeground(Color.WHITE);
        btnCerrar.setBackground(new Color(204, 0, 0));
        btnCerrar.setForeground(Color.WHITE);

        GroupLayout layout = new GroupLayout(jPanel);
        jPanel.setLayout(layout);
        layout.setAutoCreateGaps(true);
        layout.setAutoCreateContainerGaps(true);

        layout.setHorizontalGroup(
                layout.createParallelGroup(GroupLayout.Alignment.LEADING)
                        .addComponent(jLabel1, GroupLayout.DEFAULT_SIZE, GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGroup(layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(GroupLayout.Alignment.TRAILING)
                                        .addComponent(lblNombre)
                                        .addComponent(lblPasaporte)
                                        .addComponent(lblDomicilio))
                                .addPreferredGap(LayoutStyle.ComponentPlacement.RELATED)
                                .addGroup(layout.createParallelGroup(GroupLayout.Alignment.LEADING)
                                        .addComponent(tfNombre)
                                        .addComponent(tfPasaporte)
                                        .addComponent(tfDomicilio))
                                .addGroup(layout.createParallelGroup(GroupLayout.Alignment.TRAILING)
                                        .addComponent(lblApellido)
                                        .addComponent(lblTelefono))
                                .addPreferredGap(LayoutStyle.ComponentPlacement.RELATED)
                                .addGroup(layout.createParallelGroup(GroupLayout.Alignment.LEADING)
                                        .addComponent(tfApellido)
                                        .addComponent(tfTelefono))
                                .addGroup(layout.createParallelGroup(GroupLayout.Alignment.TRAILING)
                                        .addComponent(lblDNI)
                                        .addComponent(lblCodigoPostal))
                                .addPreferredGap(LayoutStyle.ComponentPlacement.RELATED)
                                .addGroup(layout.createParallelGroup(GroupLayout.Alignment.LEADING)
                                        .addComponent(tfDNI)
                                        .addComponent(tfCP)))
                        .addGroup(layout.createSequentialGroup()
                                .addGap(150)
                                .addComponent(btnValidar, GroupLayout.PREFERRED_SIZE, 100, GroupLayout.PREFERRED_SIZE)
                                .addGap(30)
                                .addComponent(btnLimpiar, GroupLayout.PREFERRED_SIZE, 100, GroupLayout.PREFERRED_SIZE)
                                .addGap(30)
                                .addComponent(btnCerrar, GroupLayout.PREFERRED_SIZE, 100, GroupLayout.PREFERRED_SIZE)
                                .addGap(150))
        );

        layout.setVerticalGroup(
                layout.createSequentialGroup()
                        .addComponent(jLabel1, GroupLayout.PREFERRED_SIZE, 40, GroupLayout.PREFERRED_SIZE)
                        .addGap(20)
                        .addGroup(layout.createParallelGroup(GroupLayout.Alignment.BASELINE)
                                .addComponent(lblNombre)
                                .addComponent(tfNombre)
                                .addComponent(lblApellido)
                                .addComponent(tfApellido)
                                .addComponent(lblDNI)
                                .addComponent(tfDNI))
                        .addGap(15)
                        .addGroup(layout.createParallelGroup(GroupLayout.Alignment.BASELINE)
                                .addComponent(lblPasaporte)
                                .addComponent(tfPasaporte)
                                .addComponent(lblTelefono)
                                .addComponent(tfTelefono)
                                .addComponent(lblCodigoPostal)
                                .addComponent(tfCP))
                        .addGap(15)
                        .addGroup(layout.createParallelGroup(GroupLayout.Alignment.BASELINE)
                                .addComponent(lblDomicilio)
                                .addComponent(tfDomicilio))
                        .addGap(25)
                        .addGroup(layout.createParallelGroup(GroupLayout.Alignment.BASELINE)
                                .addComponent(btnValidar)
                                .addComponent(btnLimpiar)
                                .addComponent(btnCerrar))
        );

        getContentPane().add(jPanel);
        pack();
        setLocationRelativeTo(null);
        setSize(850, 350);
        setResizable(false);
    }

    public static void main(String args[]) {
        try {
            UIManager.setLookAndFeel("javax.swing.plaf.nimbus.NimbusLookAndFeel");
        } catch (Exception ignored) {}

        EventQueue.invokeLater(() -> new VistaFormulario().setVisible(true));
    }

    public JButton btnCerrar;
    public JButton btnLimpiar;
    public JButton btnValidar;
    private JLabel jLabel1;
    public JPanel jPanel;
    public JLabel lblApellido;
    public JLabel lblCodigoPostal;
    public JLabel lblDNI;
    public JLabel lblDomicilio;
    public JLabel lblNombre;
    public JLabel lblPasaporte;
    public JLabel lblTelefono;
    public JTextField tfApellido;
    public JTextField tfCP;
    public JTextField tfDNI;
    public JTextField tfDomicilio;
    public JTextField tfNombre;
    public JTextField tfPasaporte;
    public JTextField tfTelefono;
}
