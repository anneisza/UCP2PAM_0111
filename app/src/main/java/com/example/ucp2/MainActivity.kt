package com.example.ucp2

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import com.example.ucp2.ui.theme.Ucp2Theme
import com.example.ucp2.uicontroller.PetaNavigasi
import com.example.ucp2.uicontroller.route.DestinasiHome
import com.example.ucp2.uicontroller.route.DestinasiLogin

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val app = application as AplikasiTernakKU
        val start = if (app.container.tokenManager.sudahLogin())
            DestinasiHome.route else DestinasiLogin.route

        setContent {
            Ucp2Theme {
                    Surface(Modifier.fillMaxSize()) {
                        PetaNavigasi(startDestination = start)

                }
            }
        }
    }
}

//@Composable
//fun Greeting(name: String, modifier: Modifier = Modifier) {
//    Text(
//        text = "Hello $name!",
//        modifier = modifier
//    )
//}
//
//@Preview(showBackground = true)
//@Composable
//fun GreetingPreview() {
//    Ucp2Theme {
//        Greeting("Android")
//    }
//}