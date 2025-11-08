class PushNotificador implements NotificadorPush, Notificador {
    @Override
    public void enviarPush(String destino, String mensaje) {
        // lógica real push (FCM, APNs, etc.)
        System.out.println("[PUSH] Enviando a " + destino + ": " + mensaje);
    }

    @Override
    public void enviar(String destino, String mensaje) {
        enviarPush(destino, mensaje);
    }
}