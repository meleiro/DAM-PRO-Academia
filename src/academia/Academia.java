package academia;

// Importamos las implementaciones y las interfaces de las colecciones
// que vamos a utilizar en la clase.

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

// La clase Academia representa la aplicación principal.
// Será la encargada de gestionar:
//
// - Alumnos
// - Cursos
// - Inscripciones
//
// Además, nos servirá para demostrar el uso práctico de:
// - Map
// - Set
public class Academia {

    // ==========================================
    // MAPA DE ALUMNOS
    // ==========================================

    // Almacenamos alumnos usando su DNI como clave.
    //
    // Ejemplo:
    //
    // "111A" -> Alumno Ana
    // "222B" -> Alumno Luis
    //
    // Ventaja:
    // Podemos buscar un alumno directamente por DNI
    // sin recorrer toda una lista.
    //
    // Esto es mucho más eficiente que usar un ArrayList.
    private Map<String, Alumno> alumnosPorDni;

    // ==========================================
    // MAPA DE CURSOS
    // ==========================================

    // Almacenamos los cursos usando el nombre como clave.
    //
    // Ejemplo:
    //
    // "Java" -> Curso Java
    // "Python" -> Curso Python
    //
    // Nos permite localizar rápidamente un curso.
    private Map<String, Curso> cursos;

    // ==========================================
    // CONJUNTO DE EMAILS
    // ==========================================

    // Usamos un Set porque queremos garantizar
    // que no existan emails duplicados.
    //
    // Un HashSet NO permite elementos repetidos.
    //
    // Ejemplo:
    //
    // ana@gmail.com
    // luis@gmail.com
    //
    // Si intentamos añadir nuevamente
    // "ana@gmail.com", el Set lo detectará.
    private Set<String> emailsRegistrados;

    // ==========================================
    // CONSTRUCTOR
    // ==========================================

    public Academia() {

        // Inicializamos el mapa de alumnos.
        alumnosPorDni = new HashMap<>();

        // Inicializamos el mapa de cursos.
        cursos = new HashMap<>();

        // Inicializamos el conjunto de emails.
        emailsRegistrados = new HashSet<>();
    }

    // ==========================================
    // REGISTRAR ALUMNO
    // ==========================================

    public void registrarAlumno(Alumno alumno) {

        // Verificamos si el email ya existe.
        //
        // contains() en un Set devuelve true
        // si encuentra el elemento.
        if (emailsRegistrados.contains(alumno.getMail())) {

            System.out.println(
                    "Error: ya existe el alumno con ese email");

            // Salimos del método.
            return;
        }

        // Verificamos si el DNI ya existe.
        //
        // containsKey() busca una clave dentro del Map.
        if (alumnosPorDni.containsKey(alumno.getDni())) {

            System.out.println(
                    "Error: ya existe el alumno con ese dni");

            return;
        }

        // Guardamos el alumno en el Map.
        //
        // Clave -> DNI
        // Valor -> Alumno
        alumnosPorDni.put(
                alumno.getDni(),
                alumno
        );

        // Añadimos el email al Set.
        emailsRegistrados.add(alumno.getMail());

        System.out.println("Alumno registrado");
    }

    // ==========================================
    // BUSCAR ALUMNO POR DNI
    // ==========================================

    public Alumno buscarAlumnoDni(String dni) {

        // get(clave) devuelve el valor asociado.
        //
        // Ejemplo:
        //
        // alumnosPorDni.get("111A")
        //
        // devuelve el objeto Alumno.
        return alumnosPorDni.get(dni);
    }

    // ==========================================
    // CREAR CURSO
    // ==========================================

    public void crearCurso(String nombreCurso) {

        // Creamos un nuevo objeto Curso.
        //
        // La clave será el nombre del curso.
        cursos.put(
                nombreCurso,
                new Curso(nombreCurso)
        );

        System.out.println(
                "Curso creado correctamente");
    }

    // ==========================================
    // INSCRIBIR ALUMNO EN CURSO
    // ==========================================

    public void inscribirAlumnosCurso(
            String dni,
            String nombreCurso) {

        // Buscamos el alumno usando su DNI.
        //
        // Gracias al Map la búsqueda es inmediata.
        Alumno alumno = alumnosPorDni.get(dni);

        // Buscamos el curso usando su nombre.
        Curso curso = cursos.get(nombreCurso);

        // Si el alumno no existe...
        if (alumno == null) {

            System.out.println(
                    "Error: no existe el alumno");

            return;
        }

        // Si el curso no existe...
        if (curso == null) {

            System.out.println(
                    "Error: no existe el curso");

            return;
        }

        // Delegamos la inscripción al objeto Curso.
        //
        // Curso será quien añada el alumno
        // a su lista interna.
        curso.inscribirAlumno(alumno);

        System.out.println("Alumno inscrito");
    }

    // ==========================================
    // MOSTRAR CURSO
    // ==========================================

    public void mostrarCurso(String nombreCurso) {

        // Buscamos el curso.
        Curso curso = cursos.get(nombreCurso);

        // Comprobamos que exista.
        if (curso == null) {

            System.out.println(
                    "Error: no existe el curso");

            return;
        }

        // Pedimos al curso que muestre
        // todos sus alumnos.
        curso.mostrarAlumnos();
    }
}