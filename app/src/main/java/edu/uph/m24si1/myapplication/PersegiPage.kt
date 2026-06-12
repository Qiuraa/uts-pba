package edu.uph.m24si1.myapplication

import android.R.attr.value
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.text.input.KeyboardType
import androidx.navigation.NavHostController

import androidx.compose.foundation.Image
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.layout.ContentScale

@Composable
fun HalamanPersegi(Navcontroller: NavHostController) {
    var panjang by remember {
        mutableStateOf("")
    }

    var tinggi by remember {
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
        Text("Hitung Luas Persegi Panjang")

        Spacer(
            modifier = Modifier.height(8.dp)
        )
        OutlinedTextField(
            value = panjang,
            onValueChange = {
                panjang = it
            },
            label = {
                Text("Panjang")
            },
                    keyboardOptions = KeyboardOptions(
                    keyboardType = KeyboardType.Number
            )
        )
        OutlinedTextField(
            value = tinggi,
            onValueChange = {
                tinggi = it
            },
            label = {
                Text("Tinggi")
            },
                    keyboardOptions = KeyboardOptions(
                    keyboardType = KeyboardType.Number
            )
        )
        Button(
            onClick = {
                val p = panjang.toDoubleOrNull()
                val t = tinggi.toDoubleOrNull()
                if (p != null && t != null) {
                    hasil = (p * t).toString()
                }
            }
        ) {
            Text("Hitung")
        }
        Text("Hasil : $hasil")
        Button(
            onClick = {
                Navcontroller.popBackStack()
            }
        ) {
            Text("Kembali")
        }
    }
}