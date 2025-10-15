import modelo.*;
import vista.*;
import controlador.*;

public class Main {
    public static void main(String[] args) {
        VideojuegoVista vista = new VideojuegoVista();
        VideojuegoDAO dao = new VideojuegoDAO();
        new VideojuegoControlador(vista, dao);
    }
}
