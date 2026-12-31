package com.makd.afinity.ui.components

import org.junit.Assert.assertEquals
import org.junit.Test

class AsyncImageUrlTest {

    private val backdropUrl = "https://jellyfin.example/Items/abc/Images/Backdrop"

    @Test
    fun requestsRequestedBucketWithoutCap() {
        assertEquals(
            "$backdropUrl?fillWidth=1280&quality=80",
            optimizedImageUrl(backdropUrl, widthPx = 1130, heightPx = 1620),
        )
    }

    @Test
    fun capsFillWidthToLowRamBucket() {
        assertEquals(
            "$backdropUrl?fillWidth=960&quality=80",
            optimizedImageUrl(backdropUrl, widthPx = 1130, heightPx = 1620, maxWidthPx = 960),
        )
    }

    @Test
    fun capDoesNotBlowUpSmallerRequests() {
        assertEquals(
            "$backdropUrl?fillWidth=640&quality=80",
            optimizedImageUrl(backdropUrl, widthPx = 500, heightPx = 700, maxWidthPx = 960),
        )
    }

    @Test
    fun capIsIgnoredForNonResizableUrls() {
        val url = "https://example.com/poster.png"
        assertEquals(
            url,
            optimizedImageUrl(url, widthPx = 1130, heightPx = 1620, maxWidthPx = 960),
        )
    }
}
