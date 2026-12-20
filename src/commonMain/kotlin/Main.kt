var hadError = false

fun main(args: Array<String>) {
    val args = commandLineArgs(args)
    if (args.size > 1) {
        println("Usage: jlox [script]")
        exit(64)
    } else if (args.size == 1) {
        runFile(args[0])
    } else {
        runPrompt()
    }
}

fun runFile(path: String) {
    run(readFile(path))
    if (hadError) exit(65)
}

fun runPrompt() {
    while (true) {
        printPrompt("> ")
        val line = readLine() ?: break
        run(line)
        hadError = false
    }
}

fun run(source: String) {
    val scanner = Scanner(source)
    val tokens = scanner.scanTokens()

    for (token in tokens) {
        println(token)
    }
}

fun error(line: Int, message: String) {
    report(line, "", message)
}

private fun report(line: Int, where: String, message: String) {
    printErr("[line $line] Error$where: $message")
    hadError = true
}
