package controlador;

import modelo.*;
import vista.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class VideojuegoControlador implements ActionListener {
    private VideojuegoVista vista;
    private VideojuegoDAO dao;

    public VideojuegoControlador(VideojuegoVista vista, VideojuegoDAO dao) {
        this.vista = vista;
        this.dao = dao;
        this.vista.getBtnAgregar().addActionListener(this);
        this.vista.getBtnVerLista().addActionListener(this);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == vista.getBtnAgregar()) {
            String titulo = vista.getTitulo();
            String genero = vista.getGenero();
            double precio = vista.getPrecio();

            if (!titulo.isEmpty() && !genero.isEmpty() && precio > 0) {
                Videojuego nuevo = new Videojuego(titulo, genero, precio);
                dao.agregarVideojuego(nuevo);
                vista.mostrarMensaje("Videojuego agregado correctamente.");
                vista.limpiarCampos();
            } else {
                vista.mostrarMensaje("Complete todos los campos correctamente.");
            }
        }

        if (e.getSource() == vista.getBtnVerLista()) {
            vista.mostrarLista(dao.obtenerTodos());
        }
    }
}
