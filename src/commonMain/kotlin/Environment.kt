class Environment(enclosing: Environment? = null, values: Map<String, Any> = mutableMapOf()) {

    val enclosing: Environment? = enclosing
    private val values: MutableMap<String, Any?> = values.toMutableMap()

    fun assign(name: Token, value: Any?) {
        if (name.lexeme in values) {
            values[name.lexeme] = value
            return
        }

        if (enclosing != null) {
            enclosing.assign(name, value);
            return;
        }

        throw RuntimeError(token = name, message = "Undefined variable '${name.lexeme}'.")
    }


    fun get(name: Token): Any? {
        if (name.lexeme in values) {
            return values[name.lexeme]
        }

        if (enclosing != null) return enclosing.get(name);

        throw RuntimeError(token = name, message = "Undefined variable '${name.lexeme}'.")
    }

    fun define(name: String, value: Any?) {
        values[name] = value
    }
}