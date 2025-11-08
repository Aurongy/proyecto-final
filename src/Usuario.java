class Usuario {
    private final String nombre;
    private final String contacto; // puede ser email, número o token push según el notificador

    public Usuario(String nombre, String contacto) {
        this.nombre = nombre;
        this.contacto = contacto;
    }

    public String getNombre() { return nombre; }
    public String getContacto() { return contacto; }
}