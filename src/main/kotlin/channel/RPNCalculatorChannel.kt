package com.dv01.channel

import java.math.BigDecimal

interface RPNCalculatorChannel {
  /**
   * return true if token is an operator false if it is a number
   */
  fun sendToken(token: String): Boolean

  /**
   * send a list of tokens
   */
  fun sendTokens(tokens: List<String>)

  /**
   * return result of the RPN expression
   */
  fun receiveResult(): BigDecimal

  /**
   * run the RPN calculator channel
   */
  fun run(): Unit
}
