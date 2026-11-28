package ec.edu.uagraria.fitosanitario.alertas;

// Observador 1: imprime la alerta en consola
public class ObservadorConsola implements ObservadorAlertas {
    @Override
    public void notificar(Alerta a) {
        System.out.println("[CONSOLA] " + a.tipo() + " | origen " + a.codigoOrigen()
                + " | " + a.detalle());
    }
}