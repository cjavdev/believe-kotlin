// File generated from our OpenAPI spec by Stainless.

package dev.cjav.believe.services.async

import dev.cjav.believe.client.okhttp.BelieveOkHttpClientAsync
import dev.cjav.believe.models.believe.BelieveSubmitParams
import org.junit.jupiter.api.Disabled
import org.junit.jupiter.api.Test

internal class BelieveServiceAsyncTest {

    @Disabled("Mock server tests are disabled")
    @Test
    suspend fun submit() {
        val client = BelieveOkHttpClientAsync.builder().apiKey("My API Key").build()
        val believeServiceAsync = client.believe()

        val response =
            believeServiceAsync.submit(
                BelieveSubmitParams.builder()
                    .situation(
                        "I just got passed over for a promotion I've been working toward for two years."
                    )
                    .situationType(BelieveSubmitParams.SituationType.WORK_CHALLENGE)
                    .context("I've always tried to be a team player and support my colleagues.")
                    .intensity(7L)
                    .build()
            )

        response.validate()
    }
}
