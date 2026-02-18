package app

import androidx.compose.runtime.*
import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application
import org.example.state.LibraryState
import org.example.ui.MainMenu
import ui.BookScreen
import ui.LoanScreen
import ui.ReaderScreen
import ui.SearchScreen


enum class Screen {
    MAIN_MENU,
    BOOKS,
    READERS,
    LOANS,
    SEARCH
}

fun main() = application {
    val state = remember { LibraryState() } // Estat de Llibreria *En comptes de Biblioteca o BibliotecaStorage
    state.carregarJSON() // Carregar Estat

    // Obertura de la finestra
    Window(onCloseRequest = {state.desarJSON()
        exitApplication()},
        title = "Sistema Biblioteca") {

        /** When amb totes les finestres segons la finestra principal del library state */
        when(state.currentScreen) {
            Screen.MAIN_MENU -> MainMenu(state)
            Screen.BOOKS -> BookScreen(state)
            Screen.READERS -> ReaderScreen(state)
            Screen.LOANS -> LoanScreen(state)
            Screen.SEARCH -> SearchScreen(state)
        }
    }
}