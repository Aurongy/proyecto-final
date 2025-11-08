
public class Main {
    public static void main(String[] args) {
        Usuario user = new Usuario("Aurelio", "aurelio@example.com");

        // Inyectamos distintas implementaciones sin cambiar ServicioUsuario
        Notificador emailNotificador = new EmailNotificador();
        Notificador smsNotificador = new SMSNotificador();
        Notificador pushNotificador = new PushNotificador();

        ServicioUsuario servicioEmail = new ServicioUsuario(emailNotificador);
        ServicioUsuario servicioSMS = new ServicioUsuario(smsNotificador);
        ServicioUsuario servicioPush = new ServicioUsuario(pushNotificador);

        servicioEmail.notificarUsuario(user, "Hola por email!");
        servicioSMS.notificarUsuario(user, "Hola por SMS!");
        servicioPush.notificarUsuario(user, "Hola por Push!");
    }
}




