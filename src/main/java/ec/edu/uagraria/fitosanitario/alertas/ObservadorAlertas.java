package ec.edu.uagraria.fitosanitario.alertas;

@FunctionalInterface
public interface ObservadorAlertas {
    void notificar(Alerta a);
}