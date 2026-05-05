// File generated from our OpenAPI spec by Stainless.

package dev.cjav.believe.services.async.matches

import dev.cjav.believe.client.okhttp.BelieveOkHttpClientAsync
import org.junit.jupiter.api.Disabled
import org.junit.jupiter.api.Test

internal class CommentaryServiceAsyncTest {

    @Disabled("Mock server tests are disabled")
    @Test
    suspend fun stream() {
        val client = BelieveOkHttpClientAsync.builder().apiKey("My API Key").build()
        val commentaryServiceAsync = client.matches().commentary()

        val response = commentaryServiceAsync.stream("match_id")

        response.validate()
    }
}
