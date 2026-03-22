package com.example.appcity.data.repository

import com.example.appcity.R
import com.example.appcity.domain.model.City
import com.example.appcity.domain.model.Recommendation
import javax.inject.Inject

val citiesMockData = listOf(
    City(
        id = "paris_01",
        name = "Paris",
        country = "França",
        continent = "Europa",
        description = "Descubra tesouros escondidos no coração da Europa",
        image = R.drawable.paris,
        recommendations = listOf(
            Recommendation(
                id = "paris_rec_01",
                placeName = "Torre Eiffel",
                description = "O icônico monumento de ferro forjado, símbolo da França, oferecendo vistas panorâmicas da cidade luz.",
                imageUrl = "https://as1.ftcdn.net/v2/jpg/02/73/03/02/1000_F_273030277_v8roAx6Z4kclxzNcBUIavuLitEfZySij.jpg",
                hoursOfOperation = listOf(
                    "Diariamente" to "05:00 - 00:00"
                )
            ),
            Recommendation(
                id = "paris_rec_02",
                placeName = "Museu do Louvre",
                description = "Antigo palácio real que abriga a famosa Mona Lisa e milhares de obras de arte históricas e antiguidades.",
                imageUrl = "https://as1.ftcdn.net/v2/jpg/04/80/02/26/1000_F_480022692_NubB40vKM11XQx6Lkv4OShGXvqClnhWg.jpg",
                listOf(
                    "Segunda" to "Fechado",
                    "Terça" to "10:00 - 20:00",
                    "Quarta" to "10:00 - 18:00"
                )

            ),
            Recommendation(
                id = "paris_rec_03",
                placeName = "Catedral de Notre-Dame",
                description = "Obra-prima da arquitetura gótica medieval, conhecida por suas gárgulas e vitrais espetaculares.",
                imageUrl = "https://as1.ftcdn.net/v2/jpg/02/32/17/40/1000_F_232174065_UwQkNBbe83OeBseRYN9EHoIIsKAnsYnD.jpg",
                listOf(
                    "Segunda" to "Fechado",
                    "Terça" to "10:00 - 20:00",
                    "Quarta" to "10:00 - 18:00"
                )

            )
        )
    ),
    City(
        id = "tokyo_01",
        name = "Tóquio",
        country = "Japão", // Campo adicionado
        continent = "Ásia", // Campo adicionado
        description = "Explore a fusão perfeita entre a tradição milenar e a vanguarda tecnológica do Japão.", // Descrição adicionada
        image = R.drawable.tokyo,
        recommendations = listOf(
            Recommendation(
                id = "tokyo_rec_01",
                placeName = "Distrito Fictício Akihabara Neon",
                description = "Um local futurista e vibrante, centro da cultura otaku, repleto de arcades, eletrônicos e luzes neon cintilantes.",
                imageUrl = "https://as1.ftcdn.net/v2/jpg/02/88/08/00/1000_F_288080082_2mWBDyK1DFIuNsS3AIP5ZWWEn8eGTvYM.jpg",
                listOf(
                    "Segunda" to "Fechado",
                    "Terça" to "10:00 - 20:00",
                    "Quarta" to "10:00 - 18:00"
                )

            ),
            Recommendation(
                id = "tokyo_rec_02",
                placeName = "Shibuya Crossing",
                description = "O cruzamento de pedestres mais movimentado do mundo. Uma experiência caótica e fascinante de movimento humano.",
                imageUrl = "https://as1.ftcdn.net/v2/jpg/01/62/13/18/1000_F_162131810_Tp0BZ2qKfTmhY7SPNEVAX9zgOXEOIY6b.jpg",
                listOf(
                    "Segunda" to "Fechado",
                    "Terça" to "10:00 - 20:00",
                    "Quarta" to "10:00 - 18:00"
                )

            ),
            Recommendation(
                id = "tokyo_rec_03",
                placeName = "Templo Senso-ji",
                description = "O templo budista mais antigo de Tóquio, localizado no coração do bairro histórico de Asakusa.",
                imageUrl = "https://as2.ftcdn.net/v2/jpg/09/24/41/99/1000_F_924419921_dasxzbWV1GNLPtKhBjKrU2fObuJMm94A.jpg",
                listOf(
                    "Segunda" to "Fechado",
                    "Terça" to "10:00 - 20:00",
                    "Quarta" to "10:00 - 18:00"
                )
            )
        )
    ),
    City(
        id = "nyc_01",
        name = "Nova York",
        country = "EUA", // Campo adicionado
        continent = "América do Norte", // Campo adicionado
        description = "Sinta a energia inesgotável da cidade que nunca dorme e seus marcos mundialmente famosos.", // Descrição adicionada
        image = R.drawable.new_york,
        recommendations = listOf(
            Recommendation(
                id = "nyc_rec_01",
                placeName = "Central Park",
                description = "O vasto oásis verde de Manhattan, ideal para caminhadas, piqueniques e um refúgio da selva de pedra.",
                imageUrl = "https://as1.ftcdn.net/jpg/01/04/30/44/1000_F_104304458_nlaZTgATEsxBYiQDMtfjcaLCmDZzo4yR.jpg",
                listOf(
                    "Segunda" to "Fechado",
                    "Terça" to "10:00 - 20:00",
                    "Quarta" to "10:00 - 18:00"
                )
            ),
            Recommendation(
                id = "nyc_rec_02",
                placeName = "Estátua da Liberdade",
                description = "O símbolo universal de liberdade e democracia, situado na Ilha da Liberdade na baía de Nova York.",
                imageUrl = "https://as2.ftcdn.net/v2/jpg/18/54/12/57/1000_F_1854125781_RFtKx8OyxwzjitdzBiamI3RvUGqSpsEn.jpg",
                listOf(
                    "Segunda" to "Fechado",
                    "Terça" to "10:00 - 20:00",
                    "Quarta" to "10:00 - 18:00"
                )
            ),
            Recommendation(
                id = "nyc_rec_03",
                placeName = "Times Square",
                description = "O coração pulsante da Broadway, famoso por seus painéis publicitários gigantes e multidões incessantes.",
                imageUrl = "https://as2.ftcdn.net/v2/jpg/03/12/08/71/1000_F_312087150_C20EZOLvh9j2d9ENorUDYA8VGK0oS3RU.jpg",
                listOf(
                    "Segunda" to "Fechado",
                    "Terça" to "10:00 - 20:00",
                    "Quarta" to "10:00 - 18:00"
                )
            )
        )
    ),
    City(
        id = "lon_01",
        name = "Londres",
        country = "Reino Unido", // Campo adicionado
        continent = "Europa", // Campo adicionado
        description = "Viaje pela história e realeza na capital britânica, um centro global de cultura e finanças.", // Descrição adicionada
        image = R.drawable.london,
        recommendations = listOf(
            Recommendation(
                id = "lon_rec_01",
                placeName = "Big Ben e Casas do Parlamento",
                description = "O icônico relógio e sede do governo do Reino Unido, marcos essenciais da paisagem londrina.",
                imageUrl = "https://as1.ftcdn.net/v2/jpg/02/25/64/94/1000_F_225649470_f7qS2LL0hjtYWK77TFOGSDeK8cMv0R1V.jpg",
                listOf(
                    "Segunda" to "Fechado",
                    "Terça" to "10:00 - 20:00",
                    "Quarta" to "10:00 - 18:00"
                )
            ),
            Recommendation(
                id = "lon_rec_02",
                placeName = "London Eye",
                description = "Roda-gigante de observação na margem sul do Rio Tâmisa, oferecendo vistas espetaculares.",
                imageUrl = "https://as2.ftcdn.net/v2/jpg/02/13/65/75/1000_F_213657501_Wm6Avpv6dSqw8k5crkHwR57jXBpZR1ao.jpg",
                listOf(
                    "Segunda" to "Fechado",
                    "Terça" to "10:00 - 20:00",
                    "Quarta" to "10:00 - 18:00"
                )
            ),
            Recommendation(
                id = "lon_rec_03",
                placeName = "Museu Britânico",
                description = "Museu de história e cultura humana de renome mundial, com entrada gratuita.",
                imageUrl = "https://as2.ftcdn.net/v2/jpg/08/51/05/45/1000_F_851054554_869CdXiVbh9kBrciR4guYp5Trd1cPJl1.jpg",
                listOf(
                    "Segunda" to "Fechado",
                    "Terça" to "10:00 - 20:00",
                    "Quarta" to "10:00 - 18:00"
                )
            )
        )
    ),
    City(
        id = "syd_01",
        name = "Sydney",
        country = "Austrália", // Campo adicionado
        continent = "Oceania", // Campo adicionado
        description = "Aproveite o sol, o surfe e a arquitetura icônica nesta vibrante cidade portuária do hemisfério sul.", // Descrição adicionada
        image = R.drawable.sydney,
        recommendations = listOf(
            Recommendation(
                id = "syd_rec_01",
                placeName = "Opera House de Sydney",
                description = "O icônico edifício com design de velas, um centro de artes cênicas de classe mundial na baía.",
                imageUrl = "https://as2.ftcdn.net/v2/jpg/05/85/30/97/1000_F_585309753_LCY5YYVxQNtNvxHkZescwNcktHDAcAEi.jpg",
                listOf(
                    "Segunda" to "Fechado",
                    "Terça" to "10:00 - 20:00",
                    "Quarta" to "10:00 - 18:00"
                )
            ),
            Recommendation(
                id = "syd_rec_02",
                placeName = "Bondi Beach",
                description = "Uma das praias mais famosas da Austrália, conhecida por suas ondas para surfe e piscina oceânica icônica.",
                imageUrl = "https://as1.ftcdn.net/v2/jpg/02/46/32/16/1000_F_246321648_VcQof7pIWe348usRocUe1LuxycICvXzH.jpg",
                listOf(
                    "Segunda" to "Fechado",
                    "Terça" to "10:00 - 20:00",
                    "Quarta" to "10:00 - 18:00"
                )
            ),
            Recommendation(
                id = "syd_rec_03",
                placeName = "Harbour Bridge",
                description = "Imponente ponte em arco de aço que domina a paisagem portuária, com a opção de escalada turística.",
                imageUrl = "https://as2.ftcdn.net/v2/jpg/15/75/00/73/1000_F_1575007315_zP34VC6HRqaI4ANlz7jKwJImbALvSxPy.jpg",
                listOf(
                    "Segunda" to "Fechado",
                    "Terça" to "10:00 - 20:00",
                    "Quarta" to "10:00 - 18:00"
                )
            )
        )
    )
)

class CitiesRepositoryImpl @Inject constructor() : CitiesRepository {
    override suspend fun getCities(): List<City> {
        return citiesMockData
    }
}