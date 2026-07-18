# RPN Calculator

A command-line reverse Polish notation calculator in Kotlin. Evaluates expressions using a stack-based approach with precise decimal arithmetic.

## Build & Run

```bash
mvn clean compile exec:java
```

## Usage

Enter numbers and operators (+ - * /) sequentially. Each operator immediately processes the last two numbers on the stack.

```
> 5
> 3
> +
8
> 2
> *
16
```

## Features

- **Precise arithmetic** — BigDecimal with 16-digit precision
- **Four operations** — addition, subtraction, multiplication, division
- **Error handling** — validates input and prevents division by zero
- **Comprehensive tests** — JUnit 5 test suite

## Structure

- `src/main/kotlin/service/RPNCalculatorService.kt` — core calculation logic
- `src/main/kotlin/channel/CliRPNCalculator.kt` — CLI interface
- `src/test/kotlin/RPNCalculatorServiceTests.kt` — unit tests
