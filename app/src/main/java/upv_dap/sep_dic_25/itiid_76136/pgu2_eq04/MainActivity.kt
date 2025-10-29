package upv_dap.sep_dic_25.itiid_76136.pgu2_eq04

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import upv_dap.sep_dic_25.itiid_76136.pgu2_eq04.ui.screens.GameScreen
import upv_dap.sep_dic_25.itiid_76136.pgu2_eq04.ui.screens.LobbyScreen
import upv_dap.sep_dic_25.itiid_76136.pgu2_eq04.ui.screens.MainScreen
import upv_dap.sep_dic_25.itiid_76136.pgu2_eq04.ui.theme.ScrabbleGameTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            ScrabbleGameTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    ScrabbleApp()
                }
            }
        }
    }
}

@Composable
fun ScrabbleApp() {
    val navController = rememberNavController()
    val scrabbleViewModel: upv_dap.sep_dic_25.itiid_76136.pgu2_eq04.viewmodel.ScrabbleViewModel = viewModel()

    NavHost(navController = navController, startDestination = "main") {
        composable("main") {
            MainScreen(navController = navController, viewModel = scrabbleViewModel)
        }
        composable(
            "lobby/{gameId}",
            arguments = listOf(navArgument("gameId") { type = NavType.StringType })
        ) { backStackEntry ->
            val gameId = backStackEntry.arguments?.getString("gameId")
            if (gameId != null) {
                LobbyScreen(gameId = gameId, navController = navController, viewModel = scrabbleViewModel)
            }
        }
        composable(
            "game/{gameId}",
            arguments = listOf(navArgument("gameId") { type = NavType.StringType })
        ) { backStackEntry ->
            val gameId = backStackEntry.arguments?.getString("gameId")
            if (gameId != null) {
                GameScreen(gameId = gameId, viewModel = scrabbleViewModel)
            }
        }
    }
}
