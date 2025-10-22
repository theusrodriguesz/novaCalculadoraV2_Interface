package test;

import math.*;
import org.junit.AfterClass;
import org.junit.BeforeClass;
import org.junit.Test;

import java.util.InputMismatchException;

import static org.junit.jupiter.api.Assertions.*;

public class CalculadoraTesting {

    @BeforeClass
    public static void setUpBeforeClass() throws Exception {

    }

    @AfterClass
    public static void tearDownAfterClass() throws Exception {

    }

    @Test
    public void pruebaJUnit() {
        assertTrue(true);
    }

    @Test
    public void testWhenHappyPath() {
        OperacionesSimpes suma = new Suma();
        OperacionesSimples resta = new resta();
        OperacionesSimples multiplicacion = new multiplicacion();
        OperacionesSimples division = new Division();
        OperacionesVectores vectores = new MatematicoVectorial();



        assertEquals(4, suma.calcular(2, 2));
        assertNotEquals(4, suma.calcular(1, 2));

        assertEquals(4, resta.calcular(6, 2));
        assertEquals(-1, resta.calcular(2, 3));
        assertNotEquals(0, resta.calcular(6, 2));
        assertNotEquals(1, resta.calcular(2, 3));

        assertEquals(9, multiplicacion.calcular(3, 3));
        assertEquals(0, multiplicacion.calcular(3, 0));
        assertEquals(-9, multiplicacion.calcular(3, -3));
        assertEquals(9, multiplicacion.calcular(-3, -3));
        assertNotEquals(1, multiplicacion.calcular(3, 0));
        assertNotEquals(3, multiplicacion.calcular(3, 3));
        assertNotEquals(9, multiplicacion.calcular(3, -3));
        assertNotEquals(-9, multiplicacion.calcular(-3, -3));

        assertEquals(1, division.calcular(3, 3));
        assertEquals(-1, division.calcular(3, -3));
        assertNotEquals(3, division.calcular(3, 3));

    }

    @Test
    public void testWhenDivideByZero() {
        Exception arithmeticException = assertThrows(ArithmeticException.class, () -> {
            Matematicas.division(0, 0);
        });
        String expectedMessage = "/ by zero";
        String actualMessage = arithmeticException.getMessage();

        assertTrue(actualMessage.contains(expectedMessage));
    }

    public void testWhenInputMismatchException() {
        Exception inputMismatchException = assertThrows(InputMismatchException.class, () -> {

        });
        boolean isInputMismatchException = inputMismatchException instanceof InputMismatchException;
        assertTrue(isInputMismatchException);
    }
}