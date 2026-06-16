package academia;

// La clase Alumno representa a un estudiante de la academia.
//
// Cada objeto Alumno tendrá:
//
// - Un DNI
// - Un nombre
// - Un email
//
// Ejemplo:
//
// Alumno alumno = new Alumno(
//     "111A",
//     "Ana",
//     "ana@email.com"
// );
//
public class Alumno {

    // ==========================================
    // ATRIBUTOS
    // ==========================================

    // Identificador único del alumno.
    //
    // Lo declaramos private para aplicar encapsulación.
    // No podrá accederse directamente desde fuera.
    private String dni;

    // Nombre del alumno.
    private String nombre;

    // Correo electrónico del alumno.
    private String mail;

    // ==========================================
    // CONSTRUCTOR
    // ==========================================

    // El constructor se ejecuta automáticamente
    // cuando creamos un nuevo objeto Alumno.
    //
    // Ejemplo:
    //
    // Alumno alumno =
    //      new Alumno("111A", "Ana", "ana@email.com");
    //
    // Los valores recibidos se asignan a los atributos.
    public Alumno(String dni, String nombre, String mail) {

        // this.dni hace referencia al atributo de la clase.
        // dni hace referencia al parámetro recibido.
        this.dni = dni;

        this.nombre = nombre;

        this.mail = mail;
    }

    // ==========================================
    // GETTERS
    // ==========================================

    // Devuelve el DNI del alumno.
    //
    // Ejemplo:
    //
    // String dni = alumno.getDni();
    //
    public String getDni() {
        return dni;
    }

    // Devuelve el nombre del alumno.
    public String getNombre() {
        return nombre;
    }

    // Devuelve el email del alumno.
    public String getMail() {
        return mail;
    }

    // ==========================================
    // SETTERS
    // ==========================================

    // Permite modificar el DNI.
    //
    // Ejemplo:
    //
    // alumno.setDni("999Z");
    //
    public void setDni(String dni) {
        this.dni = dni;
    }

    // Permite modificar el nombre.
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    // Permite modificar el email.
    public void setMail(String mail) {
        this.mail = mail;
    }

    // ==========================================
    // MÉTODO toString()
    // ==========================================

    // @Override indica que estamos sobrescribiendo
    // un método heredado de la clase Object.
    //
    // Object es la clase padre de todas las clases Java.
    //
    // Gracias a este método podemos mostrar
    // la información del objeto de forma legible.
    //
    // Si no existiera este método, al hacer:
    //
    // System.out.println(alumno);
    //
    // aparecería algo parecido a:
    //
    // Alumno@7a81197d
    //
    // que no resulta útil.
    @Override
    public String toString() {

        // Creamos un StringBuilder.
        //
        // Es una clase optimizada para construir cadenas
        // de texto cuando vamos concatenando muchas partes.
        final StringBuilder sb = new StringBuilder("Alumno{");

        // Añadimos el DNI.
        sb.append("dni='")
                .append(dni)
                .append('\'');

        // Añadimos el nombre.
        sb.append(", nombre='")
                .append(nombre)
                .append('\'');

        // Añadimos el email.
        sb.append(", mail='")
                .append(mail)
                .append('\'');

        // Cerramos la representación del objeto.
        sb.append('}');

        // Devolvemos el texto generado.
        return sb.toString();
    }
}