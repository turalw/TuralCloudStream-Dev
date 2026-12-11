
package com.example

import com.lagradost.cloudstream3.MainAPI
import com.lagradost.cloudstream3.SearchResponse
import com.lagradost.cloudstream3.TvType

class SezonlukDiziProvider : MainAPI() {

    override var mainUrl = "https://sezonlukdizi.cc"
    override var name = "SezonlukDizi"
    override val supportedTypes = setOf(TvType.TvSeries)

    override var lang = "tr"

    override val hasMainPage = true

    override suspend fun search(query: String): List<SearchResponse> {
        return emptyList()
    }
}
