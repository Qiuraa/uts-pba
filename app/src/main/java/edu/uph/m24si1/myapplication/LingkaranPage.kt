package edu.uph.m24si1.myapplication

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.material3.OutlinedTextField
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import kotlin.math.PI
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.text.input.InputTransformation.Companion.keyboardOptions
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController

@Composable
fun HalamanLingkaran(navController : NavHostController) {
    var jariJari by remember {
        mutableStateOf("")
    }

    var hasil by remember {
        mutableStateOf("")
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("Hitung Luas Lingkaran")

        Spacer(
            modifier = Modifier.height(16.dp)
        )
        OutlinedTextField(
            value = jariJari,
            onValueChange = {
                jariJari = it
            },
            label = {
                Text("jari-jari")
            },
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Number
            )

        )


        Button(
            onClick = {
                val r = jariJari.toDoubleOrNull()
                if (r != null) {
                    hasil = (PI * r * r).toString()
                }

            }
        ) {
            Text("Hitung")
        }
        Text(
            text = "Hasil : $hasil"
        )

        Button (
            onClick = {
                navController.popBackStack()
            }
        ) {
            Text("Kembali")
        }
    }
}

