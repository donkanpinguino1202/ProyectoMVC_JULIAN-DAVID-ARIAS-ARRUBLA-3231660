package modelo.dto;

public class UsuarioDTO {

    private String nombre, apellido, telefono, tipo;
    private int edad;

    public UsuarioDTO() {}

    public UsuarioDTO(String nombre, String apellido, int edad, String telefono, String tipo) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.edad = edad;
        this.telefono = telefono;
        this.tipo = tipo;
    }

    public String getNombre() {
        return nombre; }
    public void setNombre(String nombre) {
        this.nombre = nombre; }
    
    public String getApellido() {
        return apellido; }
    public void setApellido(String apellido) {
        this.apellido = apellido; }

    public int getEdad() {
        return edad; }
    public void setEdad(int edad) {
        this.edad = edad; }

    public String getTelefono() {
        return telefono; }
    public void setTelefono(String telefono) {
        this.telefono = telefono; }

    public String getTipo() {
        return tipo; }
    public void setTipo(String tipo) {
        this.tipo = tipo; }
}
