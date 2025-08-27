package com.example.lab6

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            ContadorApp()
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun ContadorApp() {
    var contador by remember { mutableStateOf(0) }
    var totalIncrementos by remember { mutableStateOf(0) }
    var totalDecrementos by remember { mutableStateOf(0) }
    var valorMaximo by remember { mutableStateOf(0) }
    var valorMinimo by remember { mutableStateOf(0) }
    var totalCambios by remember { mutableStateOf(0) }
    var historial by remember { mutableStateOf(listOf<Pair<Int, Boolean>>()) }
    // Pair: valor, true=incremento false=decremento

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.SpaceBetween
    ) {

        // 🔹 Título
        Text(
            text = "Juan Jose Rivas Alvarez",
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold
        )

        // 🔹 Contador
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center,
            modifier = Modifier.fillMaxWidth()
        ) {
            Button(onClick = {
                contador--
                totalDecrementos++
                totalCambios++
                if (totalCambios == 1 || contador < valorMinimo) valorMinimo = contador
                historial = historial + (contador to false)
            }) {
                Text("-", fontSize = 20.sp)
            }

            Text(
                text = contador.toString(),
                fontSize = 36.sp,
                modifier = Modifier.padding(16.dp)
            )

            Button(onClick = {
                contador++
                totalIncrementos++
                totalCambios++
                if (contador > valorMaximo) valorMaximo = contador
                historial = historial + (contador to true)
            }) {
                Text("+", fontSize = 20.sp)
            }
        }

        // Estadísticas
        Column(
            modifier = Modifier.fillMaxWidth(),
            horizontalAlignment = Alignment.Start
        ) {
            Text("Total incrementos: $totalIncrementos")
            Text("Total decrementos: $totalDecrementos")
            Text("Valor máximo: $valorMaximo")
            Text("Valor mínimo: $valorMinimo")
            Text("Total cambios: $totalCambios")
        }

        //  Historial
        Column(modifier = Modifier.fillMaxWidth()) {
            Text("Historial:")
            FlowRow(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp),
                maxItemsInEachRow = 5
            ) {
                historial.forEach { (valor, incremento) ->
                    Box(
                        modifier = Modifier
                            .size(50.dp)
                            .background(
                                if (incremento) Color(0xFF388E3C) else Color(0xFFD32F2F),
                                shape = RoundedCornerShape(8.dp)
                            ),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(valor.toString(), color = Color.White, fontSize = 16.sp)
                    }
                }
            }
        }

        // Botón Reiniciar
        Button(
            onClick = {
                contador = 0
                totalIncrementos = 0
                totalDecrementos = 0
                valorMaximo = 0
                valorMinimo = 0
                totalCambios = 0
                historial = emptyList()
            },
            modifier = Modifier
                .fillMaxWidth()
                .height(50.dp),
            shape = RoundedCornerShape(25.dp),
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF3F51B5))
        ) {
            Text("Reiniciar", color = Color.White)
        }
    }
}