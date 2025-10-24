package com.aplimoviles.composepractica

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.aplimoviles.composepractica.ui.theme.ComposePracticaTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ComposePracticaTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Tareas(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun Articulo(modifier: Modifier = Modifier) {
    val image = painterResource(R.drawable.cilantro)
    Column {
        Image(
            painter = image,
            contentDescription = "Cilantro",
            modifier = Modifier.fillMaxWidth(),
            contentScale = ContentScale.FillBounds
        )
        Text(
            text = "Tutorial de Jetpack Compose",
            modifier = Modifier.padding(16.dp),
            fontSize = 24.sp
        )
        Text(
            text = "Lorem Ipsum is simply dummy text of the printing and typesetting industry. Lorem Ipsum has been the industry's standard dummy text ever since the 1500s, when an unknown printer took a galley of type and scrambled it to make a type specimen book.",
            modifier = Modifier.padding(horizontal = 16.dp),
            textAlign = TextAlign.Justify
        )
        Text(
            text = "Sed ut perspiciatis unde omnis iste natus error sit voluptatem accusantium doloremque laudantium, totam rem aperiam, eaque ipsa quae ab illo inventore veritatis et quasi architecto beatae vitae dicta sunt explicabo. Nemo enim ipsam voluptatem quia voluptas sit aspernatur aut odit aut fugit, sed quia consequuntur magni dolores eos qui ratione voluptatem sequi nesciunt. Neque porro quisquam est, qui dolorem ipsum quia dolor sit amet, consectetur, adipisci velit, sed quia non numquam eius modi tempora incidunt ut labore et dolore magnam aliquam quaerat voluptatem. Ut enim ad minima veniam, quis nostrum exercitationem ullam corporis suscipit laboriosam, nisi ut aliquid ex ea commodi consequatur? Quis autem vel eum iure reprehenderit qui in ea voluptate velit esse quam nihil molestiae consequatur, vel illum qui dolorem eum fugiat quo voluptas nulla pariatur?",
            modifier = Modifier.padding(16.dp),
            textAlign = TextAlign.Justify
        )
    }
}

@Preview(showBackground = true)
@Composable
fun ArticuloPreview() {
    ComposePracticaTheme {
        Articulo()
    }
}

@Composable
fun Tareas(modifier: Modifier = Modifier) {
    val image = painterResource(R.drawable.task_completed)
    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Image(
            painter = image,
            contentDescription = "Tareas completadas",
            modifier = Modifier,
            contentScale = ContentScale.Inside
        )
        Text(
            text = "All tasks completed",
            modifier = Modifier.padding(top = 24.dp, bottom = 8.dp),
            fontWeight = FontWeight.Bold
        )
        Text(
            text = "Nice work!",
            fontSize = 16.sp
        )
    }
}

@Preview(showBackground = true)
@Composable
fun TareasPreview() {
    ComposePracticaTheme {
        Tareas()
    }
}

@Composable
fun Cuadrante(
    modifier: Modifier = Modifier,
    titulo: String,
    contenido: String,
    colorCuadrante: Color
) {
    Box(
        contentAlignment = Alignment.Center,
        modifier = modifier
            .fillMaxSize()
            .background(colorCuadrante),
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = titulo,
                fontWeight = FontWeight.Bold,
                modifier = modifier.padding(bottom = 16.dp),
                textAlign = TextAlign.Center
            )
            Text(
                text = contenido,
                modifier = modifier,
                textAlign = TextAlign.Justify
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun CuadrantePreview() {
    ComposePracticaTheme {
        Column(modifier = Modifier.fillMaxSize()) {
            Row(Modifier.weight(1f)) {
                Cuadrante(
                    modifier = Modifier,
                    titulo = "Prueba1",
                    contenido = "Esto es una prueba1",
                    Color(0xFFEADDFF)
                )
                Cuadrante(
                    modifier = Modifier,
                    titulo = "Prueba2",
                    contenido = "Esto es una prueba2",
                    Color(0xFFD0BCFF)
                )
            }
            Row(Modifier.weight(1f)) {
                Cuadrante(
                    modifier = Modifier,
                    titulo = "Prueba3",
                    contenido = "Esto es una prueba3",
                    Color(0xFFB69DF8)
                )
                Cuadrante(
                    modifier = Modifier,
                    titulo = "Prueba4",
                    contenido = "Esto es una prueba4",
                    Color(0xFFF6EDFF)
                )
            }
        }
    }
}