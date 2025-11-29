package com.example.practica1

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material3.BottomAppBar
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.sp
import com.example.practica1.ui.theme.Practica1Theme

class SecondActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Practica1Theme {
                SecondScreen()
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SecondScreen() {
    val context = LocalContext.current

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        topBar = {
            TopAppBar(
                title = { Text("APP fea")},
            )
        },
        bottomBar = {
            BottomAppBar(
                actions = {
                    IconButton(onClick = {
                        val intent = Intent(context, MainActivity::class.java)
                        context.startActivity(intent)
                    }) {
                        Icon(Icons.Default.Home, contentDescription = "Main")
                    }
                    IconButton(onClick = { }) {
                        Icon(Icons.Default.Add, contentDescription = "Second")
                    }
                    IconButton(onClick = {
                        val intent = Intent(context, ThirdActivity::class.java)
                        context.startActivity(intent)
                    }) {
                        Icon(Icons.Default.PlayArrow, contentDescription = "Third")
                    }
                }
            )
        }
    ) { innerPadding ->
        AlumnosFila(
            modifier = Modifier.padding(innerPadding),
            "Iván, Carlos, Salvador, Victor y Mauricio"
        )
    }
}

@Composable
fun AlumnosFila(modifier: Modifier, alumnos: String) {
    val context = LocalContext.current

    LazyRow(
        modifier = Modifier.background(Color.Blue),
        horizontalArrangement = Arrangement.Center,
        verticalAlignment = Alignment.CenterVertically
    ) {
        item {
            Image(
                painter = painterResource(R.drawable.pixnio),
                contentDescription = "landscape"
            )
            Text(
                text = alumnos,
                fontSize = 32.sp,
                color = Color.White,
                textAlign = TextAlign.Center
            )
            Button(onClick = { (context as Activity).finish()}) {
                Text("Volver")
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewAlumnosFila() {
    Practica1Theme {
        Surface(modifier = Modifier.fillMaxSize()) {
            SecondScreen()
        }
    }
}