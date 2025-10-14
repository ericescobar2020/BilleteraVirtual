package com.example.billeteravirtual

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import java.text.NumberFormat
import java.util.Locale

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RetiroPage(
    navController: NavController,
    saldo: Double,
    onRetiroExitoso: (Double) -> Unit
) {
    val nf = remember { NumberFormat.getCurrencyInstance(Locale("es", "AR")) }

    var montoTexto by rememberSaveable { mutableStateOf("") }
    var error by remember { mutableStateOf<String?>(null) }

    fun validarYRetirar() {
        val monto = montoTexto.replace(",", ".").toDoubleOrNull()
        when {
            monto == null || monto <= 0.0 -> {
                error = "Ingresa un monto valido"
            }
            monto > saldo -> {
                error = "El monto supera el saldo disponible"
            }
            else -> {
                val nuevoSaldo = saldo - monto
                onRetiroExitoso(nuevoSaldo)
                error = null
                navController.navigate("comprobante/${monto.toFloat()}")
                montoTexto = ""
            }
        }
    }

    Scaffold(
        topBar = { TopAppBar(title = { Text("Billetera Virtual") }) }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .padding(paddingValues)
                .fillMaxSize()
                .padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
            horizontalAlignment = Alignment.Start
        ) {
            Text("Saldo disponible", style = MaterialTheme.typography.titleMedium)
            Text(nf.format(saldo), style = MaterialTheme.typography.displaySmall)

            OutlinedTextField(
                value = montoTexto,
                onValueChange = { montoTexto = it },
                label = { Text("Monto a retirar") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                singleLine = true,
                modifier = Modifier.fillMaxWidth()
            )

            if (error != null) {
                Text(
                    text = error!!,
                    color = MaterialTheme.colorScheme.error,
                    style = MaterialTheme.typography.bodyMedium
                )
            }

            Button(
                onClick = { validarYRetirar() },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Retirar")
            }
        }
    }
}

