class  ServicioUsuario {
private final Notificador notificador;

// Inyección por constructor (DIP)
public ServicioUsuario(Notificador notificador) {
    this.notificador = notificador;
}

public void notificarUsuario(Usuario usuario, String mensaje) {
    // Servicio no cambia si se usa email, sms o push
    String destino = usuario.getContacto();
    notificador.enviar(destino, mensaje);
}
}

