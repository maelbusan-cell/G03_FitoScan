package ec.edu.uagraria.fitosanitario.alertas;

// Singleton: un solo lugar donde viven TODOS los umbrales del motor
public enum Configuracion {
    INSTANCIA;

    private double severidadMaxima = 2.0;
    private double incidenciaMaxima = 15.0;
    private double focosTrasTratamiento = 0.0;

    public double severidadMaxima() { return severidadMaxima; }
    public void cambiarSeveridadMaxima(double n) { severidadMaxima = n; }
    public double incidenciaMaxima() { return incidenciaMaxima; }
    public void cambiarIncidenciaMaxima(double n) { incidenciaMaxima = n; }
    public double focosTrasTratamiento() { return focosTrasTratamiento; }
    public void cambiarFocosTrasTratamiento(double n) { focosTrasTratamiento = n; }
}