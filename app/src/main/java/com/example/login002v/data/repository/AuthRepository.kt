package com.example.login002v.data.repository

class AuthRepository {

    // base de datos temporal de usuarios
    // Se borra cuando la app se cierra por completo
    private val userDatabase = mutableMapOf(
        "admin" to "123",
        "alumno@duocuc.cl" to "123"
    )

    // Revisa si el usuario y la clave están en nuestra lista
    fun login(username: String, pass: String): Boolean {
        // Compara el usuario en minúsculas por si acaso
        return userDatabase[username.lowercase()] == pass
    }

    // nuevo usuario a la lista
    fun register(username: String, pass: String): Boolean {
        // vemos si el nombre ya está ocupado
        if (userDatabase.containsKey(username.lowercase())) {
            return false // el usuario ya existe
        }

        // Si no existe lo agregamos
        userDatabase[username.lowercase()] = pass
        return true // exito
    }
}