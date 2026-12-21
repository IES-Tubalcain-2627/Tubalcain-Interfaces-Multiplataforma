package net.tubalcain.interfacesmultiplataforma

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import net.tubalcain.interfacesmultiplataforma.actividad04.ChristmasFest
import net.tubalcain.interfacesmultiplataforma.clase09.hora1.EditorPerfil
import net.tubalcain.interfacesmultiplataforma.clase10.ChristmasFestSolucion
import net.tubalcain.interfacesmultiplataforma.planazoApp.screens.PlanazoApp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        enableEdgeToEdge()
        super.onCreate(savedInstanceState)

        setContent {
            ChristmasFest()
        }
    }
}

@Preview
@Composable
fun AppAndroidPreview() {
//    RegisterScreen()
}

