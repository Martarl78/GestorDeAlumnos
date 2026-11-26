import java.util.Locale

// Fase 2: estructura de datos
data class Alumno(
    val nombre: String,
    val apellidos: String,
    val nota: Double
)

// ---------- Utilidades de entrada ----------

fun leerTexto(mensaje: String): String {
    print(mensaje)
    return readLine()?.trim() ?: ""
}

// Devuelve null si el valor no es un número válido
fun leerNumero(mensaje: String): Double? {
    val texto = leerTexto(mensaje).replace(',', '.')
    return texto.toDoubleOrNull()
}

fun nombreCompleto(a: Alumno) = "${a.nombre} ${a.apellidos}"

// ---------- Fase 3: menú ----------

fun mostrarMenu() {
    println()
    println("===== GESTOR DE ALUMNOS =====")
    println("1. Registrar alumno")
    println("2. Listar alumnos")
    println("3. Calcular media del grupo")
    println("4. Mostrar aprobados")
    println("5. Mostrar suspensos")
    println("6. Buscar alumno")
    println("7. Eliminar alumno")
    println("8. Salir")
}

// ---------- Fase 4: registro ----------

fun registrarAlumno(alumnos: MutableList<Alumno>) {
    val nombre = leerTexto("Introduce el nombre: ")
    if (nombre.isEmpty()) {
        println("Error: el nombre no puede estar vacío.")
        return
    }

    val apellidos = leerTexto("Introduce los apellidos: ")
    if (apellidos.isEmpty()) {
        println("Error: los apellidos no pueden estar vacíos.")
        return
    }

    val nota = leerNumero("Introduce la nota final: ")
    if (nota == null) {
        println("Error: la nota debe ser un valor numérico.")
        return
    }
    if (nota < 0.0 || nota > 10.0) {
        println("Error: la nota debe estar comprendida entre 0 y 10.")
        return
    }

    alumnos.add(Alumno(nombre, apellidos, nota))
    println("Alumno registrado correctamente.")
}

// ---------- Fase 5: listado ----------

fun listarAlumnos(alumnos: List<Alumno>) {
    if (alumnos.isEmpty()) {
        println("No hay alumnos registrados.")
        return
    }
    alumnos.forEachIndexed { i, a ->
        println("${i + 1}. ${nombreCompleto(a)} - Nota: ${a.nota}")
    }
}

// ---------- Fase 6: media ----------

fun calcularMedia(alumnos: List<Alumno>): Double {
    if (alumnos.isEmpty()) return 0.0
    return alumnos.sumOf { it.nota } / alumnos.size
}

fun mostrarMedia(alumnos: List<Alumno>) {
    if (alumnos.isEmpty()) {
        println("No hay alumnos registrados, no se puede calcular la media.")
        return
    }
    println("La media del grupo es: ${"%.2f".format(Locale.US, calcularMedia(alumnos))}")
}

// ---------- Fase 7: aprobados y suspensos ----------

fun mostrarAprobados(alumnos: List<Alumno>) {
    val aprobados = alumnos.filter { it.nota >= 5.0 }
    println("===== ALUMNOS APROBADOS =====")
    if (aprobados.isEmpty()) {
        println("No hay alumnos aprobados.")
    } else {
        aprobados.forEach { println("${nombreCompleto(it)} - Nota: ${it.nota}") }
    }
}

fun mostrarSuspensos(alumnos: List<Alumno>) {
    val suspensos = alumnos.filter { it.nota < 5.0 }
    println("===== ALUMNOS SUSPENSOS =====")
    if (suspensos.isEmpty()) {
        println("No hay alumnos suspensos.")
    } else {
        suspensos.forEach { println("${nombreCompleto(it)} - Nota: ${it.nota}") }
    }
}

// ---------- Fase 8: búsqueda ----------

fun buscarAlumno(alumnos: List<Alumno>) {
    val texto = leerTexto("Introduce el texto a buscar: ")
    if (texto.isEmpty()) {
        println("Error: el texto de búsqueda no puede estar vacío.")
        return
    }

    val encontrados = alumnos.filter {
        it.nombre.contains(texto, ignoreCase = true) ||
                it.apellidos.contains(texto, ignoreCase = true)
    }

    if (encontrados.isEmpty()) {
        println("No se han encontrado alumnos con ese criterio.")
    } else {
        encontrados.forEach { println("${nombreCompleto(it)} - Nota: ${it.nota}") }
    }
}

// ---------- Fase 9: eliminación ----------

fun eliminarAlumno(alumnos: MutableList<Alumno>) {
    if (alumnos.isEmpty()) {
        println("No hay alumnos registrados, no se puede eliminar ninguno.")
        return
    }

    listarAlumnos(alumnos)
    val numero = leerNumero("Introduce el número del alumno a eliminar: ")?.toInt()

    if (numero == null || numero < 1 || numero > alumnos.size) {
        println("Error: el alumno indicado no existe.")
        return
    }

    alumnos.removeAt(numero - 1)
    println("Alumno eliminado correctamente.")
}

// ---------- Programa principal ----------

fun main() {
    val alumnos = mutableListOf<Alumno>()
    var salir = false

    while (!salir) {
        mostrarMenu()
        val opcion = leerTexto("Seleccione una opción: ")

        when (opcion) {
            "1" -> registrarAlumno(alumnos)
            "2" -> listarAlumnos(alumnos)
            "3" -> mostrarMedia(alumnos)
            "4" -> mostrarAprobados(alumnos)
            "5" -> mostrarSuspensos(alumnos)
            "6" -> buscarAlumno(alumnos)
            "7" -> eliminarAlumno(alumnos)
            "8" -> {
                println("Saliendo del programa. ¡Hasta pronto!")
                salir = true
            }
            else -> println("Opción no válida. Introduce un número del 1 al 8.")
        }
    }
}