
package com.example.cineflow_tickets

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ConfirmationNumber
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.cineflow_tickets.ui.theme.BackgroundColor
import com.example.cineflow_tickets.ui.theme.CardColor
import com.example.cineflow_tickets.ui.theme.PrimaryColor
import com.example.cineflow_tickets.ui.theme.CineFlow_TicketsTheme

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            CineFlow_TicketsTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = BackgroundColor
                ) {
                    PantallaPrincipal()
                }
            }
        }
    }
}

data class Pelicula(
    val titulo: String,
    val imagen: Int
)

@Composable
fun PantallaPrincipal() {

    var nombrePelicula by rememberSaveable {
        mutableStateOf("")
    }

    val context = LocalContext.current
    val errorEmpty = stringResource(R.string.err_empty)
    val btnBook = stringResource(R.string.btn_book)

    val peliculas = listOf(
        Pelicula(
            stringResource(R.string.titulo_Avengers_EndGame),
            R.drawable.ic_poster_avengers_endgame
        ),
        Pelicula(
            stringResource(R.string.titulo_club_lucha),
            R.drawable.ic_poster_club_lucha
        ),
        Pelicula(
            stringResource(R.string.titulo_ice_age),
            R.drawable.ic_poster_ice_age
        )
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(BackgroundColor)
            .systemBarsPadding()
            .padding(16.dp)
    ) {

        Text(
            text = stringResource(R.string.main_title),
            style = MaterialTheme.typography.headlineLarge,
            color = Color.White
        )

        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = nombrePelicula,
            onValueChange = {
                nombrePelicula = it
            },
            label = {
                Text(
                    stringResource(R.string.search_label)
                )
            },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true,
            colors = OutlinedTextFieldDefaults.colors(
                focusedTextColor = Color.White,
                unfocusedTextColor = Color.White,
                focusedBorderColor = PrimaryColor,
                unfocusedBorderColor = Color.Gray,
                focusedLabelColor = PrimaryColor,
                unfocusedLabelColor = Color.LightGray,
                cursorColor = PrimaryColor
            )
        )

        Spacer(modifier = Modifier.height(16.dp))

        LazyVerticalGrid(
            columns = GridCells.Adaptive(150.dp),
            horizontalArrangement =
                Arrangement.spacedBy(8.dp),
            verticalArrangement =
                Arrangement.spacedBy(8.dp)
        ) {

            items(peliculas) { pelicula ->

                ElevatedCard(
                    colors = CardDefaults.elevatedCardColors(
                        containerColor = CardColor
                    ),
                    modifier = Modifier.fillMaxWidth()
                ) {

                    Column(
                        modifier = Modifier.padding(8.dp)
                    ) {

                        Image(
                            painter = painterResource(
                                pelicula.imagen
                            ),
                            contentDescription = pelicula.titulo,
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(200.dp),
                            contentScale = ContentScale.Crop
                        )

                        Spacer(
                            modifier = Modifier.height(8.dp)
                        )

                        Text(
                            text = pelicula.titulo,
                            color = Color.White
                        )

                        Spacer(
                            modifier = Modifier.height(8.dp)
                        )

                        OutlinedButton(
                            onClick = {

                                if (nombrePelicula.isBlank()) {

                                    Toast.makeText(
                                        context,
                                        errorEmpty,
                                        Toast.LENGTH_SHORT
                                    ).show()

                                } else {

                                    val intent = Intent(
                                        context,
                                        DetailActivity::class.java
                                    )

                                    intent.putExtra(
                                        "titulo_pelicula",
                                        pelicula.titulo
                                    )

                                    context.startActivity(intent)
                                }
                            },
                            modifier = Modifier.fillMaxWidth(),
                            contentPadding = PaddingValues(
                                horizontal = 4.dp,
                                vertical = 8.dp
                            ),
                            colors = ButtonDefaults.outlinedButtonColors(
                                contentColor = PrimaryColor
                            )
                        ) {

                            Icon(
                                imageVector =
                                    Icons.Default.ConfirmationNumber,
                                contentDescription = null,
                                modifier = Modifier.size(18.dp)
                            )

                            Spacer(
                                modifier = Modifier.width(4.dp)
                            )

                            Text(
                                text = btnBook,
                                style = MaterialTheme.typography.labelSmall
                            )
                        }
                    }
                }
            }
        }
    }
}

@Preview(
    showBackground = true,
    showSystemUi = true
)
@Composable
fun PreviewPantallaPrincipal() {

    CineFlow_TicketsTheme {
        PantallaPrincipal()
    }
}
