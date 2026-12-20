private var hadError = false

fun run(source: String): Boolean {
    hadError = false

    val scanner = Scanner(source)
    val tokens: List<Token?> = scanner.scanTokens()

    for (token in tokens) {
        println(token)
    }

    return !hadError
}

fun error(line: Int, message: String) {
    report(line, "", message)
}

// todo: leaking abstraction?
private fun report(line: Int, where: String, message: String) {
    println("[line $line] Error$where: $message")
    hadError = true
}
