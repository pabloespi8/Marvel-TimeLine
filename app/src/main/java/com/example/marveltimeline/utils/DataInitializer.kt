package com.example.marveltimeline.utils

import com.example.marveltimeline.data.local.entities.CharacterEntity
import com.example.marveltimeline.data.local.entities.MovieCharacterCrossRef
import com.example.marveltimeline.data.local.entities.MovieEntity
import com.example.marveltimeline.data.repository.MarvelRepository
import com.example.marveltimeline.domain.model.InfinityGem
import com.example.marveltimeline.domain.model.Marathon
import com.example.marveltimeline.domain.model.MediaType
import com.example.marveltimeline.domain.model.Saga
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class DataInitializer @Inject constructor(
    private val repository: MarvelRepository
) {
    suspend fun initializeData() {
        val movies = listOf(
            // SAGA DEL INFINITO - MARATÓN 1: PRÓLOGOS DEL INFINITO
            MovieEntity(
                id = 1,
                title = "Iron Man",
                description = "Tony Stark construye una armadura tecnológica para escapar de su cautiverio.",
                year = 2008,
                mediaType = MediaType.MOVIE,
                chronologicalOrder = 3,
                releaseOrder = 1,
                rating = 7.9f,
                duration = 126,
                saga = Saga.INFINITY_SAGA,
                marathon = Marathon.MARATHON_1_PROLOGUE,
                infinityGems = emptyList()
            ),
            MovieEntity(
                id = 2,
                title = "El Increíble Hulk",
                description = "Bruce Banner busca una cura para su transformación en Hulk.",
                year = 2008,
                mediaType = MediaType.MOVIE,
                chronologicalOrder = 5,
                releaseOrder = 2,
                rating = 6.6f,
                duration = 112,
                saga = Saga.INFINITY_SAGA,
                marathon = Marathon.MARATHON_1_PROLOGUE,
                infinityGems = emptyList()
            ),
            MovieEntity(
                id = 3,
                title = "Iron Man 2",
                description = "Tony Stark enfrenta presiones del gobierno y nuevos enemigos.",
                year = 2010,
                mediaType = MediaType.MOVIE,
                chronologicalOrder = 4,
                releaseOrder = 3,
                rating = 7.0f,
                duration = 124,
                saga = Saga.INFINITY_SAGA,
                marathon = Marathon.MARATHON_1_PROLOGUE,
                infinityGems = listOf(InfinityGem.POWER_STONE)
            ),
            MovieEntity(
                id = 4,
                title = "Thor",
                description = "El arrogante guerrero Thor es desterrado a la Tierra y debe recuperar su honor.",
                year = 2011,
                mediaType = MediaType.MOVIE,
                chronologicalOrder = 6,
                releaseOrder = 4,
                rating = 7.0f,
                duration = 115,
                saga = Saga.INFINITY_SAGA,
                marathon = Marathon.MARATHON_1_PROLOGUE,
                infinityGems = listOf(InfinityGem.SPACE_STONE)
            ),
            MovieEntity(
                id = 5,
                title = "Capitán América: El Primer Vengador",
                description = "Durante la Segunda Guerra Mundial, Steve Rogers se somete a una transformación que cambiará su vida.",
                year = 2011,
                mediaType = MediaType.MOVIE,
                chronologicalOrder = 1,
                releaseOrder = 5,
                rating = 6.9f,
                duration = 124,
                saga = Saga.INFINITY_SAGA,
                marathon = Marathon.MARATHON_1_PROLOGUE,
                infinityGems = listOf(InfinityGem.SPACE_STONE)
            ),

            // SAGA DEL INFINITO - MARATÓN 2: LA INICIATIVA
            MovieEntity(
                id = 6,
                title = "Los Vengadores",
                description = "Los héroes más poderosos de la Tierra deben unirse para salvar su planeta de Loki.",
                year = 2012,
                mediaType = MediaType.MOVIE,
                chronologicalOrder = 7,
                releaseOrder = 6,
                rating = 8.0f,
                duration = 143,
                saga = Saga.INFINITY_SAGA,
                marathon = Marathon.MARATHON_2_INITIATIVE,
                infinityGems = listOf(InfinityGem.SPACE_STONE, InfinityGem.MIND_STONE)
            ),
            MovieEntity(
                id = 7,
                title = "Iron Man 3",
                description = "Tony Stark enfrenta a un poderoso enemigo que destruye su mundo.",
                year = 2013,
                mediaType = MediaType.MOVIE,
                chronologicalOrder = 8,
                releaseOrder = 7,
                rating = 7.1f,
                duration = 130,
                saga = Saga.INFINITY_SAGA,
                marathon = Marathon.MARATHON_2_INITIATIVE,
                infinityGems = emptyList()
            ),
            MovieEntity(
                id = 8,
                title = "Thor: El Mundo Oscuro",
                description = "Thor debe unirse a Loki para salvar a los Nueve Reinos.",
                year = 2013,
                mediaType = MediaType.MOVIE,
                chronologicalOrder = 9,
                releaseOrder = 8,
                rating = 6.8f,
                duration = 112,
                saga = Saga.INFINITY_SAGA,
                marathon = Marathon.MARATHON_2_INITIATIVE,
                infinityGems = listOf(InfinityGem.REALITY_STONE)
            ),
            MovieEntity(
                id = 9,
                title = "Capitán América: El Soldado de Invierno",
                description = "Steve Rogers descubre una conspiración dentro de S.H.I.E.L.D.",
                year = 2014,
                mediaType = MediaType.MOVIE,
                chronologicalOrder = 10,
                releaseOrder = 9,
                rating = 7.7f,
                duration = 136,
                saga = Saga.INFINITY_SAGA,
                marathon = Marathon.MARATHON_2_INITIATIVE,
                infinityGems = emptyList()
            ),
            MovieEntity(
                id = 10,
                title = "Guardianes de la Galaxia",
                description = "Un grupo de inadaptados debe salvar la galaxia de un fanático.",
                year = 2014,
                mediaType = MediaType.MOVIE,
                chronologicalOrder = 11,
                releaseOrder = 10,
                rating = 8.0f,
                duration = 121,
                saga = Saga.INFINITY_SAGA,
                marathon = Marathon.MARATHON_2_INITIATIVE,
                infinityGems = listOf(InfinityGem.POWER_STONE)
            ),

            // SAGA DEL INFINITO - MARATÓN 3: EL INCIDENTE DE SOKOVIA
            MovieEntity(
                id = 11,
                title = "Vengadores: La Era de Ultrón",
                description = "Los Vengadores deben detener a Ultrón, una inteligencia artificial.",
                year = 2015,
                mediaType = MediaType.MOVIE,
                chronologicalOrder = 13,
                releaseOrder = 11,
                rating = 7.3f,
                duration = 141,
                saga = Saga.INFINITY_SAGA,
                marathon = Marathon.MARATHON_3_SOKOVIA_INCIDENT,
                infinityGems = listOf(InfinityGem.MIND_STONE)
            ),
            MovieEntity(
                id = 12,
                title = "Ant-Man",
                description = "Scott Lang debe convertirse en Ant-Man para ayudar a su mentor.",
                year = 2015,
                mediaType = MediaType.MOVIE,
                chronologicalOrder = 14,
                releaseOrder = 12,
                rating = 7.3f,
                duration = 117,
                saga = Saga.INFINITY_SAGA,
                marathon = Marathon.MARATHON_3_SOKOVIA_INCIDENT,
                infinityGems = emptyList()
            ),
            MovieEntity(
                id = 13,
                title = "Capitán América: Civil War",
                description = "Los Vengadores se dividen por diferencias políticas.",
                year = 2016,
                mediaType = MediaType.MOVIE,
                chronologicalOrder = 15,
                releaseOrder = 13,
                rating = 7.8f,
                duration = 147,
                saga = Saga.INFINITY_SAGA,
                marathon = Marathon.MARATHON_3_SOKOVIA_INCIDENT,
                infinityGems = emptyList()
            ),
            MovieEntity(
                id = 14,
                title = "Doctor Strange",
                description = "Un cirujano busca sanación y descubre el mundo de la magia.",
                year = 2016,
                mediaType = MediaType.MOVIE,
                chronologicalOrder = 18,
                releaseOrder = 14,
                rating = 7.5f,
                duration = 115,
                saga = Saga.INFINITY_SAGA,
                marathon = Marathon.MARATHON_3_SOKOVIA_INCIDENT,
                infinityGems = listOf(InfinityGem.TIME_STONE)
            ),
            MovieEntity(
                id = 15,
                title = "Black Panther",
                description = "T'Challa regresa a Wakanda para asumir el trono.",
                year = 2018,
                mediaType = MediaType.MOVIE,
                chronologicalOrder = 16,
                releaseOrder = 18,
                rating = 7.3f,
                duration = 134,
                saga = Saga.INFINITY_SAGA,
                marathon = Marathon.MARATHON_3_SOKOVIA_INCIDENT,
                infinityGems = emptyList()
            ),
            MovieEntity(
                id = 16,
                title = "Spider-Man: Homecoming",
                description = "Peter Parker equilibra su vida de estudiante con sus responsabilidades de superhéroe.",
                year = 2017,
                mediaType = MediaType.MOVIE,
                chronologicalOrder = 17,
                releaseOrder = 16,
                rating = 7.4f,
                duration = 133,
                saga = Saga.INFINITY_SAGA,
                marathon = Marathon.MARATHON_3_SOKOVIA_INCIDENT,
                infinityGems = emptyList()
            ),
            MovieEntity(
                id = 17,
                title = "Thor: Ragnarok",
                description = "Thor debe escapar de un planeta alienígena para salvar Asgard.",
                year = 2017,
                mediaType = MediaType.MOVIE,
                chronologicalOrder = 19,
                releaseOrder = 17,
                rating = 7.9f,
                duration = 130,
                saga = Saga.INFINITY_SAGA,
                marathon = Marathon.MARATHON_3_SOKOVIA_INCIDENT,
                infinityGems = listOf(InfinityGem.SPACE_STONE)
            ),
            MovieEntity(
                id = 18,
                title = "Ant-Man and The Wasp",
                description = "Scott Lang y Hope van Dyne emprenden una nueva misión.",
                year = 2018,
                mediaType = MediaType.MOVIE,
                chronologicalOrder = 20,
                releaseOrder = 20,
                rating = 7.0f,
                duration = 118,
                saga = Saga.INFINITY_SAGA,
                marathon = Marathon.MARATHON_3_SOKOVIA_INCIDENT,
                infinityGems = emptyList()
            ),

            // SAGA DEL INFINITO - FINAL
            MovieEntity(
                id = 19,
                title = "Vengadores: Infinity War",
                description = "Los Vengadores se enfrentan a Thanos en una batalla épica.",
                year = 2018,
                mediaType = MediaType.MOVIE,
                chronologicalOrder = 21,
                releaseOrder = 19,
                rating = 8.4f,
                duration = 149,
                saga = Saga.INFINITY_SAGA,
                marathon = Marathon.MARATHON_3_SOKOVIA_INCIDENT,
                infinityGems = listOf(InfinityGem.POWER_STONE, InfinityGem.SPACE_STONE, InfinityGem.MIND_STONE, InfinityGem.REALITY_STONE, InfinityGem.TIME_STONE, InfinityGem.SOUL_STONE)
            ),
            MovieEntity(
                id = 20,
                title = "Capitana Marvel",
                description = "Carol Danvers se convierte en una de las heroínas más poderosas del universo.",
                year = 2019,
                mediaType = MediaType.MOVIE,
                chronologicalOrder = 2,
                releaseOrder = 21,
                rating = 6.8f,
                duration = 123,
                saga = Saga.INFINITY_SAGA,
                marathon = Marathon.MARATHON_3_SOKOVIA_INCIDENT,
                infinityGems = emptyList()
            ),
            MovieEntity(
                id = 21,
                title = "Vengadores: Endgame",
                description = "Los Vengadores intentan revertir las acciones de Thanos.",
                year = 2019,
                mediaType = MediaType.MOVIE,
                chronologicalOrder = 22,
                releaseOrder = 22,
                rating = 8.4f,
                duration = 181,
                saga = Saga.INFINITY_SAGA,
                marathon = Marathon.INFINITY_EPILOGUE,
                infinityGems = listOf(InfinityGem.POWER_STONE, InfinityGem.SPACE_STONE, InfinityGem.MIND_STONE, InfinityGem.REALITY_STONE, InfinityGem.TIME_STONE, InfinityGem.SOUL_STONE)
            ),

            // SAGA DEL MULTIVERSO
            MovieEntity(
                id = 22,
                title = "WandaVision",
                description = "Wanda y Visión viven en una realidad alternativa de sitcoms.",
                year = 2021,
                mediaType = MediaType.SERIES,
                chronologicalOrder = 23,
                releaseOrder = 23,
                rating = 7.9f,
                saga = Saga.MULTIVERSE_SAGA,
                marathon = Marathon.MARATHON_6_WITCHES_MADNESS,
                infinityGems = emptyList()
            ),
            MovieEntity(
                id = 23,
                title = "Falcon y el Soldado de Invierno",
                description = "Sam Wilson y Bucky Barnes se unen en una aventura global.",
                year = 2021,
                mediaType = MediaType.SERIES,
                chronologicalOrder = 24,
                releaseOrder = 24,
                rating = 7.2f,
                saga = Saga.MULTIVERSE_SAGA,
                marathon = Marathon.MARATHON_5_MULTIVERSE_DANGER,
                infinityGems = emptyList()
            ),
            MovieEntity(
                id = 24,
                title = "Spider-Man: Far From Home",
                description = "Peter Parker enfrenta nuevas amenazas en Europa.",
                year = 2019,
                mediaType = MediaType.MOVIE,
                chronologicalOrder = 25,
                releaseOrder = 23,
                rating = 7.4f,
                duration = 129,
                saga = Saga.MULTIVERSE_SAGA,
                marathon = Marathon.INFINITY_EPILOGUE,
                infinityGems = emptyList()
            ),
            MovieEntity(
                id = 25,
                title = "Shang-Chi",
                description = "Shang-Chi debe confrontar el pasado que pensó que había dejado atrás.",
                year = 2021,
                mediaType = MediaType.MOVIE,
                chronologicalOrder = 26,
                releaseOrder = 25,
                rating = 7.4f,
                duration = 132,
                saga = Saga.MULTIVERSE_SAGA,
                marathon = Marathon.MARATHON_5_MULTIVERSE_DANGER,
                infinityGems = emptyList()
            ),
            MovieEntity(
                id = 26,
                title = "Eternals",
                description = "Un grupo de inmortales sale de su escondite para defender la Tierra.",
                year = 2021,
                mediaType = MediaType.MOVIE,
                chronologicalOrder = 27,
                releaseOrder = 26,
                rating = 5.9f,
                duration = 156,
                saga = Saga.MULTIVERSE_SAGA,
                marathon = Marathon.MARATHON_5_MULTIVERSE_DANGER,
                infinityGems = emptyList()
            ),
            MovieEntity(
                id = 27,
                title = "Loki",
                description = "Loki es capturado por la Autoridad de Variación Temporal.",
                year = 2021,
                mediaType = MediaType.SERIES,
                chronologicalOrder = 27,
                releaseOrder = 26,
                rating = 8.2f,
                saga = Saga.MULTIVERSE_SAGA,
                marathon = Marathon.MARATHON_6_WITCHES_MADNESS,
                infinityGems = emptyList()
            ),
            MovieEntity(
                id = 28,
                title = "What If...?",
                description = "Explora líneas temporales alternativas del MCU.",
                year = 2021,
                mediaType = MediaType.SERIES,
                chronologicalOrder = 28,
                releaseOrder = 27,
                rating = 7.4f,
                saga = Saga.MULTIVERSE_SAGA,
                marathon = Marathon.MARATHON_6_WITCHES_MADNESS,
                infinityGems = emptyList()
            ),
            MovieEntity(
                id = 29,
                title = "Hawkeye",
                description = "Clint Barton entrena a Kate Bishop como su sucesora.",
                year = 2021,
                mediaType = MediaType.SERIES,
                chronologicalOrder = 29,
                releaseOrder = 28,
                rating = 7.4f,
                saga = Saga.MULTIVERSE_SAGA,
                marathon = Marathon.MARATHON_7_WORLD_PREPARES,
                infinityGems = emptyList()
            ),
            MovieEntity(
                id = 30,
                title = "Spider-Man: No Way Home",
                description = "Peter Parker debe enfrentar las consecuencias del multiverso.",
                year = 2021,
                mediaType = MediaType.MOVIE,
                chronologicalOrder = 30,
                releaseOrder = 27,
                rating = 8.2f,
                duration = 148,
                saga = Saga.MULTIVERSE_SAGA,
                marathon = Marathon.MARATHON_7_WORLD_PREPARES,
                infinityGems = emptyList()
            ),
            MovieEntity(
                id = 31,
                title = "Doctor Strange: Multiverse of Madness",
                description = "El Doctor Strange viaja a través del multiverso.",
                year = 2022,
                mediaType = MediaType.MOVIE,
                chronologicalOrder = 31,
                releaseOrder = 28,
                rating = 6.9f,
                duration = 126,
                saga = Saga.MULTIVERSE_SAGA,
                marathon = Marathon.MARATHON_6_WITCHES_MADNESS,
                infinityGems = emptyList()
            ),
            MovieEntity(
                id = 32,
                title = "Thor: Love and Thunder",
                description = "Thor busca la paz interior pero debe reclutar ayuda para detener a Christian.",
                year = 2022,
                mediaType = MediaType.MOVIE,
                chronologicalOrder = 32,
                releaseOrder = 29,
                rating = 6.2f,
                duration = 119,
                saga = Saga.MULTIVERSE_SAGA,
                marathon = Marathon.MARATHON_7_WORLD_PREPARES,
                infinityGems = emptyList()
            ),
            MovieEntity(
                id = 33,
                title = "Black Panther: Wakanda Forever",
                description = "Los Wakandanos luchan por proteger su nación.",
                year = 2022,
                mediaType = MediaType.MOVIE,
                chronologicalOrder = 33,
                releaseOrder = 30,
                rating = 6.7f,
                duration = 161,
                saga = Saga.MULTIVERSE_SAGA,
                marathon = Marathon.MARATHON_7_WORLD_PREPARES,
                infinityGems = emptyList()
            ),
            MovieEntity(
                id = 34,
                title = "Ant-Man and The Wasp: Quantumania",
                description = "La familia de Scott Lang explora el Reino Cuántico.",
                year = 2023,
                mediaType = MediaType.MOVIE,
                chronologicalOrder = 34,
                releaseOrder = 31,
                rating = 6.0f,
                duration = 124,
                saga = Saga.MULTIVERSE_SAGA,
                marathon = Marathon.MARATHON_8_MULTIVERSE_EXPLODES,
                infinityGems = emptyList()
            ),
            MovieEntity(
                id = 35,
                title = "Guardianes de la Galaxia Vol. 3",
                description = "Los Guardianes emprenden una peligrosa misión para salvar la humanidad.",
                year = 2023,
                mediaType = MediaType.MOVIE,
                chronologicalOrder = 35,
                releaseOrder = 32,
                rating = 7.9f,
                duration = 150,
                saga = Saga.MULTIVERSE_SAGA,
                marathon = Marathon.MARATHON_8_MULTIVERSE_EXPLODES,
                infinityGems = emptyList()
            ),
            MovieEntity(
                id = 36,
                title = "The Marvels",
                description = "Carol Danvers, Kamala Khan y Monica Rambeau intercambian lugares.",
                year = 2023,
                mediaType = MediaType.MOVIE,
                chronologicalOrder = 36,
                releaseOrder = 33,
                rating = 5.5f,
                duration = 105,
                saga = Saga.MULTIVERSE_SAGA,
                marathon = Marathon.MARATHON_8_MULTIVERSE_EXPLODES,
                infinityGems = emptyList()
            ),
            MovieEntity(
                id = 37,
                title = "Deadpool & Wolverine",
                description = "Wade Wilson y Logan se unen en una aventura épica del multiverso.",
                year = 2024,
                mediaType = MediaType.MOVIE,
                chronologicalOrder = 38,
                releaseOrder = 35,
                rating = 7.8f,
                duration = 128,
                saga = Saga.MULTIVERSE_SAGA,
                marathon = Marathon.MARATHON_8_MULTIVERSE_EXPLODES,
                infinityGems = emptyList()
            ),

            // ONE SHOTS
            MovieEntity(
                id = 101,
                title = "Agent Carter",
                description = "Peggy Carter en misiones tras los Vengadores.",
                year = 2013,
                mediaType = MediaType.ONE_SHOT,
                chronologicalOrder = 8,
                releaseOrder = 7,
                rating = 7.5f,
                saga = Saga.INFINITY_SAGA,
                marathon = Marathon.ONE_SHOT,
                infinityGems = emptyList(),
                isOneShot = true
            ),
            MovieEntity(
                id = 102,
                title = "Artículo 47",
                description = "Un agente SHIELD busca un arma legendaria.",
                year = 2013,
                mediaType = MediaType.ONE_SHOT,
                chronologicalOrder = 14,
                releaseOrder = 12,
                rating = 7.2f,
                saga = Saga.INFINITY_SAGA,
                marathon = Marathon.ONE_SHOT,
                infinityGems = emptyList(),
                isOneShot = true
            ),
            MovieEntity(
                id = 103,
                title = "Algo divertido ocurrió de camino al Martillo de Thor",
                description = "Un One Shot humorístico sobre intentos de robar el Mjolnir.",
                year = 2011,
                mediaType = MediaType.ONE_SHOT,
                chronologicalOrder = 6,
                releaseOrder = 4,
                rating = 7.0f,
                saga = Saga.INFINITY_SAGA,
                marathon = Marathon.ONE_SHOT,
                infinityGems = emptyList(),
                isOneShot = true
            ),

            // ESPECIALES
            MovieEntity(
                id = 104,
                title = "Guardianes de la Galaxia: Especial de Navidad",
                description = "Los Guardianes celebran Navidad de forma inesperada.",
                year = 2022,
                mediaType = MediaType.SPECIAL,
                chronologicalOrder = 32,
                releaseOrder = 30,
                rating = 7.6f,
                saga = Saga.MULTIVERSE_SAGA,
                marathon = Marathon.SPECIAL,
                infinityGems = emptyList(),
                isSpecial = true
            )
        )

        val characters = listOf(
            CharacterEntity(id = 1, name = "Steve Rogers", alias = "Capitán América",),
            CharacterEntity(id = 2, name = "Tony Stark", alias = "Iron Man",),
            CharacterEntity(id = 3, name = "Thor Odinson", alias = "Thor",),
            CharacterEntity(id = 4, name = "Bruce Banner", alias = "Hulk",),
            CharacterEntity(id = 5, name = "Natasha Romanoff", alias = "Viuda Negra",),
            CharacterEntity(id = 6, name = "Clint Barton", alias = "Ojo de Halcón",),
            CharacterEntity(id = 7, name = "Peter Parker", alias = "Spider-Man",),
            CharacterEntity(id = 8, name = "Stephen Strange", alias = "Doctor Strange",),
            CharacterEntity(id = 9, name = "T'Challa", alias = "Black Panther",),
            CharacterEntity(id = 10, name = "Carol Danvers", alias = "Capitana Marvel",),
            CharacterEntity(id = 11, name = "Scott Lang", alias = "Ant-Man",),
            CharacterEntity(id = 12, name = "Wanda Maximoff", alias = "Scarlet Witch",),
            CharacterEntity(id = 13, name = "Vision", alias = "Vision",),
            CharacterEntity(id = 14, name = "Sam Wilson", alias = "Falcon",),
            CharacterEntity(id = 15, name = "Bucky Barnes", alias = "Soldado de Invierno",),
            CharacterEntity(id = 16, name = "Peter Quill", alias = "Star-Lord",),
            CharacterEntity(id = 17, name = "Gamora", alias = "Gamora",),
            CharacterEntity(id = 18, name = "Drax", alias = "Drax",),
            CharacterEntity(id = 19, name = "Rocket", alias = "Rocket",),
            CharacterEntity(id = 20, name = "Groot", alias = "Groot",),
            CharacterEntity(id = 21, name = "Loki", alias = "Loki",),
            CharacterEntity(id = 22, name = "Shang-Chi", alias = "Shang-Chi",),
            CharacterEntity(id = 23, name = "Wade Wilson", alias = "Deadpool",),
            CharacterEntity(id = 24, name = "Logan", alias = "Wolverine",)
        )

        // Insertar películas
        repository.insertMovies(movies)

        // Insertar personajes
        repository.insertCharacters(characters)

        // Insertar relaciones película-personaje UNA POR UNA
        val crossRefs = listOf(
            // Iron Man
            1 to 2,
            // El Increíble Hulk
            2 to 4,
            // Iron Man 2
            3 to 2,
            // Thor
            4 to 3,
            // Capitán América
            5 to 1,
            // Los Vengadores
            6 to 1, 6 to 2, 6 to 3, 6 to 4, 6 to 5, 6 to 6,
            // Iron Man 3
            7 to 2,
            // Thor 2
            8 to 3,
            // Capitán América: Soldado de Invierno
            9 to 1, 9 to 5,
            // Guardianes de la Galaxia
            10 to 16, 10 to 17, 10 to 18, 10 to 19, 10 to 20,
            // Vengadores: La Era de Ultrón
            11 to 1, 11 to 2, 11 to 3, 11 to 4, 11 to 5, 11 to 6, 11 to 12,
            // Ant-Man
            12 to 11,
            // Capitán América: Civil War
            13 to 1, 13 to 2, 13 to 3, 13 to 9, 13 to 11,
            // Doctor Strange
            14 to 8,
            // Black Panther
            15 to 9,
            // Spider-Man: Homecoming
            16 to 7,
            // Thor: Ragnarok
            17 to 3, 17 to 21,
            // Ant-Man y The Wasp
            18 to 11,
            // Infinity War
            19 to 1, 19 to 2, 19 to 3, 19 to 4, 19 to 5, 19 to 6, 19 to 7, 19 to 8, 19 to 9, 19 to 10,
            19 to 16, 19 to 17, 19 to 18, 19 to 19, 19 to 20,
            // Capitana Marvel
            20 to 10,
            // Endgame
            21 to 1, 21 to 2, 21 to 3, 21 to 4, 21 to 5, 21 to 6, 21 to 10, 21 to 13,
            // WandaVision
            22 to 12, 22 to 13,
            // Falcon y el Soldado de Invierno
            23 to 14, 23 to 15,
            // Spider-Man: Far From Home
            24 to 7,
            // Shang-Chi
            25 to 22,
            // Loki
            27 to 21,
            // Doctor Strange 2
            31 to 8, 31 to 12,
            // Thor: Love and Thunder
            32 to 3,
            // Black Panther: Wakanda Forever
            33 to 9,
            // Deadpool & Wolverine
            37 to 23, 37 to 24
        )

        // Insertar cada relación
        for ((movieId, characterId) in crossRefs) {
            repository.insertMovieCharacterCrossRef(movieId, characterId)
        }
    }
}
