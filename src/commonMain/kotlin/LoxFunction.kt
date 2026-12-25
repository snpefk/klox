class LoxFunction(
    private val declaration: Stmt.Function,
    private val closure: Environment? = null
) : LoxCallable {

    override val arity: Int
        get() = declaration.params.size


    override fun call(
        interpreter: Interpreter,
        arguments: List<Any?>
    ): Any? {
        val environment = Environment(closure)
        for ([i, element] in declaration.params.withIndex()) {
            environment.define(
                name = element.lexeme,
                value = arguments[i]
            )
        }

        try {
            interpreter.executeBlock(declaration.body, environment)
        } catch (returnValue: Return) {
            return returnValue.value
        }

        return null
    }

    override fun toString(): String {
        return "<fn ${declaration.name.lexeme}>"
    }
}