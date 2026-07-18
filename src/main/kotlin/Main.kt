package com.dv01

import com.dv01.channel.CliRPNCalculator
import com.dv01.service.RPNCalculatorService

fun main() {
  CliRPNCalculator(RPNCalculatorService(), System.`in`.bufferedReader(), System.out).run()
}