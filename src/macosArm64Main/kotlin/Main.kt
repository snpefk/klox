import kotlinx.io.IOException
import kotlinx.io.buffered
import kotlinx.io.files.Path
import kotlinx.io.files.SystemFileSystem
import kotlinx.io.readString
import kotlin.system.exitProcess

fun main(args: Array<String>) {
    when (args.size) {
        0 -> runPrompt()
        1 -> runFile(args[0])
        else -> {
            println("Usage: klox [script]")
            exitProcess(64)
        }
    }
}

private fun runFile(path: String) {
    val source = try {
        SystemFileSystem.source(Path(path))
            .buffered()
            .use { it.readString() }
    } catch (e: IOException) {
        println("Cannot read $path: ${e.message}")
        exitProcess(66)
    }

    if (!run(source)) exitProcess(65)
}

private fun runPrompt() {
    while (true) {
        print("> ")
        val line = readlnOrNull() ?: return
        run(line)
    }
}
