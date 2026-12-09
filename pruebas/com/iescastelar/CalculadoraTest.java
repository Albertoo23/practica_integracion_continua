package com.iescastelar;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

/**
 * Pruebas unitarias de la clase {@link Calculadora}.
 */
class CalculadoraTest {

  private final Calculadora calc = new Calculadora();

  @Test
  void sumarDosPositivos() {
    assertEquals(5, calc.sumar(2, 3));
  }

  @Test
  void sumarConNegativos() {
    assertEquals(-1, calc.sumar(2, -3));
  }

  @Test
  void restarDosPositivos() {
    assertEquals(1, calc.restar(3, 2));
  }

  @Test
  void restarResultadoNegativo() {
    assertEquals(-2, calc.restar(3, 5));
  }

  @Test
  void numeroParEsPar() {
    assertTrue(calc.esPar(4));
  }

  @Test
  void numeroImparNoEsPar() {
    assertFalse(calc.esPar(7));
  }

  @Test
  void cerroEsPar() {
    assertTrue(calc.esPar(0));
  }

  @Test
  void concatenarTresNumeros() {
    assertEquals("012", calc.concatenarNumeros(3));
  }

  @Test
  void concatenarCeroDevuelveVacio() {
    assertEquals("", calc.concatenarNumeros(0));
  }
}
