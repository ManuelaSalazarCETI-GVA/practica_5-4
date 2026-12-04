
package es.gva.edu.tarea.ms;

import es.gva.edu.tarea.ms.Cuadrado;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Clase que implementa las pruebas para Cuadrado.java
 */
public class CuadradoTest {

    private static Cuadrado c0;
    private static Cuadrado c1;
    private static Cuadrado c8;
    private static Cuadrado cn5;
    private static String s = "";

    @BeforeAll
    public static void setUpClass() {
        c0 = new Cuadrado(0);
        c1 = new Cuadrado(1);
        c8 = new Cuadrado(8);
        cn5 = new Cuadrado(-5);
        s = c8.toString();
    }

    @AfterAll
    public static void tearDownClass() {
    }

    @BeforeEach
    public void setUp() {
    }

    @AfterEach
    public void tearDown() {
    }

    @Test
    public void testGetLado() {
        assertEquals(0, c0.getLado());
        assertEquals(1, c1.getLado());
        assertEquals(8, c8.getLado());
        assertEquals(0, cn5.getLado());
    }

    @Test
    public void testSetLado() {
        Cuadrado instance = new Cuadrado(10);
        instance.setLado(10);
        assertEquals(10, instance.getLado());
    }

    @Test
    public void testToString() {
        assertEquals(s, c8.toString());
    }

    @Test
    public void testCalcularArea() {
        assertEquals(0.0, c0.calcularArea(), 0);
        assertEquals(0.0, cn5.calcularArea(), 0);
        assertEquals(1.0, c1.calcularArea(), 0);
        assertEquals(64.0, c8.calcularArea(), 0);
    }

    @Test
    public void testCalcularPerimetro() {
        assertEquals(0.0, c0.calcularPerimetro(), 0);
        assertEquals(0.0, cn5.calcularPerimetro(), 0);
        assertEquals(4.0, c1.calcularPerimetro(), 0);
        assertEquals(32.0, c8.calcularPerimetro(), 0);
    }
}
