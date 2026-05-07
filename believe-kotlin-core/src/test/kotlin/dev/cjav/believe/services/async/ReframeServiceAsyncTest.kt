// File generated from our OpenAPI spec by Stainless.

package dev.cjav.believe.services.async

import dev.cjav.believe.client.okhttp.BelieveOkHttpClientAsync
import dev.cjav.believe.models.reframe.ReframeTransformNegativeThoughtsParams
import org.junit.jupiter.api.Disabled
import org.junit.jupiter.api.Test

internal class ReframeServiceAsyncTest {

    @Disabled("Mock server tests are disabled")
    @Test
    suspend fun transformNegativeThoughts() {
        val client = BelieveOkHttpClientAsync.builder().apiKey("My API Key").build()
        val reframeServiceAsync = client.reframe()

        val response =
            reframeServiceAsync.transformNegativeThoughts(
                ReframeTransformNegativeThoughtsParams.builder()
                    .negativeThought("I'm not good enough for this job.")
                    .recurring(true)
                    .build()
            )

        response.validate()
    }
}
