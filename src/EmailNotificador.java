class EmailNotificador implements NotificadorEmail, Notificador {
    @Override
    public void enviarEmail(String destino, String mensaje) {
        // lógica real para enviar email (SMTP, servicio externo, etc.)
        System.out.println("[EMAIL] Enviando a " + destino + ": " + mensaje);
    }

    @Override
    public void enviar(String destino, String mensaje) {
        // adaptador simple: delega a enviarEmail
        enviarEmail(destino, mensaje);
    }
}
