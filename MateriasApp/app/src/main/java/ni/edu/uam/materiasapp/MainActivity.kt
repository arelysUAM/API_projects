package ni.edu.uam.materiasapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import ni.edu.uam.materiasapp.ui.screens.MateriaScreen
import ni.edu.uam.materiasapp.ui.theme.MateriasAppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            MateriasAppTheme {
                MateriaScreen()
            }
        }
    }
}