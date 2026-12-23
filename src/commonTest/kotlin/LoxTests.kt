import kotlinx.io.buffered
import kotlinx.io.files.Path
import kotlinx.io.files.SystemFileSystem
import kotlinx.io.readString
import kotlin.test.Test
import kotlin.test.assertIs
import kotlin.test.assertTrue

class LoxTests {
    @Test
    fun runsLoxPrograms() {
        val directory = Path("src/commonTest/kotlin/resources/lox")

        val programs: List<Path> = SystemFileSystem.list(directory)
            .filter { it.name.endsWith(".lox") }
            .sortedBy { it.toString() }

        assertTrue(programs.isNotEmpty(), "No .lox programs found in $directory")

        for (program in programs) {
            val source: String = SystemFileSystem.source(program).buffered().use { it.readString() }
            assertIs<Status.Success>(run(source), "Failed to run $program")
        }
    }
}
