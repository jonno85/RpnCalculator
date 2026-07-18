package com.dv01

import com.dv01.service.RPNCalculatorService
import org.junit.jupiter.api.assertThrows
import kotlin.test.Test
import kotlin.test.assertEquals


class RPNCalculatorServiceTests {

  val rpn = RPNCalculatorService()

  @Test
  fun `test single sum RPN`() {
    rpn.addElement("1")
    rpn.addElement("2")
    rpn.addElement("+")
    assertEquals(3.toBigDecimal(), rpn.getResult())
  }

  @Test
  fun `test single sub RPN`() {
    rpn.addElement("4")
    rpn.addElement("2")
    rpn.addElement("-")
  }

  @Test
  fun `test single div RPN`() {
    rpn.addElement("2")
    rpn.addElement("4")
    rpn.addElement("/")
    assertEquals(0.5.toBigDecimal(), rpn.getResult())
  }


  @Test
  fun `test single mul RPN`() {
    rpn.addElement("4")
    rpn.addElement("2")
    rpn.addElement("*")
  }


  @Test
  fun `test single bad division RPN`() {
    rpn.addElement("0")
    rpn.addElement("2")
    rpn.addElement("/")
  }

  @Test
  fun `test bad token RPN`() {
    assertThrows<IllegalArgumentException> { rpn.addElement("_") }
  }

  @Test
  fun `test empty token RPN`() {
    assertThrows<IllegalArgumentException> { rpn.addElement("") }
  }

  @Test
  fun `test unrecognized token RPN`() {
    assertThrows<IllegalArgumentException> { rpn.addElement("!") }
  }

  @Test
  fun `test bad number RPN`() {
    assertThrows<IllegalArgumentException> { rpn.addElement("-12.34.23") }
  }

  @Test
  fun `test complex mul RPN`() {
    rpn.addElement("7")
    rpn.addElement("7")
    rpn.addElement("4")
    rpn.addElement("2")
    rpn.addElement("5")
    rpn.addElement("*")
    rpn.addElement("+")
    rpn.addElement("-")
    rpn.addElement("/")
    assertEquals((-1).toBigDecimal(), rpn.getResult())
  }
}
