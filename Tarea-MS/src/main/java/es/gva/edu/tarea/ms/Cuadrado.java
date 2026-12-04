package es.gva.edu.tarea.ms;

/**
 * Implementación de una figura geométrica tipo Cuadrado.
 * MANUELA SALAZAR MOSCOSO
 */
public class Cuadrado implements Figura {

    private int lado;

    /**
     * Constructor
     * @param lado longitud del lado
     */
    public Cuadrado(int lado) {
        this.lado = Math.max(0, lado);
    }

    /* Getters and Setters */

    public int getLado() {
        return lado;
    }

    public void setLado(int lado) {
        this.lado = Math.max(0, lado);
    }

    @Override
    public String toString() {
        return "Cuadrado{" + "lado=" + lado + '}';
    }

    /* Implementación de la interfaz */

    @Override
    public double calcularArea() {
        return lado * lado;
    }

    @Override
    public double calcularPerimetro() {
        return 4 * lado;
    }
}