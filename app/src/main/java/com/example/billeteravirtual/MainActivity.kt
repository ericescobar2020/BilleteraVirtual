
package com.example.billeteravirtual

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.billeteravirtual.ui.theme.BilleteraVirtualTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            BilleteraVirtualTheme {
                val navController = rememberNavController()


                var saldo by rememberSaveable { mutableStateOf(100000.00) }

                NavHost(navController = navController, startDestination = "retiro") {

                    composable(route = "retiro") {
                        RetiroPage(
                            navController = navController,
                            saldo = saldo,
                            onRetiroExitoso = { nuevoSaldo ->
                                saldo = nuevoSaldo
                            }
                        )
                    }

                    composable(
                        route = "comprobante/{monto}",
                        arguments = listOf(navArgument("monto") { type = NavType.FloatType })
                    ) { backStackEntry ->
                        val monto = backStackEntry.arguments?.getFloat("monto")?.toDouble() ?: 0.0
                        ComprobantePage(
                            navController = navController,
                            montoRetirado = monto,
                            saldoActual = saldo
                        )
                    }
                }
            }
        }
    }
}
