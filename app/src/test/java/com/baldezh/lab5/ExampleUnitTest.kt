package com.baldezh.lab5

import org.junit.Test
import org.junit.Assert.*

class ExampleUnitTest {

    @Test
    fun testCalcSquare_Radius5() {
        val calc = Calc(5.0)
        val result = calc.calcSquare()
        assertEquals(Math.PI * 25.0, result, 0.001)
    }

    @Test
    fun testCalcLength_Radius5() {
        val calc = Calc(5.0)
        val result = calc.calcLength()
        assertEquals(2 * Math.PI * 5.0, result, 0.001)
    }

    @Test
    fun testCalcSquare_Radius0() {
        val calc = Calc(0.0)
        val result = calc.calcSquare()
        assertEquals(0.0, result, 0.001)
    }

    @Test
    fun testCalcLength_Radius0() {
        val calc = Calc(0.0)
        val result = calc.calcLength()
        assertEquals(0.0, result, 0.001)
    }

    @Test
    fun testCalcSquare_Radius10_5() {
        val calc = Calc(10.5)
        val result = calc.calcSquare()
        assertEquals(Math.PI * 10.5 * 10.5, result, 0.01)
    }

    @Test
    fun testCalcLength_Radius10_5() {
        val calc = Calc(10.5)
        val result = calc.calcLength()
        assertEquals(2 * Math.PI * 10.5, result, 0.01)
    }
}