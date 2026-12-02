
package com.example.cineflow_tickets

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.cineflow_tickets.ui.theme.CineFlow_TicketsTheme
import com.example.cineflow_tickets.ui.theme.PrimaryColor
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class DetailActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val tituloPelicula =
            intent.getStringExtra("titulo_pelicula") ?: ""

        setContent {
            CineFlow_TicketsTheme {
                PantallaDetalle(tituloPelicula)
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PantallaDetalle(tituloPelicula: String) {

    val context = LocalContext.current

    var mostrarPicker by remember {
        mutableStateOf(false)
    }

    var fechaSeleccionada by rememberSaveable {
        mutableStateOf("")
    }

    val datePickerState = rememberDatePickerState()

    Box(
        modifier = Modifier
            .fillMaxSize()
            .systemBarsPadding(),
        contentAlignment = Alignment.Center
    ) {

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {

            Text(
                text = tituloPelicula,
                style = MaterialTheme.typography.headlineMedium,
                textAlign = TextAlign.Center
            )

            Spacer(
                modifier = Modifier.height(24.dp)
            )

            Button(
                onClick = {
                    mostrarPicker = true
                },
                colors = ButtonDefaults.buttonColors(
                    containerColor = PrimaryColor,
                    contentColor = Color.White
                )
            ) {
                Text(
                    text = stringResource(R.string.dialog_title)
                )
            }

            Spacer(
                modifier = Modifier.height(16.dp)
            )

            Text(
                text = fechaSeleccionada,
                fontSize = 18.sp
            )

            Spacer(
                modifier = Modifier.height(24.dp)
            )

            TextButton(
                onClick = {

                    val busqueda =
                        Uri.encode("trailer $tituloPelicula")

                    val url =
                        "https://www.youtube.com/results?search_query=$busqueda"

                    val intent = Intent(
                        Intent.ACTION_VIEW,
                        Uri.parse(url)
                    )

                    try {
                        context.startActivity(intent)
                    } catch (e: android.content.ActivityNotFoundException) {
                        android.widget.Toast.makeText(
                            context,
                            "No hay una aplicación para abrir el tráiler",
                            android.widget.Toast.LENGTH_SHORT
                        ).show()
                    }
                }
            ) {
                Text(
                    text = stringResource(R.string.btn_trailer),
                    color = PrimaryColor
                )
            }
        }
    }

    if (mostrarPicker) {

        DatePickerDialog(
            onDismissRequest = {
                mostrarPicker = false
            },
            confirmButton = {

                TextButton(
                    onClick = {

                        datePickerState.selectedDateMillis?.let {
                            val formato = SimpleDateFormat(
                                "dd/MM/yyyy",
                                Locale.getDefault()
                            )

                            formato.timeZone =
                                java.util.TimeZone.getTimeZone("UTC")

                            fechaSeleccionada =
                                formato.format(Date(it))
                        }

                        mostrarPicker = false
                    }
                ) {
                    Text("Aceptar")
                }
            },
            dismissButton = {

                TextButton(
                    onClick = {
                        mostrarPicker = false
                    }
                ) {
                    Text("Cancelar")
                }
            }
        ) {

            DatePicker(
                state = datePickerState
            )
        }
    }
}
