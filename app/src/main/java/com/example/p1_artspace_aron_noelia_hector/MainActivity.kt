
package com.example.p1_artspace_aron_noelia_hector
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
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
import androidx.compose.material3.LinearProgressIndicator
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
import com.example.p1_artspace_aron_noelia_hector.ui.theme.P1_ArtSpace_Aron_Noelia_HectorTheme
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.graphics.vector.PathNode
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontFamily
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

    val marcos = listOf(
        R.drawable.marco1,
        R.drawable.marco2,
        R.drawable.marco3,
        R.drawable.marco4,
        R.drawable.marco5,
        R.drawable.marco6
    )

    val fondos = listOf(
        R.drawable.fondo1,
        R.drawable.fondo2,
        R.drawable.fondo3,
        R.drawable.fondo4,
        R.drawable.fondo5,
        R.drawable.fondo6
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

    P1_ArtSpace_Aron_Noelia_HectorTheme {
        Scaffold(
            topBar = {
                CenterAlignedTopAppBar(
                    title = {
                        Text(
                            text = "Galería Noelia Héctor Arón",
                            fontWeight = FontWeight.Bold,
                            fontSize = 30.sp,
                            fontFamily = FontFamily.Cursive,
                            color = MaterialTheme.colorScheme.onPrimary
                        )
                    },
                    colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
                        containerColor = MaterialTheme.colorScheme.primary,
                        titleContentColor = MaterialTheme.colorScheme.onPrimary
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
                Box(
                    modifier = Modifier.fillMaxSize()
                ) {
                    // Fondo ocupando todo el espacio en blanco de la pantalla sin afectar a otros elementos
                    Image(
                        painter = painterResource(
                            id = fondos[posicion % fondos.size]
                        ),
                        contentDescription = null,
                        modifier = Modifier.fillMaxSize(),
                        contentScale = ContentScale.Crop
                    )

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
                            fontWeight = FontWeight.SemiBold,
                            color = MaterialTheme.colorScheme.onPrimary
                        )
                    }

                    Spacer(modifier = Modifier.height(16.dp))

                    // Imagen actual y marco superpuestos
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(440.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        // Imagen del animal (cuadrada: 300x300 dp)
                        Image(
                            painter = painterResource(
                                id = imagenes[posicion]
                            ),
                            contentDescription = titulos[posicion],
                            modifier = Modifier.size(300.dp),
                            contentScale = ContentScale.Crop
                        )
                        // Marco (cuadrado y un poco más grande: 430x430 dp)
                        Image(
                            painter = painterResource(
                                id = marcos[posicion % marcos.size]
                            ),
                            contentDescription = titulos[posicion],
                            modifier = Modifier.size(430.dp),
                            contentScale = ContentScale.Crop
                        )
                    }

                Spacer(modifier = Modifier.height(16.dp))

                // Titulo y año
                Column (
                    modifier = Modifier
                        .fillMaxSize(),
                    horizontalAlignment = Alignment.CenterHorizontally,) {
                    Text(
                        text = "${titulos[posicion]}",
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onPrimary,
                        fontSize = 40.sp
                    )
                    Text(
                        text = "${anios[posicion]}",
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.SemiBold,
                        color = MaterialTheme.colorScheme.primary,
                        fontSize = 25.sp
                    )
                }


                Spacer(modifier = Modifier.height(8.dp))

                // Contador
                Text(
                    text = "${posicion + 1}/${imagenes.size}",
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.onPrimary,
                    fontSize = 20.sp
                )

                Spacer(modifier = Modifier.height(16.dp))

                // Barra de progreso (indica la posición en el carrete: 1/6, 2/6, etc.)
                LinearProgressIndicator(
                    progress = { (posicion + 1f) / imagenes.size },
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 32.dp)
                )

                Spacer(modifier = Modifier.height(24.dp))

                // Primera y Anterior
                Row(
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
    }
}

@Preview(showBackground = true)
@Composable
fun GaleriaPreview() {
    GaleriaApp()
}