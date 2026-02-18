package org.example.state

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import app.Screen
import core.Biblioteca
import models.Llibre
import models.Persona
import storage.PrestecDTO
import utils.BibliotecaStorage
import java.io.IOException

class LibraryState {
    var currentScreen by mutableStateOf(Screen.MAIN_MENU)

    val biblioteca = BibliotecaStorage.carregarJSON()

    var cataleg = mutableStateListOf<Llibre>().apply { addAll(biblioteca.retornarCataleg()) }
        private set
    var lectors = mutableStateListOf<Persona.Lector>().apply { addAll(biblioteca.retornarLectors()) }
        private set
    var prestecs = mutableStateListOf<PrestecDTO>().apply {
        biblioteca.retornarLectors().forEach { lector ->
            lector.returnLlibresPrestats().forEach { llibre ->
                add(PrestecDTO(lector.id, llibre.id))
            }
        }
    }
        private set

    /** Registrar llibres */
    fun registrarLlibre(id: String, titol: String, autor: String) {
        val llibre = Llibre(id, titol, autor)

        val llibreExistent = cataleg.find { it.id == llibre.id }

        if (llibreExistent == null) {
            biblioteca.afegirLlibre(llibre)
            cataleg.add(llibre)
        }
    }

    /** Registrar lectors */
    fun registrarLector(id: String, nom: String) {
        val lector = Persona.Lector(id, nom)
        if (lector in lectors) return

        val lectorExistent = lectors.find { it.id == lector.id }

        if (lectorExistent == null) {
            biblioteca.registrarLector(lector)
            lectors.add(Persona.Lector(lector.id, lector.nom))
        }
    }

    /** Llistar llibres */
    fun llistarLlibre(): List<Llibre>{
        return cataleg
    }

    /** Llistar lectors */
    fun llistarLectors(): List<Persona.Lector> {
        return lectors
    }

    /** Fer préstecs */
    fun prestec(idLlib: String, idLect: String) {
        val lector = biblioteca.retornarLectors().find { it.id == idLect }
        val llibre = biblioteca.retornarCataleg().find { it.id == idLlib }

        if (lector != null && llibre != null) {
            val prestecExistent = prestecs.any { it.idLlibre == llibre.id && it.idLector == lector.id }
            if (!prestecExistent) {
                lector.prestarLlibre(llibre)
                prestecs.add(PrestecDTO(idLect, idLlib))
            }
        }
    }

    fun retornar(idLlib: String, idLect: String) {
        val lector = biblioteca.retornarLectors().find{it.id == idLect}
        val llibre = biblioteca.retornarCataleg().find{it.id == idLlib}

        if (lector != null && llibre != null) {
            lector.retornarLlibre(llibre)
            prestecs.remove(PrestecDTO(idLect, idLlib))
        }
    }

    fun cercarPerAutor(autor: String): List<Llibre> {
        return cataleg.filter { it.autor.equals(autor, true) }
    }

    fun desarJSON (): Boolean {
        try {
            BibliotecaStorage.desarJSON(biblioteca)
            return true
        } catch (e: IOException) {
            return false
        }
    }

    fun carregarJSON (): Biblioteca? {
        return try {
            biblioteca
        } catch (e: IOException) {
            return null
        }
    }
}