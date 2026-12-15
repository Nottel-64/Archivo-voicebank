/**
 * Punto de entrada para ejecutar desde IntelliJ (triángulo verde).
 * Evita el error "JavaFX runtime components are missing", que aparece cuando
 * la clase con main() hereda directamente de Application.
 */
public class Launcher {
    public static void main(String[] args) {
        App.main(args);
    }
}
