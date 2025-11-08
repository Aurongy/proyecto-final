class SMSNotificador implements NotificadorSMS, Notificador {
    @Override
    public void enviarSMS(String destino, String mensaje) {
        // lógica real para enviar SMS (API de SMS)
        System.out.println("[SMS] Enviando a " + destino + ": " + mensaje);
    }

    @Override
    public void enviar(String destino, String mensaje) {
        enviarSMS(destino, mensaje);
    }
}