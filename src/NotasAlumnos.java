import java.util.HashMap;
import java.util.Map;

public class NotasAlumnos {
    public static void main(String[] args) {

        // Crear un mapa genérico donde:
        // - La clave (key) es el nombre del alumno (String)
        // - El valor (value) es la nota (Integer)
        Map<String, Integer> notas = new HashMap<>();

        // Agregar algunos alumnos con sus notas
        notas.put("Ana", 9);
        notas.put("Luis", 7);
        notas.put("Carlos", 8);
        notas.put("María", 10);
        notas.put("Elena", 6);

        // Mostrar las notas de todos los alumnos
        System.out.println("=== Notas de los alumnos ===");
        for (Map.Entry<String, Integer> entrada : notas.entrySet()) {
            System.out.println("Alumno: " + entrada.getKey() + " | Nota: " + entrada.getValue());
        }

        // Buscar la nota de un alumno específico
        String alumnoBuscado = "Carlos";
        Integer nota = notas.get(alumnoBuscado);
        System.out.println("\nNota de " + alumnoBuscado + ": " + nota);

        // Calcular el promedio de las notas usando Streams (Java 21)
        double promedio = notas.values()
                .stream()
                .mapToInt(Integer::intValue)
                .average()
                .orElse(0.0);

        System.out.printf("%nPromedio de notas: %.2f%n", promedio);
    }
}