package bg.aubg.androidinaction.ui

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import kotlinx.serialization.Serializable

/** A route is a name for a screen. */
@Serializable
object BreedListRoute

@Serializable
object AboutRoute

/** Says which screen each route opens. */
@Composable
fun AppNavHost(modifier: Modifier = Modifier) {
    val navController = rememberNavController()
    NavHost(navController, startDestination = BreedListRoute, modifier = modifier) {
        composable<BreedListRoute> {
            BreedListScreen(onAboutClick = { navController.navigate(AboutRoute) })
        }
        composable<AboutRoute> {
            AboutScreen(onBack = { navController.popBackStack() })
        }
    }
}
