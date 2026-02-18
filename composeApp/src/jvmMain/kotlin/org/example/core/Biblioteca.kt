package core

import models.Llibre
import models.Persona


/**
 * Classe que gestiona el catàleg de llibres i els lectors registrats.
 */
class Biblioteca {

    /**
     * Catàleg de llibres de la biblioteca.
     */
    var cataleg: MutableList<Llibre> = mutableListOf()

    /**
     * Lectors registrats a la biblioteca.
     */
    var lectors: MutableList<Persona.Lector> = mutableListOf()

    /**
     * Afegeix un llibre al catàleg.
     */
    fun afegirLlibre(llib: Llibre) {
        for (x in cataleg) {
            if (llib.id == x.id){
                return
            }
        }
        cataleg.add(llib)
    }

    /**
     * Registra un lector a la biblioteca.
     */
    fun registrarLector(lector: Persona.Lector) {
        for (x in lectors){
            if (lector.id == x.id){
                return
            }
        }
        lectors.add(lector)
    }

    /**
     * Mostra només els llibres que NO estan prestats.
     */
    fun llistarDisponibles() {
        val disponibles = cataleg.filter { it.disponible }
        if (disponibles.isEmpty()) {
            println("No hi ha llibres disponibles ara mateix.")
            return
        } else {
            println("Llibres disponibles al catàleg:")
            disponibles.forEach { llibre ->
                println(" - ${llibre.info()}")
            }
        }
    }

    /**
     * Retorna tots els llibres del catàleg escrits per un autor concret.
     */
    fun cercarPerAutor(autor: String): List<Llibre> {
        return cataleg.filter { it.autor.equals(autor, ignoreCase = true) }
    }

    /**
     * Mostra el catàleg complet (llibres disponibles i prestats).
     */
    fun retornarCataleg() : MutableList<Llibre> {
        return cataleg
    }
    fun retornarLectors() : MutableList<Persona.Lector> {
        return lectors
    }



}
