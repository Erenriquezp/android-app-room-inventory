package com.example.inventory.ui.auth

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.inventory.R
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.inventory.ui.AppViewModelProvider

// Definir la paleta de colores para el tema oscuro.
val PurplePrimary = Color(0xFFD0BCFF) // Color de acento lila.
val DarkBackground = Color(0xFF121212) // Fondo principal muy oscuro.
val CardDark = Color(0xFF1E1E1E)       // Fondo de la tarjeta, un poco más claro.
val LightTextColor = Color(0xFFF5F5F5)  // Color para texto principal, casi blanco.
val GrayTextColor = Color.Gray         // Color para texto secundario y placeholders.

@Composable
fun LoginScreen(
    onLoginSuccess: () -> Unit, // Adaptado para la navegación del Inventory
    modifier: Modifier = Modifier,
    viewModel: LoginViewModel = viewModel(factory = AppViewModelProvider.Factory)

) {
    var username by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(DarkBackground) // Fondo general oscuro.
            .padding(16.dp),
        contentAlignment = Alignment.Center
    ) {
        // Tarjeta con un fondo oscuro para crear jerarquía.
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .wrapContentHeight(),
            shape = RoundedCornerShape(24.dp),
            colors = CardDefaults.cardColors(
                containerColor = CardDark // Usamos el gris oscuro para la tarjeta.
            ),
            elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
        ) {
            Column(
                modifier = Modifier
                    .padding(32.dp)
                    .fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                // Logo en blanco para que contraste con el fondo oscuro
                Image(
                    painter = painterResource(id = R.drawable.logo_grupo), // Asegúrate de tener este logo en drawable
                    contentDescription = "Logo Grupo",
                    modifier = Modifier
                        .size(120.dp)
                        .padding(bottom = 16.dp),
                    colorFilter = ColorFilter.tint(Color.White) // Pinta el logo de blanco
                )

                // Título con color claro
                Text(
                    text = "Ingreso al Inventario",
                    style = MaterialTheme.typography.headlineSmall.copy(
                        fontWeight = FontWeight.Bold,
                        color = LightTextColor
                    )
                )

                Spacer(modifier = Modifier.height(32.dp))

                // Input Usuario (Estilo minimalista)
                TextField(
                    value = viewModel.username, // <--- CAMBIO
                    onValueChange = { viewModel.updateUsername(it) },
                    label = { Text("Usuario") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth(),
                    colors = TextFieldDefaults.colors(
                        focusedTextColor = LightTextColor,
                        unfocusedTextColor = LightTextColor,
                        focusedContainerColor = Color.Transparent,
                        unfocusedContainerColor = Color.Transparent,
                        focusedIndicatorColor = PurplePrimary, // Línea de foco lila
                        unfocusedIndicatorColor = GrayTextColor, // Línea normal gris
                        focusedLabelColor = PurplePrimary,
                        unfocusedLabelColor = GrayTextColor,
                        cursorColor = PurplePrimary
                    )
                )

                Spacer(modifier = Modifier.height(16.dp))

                // Input Contraseña
                TextField(
                    value = viewModel.password, // <--- CAMBIO
                    onValueChange = { viewModel.updatePassword(it) }, // <--- CAMBIO
                    label = { Text("Contraseña") },
                    singleLine = true,
                    visualTransformation = PasswordVisualTransformation(),
                    modifier = Modifier.fillMaxWidth(),
                    colors = TextFieldDefaults.colors(
                        focusedTextColor = LightTextColor,
                        unfocusedTextColor = LightTextColor,
                        focusedContainerColor = Color.Transparent,
                        unfocusedContainerColor = Color.Transparent,
                        focusedIndicatorColor = PurplePrimary,
                        unfocusedIndicatorColor = GrayTextColor,
                        focusedLabelColor = PurplePrimary,
                        unfocusedLabelColor = GrayTextColor,
                        cursorColor = PurplePrimary
                    )
                )

                Spacer(modifier = Modifier.height(32.dp))

                // Botón
                Button(
                    onClick = {
                        if (viewModel.username.isNotEmpty()) {
                            // 1. Guardamos en la BD
                            viewModel.saveUser()
                            // 2. Navegamos
                            onLoginSuccess()
                        }
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(56.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = PurplePrimary,
                        contentColor = DarkBackground // Texto oscuro en el botón
                    ),
                    shape = RoundedCornerShape(16.dp)
                ) {
                    Text(
                        text = "INGRESAR",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }
    }
}