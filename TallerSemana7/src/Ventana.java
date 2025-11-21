import javax.swing.*;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

public class Ventana {
    private JPanel principal;
    private JTabbedPane tabbedPane1;
    private JTextField txtID;
    private JTextField txtNombre;
    private JComboBox cboRango;
    private JTextField txtConstelacion;
    private JSpinner spiNivelPoder;
    private JTextField txtMision;
    private JSpinner spiDificultad;
    private JTextField txtRecompensa;
    private JButton btnRegistrar;
    private JButton btnEditar;
    private JList lstCaballeros;
    private JButton btnMostrar;
    private JLabel lblAporte;
    private JLabel lblImpuesto;
    private JLabel lblRecompensaNeta;
    private JLabel lblRecompensaAnual;

    Santuario santuario = new Santuario();

    public Ventana() {
        SpinnerNumberModel snmNivelPoder = new SpinnerNumberModel(5, 1, 10, 1);
        spiNivelPoder.setModel(snmNivelPoder);
        SpinnerNumberModel snmDificultad = new SpinnerNumberModel(1, 1, 5, 1);
        spiDificultad.setModel(snmDificultad);

        btnRegistrar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int id = Integer.parseInt(txtID.getText());
                String nombre = txtNombre.getText();
                String rango = cboRango.getSelectedItem().toString();
                String constelacion = txtConstelacion.getText();
                int nivelPoder = Integer.parseInt(spiNivelPoder.getValue().toString());
                String mision = txtMision.getText();
                int dificultadMision = Integer.parseInt(spiDificultad.getValue().toString());
                float recompensa = Float.parseFloat(txtRecompensa.getText());

                Caballero caballero = new Caballero(id, nombre, rango, constelacion, nivelPoder, mision, dificultadMision, recompensa);
                santuario.registrar(caballero);
                JOptionPane.showMessageDialog(null, "Caballero registrado");
                lblAporte.setText("El aporte al Santuario es de: " + santuario.calcularAporte(caballero));
                lblRecompensaAnual.setText("La recompensa anual es de: " + caballero.getRecompensaAnual());
                santuario.calcularExceso(caballero);
                lblImpuesto.setText("El impuesto es de: " + santuario.calcularImpuesto(caballero) + "%");
                lblRecompensaNeta.setText("La recompensa neta es de: " + santuario.calcularRecompensaNeta(caballero));
            }
        });

        btnEditar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int id = Integer.parseInt(txtID.getText());
                String nombre = txtNombre.getText();
                String rango = cboRango.getSelectedItem().toString();
                String constelacion = txtConstelacion.getText();
                int nivelPoder = Integer.parseInt(spiNivelPoder.getValue().toString());
                String mision = txtMision.getText();
                int dificultadMision = Integer.parseInt(spiDificultad.getValue().toString());
                float recompensa = Float.parseFloat(txtRecompensa.getText());

                Caballero editado = new Caballero(id, nombre, rango, constelacion, nivelPoder, mision, dificultadMision, recompensa);
                if(santuario.modificar(id, editado)){
                    JOptionPane.showMessageDialog(null, "Datos del Caballero actualizados. Presione mostrar datos");
                } else {
                    JOptionPane.showMessageDialog(null, "No fue posible hacer ediciones con el ID ingresado");
                }
                lblRecompensaAnual.setText("La recompensa anual es de: " + recompensa*12);
                lblAporte.setText("El aporte al Santuario es de: " + santuario.calcularAporte(editado));
                lblImpuesto.setText("El impuesto es de: " + santuario.calcularImpuesto(editado) + "%");
                santuario.calcularExceso(editado);
                lblRecompensaNeta.setText("La recompensa neta es de: " + santuario.calcularRecompensaNeta(editado));
            }

        });

        lstCaballeros.addListSelectionListener(new ListSelectionListener() {
            @Override
            public void valueChanged(ListSelectionEvent e) {
                if(lstCaballeros.getSelectedIndex()!=-1){
                    int indice =lstCaballeros.getSelectedIndex();
                    Caballero seleccionado = santuario.obtenerCaballeros().get(indice);
                    txtID.setText("" + seleccionado.getId());
                    txtNombre.setText(seleccionado.getNombre());
                    cboRango.setSelectedItem(seleccionado.getRango());
                    txtConstelacion.setText(seleccionado.getConstelacion());
                    spiNivelPoder.setValue(seleccionado.getNivelPoder());
                    txtMision.setText(seleccionado.getMisionAsignada());
                    spiDificultad.setValue(seleccionado.getNivelDificultadMision());
                    txtRecompensa.setText("" + seleccionado.getRecompensa());
                }
            }
        });

        btnMostrar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                List<Caballero> caballeros = santuario.obtenerCaballeros();
                DefaultListModel dlm = new DefaultListModel();
                for(Caballero c : caballeros){
                    dlm.addElement(c.toString());
                }
                lstCaballeros.setModel(dlm);
            }
        });
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Ventana");
        frame.setContentPane(new Ventana().principal);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.pack();
        frame.setVisible(true);
    }
}
