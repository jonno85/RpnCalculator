package com.dv01.channel

import com.dv01.service.RPNCalculatorService
import java.io.BufferedReader
import java.math.BigDecimal

private const val QUIT_COMMAND = "q"

class CliRPNCalculator(
  private val rpnCalculatorService: RPNCalculatorService,
  private val input: BufferedReader,
  private val output: Appendable
) : RPNCalculatorChannel {
  override fun sendToken(token: String): Boolean {
    return rpnCalculatorService.addElement(token)
  }

  override fun sendTokens(tokens: List<String>) {
    tokens.forEach { token ->
      rpnCalculatorService.addElement(token)
    }
  }

  override fun receiveResult(): BigDecimal {
    return rpnCalculatorService.getResult()
  }

  override fun run() {
    while (true) {
      output.append("> ")
      val line = input.readLine() ?: break
      if (line.trim() == QUIT_COMMAND) break

      val tokens = line.trim().split(Regex("\\s+")).filter { it.isNotEmpty() }
      if (tokens.isEmpty()) continue
      if(tokens.size == 1) {
        val token = tokens.first()
        sendToken(token).let { if(!it) {
          output.appendLine(token)
          continue
        }}
      } else {
        sendTokens(tokens)
      }
      output.appendLine(receiveResult().toString())
    }
  }
}