package com.example.marveltimeline.utils

import com.example.marveltimeline.data.local.entities.CharacterEntity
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
            // ========== SAGA DEL INFINITO ==========
            // MARATÓN 1: PRÓLOGOS DEL INFINITO
            MovieEntity(
                id = 1,
                title = "Guardianes de la Galaxia Vol. 1",
                description = "Un grupo de inadaptados intergalácticos se une para proteger la galaxia de un destructor apocalíptico.",
                year = 2014,
                mediaType = MediaType.MOVIE,
                chronologicalOrder = 11,
                releaseOrder = 10,
                rating = 8.0f,
                duration = 121,
                saga = Saga.INFINITY_SAGA,
                marathon = Marathon.MARATHON_1_PROLOGUE,
                infinityGems = listOf(InfinityGem.POWER_STONE)
            ),
            MovieEntity(
                id = 2,
                title = "Capitán América: El Primer Vengador",
                description = "Durante la Segunda Guerra Mundial, Steve Rogers se convierte en un súper soldado y lucha contra fuerzas oscuras.",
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
            MovieEntity(
                id = 3,
                title = "Agente Carter (One-Shot)",
                description = "Peggy Carter dirige la Unidad Táctica de Operaciones Estratégicas en una misión crítica.",
                year = 2013,
                mediaType = MediaType.ONE_SHOT,
                chronologicalOrder = 8,
                releaseOrder = 7,
                rating = 7.5f,
                saga = Saga.INFINITY_SAGA,
                marathon = Marathon.MARATHON_1_PROLOGUE,
                infinityGems = emptyList(),
                isOneShot = true
            ),
            MovieEntity(
                id = 4,
                title = "Capitana Marvel",
                description = "Carol Danvers descubre su verdadero pasado y sus extraordinarios poderes, convirtiéndose en una de las heroínas más poderosas del universo.",
                year = 2019,
                mediaType = MediaType.MOVIE,
                chronologicalOrder = 2,
                releaseOrder = 21,
                rating = 6.8f,
                duration = 123,
                saga = Saga.INFINITY_SAGA,
                marathon = Marathon.MARATHON_1_PROLOGUE,
                infinityGems = emptyList()
            ),

            // INTERLUDIO 1: AGENTE CARTER
            MovieEntity(
                id = 5,
                title = "Agente Carter (Serie)",
                description = "Peggy Carter encabeza la Unidad de Operaciones Estratégicas tras la Segunda Guerra Mundial en una serie de misiones peligrosas.",
                year = 2015,
                mediaType = MediaType.SERIES,
                chronologicalOrder = 2,
                releaseOrder = 13,
                rating = 7.8f,
                saga = Saga.INFINITY_SAGA,
                marathon = Marathon.INTERLUDE_1,
                infinityGems = emptyList()
            ),

            // MARATÓN 2: LA INICIATIVA VENGADORES
            MovieEntity(
                id = 6,
                title = "Iron Man",
                description = "Tony Stark, tras ser capturado y construir una armadura revolucionaria, regresa como superhéroe para vengarse de quienes lo traicionaron.",
                year = 2008,
                mediaType = MediaType.MOVIE,
                chronologicalOrder = 3,
                releaseOrder = 1,
                rating = 7.9f,
                duration = 126,
                saga = Saga.INFINITY_SAGA,
                marathon = Marathon.MARATHON_2_INITIATIVE,
                infinityGems = emptyList()
            ),
            MovieEntity(
                id = 7,
                title = "Iron Man 2",
                description = "Tony Stark enfrenta nuevas amenazas mientras mantiene su armadura en secreto y lidia con la presión del gobierno y sus rivales.",
                year = 2010,
                mediaType = MediaType.MOVIE,
                chronologicalOrder = 4,
                releaseOrder = 3,
                rating = 7.0f,
                duration = 124,
                saga = Saga.INFINITY_SAGA,
                marathon = Marathon.MARATHON_2_INITIATIVE,
                infinityGems = emptyList()
            ),
            MovieEntity(
                id = 8,
                title = "El Increíble Hulk",
                description = "Bruce Banner busca una cura para su transformación en Hulk mientras es perseguido por fuerzas militares que desean utilizarlo como arma.",
                year = 2008,
                mediaType = MediaType.MOVIE,
                chronologicalOrder = 5,
                releaseOrder = 2,
                rating = 6.6f,
                duration = 112,
                saga = Saga.INFINITY_SAGA,
                marathon = Marathon.MARATHON_2_INITIATIVE,
                infinityGems = emptyList()
            ),
            MovieEntity(
                id = 9,
                title = "El Consultor (One-Shot)",
                description = "Un agente de SHIELD recibe una misión especial que lo lleva a trabajar con un misterioso consultor en operaciones encubiertas.",
                year = 2011,
                mediaType = MediaType.ONE_SHOT,
                chronologicalOrder = 5,
                releaseOrder = 5,
                rating = 7.0f,
                saga = Saga.INFINITY_SAGA,
                marathon = Marathon.MARATHON_2_INITIATIVE,
                infinityGems = emptyList(),
                isOneShot = true
            ),
            MovieEntity(
                id = 10,
                title = "Thor",
                description = "El arrogante dios nórdico Thor es desterrado a la Tierra, donde debe aprender humildad y prepararse para una amenaza cósmica.",
                year = 2011,
                mediaType = MediaType.MOVIE,
                chronologicalOrder = 6,
                releaseOrder = 4,
                rating = 7.0f,
                duration = 115,
                saga = Saga.INFINITY_SAGA,
                marathon = Marathon.MARATHON_2_INITIATIVE,
                infinityGems = emptyList()
            ),
            MovieEntity(
                id = 11,
                title = "Algo Divertido Ocurrió de Camino al Martillo de Thor (One-Shot)",
                description = "Una comedia de acción que sigue varios intentos humorísticos de ladrones tratando de robar el Mjolnir después de que Thor lo deja en la Tierra.",
                year = 2011,
                mediaType = MediaType.ONE_SHOT,
                chronologicalOrder = 6,
                releaseOrder = 4,
                rating = 7.0f,
                saga = Saga.INFINITY_SAGA,
                marathon = Marathon.MARATHON_2_INITIATIVE,
                infinityGems = emptyList(),
                isOneShot = true
            ),
            MovieEntity(
                id = 12,
                title = "Los Vengadores",
                description = "Los héroes más poderosos de la Tierra se unen para detener una invasión alienígena y proteger el planeta de una amenaza sin precedentes.",
                year = 2012,
                mediaType = MediaType.MOVIE,
                chronologicalOrder = 7,
                releaseOrder = 6,
                rating = 8.0f,
                duration = 143,
                saga = Saga.INFINITY_SAGA,
                marathon = Marathon.MARATHON_2_INITIATIVE,
                infinityGems = listOf(InfinityGem.MIND_STONE)
            ),
            MovieEntity(
                id = 13,
                title = "Artículo 47 (One-Shot)",
                description = "Un veterano agente de SHIELD es reclutado para una misión especial que lo lleva a buscar un arma legendaria del pasado.",
                year = 2013,
                mediaType = MediaType.ONE_SHOT,
                chronologicalOrder = 14,
                releaseOrder = 12,
                rating = 7.2f,
                saga = Saga.INFINITY_SAGA,
                marathon = Marathon.MARATHON_2_INITIATIVE,
                infinityGems = emptyList(),
                isOneShot = true
            ),
            MovieEntity(
                id = 14,
                title = "Iron Man 3",
                description = "Tony Stark enfrenta al terrorista El Mandarín tras los eventos de Nueva York, descubriendo la verdad detrás de una conspiración global.",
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
                id = 15,
                title = "Todos Aclaman al Rey (One-Shot)",
                description = "Trevor Slattery espera en prisión mientras emergen nuevas verdades sobre la verdadera identidad del Mandarín y sus conexiones.",
                year = 2014,
                mediaType = MediaType.ONE_SHOT,
                chronologicalOrder = 8,
                releaseOrder = 8,
                rating = 6.9f,
                saga = Saga.INFINITY_SAGA,
                marathon = Marathon.MARATHON_2_INITIATIVE,
                infinityGems = emptyList(),
                isOneShot = true
            ),

            // INTERLUDIO 2
            MovieEntity(
                id = 16,
                title = "Agentes de SHIELD T1 (Eps 1-7)",
                description = "Phil Coulson encabeza un equipo especial de SHIELD para reclutar y entrenar a nuevos agentes mientras la organización se reconstruye.",
                year = 2013,
                mediaType = MediaType.SERIES,
                chronologicalOrder = 8,
                releaseOrder = 8,
                rating = 7.3f,
                saga = Saga.INFINITY_SAGA,
                marathon = Marathon.INTERLUDE_2,
                infinityGems = emptyList()
            ),
            MovieEntity(
                id = 17,
                title = "Thor: El Mundo Oscuro",
                description = "Thor debe unirse a su hermano Loki para salvar a los Nueve Reinos de una antigua civilización y una realidad oscura que emerge.",
                year = 2013,
                mediaType = MediaType.MOVIE,
                chronologicalOrder = 9,
                releaseOrder = 8,
                rating = 6.8f,
                duration = 112,
                saga = Saga.INFINITY_SAGA,
                marathon = Marathon.INTERLUDE_2,
                infinityGems = listOf(InfinityGem.REALITY_STONE)
            ),
            MovieEntity(
                id = 18,
                title = "Agentes de SHIELD T1 (Eps 8-15)",
                description = "El equipo de SHIELD continúa enfrentando amenazas mientras descubren una conspiración que sacude los cimientos de la organización.",
                year = 2013,
                mediaType = MediaType.SERIES,
                chronologicalOrder = 9,
                releaseOrder = 8,
                rating = 7.3f,
                saga = Saga.INFINITY_SAGA,
                marathon = Marathon.INTERLUDE_2,
                infinityGems = emptyList()
            ),

            // MARATÓN 3: EL INCIDENTE DE SOKOVIA
            MovieEntity(
                id = 19,
                title = "Capitán América: El Soldado de Invierno",
                description = "Steve Rogers descubre una conspiración dentro de SHIELD que lo lleva a confiar en su antiguo enemigo mientras lucha por la verdad.",
                year = 2014,
                mediaType = MediaType.MOVIE,
                chronologicalOrder = 10,
                releaseOrder = 9,
                rating = 7.7f,
                duration = 136,
                saga = Saga.INFINITY_SAGA,
                marathon = Marathon.MARATHON_3_SOKOVIA_INCIDENT,
                infinityGems = emptyList()
            ),
            MovieEntity(
                id = 20,
                title = "Agentes de SHIELD T1 (Eps 16-22) y T2 (Eps 1-20)",
                description = "SHIELD se reconstruye tras su caída mientras el equipo enfrenta nuevas amenazas y descubre secretos oscuros de su pasado.",
                year = 2014,
                mediaType = MediaType.SERIES,
                chronologicalOrder = 10,
                releaseOrder = 9,
                rating = 7.5f,
                saga = Saga.INFINITY_SAGA,
                marathon = Marathon.MARATHON_3_SOKOVIA_INCIDENT,
                infinityGems = emptyList()
            ),
            MovieEntity(
                id = 21,
                title = "Vengadores: La Era de Ultrón",
                description = "Los Vengadores deben detener a Ultrón, una inteligencia artificial creada por Tony Stark que busca la extinción humana.",
                year = 2015,
                mediaType = MediaType.MOVIE,
                chronologicalOrder = 13,
                releaseOrder = 11,
                rating = 7.3f,
                duration = 141,
                saga = Saga.INFINITY_SAGA,
                marathon = Marathon.MARATHON_3_SOKOVIA_INCIDENT,
                infinityGems = emptyList()
            ),
            MovieEntity(
                id = 22,
                title = "Agentes de SHIELD T2 (Eps 21-22)",
                description = "El final de la segunda temporada trae revelaciones sorprendentes y deja al equipo de SHIELD en una encrucijada.",
                year = 2015,
                mediaType = MediaType.SERIES,
                chronologicalOrder = 13,
                releaseOrder = 11,
                rating = 7.5f,
                saga = Saga.INFINITY_SAGA,
                marathon = Marathon.MARATHON_3_SOKOVIA_INCIDENT,
                infinityGems = emptyList()
            ),
            MovieEntity(
                id = 23,
                title = "Ant-Man",
                description = "Scott Lang, un ex-ladrón, debe convertirse en Ant-Man para ayudar a su mentor a proteger un secreto y salvar el mundo.",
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
                id = 24,
                title = "Agentes de SHIELD T3 (Eps 1-19)",
                description = "La tercera temporada presenta nuevas amenazas inhumanas mientras el equipo lucha por salvar a sus miembros de un destino oscuro.",
                year = 2015,
                mediaType = MediaType.SERIES,
                chronologicalOrder = 14,
                releaseOrder = 12,
                rating = 7.4f,
                saga = Saga.INFINITY_SAGA,
                marathon = Marathon.MARATHON_3_SOKOVIA_INCIDENT,
                infinityGems = emptyList()
            ),
            MovieEntity(
                id = 25,
                title = "Capitán América: Civil War",
                description = "Los Vengadores se dividen debido a diferencias políticas y morales, enfrentándose unos contra otros en una guerra civil.",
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
                id = 26,
                title = "Agentes de SHIELD T3 (Eps 20-22)",
                description = "El clímax de la tercera temporada trae consecuencias devastadoras que cambian el destino de todo el equipo.",
                year = 2016,
                mediaType = MediaType.SERIES,
                chronologicalOrder = 15,
                releaseOrder = 13,
                rating = 7.4f,
                saga = Saga.INFINITY_SAGA,
                marathon = Marathon.MARATHON_3_SOKOVIA_INCIDENT,
                infinityGems = emptyList()
            ),

            // INTERLUDIO 3
            MovieEntity(
                id = 27,
                title = "Black Panther",
                description = "T'Challa regresa a Wakanda para asumir el trono de su nación africana y proteger su tecnología avanzada de amenazas externas.",
                year = 2018,
                mediaType = MediaType.MOVIE,
                chronologicalOrder = 16,
                releaseOrder = 18,
                rating = 7.3f,
                duration = 134,
                saga = Saga.INFINITY_SAGA,
                marathon = Marathon.INTERLUDE_3,
                infinityGems = emptyList()
            ),
            MovieEntity(
                id = 28,
                title = "Spider-Man: Homecoming",
                description = "Peter Parker equilibra su vida de estudiante con sus nuevas responsabilidades como superhéroe bajo la mentoría de Tony Stark.",
                year = 2017,
                mediaType = MediaType.MOVIE,
                chronologicalOrder = 17,
                releaseOrder = 16,
                rating = 7.4f,
                duration = 133,
                saga = Saga.INFINITY_SAGA,
                marathon = Marathon.INTERLUDE_3,
                infinityGems = emptyList()
            ),
            MovieEntity(
                id = 29,
                title = "Agentes de SHIELD T4 (Eps 1-8)",
                description = "Los primeros episodios de la cuarta temporada introducen una amenaza intangible que posee a los humanos con nuevos poderes.",
                year = 2016,
                mediaType = MediaType.SERIES,
                chronologicalOrder = 17,
                releaseOrder = 16,
                rating = 7.6f,
                saga = Saga.INFINITY_SAGA,
                marathon = Marathon.INTERLUDE_3,
                infinityGems = emptyList()
            ),
            MovieEntity(
                id = 30,
                title = "Slingshot",
                description = "Una serie spin-off que sigue a Yo-Yo Rodriguez en misiones especiales durante los eventos de Agentes de SHIELD.",
                year = 2016,
                mediaType = MediaType.SERIES,
                chronologicalOrder = 17,
                releaseOrder = 16,
                rating = 7.2f,
                saga = Saga.INFINITY_SAGA,
                marathon = Marathon.INTERLUDE_3,
                infinityGems = emptyList()
            ),
            MovieEntity(
                id = 31,
                title = "Doctor Strange",
                description = "Un cirujano prodigioso busca sanación tras un accidente devastador y descubre un mundo oculto de magia y misticismo.",
                year = 2016,
                mediaType = MediaType.MOVIE,
                chronologicalOrder = 18,
                releaseOrder = 14,
                rating = 7.5f,
                duration = 115,
                saga = Saga.INFINITY_SAGA,
                marathon = Marathon.INTERLUDE_3,
                infinityGems = listOf(InfinityGem.TIME_STONE)
            ),
            MovieEntity(
                id = 32,
                title = "Agentes de SHIELD T4 (Eps 9-22) y T5",
                description = "La continuación de la cuarta temporada y toda la quinta traen más misterios, revelaciones y una amenaza apocalíptica del futuro.",
                year = 2017,
                mediaType = MediaType.SERIES,
                chronologicalOrder = 18,
                releaseOrder = 14,
                rating = 7.5f,
                saga = Saga.INFINITY_SAGA,
                marathon = Marathon.INTERLUDE_3,
                infinityGems = emptyList()
            ),
            MovieEntity(
                id = 33,
                title = "Ant-Man y The Wasp",
                description = "Scott Lang y Hope van Dyne trabajan juntos para rescatar a la madre de Hope del Reino Cuántico en una peligrosa misión.",
                year = 2018,
                mediaType = MediaType.MOVIE,
                chronologicalOrder = 20,
                releaseOrder = 20,
                rating = 7.0f,
                duration = 118,
                saga = Saga.INFINITY_SAGA,
                marathon = Marathon.INTERLUDE_3,
                infinityGems = emptyList()
            ),

            // MARATÓN 4: LAS GUERRAS DEL INFINITO
            MovieEntity(
                id = 34,
                title = "Guardianes de la Galaxia Vol. 2",
                description = "Los Guardianes descubren los misterios del verdadero padre de Peter Quill mientras luchan contra nuevas amenazas cósmicas.",
                year = 2017,
                mediaType = MediaType.MOVIE,
                chronologicalOrder = 12,
                releaseOrder = 15,
                rating = 7.6f,
                duration = 136,
                saga = Saga.INFINITY_SAGA,
                marathon = Marathon.MARATHON_4_INFINITY_WARS,
                infinityGems = emptyList()
            ),
            MovieEntity(
                id = 35,
                title = "Thor: Ragnarok",
                description = "Thor es encarcelado en un planeta alienígena lejano y debe escapar y reunir fuerzas para salvar Asgard de la destrucción profetizada.",
                year = 2017,
                mediaType = MediaType.MOVIE,
                chronologicalOrder = 19,
                releaseOrder = 17,
                rating = 7.9f,
                duration = 130,
                saga = Saga.INFINITY_SAGA,
                marathon = Marathon.MARATHON_4_INFINITY_WARS,
                infinityGems = emptyList()
            ),
            MovieEntity(
                id = 36,
                title = "Vengadores: Infinity War",
                description = "Los Vengadores se enfrentan a Thanos en una batalla épica mientras luchan por proteger la Piedra del Infinito y el destino del universo.",
                year = 2018,
                mediaType = MediaType.MOVIE,
                chronologicalOrder = 21,
                releaseOrder = 19,
                rating = 8.4f,
                duration = 149,
                saga = Saga.INFINITY_SAGA,
                marathon = Marathon.MARATHON_4_INFINITY_WARS,
                infinityGems = listOf(InfinityGem.SOUL_STONE)
            ),
            MovieEntity(
                id = 37,
                title = "Vengadores: Endgame",
                description = "Los Vengadores restantes se unen en una última misión desesperada para revertir las acciones de Thanos y restaurar el universo.",
                year = 2019,
                mediaType = MediaType.MOVIE,
                chronologicalOrder = 22,
                releaseOrder = 22,
                rating = 8.4f,
                duration = 181,
                saga = Saga.INFINITY_SAGA,
                marathon = Marathon.MARATHON_4_INFINITY_WARS,
                infinityGems = emptyList()
            ),

            // EPÍLOGOS DEL INFINITO
            MovieEntity(
                id = 38,
                title = "Spider-Man: Far From Home",
                description = "Peter Parker intenta disfrutar unas vacaciones en Europa pero es reclutado para una nueva amenaza que genera conflicto sobre su identidad.",
                year = 2019,
                mediaType = MediaType.MOVIE,
                chronologicalOrder = 25,
                releaseOrder = 23,
                rating = 7.4f,
                duration = 129,
                saga = Saga.INFINITY_SAGA,
                marathon = Marathon.INFINITY_EPILOGUE,
                infinityGems = emptyList()
            ),
            MovieEntity(
                id = 39,
                title = "Thor: Love and Thunder",
                description = "Thor busca la paz interior pero es reclutado para una nueva amenaza, reencontrándose con su antiguo amor Jane Foster.",
                year = 2022,
                mediaType = MediaType.MOVIE,
                chronologicalOrder = 32,
                releaseOrder = 29,
                rating = 6.2f,
                duration = 119,
                saga = Saga.INFINITY_SAGA,
                marathon = Marathon.INFINITY_EPILOGUE,
                infinityGems = emptyList()
            ),
            MovieEntity(
                id = 40,
                title = "Guardianes de la Galaxia: Especial de Navidad",
                description = "Los Guardianes celebran Navidad de forma inesperada en un especial cómico y emotivo.",
                year = 2022,
                mediaType = MediaType.SPECIAL,
                chronologicalOrder = 32,
                releaseOrder = 30,
                rating = 7.6f,
                saga = Saga.INFINITY_SAGA,
                marathon = Marathon.INFINITY_EPILOGUE,
                infinityGems = emptyList(),
                isSpecial = true
            ),
            MovieEntity(
                id = 41,
                title = "Guardianes de la Galaxia Vol. 3",
                description = "Los Guardianes emprenden una peligrosa misión para salvar a uno de los suyos, enfrentándose a su pasado más oscuro.",
                year = 2023,
                mediaType = MediaType.MOVIE,
                chronologicalOrder = 35,
                releaseOrder = 32,
                rating = 7.9f,
                duration = 150,
                saga = Saga.INFINITY_SAGA,
                marathon = Marathon.INFINITY_EPILOGUE,
                infinityGems = emptyList()
            ),
            MovieEntity(
                id = 42,
                title = "Hawkeye",
                description = "Clint Barton entrena a la joven Kate Bishop como su sucesora mientras enfrenta su pasado y deuda con la mafia.",
                year = 2021,
                mediaType = MediaType.SERIES,
                chronologicalOrder = 29,
                releaseOrder = 28,
                rating = 7.4f,
                saga = Saga.INFINITY_SAGA,
                marathon = Marathon.INFINITY_EPILOGUE,
                infinityGems = emptyList(),
                hasExternalConnections = true,
                externalConnectionsJson = """{\"Series\": [\"Echo\", \"Daredevil: Born Again\"], \"Retro Maratones\": [\"Defenders\"]}"""
            ),
            MovieEntity(
                id = 43,
                title = "Agentes de SHIELD T6 y T7",
                description = "Las temporadas finales de Agentes de SHIELD traen cierres inesperados y revelaciones que redefinen el futuro del equipo.",
                year = 2019,
                mediaType = MediaType.SERIES,
                chronologicalOrder = 26,
                releaseOrder = 24,
                rating = 7.3f,
                saga = Saga.INFINITY_SAGA,
                marathon = Marathon.INFINITY_EPILOGUE,
                infinityGems = emptyList()
            ),

            // ========== SAGA DEL MULTIVERSO ==========

            // MARATÓN 5: PELIGRO MULTIVERSO
            MovieEntity(
                id = 44,
                title = "Loki Temporada 1",
                description = "El Dios del Engaño es capturado por la Autoridad de Variación Temporal y debe enfrentar variantes de sí mismo a través del multiverso.",
                year = 2021,
                mediaType = MediaType.SERIES,
                chronologicalOrder = 27,
                releaseOrder = 26,
                rating = 8.2f,
                saga = Saga.MULTIVERSE_SAGA,
                marathon = Marathon.MARATHON_5_MULTIVERSE_DANGER,
                infinityGems = emptyList(),
                isAlternateUniverse = true
            ),
            MovieEntity(
                id = 45,
                title = "Ant-Man y The Wasp: Quantumania",
                description = "La familia de Scott Lang explora el Reino Cuántico y enfrenta a una amenaza multiversal que cambia todo.",
                year = 2023,
                mediaType = MediaType.MOVIE,
                chronologicalOrder = 34,
                releaseOrder = 31,
                rating = 6.0f,
                duration = 124,
                saga = Saga.MULTIVERSE_SAGA,
                marathon = Marathon.MARATHON_5_MULTIVERSE_DANGER,
                infinityGems = emptyList()
            ),
            MovieEntity(
                id = 46,
                title = "Loki Temporada 2",
                description = "Loki continúa sus aventuras con la TVA mientras desentraña los secretos de la realidad y el destino mismo.",
                year = 2023,
                mediaType = MediaType.SERIES,
                chronologicalOrder = 37,
                releaseOrder = 34,
                rating = 8.1f,
                saga = Saga.MULTIVERSE_SAGA,
                marathon = Marathon.MARATHON_5_MULTIVERSE_DANGER,
                infinityGems = emptyList(),
                isAlternateUniverse = true
            ),

            // INTERLUDIO MULTIVERSAL
            MovieEntity(
                id = 47,
                title = "What If...? Temporada 1",
                description = "La Cronista explora líneas temporales alternativas del MCU mostrando historias que nunca fueron.",
                year = 2021,
                mediaType = MediaType.SERIES,
                chronologicalOrder = 28,
                releaseOrder = 27,
                rating = 7.4f,
                saga = Saga.MULTIVERSE_SAGA,
                marathon = Marathon.INTERLUDE_MULTIVERSE,
                infinityGems = emptyList()
            ),
            MovieEntity(
                id = 48,
                title = "Deadpool & Wolverine",
                description = "Wade Wilson y Logan se unen en una aventura épica del multiverso que promete cambiar el MCU por completo.",
                year = 2024,
                mediaType = MediaType.MOVIE,
                chronologicalOrder = 38,
                releaseOrder = 35,
                rating = 7.8f,
                duration = 128,
                saga = Saga.MULTIVERSE_SAGA,
                marathon = Marathon.INTERLUDE_MULTIVERSE,
                infinityGems = emptyList(),
                isAlternateUniverse = true,
                hasExternalConnections = true,
                externalConnectionsJson = """{\"Retro Maratones\": [\"Deadpool\", \"Mutantes\"]}"""
            ),
            MovieEntity(
                id = 49,
                title = "Spider-Man: No Way Home",
                description = "Peter Parker debe enfrentar las consecuencias del multiverso cuando su identidad es revelada, trayendo enemigos de otros universos.",
                year = 2021,
                mediaType = MediaType.MOVIE,
                chronologicalOrder = 30,
                releaseOrder = 27,
                rating = 8.2f,
                duration = 148,
                saga = Saga.MULTIVERSE_SAGA,
                marathon = Marathon.INTERLUDE_MULTIVERSE,
                infinityGems = emptyList(),
                hasExternalConnections = true,
                externalConnectionsJson = """{\"Retro Maratones\": [\"Arácnido\"]}"""
            ),

            // MARATÓN 6: LOCURA DE BRUJAS
            MovieEntity(
                id = 50,
                title = "WandaVision",
                description = "Wanda Maximoff y Visión viven una vida suburbana en una realidad alternativa de sitcoms que esconde un propósito oscuro.",
                year = 2021,
                mediaType = MediaType.SERIES,
                chronologicalOrder = 23,
                releaseOrder = 23,
                rating = 7.9f,
                saga = Saga.MULTIVERSE_SAGA,
                marathon = Marathon.MARATHON_6_WITCHES_MADNESS,
                infinityGems = emptyList(),
                hasExternalConnections = true,
                externalConnectionsJson = """{\"Series\": [\"Agatha\"]}"""
            ),
            MovieEntity(
                id = 51,
                title = "Doctor Strange: Multiverse of Madness",
                description = "El Doctor Strange viaja a través del multiverso buscando ayuda, enfrentándose a nuevas amenazas y posibilidades infinitas.",
                year = 2022,
                mediaType = MediaType.MOVIE,
                chronologicalOrder = 31,
                releaseOrder = 28,
                rating = 6.9f,
                duration = 126,
                saga = Saga.MULTIVERSE_SAGA,
                marathon = Marathon.MARATHON_6_WITCHES_MADNESS,
                infinityGems = emptyList(),
                hasExternalConnections = true,
                externalConnectionsJson = """{\"Series\": [\"Agatha\"]}"""
            ),

            // INTERLUDIO 4
            MovieEntity(
                id = 52,
                title = "Shang-Chi",
                description = "Shang-Chi debe confrontar el pasado que creía haber dejado atrás cuando su padre lo recluta para una misión mortal.",
                year = 2021,
                mediaType = MediaType.MOVIE,
                chronologicalOrder = 26,
                releaseOrder = 25,
                rating = 7.4f,
                duration = 132,
                saga = Saga.MULTIVERSE_SAGA,
                marathon = Marathon.INTERLUDE_4,
                infinityGems = emptyList()
            ),
            MovieEntity(
                id = 53,
                title = "The Marvels",
                description = "Carol Danvers, Kamala Khan y Monica Rambeau descubren que sus poderes están conectados y deben trabajar juntas contra una amenaza cósmica.",
                year = 2023,
                mediaType = MediaType.MOVIE,
                chronologicalOrder = 36,
                releaseOrder = 33,
                rating = 5.5f,
                duration = 105,
                saga = Saga.MULTIVERSE_SAGA,
                marathon = Marathon.INTERLUDE_4,
                infinityGems = emptyList(),
                hasExternalConnections = true,
                externalConnectionsJson = """{\"Series\": [\"Ms. Marvel\"]}"""
            ),
            MovieEntity(
                id = 54,
                title = "What If...? Temporada 2 y 3",
                description = "Más exploraciones de líneas temporales alternativas del MCU que muestran cómo pequeños cambios crean universos completamente diferentes.",
                year = 2023,
                mediaType = MediaType.SERIES,
                chronologicalOrder = 28,
                releaseOrder = 27,
                rating = 7.4f,
                saga = Saga.MULTIVERSE_SAGA,
                marathon = Marathon.INTERLUDE_4,
                infinityGems = emptyList(),
                isAlternateUniverse = true
            ),

            // MARATÓN 7: EL MUNDO SE PREPARA
            MovieEntity(
                id = 55,
                title = "Black Panther: Wakanda Forever",
                description = "Los Wakandanos luchan por proteger su nación y sus secretos mientras enfrentan nuevas amenazas submarinas y políticas.",
                year = 2022,
                mediaType = MediaType.MOVIE,
                chronologicalOrder = 33,
                releaseOrder = 30,
                rating = 6.7f,
                duration = 161,
                saga = Saga.MULTIVERSE_SAGA,
                marathon = Marathon.MARATHON_7_WORLD_PREPARES,
                infinityGems = emptyList(),
                hasExternalConnections = true,
                externalConnectionsJson = """{\"Series\": [\"Falcon y el Soldado de Invierno\", \"Iron Heart\"]}"""
            ),
            MovieEntity(
                id = 56,
                title = "Capitán América: Un Nuevo Mundo",
                description = "Sam Wilson asume oficialmente el manto de Capitán América en una misión diplomática que se convierte en una aventura de alcance mundial.",
                year = 2025,
                mediaType = MediaType.MOVIE,
                chronologicalOrder = 39,
                releaseOrder = 36,
                rating = 7.0f,
                duration = 130,
                saga = Saga.MULTIVERSE_SAGA,
                marathon = Marathon.MARATHON_7_WORLD_PREPARES,
                infinityGems = emptyList(),
                hasExternalConnections = true,
                externalConnectionsJson = """{\"Series\": [\"Falcon y el Soldado de Invierno\"]}"""
            ),
            MovieEntity(
                id = 57,
                title = "Thunderbolts*",
                description = "Un equipo de antihéroes y villanos reformados es reclutado para una misión especial que cuestiona sus lealtades y principios.",
                year = 2025,
                mediaType = MediaType.MOVIE,
                chronologicalOrder = 40,
                releaseOrder = 37,
                rating = 7.0f,
                duration = 130,
                saga = Saga.MULTIVERSE_SAGA,
                marathon = Marathon.MARATHON_7_WORLD_PREPARES,
                infinityGems = emptyList()
            ),

            // MARATÓN 8: EL MULTIVERSO EXPLOTA
            MovieEntity(
                id = 58,
                title = "Los 4 Fantásticos: Primeros Pasos",
                description = "Reed Richards, Sue Storm, Johnny Storm y Ben Grimm se convierten en los primeros superhéroes en una era de exploración multiversal.",
                year = 2025,
                mediaType = MediaType.MOVIE,
                chronologicalOrder = 41,
                releaseOrder = 38,
                rating = 7.0f,
                duration = 130,
                saga = Saga.MULTIVERSE_SAGA,
                marathon = Marathon.MARATHON_8_MULTIVERSE_EXPLODES,
                infinityGems = emptyList(),
                isAlternateUniverse = true
            ),
            MovieEntity(
                id = 59,
                title = "Vengadores: Doomsday",
                description = "Los Vengadores enfrentan una amenaza apocalíptica de proporciones multiversales que pone en duda su capacidad para salvar los mundos.",
                year = 2026,
                mediaType = MediaType.MOVIE,
                chronologicalOrder = 42,
                releaseOrder = 39,
                rating = 7.0f,
                duration = 150,
                saga = Saga.MULTIVERSE_SAGA,
                marathon = Marathon.MARATHON_8_MULTIVERSE_EXPLODES,
                infinityGems = emptyList()
            ),
            MovieEntity(
                id = 60,
                title = "Vengadores: Secret Wars",
                description = "La batalla final por el destino del multiverso. Los Vengadores luchan por salvar todos los universos en una guerra definitiva.",
                year = 2027,
                mediaType = MediaType.MOVIE,
                chronologicalOrder = 43,
                releaseOrder = 40,
                rating = 8.0f,
                duration = 180,
                saga = Saga.MULTIVERSE_SAGA,
                marathon = Marathon.MARATHON_8_MULTIVERSE_EXPLODES,
                infinityGems = emptyList()
            )
        )

        val characters = listOf(
            CharacterEntity(id = 1, name = "Steve Rogers", alias = "Capitán América"),
            CharacterEntity(id = 2, name = "Tony Stark", alias = "Iron Man"),
            CharacterEntity(id = 3, name = "Thor Odinson", alias = "Thor"),
            CharacterEntity(id = 4, name = "Bruce Banner", alias = "Hulk"),
            CharacterEntity(id = 5, name = "Natasha Romanoff", alias = "Viuda Negra"),
            CharacterEntity(id = 6, name = "Clint Barton", alias = "Ojo de Halcón"),
            CharacterEntity(id = 7, name = "Peter Parker", alias = "Spider-Man"),
            CharacterEntity(id = 8, name = "Stephen Strange", alias = "Doctor Strange"),
            CharacterEntity(id = 9, name = "T'Challa", alias = "Black Panther"),
            CharacterEntity(id = 10, name = "Carol Danvers", alias = "Capitana Marvel"),
            CharacterEntity(id = 11, name = "Scott Lang", alias = "Ant-Man"),
            CharacterEntity(id = 12, name = "Wanda Maximoff", alias = "Scarlet Witch"),
            CharacterEntity(id = 13, name = "Vision", alias = "Vision"),
            CharacterEntity(id = 14, name = "Sam Wilson", alias = "Falcon"),
            CharacterEntity(id = 15, name = "Bucky Barnes", alias = "Soldado de Invierno"),
            CharacterEntity(id = 16, name = "Peter Quill", alias = "Star-Lord"),
            CharacterEntity(id = 17, name = "Gamora", alias = "Gamora"),
            CharacterEntity(id = 18, name = "Drax", alias = "Drax"),
            CharacterEntity(id = 19, name = "Rocket", alias = "Rocket"),
            CharacterEntity(id = 20, name = "Groot", alias = "Groot"),
            CharacterEntity(id = 21, name = "Loki", alias = "Loki"),
            CharacterEntity(id = 22, name = "Shang-Chi", alias = "Shang-Chi"),
            CharacterEntity(id = 23, name = "Wade Wilson", alias = "Deadpool"),
            CharacterEntity(id = 24, name = "Logan", alias = "Wolverine"),
            CharacterEntity(id = 25, name = "Trevor Slattery", alias = "Trevor Slattery")
        )

        repository.insertMovies(movies)
        repository.insertCharacters(characters)

        // Relaciones película-personaje (REMAPEADAS CON IDS CORRECTOS)
        val crossRefs = listOf(
            // Maratón 1
            1 to 16, 1 to 17, 1 to 18, 1 to 19, 1 to 20, // Guardianes Vol 1
            2 to 1, // Cap América FA
            4 to 10, // Capitana Marvel

            // Maratón 2
            6 to 2, // Iron Man 1
            7 to 2, 7 to 5, // Iron Man 2 + Viuda Negra
            8 to 4, // Hulk
            10 to 3, // Thor
            12 to 1, 12 to 2, 12 to 3, 12 to 4, 12 to 5, 12 to 6, // Vengadores
            14 to 2, // Iron Man 3
            15 to 2, 15 to 25, // Todos aclaman al rey - Tony Stark + Trevor Slattery

            // Interludio 2
            17 to 3, 17 to 21, // Thor 2 + Loki

            // Maratón 3
            19 to 1, 19 to 5, 19 to 15, // Cap América Winter Soldier + Bucky
            21 to 1, 21 to 2, 21 to 3, 21 to 4, 21 to 5, 21 to 6, 21 to 12, 21 to 13, // Ultrón + Vision
            23 to 11, // Ant-Man
            25 to 1, 25 to 2, 25 to 3, 25 to 5, 25 to 6, 25 to 7, 25 to 9, 25 to 11, 25 to 12, 25 to 13, 25 to 14, 25 to 15, // Civil War - TODOS

            // Interludio 3
            27 to 9, // Black Panther
            28 to 2, 28 to 7, // Spider-Man Homecoming + Iron Man
            31 to 8, // Doctor Strange
            33 to 11, // Ant-Man y Wasp

            // Maratón 4
            34 to 16, 34 to 17, 34 to 18, 34 to 19, 34 to 20, // Guardianes Vol 2
            35 to 3, 35 to 4, // Thor Ragnarok + Hulk (NO Loki)
            36 to 1, 36 to 2, 36 to 3, 36 to 4, 36 to 5, 36 to 6, 36 to 7, 36 to 8, 36 to 9, 36 to 10, // Infinity War - Vengadores originales
            36 to 12, 36 to 13, 36 to 14, 36 to 15, // + Wanda, Vision, Falcon, Bucky
            36 to 16, 36 to 17, 36 to 18, 36 to 19, 36 to 20, // + Guardianes
            37 to 1, 37 to 2, 37 to 3, 37 to 4, 37 to 5, 37 to 6, 37 to 7, 37 to 8, 37 to 10, 37 to 11, // Endgame - TODOS los Vengadores + Spider-Man
            37 to 12, 37 to 13, 37 to 14, 37 to 15, // + Wanda, Vision, Falcon, Bucky
            37 to 16, 37 to 17, 37 to 18, 37 to 19, 37 to 20, // + Guardianes

            // Epílogos
            38 to 7, // Spider-Man FFH
            39 to 3, 39 to 16, 39 to 17, 39 to 18, 39 to 19, 39 to 20, // Thor LAT + Guardianes
            41 to 16, 41 to 17, 41 to 18, 41 to 19, 41 to 20, // Guardianes Vol 3

            // Multiverso
            44 to 21, // Loki
            48 to 23, 48 to 24, // Deadpool y Wolverine
            49 to 7, 49 to 8, // Spider-Man NWH + Doctor Strange
            50 to 12, 50 to 13, // WandaVision
            51 to 8, 51 to 12, // Doctor Strange MOM
            52 to 22, // Shang-Chi
            55 to 9, // Black Panther WF
            56 to 14, // Cap América BNW - Sam Wilson (NO Steve Rogers)
            59 to 1, 59 to 2, 59 to 3, 59 to 4, 59 to 5, 59 to 6, 59 to 7, 59 to 8, 59 to 9, 59 to 10, // Doomsday - Todos los Vengadores principales
            59 to 11, 59 to 12, 59 to 14, // + Ant-Man, Wanda, Falcon
            60 to 1, 60 to 2, 60 to 3, 60 to 4, 60 to 5, 60 to 6, 60 to 7, 60 to 8, 60 to 9, 60 to 10, // Secret Wars - Todos los Vengadores
            60 to 11, 60 to 12, 60 to 14, 60 to 16, 60 to 17, 60 to 18, 60 to 19, 60 to 20 // + Ant-Man, Wanda, Falcon, Guardianes
        )

        for ((movieId, characterId) in crossRefs) {
            repository.insertMovieCharacterCrossRef(movieId, characterId)
        }
    }
}