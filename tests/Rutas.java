import anchura.Busqueda_Anchura;
import anchura.Estado;
import java.util.List;

public class Rutas {
    public static void main(String[] args) {
        var atGoal = new Busqueda_Anchura(null, 0, 0, 0, 0);
        atGoal.busqueda();
        if (!atGoal.exito || !atGoal.pasos.isEmpty()) throw new AssertionError("Ruta vacía");
        var path = new Busqueda_Anchura(null, 0, 0, 1, 1);
        var middle = new Estado(0, 1, "abajo", path.inicial);
        path.procesarSucesores(new Estado(1, 1, "derecha", middle));
        if (!path.exito || !path.pasos.equals(List.of("inicial", "abajo", "derecha")))
            throw new AssertionError("Orden de movimientos incorrecto");
    }
}
