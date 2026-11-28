package ec.edu.uagraria.fitosanitario.dominio;

public enum Magnitud {
    SEVERIDAD_FOCO("nivel de severidad del foco", ""),
    INCIDENCIA_PARCELA("incidencia en la parcela", "%"),
    FOCOS_TRAS_TRATAMIENTO("focos tras el tratamiento", "focos");

    private final String descripcion, unidad;
    Magnitud(String descripcion, String unidad) {
        this.descripcion = descripcion;
        this.unidad = unidad;
    }
    public String descripcion() { return descripcion; }
    public String unidad() { return unidad; }
}
