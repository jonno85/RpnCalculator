package com.dv01.service

import java.math.BigDecimal
import java.math.MathContext
import java.math.RoundingMode

class RPNCalculatorService {

  private val mathContext = MathContext(16, RoundingMode.HALF_UP)
  private val numStack: ArrayDeque<BigDecimal> = ArrayDeque()
  private val opStack: ArrayDeque<String> = ArrayDeque()

  fun addElement(token: String): Boolean {
    if (token.isEmpty()) {
      throw IllegalArgumentException("Token cannot be empty")
    }
    if(token in listOf("+", "-", "*", "/")) {
      opStack.add(token)
      return true
    }
    val number = token.toBigDecimalOrNull() ?: throw IllegalArgumentException("Token is not a number")

    numStack.add(number)
    return false
  }

  private fun getPartialResult(par1: BigDecimal, par2: BigDecimal, op: String): BigDecimal {
    return when (op) {
      "+" -> par1.add(par2)
      "-" -> par1.subtract(par2)
      "*" -> par1.times(par2)
      "/" -> {
        if(par2 == BigDecimal.ZERO) throw ArithmeticException("Division by zero")
        par1.divide (par2, mathContext)
      }
      else -> throw IllegalArgumentException("Invalid operator: $op")
    }
  }

  fun getResult(): BigDecimal{
    while (opStack.isNotEmpty()) {
      val operator = opStack.removeFirst()
        val par2 = numStack.removeLast()
        val par1 = numStack.removeLast()
        val partialResult = getPartialResult(par1, par2, operator)
        numStack.addLast(partialResult)
    }

    return numStack.last()
  }
}
