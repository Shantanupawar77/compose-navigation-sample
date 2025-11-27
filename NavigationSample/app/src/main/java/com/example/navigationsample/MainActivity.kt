package com.example.navigationsample

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.navigationsample.ui.theme.NavigationSampleTheme

class MainActivity : ComponentActivity() {
  override fun onCreate(savedInstanceState: Bundle?) {
    super.onCreate(savedInstanceState)
    enableEdgeToEdge()
    setContent {
      NavigationSampleTheme {
        Surface(modifier = Modifier.fillMaxSize()) {
          MyApp()
        }
      }
    }
  }
}

@Composable
fun MyApp() {
  val navController = rememberNavController()
  NavHost(navController = navController, startDestination = "first_screen") {
    composable("first_screen") {
      FirstScreen { name, age ->
        navController.navigate("second_screen/$name/$age")
      }
    }
    composable("second_screen/{name}/{age}") {
      val name = it.arguments?.getString("name") ?: "no name"

      val age = it.arguments?.getString("age")?.toIntOrNull() ?: 0
      println("Shantanu7 Name: $name, age : $age")
      SecondScreen(name, age) {
        navController.navigate("first_screen")
      }
    }
  }
}
