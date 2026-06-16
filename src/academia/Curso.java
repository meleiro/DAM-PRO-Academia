package academia;

// Importamos ArrayList porque será la implementación concreta
// que usaremos para guardar los alumnos inscritos en el curso.
import java.util.ArrayList;

// Importamos List porque programamos contra la interfaz,
// no directamente contra ArrayList.
import java.util.List;

// La clase Curso representa un curso dentro de la academia.
// Por ejemplo: "Java", "Python", "Bases de Datos", etc.
public class Curso {

    // Atributo que almacena el nombre del curso.
    // Es privado para aplicar encapsulación.
    private String nombre;

    // Lista donde se guardarán los alumnos inscritos en este curso.
    //
    // Usamos List porque:
    // - Mantiene el orden de inserción.
    // - Permite recorrer los alumnos fácilmente.
    // - Permite acceder por índice si fuera necesario.
    //
    // Usamos Alumno entre <> porque es una lista de objetos Alumno.
    private List<Alumno> alumnosInscritos;

    // Constructor de la clase Curso.
    //
    // Se ejecuta automáticamente cuando creamos un nuevo objeto Curso:
    //
    // Curso cursoJava = new Curso("Java");
    //
    // Recibe como parámetro el nombre del curso.
    public Curso(String nombre) {

        // Asignamos el valor recibido por parámetro al atributo de la clase.
        this.nombre = nombre;

        // Inicializamos la lista de alumnos inscritos.
        //
        // Es muy importante inicializarla aquí, porque si no,
        // alumnosInscritos sería null y al intentar usar add()
        // tendríamos un NullPointerException.
        //
        // ArrayList es una implementación de List.
        this.alumnosInscritos = new ArrayList<>();
    }

    // Getter del atributo nombre.
    //
    // Como nombre es privado, no podemos acceder directamente desde fuera:
    //
    // curso.nombre; // No permitido
    //
    // Por eso usamos este método:
    //
    // curso.getNombre();
    public String getNombre() {
        return nombre;
    }

    // Método para inscribir un alumno en el curso.
    //
    // Recibe un objeto de tipo Alumno.
    //
    // Ejemplo:
    //
    // Alumno alumno = new Alumno("111A", "Ana", "ana@email.com");
    // curso.inscribirAlumno(alumno);
    public void inscribirAlumno(Alumno alumno) {

        // Añadimos el alumno recibido a la lista alumnosInscritos.
        //
        // Como alumnosInscritos es un ArrayList, usamos el método add().
        //
        // Importante:
        // Actualmente este método permite añadir el mismo alumno varias veces.
        // Más adelante podríamos controlar duplicados usando contains(),
        // un Set o comparando por DNI.
        alumnosInscritos.add(alumno);
    }

    // Método que muestra por consola todos los alumnos inscritos en el curso.
    public void mostrarAlumnos() {

        // Mostramos primero el nombre del curso.
        //
        // Usamos this.nombre para referirnos al atributo de la clase.
        // En este caso también funcionaría simplemente nombre.
        System.out.println("Curso: " + this.nombre);

        // Recorremos la lista de alumnos inscritos usando un for-each.
        //
        // Significa:
        // "Por cada Alumno llamado alumno dentro de alumnosInscritos..."
        for (Alumno alumno : alumnosInscritos) {

            // Mostramos el alumno por pantalla.
            //
            // Al imprimir un objeto, Java llama automáticamente
            // a su método toString().
            //
            // Por eso es recomendable que la clase Alumno tenga
            // sobrescrito el método toString().
            System.out.println(alumno);
        }
    }
}