package modelo;

public class DatosProyecto {

    public String getDescripcion(String tema) {
        return switch (tema) {
            case "Eficiencia" -> "Módulo 1: Eficiencia Algorítmica.\n"
                    + "Evalúa tiempo de ejecución, uso de memoria y trade-offs.\n\n"
                    + "• Ingresar Datos Manualmente: calcula operaciones estimadas y analiza el trade-off tiempo/espacio para un n y un enfoque.\n"
                    + "• Ejecutar Ejercicio Precompilado: corre un caso base de caché/búsqueda con n = 1000 elementos.";
            case "Complejidad" -> "Módulo 2: Análisis de Complejidad.\n"
                    + "Identifica el orden asintótico dominante y las cotas O, Ω y Θ.\n\n"
                    + "• Ingresar Datos Manualmente: ingresa la función T(n) o el patrón de bucles (ej. n, n^2, log n, n log n).\n"
                    + "• Ejecutar Ejercicio Precompilado: analiza T(n) = 3n^2 + 5n + 2.";
            case "PvsNP" -> "Módulo 3: Clases de Complejidad.\nP, NP, NP-Hard, NP-Complete y reducciones polinomiales.";
            case "Topologico" -> "Grafo: Árbol Topológico.\nOrdenamiento lineal de vértices en un Grafo Dirigido Acíclico (DAG).";
            case "TSP" -> "Grafo: Problema del Viajante (TSP).\nBúsqueda del recorrido mínimo visitando todos los nodos.";
            case "Prim" -> "Grafo: Algoritmo de Prim.\nConstrucción del Árbol de Expansión Mínima (MST) desde un nodo origen.";
            case "Kahn" -> "Grafo: Algoritmo de Kahn.\nOrdenamiento topológico basado en grados de entrada (indegree).";
            case "Kruskal" -> "Grafo: Algoritmo de Kruskal.\nConstrucción del MST ordenando aristas de menor a mayor peso.";
            case "Dijkstra" -> "Grafo: Algoritmo de Dijkstra.\nCálculo de la ruta más corta desde un origen con pesos no negativos.";
            default -> "Seleccione un algoritmo del menú.";
        };
    }

    //EFICIENCIA ALGORÍTMICA
    
    public String calcularEficiencia(int n, String estrategia) {
        if (n <= 0) {
            return "Error: 'n' debe ser un número entero positivo.";
        }
        String est = estrategia.trim().toLowerCase();
        long operacionesLineales = n;
        long operacionesCuadraticas = (long) n * n;
        long operacionesLog = Math.max(1, (long) Math.ceil(Math.log(n) / Math.log(2)));

        return switch (est) {
            case "hash", "cache", "espacio" -> String.format(
                    "Resultado: Eficiencia algoritmica\n"
                    + "Estrategia: Tabla Hash / Caché en memoria\n"
                    + "• Consultas estimadas: ~1 paso promedio (O(1))\n"
                    + "• Comparativa con búsqueda lineal: %d pasos | Cuadrática: %d pasos\n"
                    + "• Trade-off: Mayor consumo de memoria RAM a cambio de menor tiempo de respuesta.",
                    n, operacionesLineales, operacionesCuadraticas
            );
            case "binaria", "log", "arbol" -> String.format(
                    "Resultado: Eficiencia algoritmica\n"
                    + "Estrategia: Búsqueda logarítmica / Estructura balanceada\n"
                    + "• Pasos máximos estimados: ~%d pasos (O(log n))\n"
                    + "• Comparativa con lineal: %d pasos\n"
                    + "• Trade-off: Requiere datos ordenados o estructura auxiliar, pero escala mucho mejor que O(n).",
                    n, operacionesLog, operacionesLineales
            );
            default -> String.format(
                    "Resultado: Eficiencia algoritmica\n"
                    + "Estrategia: Recorrido secuencial / Estándar\n"
                    + "• Operaciones estimadas: %d pasos (O(n))\n"
                    + "• Si se usara un doble bucle anidado: %d operaciones (O(n^2))\n"
                    + "• Trade-off: Bajo uso extra de memoria, pero el tiempo crece linealmente con n.",
                    n, operacionesLineales, operacionesCuadraticas
            );
        };
    }

    //ANÁLISIS DE COMPLEJIDAD
    public String analizarComplejidad(String expresion) {
        if (expresion == null || expresion.isBlank()) {
            return "Error: debes ingresar una expresión o patrón (ej. n^2, n log n, n, log n, 2^n).";
        }
        String limpia = expresion.trim().toLowerCase().replace(" ", "");

        if (limpia.contains("2^n") || limpia.contains("exp")) {
            return resumenComplejidad(expresion, "Exponencial", "O(2^n)", "Ω(2^n)", "Θ(2^n)",
                    "Crece muy rápido; viable solo para entradas pequeñas.");
        }
        if (limpia.contains("n^3") || limpia.contains("n3") || limpia.contains("cubica")) {
            return resumenComplejidad(expresion, "Cúbica", "O(n^3)", "Ω(n^3)", "Θ(n^3)",
                    "Típica de tres bucles anidados dependientes de n.");
        }
        if (limpia.contains("n^2") || limpia.contains("n2") || limpia.contains("cuadratica")) {
            return resumenComplejidad(expresion, "Cuadrática", "O(n^2)", "Ω(n^2)", "Θ(n^2)",
                    "Típica de dos bucles anidados; el término de mayor grado domina el crecimiento.");
        }
        if (limpia.contains("nlogn") || limpia.contains("n*logn") || limpia.contains("nlog(n)")) {
            return resumenComplejidad(expresion, "Linealítmica", "O(n log n)", "Ω(n log n)", "Θ(n log n)",
                    "Común en algoritmos de divide y vencer como Merge Sort o Quick Sort (caso promedio).");
        }
        if (limpia.contains("logn") || limpia.contains("log(n)") || limpia.contains("logaritmica")) {
            return resumenComplejidad(expresion, "Logarítmica", "O(log n)", "Ω(log n)", "Θ(log n)",
                    "El problema se reduce a una fracción constante en cada paso.");
        }
        if (limpia.equals("1") || limpia.contains("o(1)") || limpia.contains("constante")) {
            return resumenComplejidad(expresion, "Constante", "O(1)", "Ω(1)", "Θ(1)",
                    "El tiempo no depende del tamaño de entrada n.");
        }
        return resumenComplejidad(expresion, "Lineal", "O(n)", "Ω(n)", "Θ(n)",
                "El trabajo crece de forma proporcional al tamaño de entrada n.");
    }

    private String resumenComplejidad(String entrada, String orden, String bigO, String omega, String theta, String nota) {
        return String.format(
                "Resultado: Análisis de complejidad ===\n"
                + "Entrada analizada: %s\n"
                + "Orden dominante: %s\n"
                + "• Cota superior (peor caso asintótico): %s\n"
                + "• Cota inferior asintótica: %s\n"
                + "• Cota ajustada: %s\n"
                + "• Análisis: %s",
                entrada, orden, bigO, omega, theta, nota
        );
    }
}