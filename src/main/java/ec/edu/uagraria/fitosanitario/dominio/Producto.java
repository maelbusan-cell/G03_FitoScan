package ec.edu.uagraria.fitosanitario.dominio;

// Interfaz sellada: el universo de productos esta cerrado (sin default)
public sealed interface Producto extends Trazable
        permits CultivoParcela, FocoPlaga, InsumoFitosanitario {
    String nombre();
}