plugins {
    kotlin("multiplatform") version "2.5.0"
}

val generateAst = tasks.register("generateAst") {
    description = "Generate AST classes from the ast/*.ast files."

    val exprFile = layout.projectDirectory.file("ast/Expr.ast")
    val stmtFile = layout.projectDirectory.file("ast/Stmt.ast")
    val outputDir = layout.buildDirectory.dir("generated/ast")

    inputs.files(exprFile, stmtFile)
    outputs.dir(outputDir)

    doLast {
        fun defineVisitor(writer: StringBuilder, baseName: String, types: List<String>) {
            writer.appendLine("  interface Visitor<out R> {")

            for (type in types) {
                writer.appendLine("    fun visit$type$baseName(${baseName.lowercase()}: $type): R")
            }

            writer.appendLine("  }")
        }

        fun defineAccept(writer: StringBuilder, baseName: String, type: String) {
            writer.appendLine("  override fun<R> accept(visitor: Visitor<R>): R =")
            writer.appendLine("    visitor.visit$type$baseName(this)")
        }

        fun defineAst(baseName: String, definitions: List<String>) {
            val outputFile: File = outputDir.get().file("$baseName.kt").asFile
            outputFile.parentFile.mkdirs()

            outputFile.writeText(buildString {
                appendLine("sealed interface $baseName {")

                val types = definitions
                    .filter { it.isNotBlank() }
                    .map { definition ->
                        val (name, fields) = definition.split(":", limit = 2).map { it.trim() }

                        val properties: List<String> = fields.split(",")
                            .map { it.trim() }
                            .map { it.split(" ") }
                            .map { (type, field) -> "val $field: $type" }

                        name to properties
                    }

                defineVisitor(writer = this, baseName = baseName, types = types.map { it.first })
                appendLine("fun<R> accept(visitor: Visitor<R>): R")

                for ((name, properties) in types) {
                    appendLine("  data class ${name}(${properties.joinToString(", ")}) : $baseName {")
                    defineAccept(writer = this, baseName = baseName, type = name)
                    appendLine("  }")
                }

                appendLine("}")
            })
        }

        defineAst("Expr", exprFile.asFile.readLines())
        defineAst("Stmt", stmtFile.asFile.readLines())

    }
}

kotlin {
    macosArm64 {
        binaries.executable()
    }

    sourceSets {
        commonMain {
            kotlin.srcDir(generateAst)
        }

        macosArm64Main.dependencies {
            implementation("org.jetbrains.kotlinx:kotlinx-io-core:0.8.0")
        }

        commonTest.dependencies {
            implementation(kotlin("test"))
            implementation("org.jetbrains.kotlinx:kotlinx-io-core:0.8.0")
        }
    }
}
