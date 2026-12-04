package com.example.practicacompose

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = Color(0xFFF5F7FB)
                ) {
                    PantallaPerfil()
                }
            }
        }
    }
}

@Composable
fun PantallaPerfil() {
    var comentario by remember { mutableStateOf("") }
    var likes by remember { mutableStateOf(0) }

    val intereses = listOf(
        "Desarrollo de software" to "Aplicaciones y buenas prácticas de programación",
        "Inteligencia artificial" to "Modelos, automatización y soluciones inteligentes",
        "Bases de datos" to "Diseño, consultas y administración de información",
        "Redes" to "Conectividad e infraestructura",
        "Ciberseguridad" to "Protección de sistemas y datos",
        "Desarrollo móvil" to "Interfaces Android con Kotlin",
        "Cloud y DevOps" to "Despliegue, integración y operación",
        "Experiencia de usuario" to "Diseño de interfaces claras y accesibles"
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF5F7FB))
            .padding(horizontal = 20.dp, vertical = 16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "MI PERFIL",
            color = Color(0xFF64748B),
            fontSize = 12.sp,
            fontWeight = FontWeight.Bold,
            letterSpacing = 2.sp
        )
        Spacer(Modifier.height(14.dp))

        Box(contentAlignment = Alignment.Center) {
            Image(
                painter = painterResource(R.drawable.avatar),
                contentDescription = "Imagen ilustrativa de perfil",
                modifier = Modifier
                    .size(112.dp)
                    .clip(CircleShape)
            )
        }

        Spacer(Modifier.height(12.dp))
        Text(
            text = "Estudiante de Ingeniería",
            fontSize = 23.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF172B4D)
        )
        Text(
            text = "Aprendiendo Kotlin y Jetpack Compose",
            fontSize = 14.sp,
            color = Color(0xFF64748B)
        )

        Spacer(Modifier.height(18.dp))
        OutlinedTextField(
            value = comentario,
            onValueChange = { comentario = it },
            modifier = Modifier.fillMaxWidth(),
            label = { Text("¿Qué estás aprendiendo?") },
            placeholder = { Text("Escribe un comentario o estado") },
            minLines = 2,
            shape = RoundedCornerShape(14.dp)
        )
        if (comentario.isNotBlank()) {
            Text(
                text = "Estado: $comentario",
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 8.dp),
                color = Color(0xFF475569),
                fontSize = 13.sp
            )
        }

        Spacer(Modifier.height(12.dp))
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Button(
                onClick = { likes++ },
                modifier = Modifier.weight(1f),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF2563EB))
            ) {
                Text("Me gusta  •  $likes")
            }
            TextButton(onClick = { likes = 0 }) {
                Text("Reiniciar")
            }
        }

        Spacer(Modifier.height(12.dp))
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "Mis intereses",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF172B4D)
            )
            Spacer(Modifier.weight(1f))
            Text("${intereses.size} temas", color = Color(0xFF64748B), fontSize = 12.sp)
        }
        Spacer(Modifier.height(6.dp))

        LazyColumn(
            modifier = Modifier.fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(intereses) { (titulo, descripcion) ->
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(14.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                ) {
                    Column(modifier = Modifier.padding(14.dp)) {
                        Text(titulo, fontWeight = FontWeight.SemiBold, color = Color(0xFF1E3A5F))
                        Spacer(Modifier.height(3.dp))
                        Text(descripcion, fontSize = 13.sp, color = Color(0xFF64748B))
                    }
                }
            }
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun PantallaPerfilPreview() {
    MaterialTheme {
        PantallaPerfil()
    }
}
