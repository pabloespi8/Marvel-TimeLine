package com.example.marveltimeline.domain.model

// Enum para las Gemas del Infinito
enum class InfinityGem {
    SPACE_STONE,      // Gema del Espacio
    MIND_STONE,       // Gema de la Mente
    REALITY_STONE,    // Gema de la Realidad
    TIME_STONE,       // Gema del Tiempo
    POWER_STONE,      // Gema del Poder
    SOUL_STONE        // Gema del Alma
}

// Enum para las Sagas
enum class Saga {
    INFINITY_SAGA,    // Saga del Infinito
    MULTIVERSE_SAGA,   // Saga del Multiverso
    NONE
}

// Enum para los Maratones
enum class Marathon {
    // SAGA DEL INFINITO
    MARATHON_1_PROLOGUE,           // Maratón 1: Prólogos del Infinito
    INTERLUDE_1,
    MARATHON_2_INITIATIVE,         // Maratón 2: La Iniciativa
    INTERLUDE_2,
    MARATHON_3_SOKOVIA_INCIDENT,   // Maratón 3: El Incidente de Sokovia
    INTERLUDE_3,
    MARATHON_4_INFINITY_WARS,   // Maratón 4: lAS GUERRAS DEL INFINITO
    INFINITY_EPILOGUE,             // Epílogos del Infinito

    // SAGA DEL MULTIVERSO
    MARATHON_5_MULTIVERSE_DANGER,  // Maratón 5: Peligro Multiverso
    INTERLUDE_MULTIVERSE,
    MARATHON_6_WITCHES_MADNESS,    // Maratón 6: Locura de Brujas
    INTERLUDE_4,
    MARATHON_7_WORLD_PREPARES,     // Maratón 7: El Mundo se Prepara
    MARATHON_8_MULTIVERSE_EXPLODES,// Maratón 8: El Multiverso Explota

    // ESPECIALES
    ONE_SHOT,
    SPECIAL,
    NONE
}

// Enum para Medios
