
package com.example

import com.lagradost.cloudstream3.MainAPI
import com.lagradost.cloudstream3.SearchResponse
import com.lagradost.cloudstream3.TvType
import org.jsoup.Jsoup

class SezonlukDiziProvider : MainAPI() {

    override var mainUrl = "https://sezonlukdizi.cc"
    override var name = "SezonlukDizi"
    override val supportedTypes = setOf(TvType.TvSeries)
    override var lang = "tr"
    override val hasMainPage = false

    override suspend fun search(query: String): List<SearchResponse> {

        val response = app.get(
            "$mainUrl/ajax/arama.asp",
            params = mapOf("q" to query),
            headers = mapOf("Referer" to mainUrl)
        )

        val document = Jsoup.parse(response.text)

        return document.select("a").mapNotNull { element ->

            val title = element.text().trim()
            val url = element.attr("href")

            if (title.isBlank() || url.isBlank()) {
                return@mapNotNull null
            }

            newTvSeriesSearchResponse(
                title,
                fixUrl(url),
                TvType.TvSeries
            )
        }
    }
}
