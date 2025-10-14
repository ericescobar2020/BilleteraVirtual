package com.example.billeteravirtual

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import java.text.NumberFormat
import java.util.Locale

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ComprobantePage(
    navController: NavController,
    montoRetirado: Double,
    saldoActual: Double
) {
    val nf = NumberFormat.getCurrencyInstance(Locale("es", "AR"))

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Comprobante") }
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .padding(paddingValues)
                .fillMaxSize()
                .padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
            horizontalAlignment = Alignment.Start
        ) {
            Text("Retiro exitoso", style = MaterialTheme.typography.headlineSmall)
            Text("Monto retirado: ${nf.format(montoRetirado)}", style = MaterialTheme.typography.titleMedium)
            Text("Saldo restante: ${nf.format(saldoActual)}", style = MaterialTheme.typography.titleMedium)

            Spacer(Modifier.height(24.dp))
            Button(onClick = { navController.popBackStack() }) {
                Text("Volver")
            }
        }
    }
}
