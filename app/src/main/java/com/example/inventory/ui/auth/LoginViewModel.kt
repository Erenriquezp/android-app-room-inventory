package com.example.inventory.ui.auth

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.inventory.data.User
import com.example.inventory.data.UserRepository
import kotlinx.coroutines.launch
import java.security.MessageDigest

class LoginViewModel(private val userRepository: UserRepository) : ViewModel() {

    // Estado para los campos de texto
    var username by mutableStateOf("")
    var password by mutableStateOf("")

    fun updateUsername(input: String) { username = input }
    fun updatePassword(input: String) { password = input }

    // Función para guardar en la BD
    fun saveUser() {
        if (username.isNotBlank() && password.isNotBlank()) {
            // Encriptamos la contraseña antes de crear el objeto User
            val hashedPassword = hashPassword(password)

            viewModelScope.launch {
                // Guardamos el usuario con la contraseña YA encriptada
                userRepository.insertUser(User(username, hashedPassword))
            }
        }
    }
    // Función auxiliar para encriptar
    private fun hashPassword(password: String): String {
        val bytes = password.toByteArray()
        val md = MessageDigest.getInstance("SHA-256")
        val digest = md.digest(bytes)
        return digest.fold("") { str, it -> str + "%02x".format(it) }
    }
}