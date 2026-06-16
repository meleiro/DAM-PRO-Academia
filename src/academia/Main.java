package academia;

// Clase principal del programa.
//
// Aquí comienza la ejecución de la aplicación.
//
// El método main() es el punto de entrada de cualquier
// aplicación Java.
public class Main {

    public static void main(String[] args) {

        // ==========================================
        // CREAR LA ACADEMIA
        // ==========================================

        // Creamos un objeto Academia.
        //
        // El constructor inicializa:
        //
        // - Map de alumnos
        // - Map de cursos
        // - Set de emails
        //
        Academia academia = new Academia();

        // ==========================================
        // CREAR UN ALUMNO
        // ==========================================

        // Creamos un nuevo alumno.
        //
        // DNI: 444444444A
        // Nombre: Ana
        // Email: ana@gmail.com
        //
        Alumno a1 = new Alumno(
                "444444444A",
                "Ana",
                "ana@gmail.com"
        );

        // ==========================================
        // REGISTRAR ALUMNO
        // ==========================================

        academia.registrarAlumno(a1);

        // Intentamos registrar el mismo alumno otra vez.
        //
        // La Academia detectará que:
        //
        // - El email ya existe
        // o
        // - El DNI ya existe
        //
        // y mostrará un mensaje de error.
        //
        academia.registrarAlumno(a1);

        // ==========================================
        // CREAR CURSOS
        // ==========================================

        academia.crearCurso("Java");

        academia.crearCurso("Python");

        // Ahora el Map de cursos contiene:
        //
        // "Java" -> Curso Java
        // "Python" -> Curso Python

        // ==========================================
        // INSCRIBIR ALUMNO EN CURSO
        // ==========================================

        academia.inscribirAlumnosCurso(
                "444444444A",
                "Java"
        );

        // Aquí intentamos inscribir un alumno
        // cuyo DNI no existe.
        //
        // El método buscará:
        //
        // alumnosPorDni.get("44444A")
        //
        // Como no existe,
        // devolverá null.
        //
        academia.inscribirAlumnosCurso(
                "44444A",
                "Java"
        );

        // Se mostrará:
        //
        // Error: no existe el alumno

        // ==========================================
        // MOSTRAR ALUMNOS DEL CURSO JAVA
        // ==========================================

        academia.mostrarCurso("Java");

        // Este método:
        //
        // 1. Busca el curso en el Map.
        // 2. Obtiene su lista de alumnos.
        // 3. Recorre la lista.
        // 4. Muestra cada alumno.

        // Salida aproximada:
        //
        // Curso: Java
        // Alumno{dni='444444444A',
        //        nombre='Ana',
        //        mail='ana@gmail.com'}

        // ==========================================
        // BUSCAR ALUMNO POR DNI
        // ==========================================

        Alumno buscado =
                academia.buscarAlumnoDni(
                        "444444444A"
                );

        // ==========================================
        // MOSTRAR ALUMNO ENCONTRADO
        // ==========================================

        System.out.println(buscado);

        // Como Alumno tiene sobrescrito toString(),
        // veremos toda la información del alumno.
    }
}