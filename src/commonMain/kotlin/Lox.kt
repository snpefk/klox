private var hadError = false

fun run(source: String): Boolean {
    hadError = false

    val scanner = Scanner(source)
    val tokens: List<Token> = scanner.scanTokens()

    if (tokens.isEmpty()) {
        return false // todo: print more verbose error message
    }

    val parser = Parser(tokens)
    val expression = parser.parse()


    // Stop if there was a syntax error.
    if (hadError) return false

    println(AstPrinter().print(expression!!))

    return true
}

fun error(line: Int, message: String) {
    report(line, "", message)
}

// todo: leaking abstraction?
private fun report(line: Int, where: String, message: String) {
    println("[line $line] Error$where: $message")
    hadError = true
}
