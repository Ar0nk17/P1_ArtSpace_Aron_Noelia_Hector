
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
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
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
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.graphics.vector.PathNode
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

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
                        text = "Galeria de fotos",
                        fontWeight = FontWeight.Bold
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

                Column (
                    modifier = Modifier
                        .fillMaxSize(),
                    horizontalAlignment = Alignment.Start,) {
                    Row () {
                        Text(
                            text = "Colección 01",
                            style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.primary

                        )

                        HorizontalDivider(
                            modifier = Modifier.padding(vertical = 12.dp, horizontal = 10.dp),
                            thickness = 3.dp,
                            color = MaterialTheme.colorScheme.primary

                        )
                    }
                    Text(
                        text = "Colección Animales",
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.SemiBold
                    )
                }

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

                // Titulo y año
                Column (
                    modifier = Modifier
                        .fillMaxSize(),
                    horizontalAlignment = Alignment.Start,) {
                    Text(
                        text = "${titulos[posicion]}",
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = "${anios[posicion]}",
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.SemiBold,
                        color = MaterialTheme.colorScheme.primary
                    )
                }


                Spacer(modifier = Modifier.height(8.dp))

                // Contador
                Text(
                    text = "${posicion + 1}/${imagenes.size}",
                    style = MaterialTheme.typography.bodyLarge
                )

                Spacer(modifier = Modifier.height(24.dp))

                // Primera y Anterior
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),

                ) {
                    Button(
                        onClick = {
                            posicion = 0
                        },
                    ) {
                        Image(painter = painterResource(R.drawable.doble_flecha),
                            contentDescription = "Flecha",
                            modifier = Modifier.size(30.dp).rotate(180.0f)
                        )
                        Text("")

                    }
                    Button(
                        onClick = {
                            posicion =
                                (posicion - 1 + imagenes.size) % imagenes.size
                        },
                    ) {
                        Image(painter = painterResource(R.drawable.flecha),
                            contentDescription = "Flecha",
                            modifier = Modifier.size(30.dp).rotate(180.0f)
                        )
                        Text("")
                    }
                    Button(
                        onClick = {
                            posicion =
                                (posicion + 1) % imagenes.size
                        },
                    ) {
                        Image(painter = painterResource(R.drawable.flecha),
                            contentDescription = "Flecha",
                            modifier = Modifier.size(30.dp)
                        )
                        Text("")
                    }
                    Button(
                        onClick = {
                            posicion = imagenes.size - 1
                        },
                    ) {
                        Image(painter = painterResource(R.drawable.doble_flecha),
                            contentDescription = "Flecha",
                            modifier = Modifier.size(30.dp)
                        )
                        Text("")
                    }
                }

                Spacer(modifier = Modifier.height(8.dp))

                // Siguiente y Ultima
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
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

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    GaleriaApp()
}
