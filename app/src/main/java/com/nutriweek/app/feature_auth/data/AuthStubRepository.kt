package com.nutriweek.app.feature_auth.data

/**
 * Repositorio en memoria para simular autenticación/registro/recuperación.
 * NO persiste; es solo para cumplir el requerimiento sin backend.
 */
class AuthStubRepository {

    private val users = mutableMapOf<String, String>() // email -> password

    init {
        // Usuario de ejemplo
        users["demo@nutriweek.cl"] = "demo123"
    }

    fun isValidEmail(email: String): Boolean {
        // Regex simple para demo
        val regex = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$".toRegex()
        return email.matches(regex)
    }

    fun login(email: String, password: String): Result<Unit> {
        if (!isValidEmail(email)) return Result.failure(IllegalArgumentException("Email inválido"))
        val stored = users[email] ?: return Result.failure(IllegalStateException("Usuario no existe"))
        return if (stored == password) Result.success(Unit)
        else Result.failure(IllegalArgumentException("Contraseña incorrecta"))
    }

    fun register(name: String, email: String, password: String): Result<Unit> {
        if (name.isBlank()) return Result.failure(IllegalArgumentException("Nombre requerido"))
        if (!isValidEmail(email)) return Result.failure(IllegalArgumentException("Email inválido"))
        if (password.length < 6) return Result.failure(IllegalArgumentException("Contraseña mínima 6 caracteres"))
        if (users.containsKey(email)) return Result.failure(IllegalStateException("Ya existe una cuenta con este email"))
        users[email] = password
        return Result.success(Unit)
    }

    fun recover(email: String): Result<Unit> {
        if (!isValidEmail(email)) return Result.failure(IllegalArgumentException("Email inválido"))
        if (!users.containsKey(email)) return Result.failure(IllegalStateException("No existe una cuenta con este email"))
        // Simulación: “envío” exitoso
        return Result.success(Unit)
    }
}


