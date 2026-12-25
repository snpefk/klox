private var hadError = false
private var hadRuntimeError = false

sealed class Status {
    object Success: Status()
    data class Warning(val msg: String) : Status()
    object Error : Status()
    object RuntimeError: Status()
}

fun run(source: String): Status  {
    val interpreter = Interpreter()
    hadError = false

    val scanner = Scanner(source)
    val tokens: List<Token> = scanner.scanTokens()

    if (tokens.isEmpty()) {
        Status.Warning("There were no tokens to parse")
    }

    val parser = Parser(tokens)
    val statements: List<Stmt> = parser.parse()

    // Stop if there was a syntax error.
    if (hadError) return Status.Error

    val resolver = Resolver(interpreter)
    resolver.resolve(statements)

    interpreter.interpret(statements)

    if (hadRuntimeError) return Status.RuntimeError

    return Status.Success
}

fun error(line: Int, message: String) {
    report(line, "", message)
}

fun runtimeError(error: RuntimeError) {
    println("${error.message}\n[line ${error.token?.line}]")
    hadRuntimeError = true
}

// todo: leaking abstraction?
private fun report(line: Int, where: String, message: String) {
    println("[line $line] Error$where: $message")
    hadError = true
}
