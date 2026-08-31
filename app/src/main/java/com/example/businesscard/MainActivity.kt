package com.example.businesscard

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material.icons.filled.Share
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.businesscard.ui.theme.BusinessCardTheme

// ---------- CAMBIA ESTOS DATOS POR LOS TUYOS ----------
private const val NOMBRE = "demian"
private const val PUESTO = "Estudiante de Ing. de Sistemas- UNMSM"
private const val TELEFONO = "+51 936770249"
private const val REDES = "@demian"
private const val CORREO = "demian.ninamango@unmsm.edu.pe"
// ------------------------------------------------------

// Paleta de la tarjeta
private val AzulOscuro = Color(0xFF073042)
private val VerdeAcento = Color(0xFF3DDC84)
private val FondoClaro = Color(0xFFD2E8D4)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            BusinessCardTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = FondoClaro
                ) {
                    TarjetaDePresentacion()
                }
            }
        }
    }
}

@Composable
fun TarjetaDePresentacion(modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Spacer con weight: reparte el espacio SOBRANTE.
        // Uno arriba y otro abajo centran el bloque de datos personales
        // sin usar valores fijos en dp.
        Spacer(modifier = Modifier.weight(1f))

        DatosPersonales()

        Spacer(modifier = Modifier.weight(1f))

        DatosDeContacto()
    }
}

@Composable
fun DatosPersonales(modifier: Modifier = Modifier) {
    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Image(
            painter = painterResource(R.drawable.android_logo),
            contentDescription = null,
            modifier = Modifier
                .size(120.dp)          // 1º define el tamaño
                .background(AzulOscuro) // 2º pinta el fondo de esos 120.dp
                .padding(16.dp)         // 3º separa el logo del borde del fondo
        )
        Spacer(modifier = Modifier.height(8.dp))
        Text(
            text = NOMBRE,
            fontSize = 36.sp,
            fontWeight = FontWeight.Light,
            color = AzulOscuro
        )
        Text(
            text = PUESTO,
            fontSize = 16.sp,
            fontWeight = FontWeight.Bold,
            color = VerdeAcento
        )
    }
}

@Composable
fun DatosDeContacto(modifier: Modifier = Modifier) {
    Column(modifier = modifier.padding(bottom = 24.dp)) {
        // El mismo composable llamado 3 veces con datos distintos,
        // en lugar de repetir el bloque Row/Icon/Text tres veces.
        FilaDeContacto(icono = Icons.Filled.Phone, texto = TELEFONO)
        FilaDeContacto(icono = Icons.Filled.Share, texto = REDES)
        FilaDeContacto(icono = Icons.Filled.Email, texto = CORREO)
    }
}

@Composable
fun FilaDeContacto(
    icono: ImageVector,
    texto: String,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        horizontalArrangement = Arrangement.Center,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            imageVector = icono,
            contentDescription = null,
            tint = VerdeAcento
        )
        Spacer(modifier = Modifier.width(16.dp))
        Text(
            text = texto,
            fontSize = 16.sp,
            color = AzulOscuro
        )
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun TarjetaDePresentacionPreview() {
    BusinessCardTheme {
        Surface(
            modifier = Modifier.fillMaxSize(),
            color = FondoClaro
        ) {
            TarjetaDePresentacion()
        }
    }
}