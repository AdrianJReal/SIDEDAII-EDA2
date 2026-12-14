package controlador;

import javax.swing.JOptionPane;
import modelo.DatosProyecto;
import vista.PantallaPrincipal;

public class PrincipalController {

    private final PantallaPrincipal vista;
    private final DatosProyecto modelo;
    private String moduloActual = "";
    private String claveActual = "";

    public PrincipalController(PantallaPrincipal vista, DatosProyecto modelo) {
        this.vista = vista;
        this.modelo = modelo;
        inicializarEventos();
    }

    private void inicializarEventos() {
        vista.getBtnEficiencia().addActionListener(e -> seleccionar("1. Eficiencia Algorítmica", "Eficiencia"));
        vista.getBtnComplejidad().addActionListener(e -> seleccionar("2. Análisis de Complejidad", "Complejidad"));
        vista.getBtnPvsNP().addActionListener(e -> seleccionar("3. P - NP - NP Hard - NP Complete", "PvsNP"));

        vista.getBtnTopologico().addActionListener(e -> seleccionar("4.1. Árbol Topológico", "Topologico"));
        vista.getBtnTSP().addActionListener(e -> seleccionar("4.2. TSP (Viajante)", "TSP"));
        vista.getBtnPrim().addActionListener(e -> seleccionar("4.3. Algoritmo de Prim", "Prim"));
        vista.getBtnKahn().addActionListener(e -> seleccionar("4.4. Algoritmo de Kahn", "Kahn"));
        vista.getBtnKruskal().addActionListener(e -> seleccionar("4.5. Algoritmo de Kruskal", "Kruskal"));
        vista.getBtnDijkstra().addActionListener(e -> seleccionar("4.6. Algoritmo de Dijkstra", "Dijkstra"));

        vista.getBtnIngresarDatos().addActionListener(e -> manejarIngresoManual());
        vista.getBtnPrecompilado().addActionListener(e -> manejarPrecompilado());
    }

    private void seleccionar(String titulo, String clave) {
        this.moduloActual = titulo;
        this.claveActual = clave;
        vista.actualizarModulo(titulo, modelo.getDescripcion(clave));
    }

    private void manejarIngresoManual() {
        switch (claveActual) {
            case "Eficiencia" -> {
                String inputN = JOptionPane.showInputDialog(
                        vista,
                        "Ingrese el tamaño de entrada (n):",
                        "Eficiencia Algorítmica - Datos",
                        JOptionPane.QUESTION_MESSAGE
                );
                if (inputN == null) {
                    return;
                }
                try {
                    int n = Integer.parseInt(inputN.trim());
                    String estrategia = JOptionPane.showInputDialog(
                            vista,
                            "Estrategia (lineal / binaria / hash):",
                            "lineal"
                    );
                    if (estrategia == null) {
                        estrategia = "lineal";
                    }
                    vista.actualizarModulo(moduloActual, modelo.calcularEficiencia(n, estrategia));
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(vista, "Por favor ingrese un número entero válido para n.");
                }
            }
            case "Complejidad" -> {
                String expr = JOptionPane.showInputDialog(
                        vista,
                        "Ingrese la función o patrón de complejidad (ej. 3n^2 + 5n, n log n, n, log n, 2^n):",
                        "Análisis de Complejidad - Datos",
                        JOptionPane.QUESTION_MESSAGE
                );
                if (expr != null) {
                    vista.actualizarModulo(moduloActual, modelo.analizarComplejidad(expr));
                }
            }
            default -> JOptionPane.showMessageDialog(
                    vista,
                    "Ingreso manual de datos para: " + moduloActual + "\n(Pendiente para el siguiente commit)"
            );
        }
    }

    private void manejarPrecompilado() {
        switch (claveActual) {
            case "Eficiencia" -> vista.actualizarModulo(
                    moduloActual,
                    modelo.calcularEficiencia(1000, "hash")
            );
            case "Complejidad" -> vista.actualizarModulo(
                    moduloActual,
                    modelo.analizarComplejidad("3n^2 + 5n + 2")
            );
            default -> JOptionPane.showMessageDialog(
                    vista,
                    "Ejecución de ejercicio precompilado para: " + moduloActual + "\n(Pendiente para el siguiente commit)"
            );
        }
    }
}