// File generated from our OpenAPI spec by Stainless.

package dev.cjav.believe.services.blocking

import dev.cjav.believe.core.ClientOptions
import dev.cjav.believe.services.blocking.coaching.PrincipleService
import dev.cjav.believe.services.blocking.coaching.PrincipleServiceImpl

class CoachingServiceImpl internal constructor(private val clientOptions: ClientOptions) :
    CoachingService {

    private val withRawResponse: CoachingService.WithRawResponse by lazy {
        WithRawResponseImpl(clientOptions)
    }

    private val principles: PrincipleService by lazy { PrincipleServiceImpl(clientOptions) }

    override fun withRawResponse(): CoachingService.WithRawResponse = withRawResponse

    override fun withOptions(modifier: (ClientOptions.Builder) -> Unit): CoachingService =
        CoachingServiceImpl(clientOptions.toBuilder().apply(modifier).build())

    /** Interactive endpoints for motivation and guidance */
    override fun principles(): PrincipleService = principles

    class WithRawResponseImpl internal constructor(private val clientOptions: ClientOptions) :
        CoachingService.WithRawResponse {

        private val principles: PrincipleService.WithRawResponse by lazy {
            PrincipleServiceImpl.WithRawResponseImpl(clientOptions)
        }

        override fun withOptions(
            modifier: (ClientOptions.Builder) -> Unit
        ): CoachingService.WithRawResponse =
            CoachingServiceImpl.WithRawResponseImpl(
                clientOptions.toBuilder().apply(modifier).build()
            )

        /** Interactive endpoints for motivation and guidance */
        override fun principles(): PrincipleService.WithRawResponse = principles
    }
}
