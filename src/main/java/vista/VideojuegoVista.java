package vista;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import modelo.Videojuego;

public class VideojuegoVista extends JFrame {
    private JTextField txtTitulo, txtGenero, txtPrecio;
    private JButton btnAgregar, btnVerLista;
    private JTextArea areaLista;

    public VideojuegoVista() {
        setTitle("Gestión de Videojuegos");
        setSize(400, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        JPanel panelEntrada = new JPanel(new GridLayout(4, 2, 5, 5));
        panelEntrada.add(new JLabel("Título:"));
        txtTitulo = new JTextField();
        panelEntrada.add(txtTitulo);

        panelEntrada.add(new JLabel("Género:"));
        txtGenero = new JTextField();
        panelEntrada.add(txtGenero);

        panelEntrada.add(new JLabel("Precio:"));
        txtPrecio = new JTextField();
        panelEntrada.add(txtPrecio);

        btnAgregar = new JButton("Agregar Videojuego");
        btnVerLista = new JButton("Ver Lista");
        panelEntrada.add(btnAgregar);
        panelEntrada.add(btnVerLista);

        add(panelEntrada, BorderLayout.NORTH);

        areaLista = new JTextArea();
        areaLista.setEditable(false);
        add(new JScrollPane(areaLista), BorderLayout.CENTER);

        setVisible(true);
    }

    public String getTitulo() { return txtTitulo.getText(); }
    public String getGenero() { return txtGenero.getText(); }
    public double getPrecio() { 
        try {
            return Double.parseDouble(txtPrecio.getText());
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Precio inválido.");
            return 0;
        }
    }

    public JButton getBtnAgregar() { return btnAgregar; }
    public JButton getBtnVerLista() { return btnVerLista; }

    public void mostrarLista(ArrayList<Videojuego> lista) {
        areaLista.setText("");
        for (Videojuego v : lista) {
            areaLista.append(v.toString() + "\n");
        }
    }

    public void mostrarMensaje(String mensaje) {
        JOptionPane.showMessageDialog(this, mensaje);
    }

    public void limpiarCampos() {
        txtTitulo.setText("");
        txtGenero.setText("");
        txtPrecio.setText("");
    }
}
