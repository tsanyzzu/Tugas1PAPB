package com.example.tugas1papb

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.tugas1papb.ui.theme.Tugas1papbTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            Tugas1papbTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    Hello()
                }
            }
        }
    }
}

@Composable
fun Hello() {
    // Nilai state awal adalah "Hello Android!".
    var displayText by remember { mutableStateOf("Hello Android!") }

    // Menata letak komponen agar di tengah layar.
    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = displayText,
            fontSize = 24.sp
        )

        Spacer(modifier = Modifier.height(16.dp))
        Button(
            onClick = {
                //Mengubah pesan pada state awal menjadi isi dari displayText
                displayText = "Hello Ariiq Tsany Zu"
            }
        ) {
            Text(text = "Tampilkan Pesan")
        }
    }
}
@Preview(showBackground = true)
@Composable
fun HelloPreview() {
    Tugas1papbTheme {
        Hello()
    }
}