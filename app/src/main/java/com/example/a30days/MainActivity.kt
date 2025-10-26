package com.example.a30days

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.annotation.StringRes
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.a30days.Data.RepoActi
import com.example.a30days.model.Day
import com.example.a30days.ui.theme._30daysTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            _30daysTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    init()


                }


            }
        }
    }
}


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun init(){
    // Scaffold provee la estructura base de Material Design (barra superior, etc.)
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("30 dias para bajar la presión") },

            )
        }
    )
    { innerPadding ->

        LazyColumn(
            modifier = Modifier.padding(innerPadding)) {
            items(RepoActi.info) { actividad ->
                CardActividad(actividad)
            }

        }
    }
}

@Composable
fun CardActividad(actividad: Day){
    var isExpanded by remember { mutableStateOf(false) }
    Card(
        shape = RoundedCornerShape(16.dp),
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            // Este es el color verde claro de fondo de la tarjeta
            containerColor = Color(0xFFF0F4F0)
        )
    ) {
        // Una Columna para organizar los elementos verticalmente
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp) // Padding interno para la tarjeta
        ) {
            Text(
                text = "Día "+actividad.numerodia,
                style = MaterialTheme.typography.labelLarge,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = stringResource(actividad.actividad),
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(top = 4.dp)
            )

            Spacer(modifier = Modifier.height(12.dp)) // Espacio

            Image(
                painter = painterResource(id = actividad.imagen),
                contentDescription = "", // Texto para accesibilidad
                modifier = Modifier
                    .fillMaxWidth()
                    .height(180.dp) // Damos una altura fija a la imagen
                    .clip(RoundedCornerShape(12.dp)) // Redondea las esquinas de la imagen
                     .clickable() {
                isExpanded=!isExpanded
            },
                contentScale = ContentScale.Crop

            )

            Spacer(modifier = Modifier.height(12.dp))


            if (isExpanded) {
                Text(
                    text = stringResource(actividad.descripcion),
                    style = MaterialTheme.typography.bodyMedium,
                    color = Color.DarkGray,
                    lineHeight = 20.sp
                )
            } else {
                Text(
                    text = "Ver más...",
                    fontSize = 14.sp,
                    color = Color(0xFF888888),
                    modifier = Modifier.padding(top = 4.dp)
                )
            }
        }
    }
}






@Preview
@Composable
private fun vista(){
    _30daysTheme (darkTheme= false){
        init()

    }
}
