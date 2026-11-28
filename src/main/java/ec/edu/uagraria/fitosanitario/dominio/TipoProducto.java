package ec.edu.uagraria.fitosanitario.dominio;

public enum TipoProducto {
    CULTIVO_PARCELA("PAR"),
    FOCO_PLAGA("FOC"),
    INSUMO_FITOSANITARIO("INS");

    private final String prefijo;
    TipoProducto(String prefijo) { this.prefijo = prefijo; }
    public String prefijo() { return prefijo; }
}