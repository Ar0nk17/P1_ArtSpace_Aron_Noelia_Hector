
package com.example.p1_artspace_aron_noelia_hector

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        enableEdgeToEdge()
        super.onCreate(savedInstanceState)

        setContent {
            GaleriaApp()
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun GaleriaApp() {

    var posicion by remember { mutableStateOf(0) }

    // Lista de imagenes
    val imagenes = listOf(
        R.drawable.animal1,
        R.drawable.animal2,
        R.drawable.animal3,
        R.drawable.animal4,
        R.drawable.animal5,
        R.drawable.animal6
    )

    // Titulos de las imagenes
    val titulos = listOf(
        "Rana",
        "Leopardo",
        "Ardilla",
        "Pollo",
        "Cerda",
        "Perezoso"
    )

    // Anos de las imagenes
    val anios = listOf(
        2020,
        2021,
        2022,
        2023,
        2024,
        2025
    )

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = {
                    Text(
                        text = "Galeria Zoológico",
                        fontWeight = FontWeight.Bold,
                        fontSize = 35.sp
                    )
                },
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer
                )
            )
        }
    ) { innerPadding ->

        Surface(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            color = MaterialTheme.colorScheme.background
        ) {

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(16.dp)
                    .verticalScroll(rememberScrollState()),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {

                // Imagen actual
                Image(
                    painter = painterResource(
                        id = imagenes[posicion]
                    ),
                    contentDescription = titulos[posicion],
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(300.dp),
                    contentScale = ContentScale.Fit
                )

                Spacer(modifier = Modifier.height(16.dp))

                // Titulo y ano
                Text(
                    text = "${titulos[posicion]} (${anios[posicion]})",
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold
                )

                Spacer(modifier = Modifier.height(8.dp))

                // Contador
                Text(
                    text = "Imagen ${posicion + 1} de ${imagenes.size}",
                    style = MaterialTheme.typography.bodyLarge
                )

                Spacer(modifier = Modifier.height(24.dp))

                // Los cuatro botones en una sola fila
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(4.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {

                    // Boton Primera
                    Button(
                        onClick = {
                            posicion = 0
                        },
                        modifier = Modifier.weight(1f)
                    ) {
                        Text(
                            text = "Primera",
                            fontSize = 10.sp
                        )
                    }

                    // Boton Anterior
                    Button(
                        onClick = {
                            posicion =
                                (posicion - 1 + imagenes.size) % imagenes.size
                        },
                        modifier = Modifier.weight(1f)
                    ) {
                        Text(
                            text = "Anterior",
                            fontSize = 10.sp
                        )
                    }

                    // Boton Siguiente
                    Button(
                        onClick = {
                            posicion =
                                (posicion + 1) % imagenes.size
                        },
                        modifier = Modifier.weight(1f)
                    ) {

                    R.drawable.animal1
                    }

                    // Boton Ultima
                    Button(
                        onClick = {
                            posicion = imagenes.size - 1
                        },
                        modifier = Modifier.weight(1f)
                    ) {
                        Text(
                            text = "Ultima",
                            fontSize = 10.sp
                        )
                    }
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun GaleriaPreview() {
    GaleriaApp()
}
