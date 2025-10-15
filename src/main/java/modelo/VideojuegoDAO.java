package modelo;

import java.util.ArrayList;

public class VideojuegoDAO {
    private ArrayList<Videojuego> listaVideojuegos;

    public VideojuegoDAO() {
        listaVideojuegos = new ArrayList<>();
    }

    public void agregarVideojuego(Videojuego v) {
        listaVideojuegos.add(v);
    }

    public ArrayList<Videojuego> obtenerTodos() {
        return listaVideojuegos;
    }
}
