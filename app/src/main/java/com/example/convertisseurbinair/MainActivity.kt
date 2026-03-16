package com.example.convertisseurbinair

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.ui.unit.dp

class MainActivity : ComponentActivity() {

    // Fonction pure : logique métier
    private fun decimalToBinary(n: Int): String {
        return Integer.toBinaryString(n)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    ConvertisseurDecimalBinaire()
                }
            }
        }
    }

    @Composable
    fun ConvertisseurDecimalBinaire() {
        var input by remember { mutableStateOf("") }
        var result by remember { mutableStateOf("") }

        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            ChampNombre(value = input, onValueChange = { input = it })

            BoutonConvertir(onClick = {
                val number = input.toIntOrNull()
                result = if (number != null) decimalToBinary(number) else "Erreur : saisie invalide"
            })

            ZoneResultat(result = result)
        }
    }

    @Composable
    fun ChampNombre(value: String, onValueChange: (String) -> Unit) {
        TextField(
            value = value,
            onValueChange = { onValueChange(it) },
            label = { Text("Entrez un nombre décimal") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            modifier = Modifier.fillMaxWidth()
        )
    }

    @Composable
    fun BoutonConvertir(onClick: () -> Unit) {
        Button(
            onClick = onClick,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Convertir en binaire")
        }
    }

    @Composable
    fun ZoneResultat(result: String) {
        Text(
            text = "Résultat : $result",
            style = MaterialTheme.typography.bodyLarge
        )
    }
}
