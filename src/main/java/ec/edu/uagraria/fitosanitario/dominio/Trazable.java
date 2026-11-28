package ec.edu.uagraria.fitosanitario.dominio;

public interface Trazable {
    String codigo();                            // lo implementa cada record
    default String etiquetaTrazabilidad() {     // heredado por todos
        return "UAE-" + codigo().toUpperCase();
    }
    static String generarCodigo(String p, int n) {  // Trazable.generarCodigo(...)
        return "%s-%04d".formatted(p.toUpperCase(), n);
    }
}