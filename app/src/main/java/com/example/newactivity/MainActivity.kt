package com.example.newactivity

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Share
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.newactivity.ui.theme.NewActivityTheme

// Lottie Compose
import com.airbnb.lottie.compose.*

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            NewActivityTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Column(
                        modifier = Modifier
                            .padding(innerPadding)
                            .fillMaxSize()
                    ) {
                        // Paso 4: Animación Lottie (loop infinito)
                        LottieHeader()

                        // Paso 3: Tarjeta tipo CardView (Compose Card)
                        ProductCard()
                    }
                }
            }
        }
    }
}

@Composable
fun ProductCard() {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        elevation = CardDefaults.cardElevation(8.dp),
        shape = MaterialTheme.shapes.medium
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Icono/imagen del producto (usa el launcher por defecto)
            Icon(
                painter = painterResource(id = R.drawable.ic_launcher_foreground),
                contentDescription = "Producto",
                tint = Color.Unspecified,
                modifier = Modifier.size(64.dp)
            )

            Spacer(modifier = Modifier.width(12.dp))

            Column(
                modifier = Modifier.weight(1f)
            ) {
                Text("Audífonos Pro", style = MaterialTheme.typography.titleMedium)
                Text("Cancelación de ruido", style = MaterialTheme.typography.bodyMedium, color = Color.Gray)
            }

            // Botones de acción
            IconButton(onClick = { /* TODO: Favorito */ }) {
                Icon(Icons.Outlined.FavoriteBorder, contentDescription = "Favorito")
            }
            IconButton(onClick = { /* TODO: Compartir */ }) {
                Icon(Icons.Filled.Share, contentDescription = "Compartir")
            }
        }
    }
}

@Composable
fun LottieHeader() {
    // Asegúrate de tener app/src/main/assets/success.json
    val composition by rememberLottieComposition(
        LottieCompositionSpec.Asset("success.json")
    )
    val progress by animateLottieCompositionAsState(
        composition = composition,
        iterations = LottieConstants.IterateForever // loop infinito
    )

    LottieAnimation(
        composition = composition,
        progress = { progress },
        modifier = Modifier
            .fillMaxWidth()
            .height(200.dp)
            .padding(16.dp)
    )
}

@Preview(showBackground = true)
@Composable
fun PreviewAll() {
    NewActivityTheme {
        Column {
            LottieHeader()
            ProductCard()
        }
    }
}
