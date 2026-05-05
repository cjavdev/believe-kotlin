// File generated from our OpenAPI spec by Stainless.

package dev.cjav.believe.services.async.coaching

import dev.cjav.believe.core.ClientOptions
import dev.cjav.believe.core.RequestOptions
import dev.cjav.believe.core.checkRequired
import dev.cjav.believe.core.handlers.errorBodyHandler
import dev.cjav.believe.core.handlers.errorHandler
import dev.cjav.believe.core.handlers.jsonHandler
import dev.cjav.believe.core.http.HttpMethod
import dev.cjav.believe.core.http.HttpRequest
import dev.cjav.believe.core.http.HttpResponse
import dev.cjav.believe.core.http.HttpResponse.Handler
import dev.cjav.believe.core.http.HttpResponseFor
import dev.cjav.believe.core.http.parseable
import dev.cjav.believe.core.prepareAsync
import dev.cjav.believe.models.coaching.principles.CoachingPrinciple
import dev.cjav.believe.models.coaching.principles.PrincipleGetRandomParams
import dev.cjav.believe.models.coaching.principles.PrincipleListPageAsync
import dev.cjav.believe.models.coaching.principles.PrincipleListPageResponse
import dev.cjav.believe.models.coaching.principles.PrincipleListParams
import dev.cjav.believe.models.coaching.principles.PrincipleRetrieveParams

/** Interactive endpoints for motivation and guidance */
class PrincipleServiceAsyncImpl internal constructor(private val clientOptions: ClientOptions) :
    PrincipleServiceAsync {

    private val withRawResponse: PrincipleServiceAsync.WithRawResponse by lazy {
        WithRawResponseImpl(clientOptions)
    }

    override fun withRawResponse(): PrincipleServiceAsync.WithRawResponse = withRawResponse

    override fun withOptions(modifier: (ClientOptions.Builder) -> Unit): PrincipleServiceAsync =
        PrincipleServiceAsyncImpl(clientOptions.toBuilder().apply(modifier).build())

    override suspend fun retrieve(
        params: PrincipleRetrieveParams,
        requestOptions: RequestOptions,
    ): CoachingPrinciple =
        // get /coaching/principles/{principle_id}
        withRawResponse().retrieve(params, requestOptions).parse()

    override suspend fun list(
        params: PrincipleListParams,
        requestOptions: RequestOptions,
    ): PrincipleListPageAsync =
        // get /coaching/principles
        withRawResponse().list(params, requestOptions).parse()

    override suspend fun getRandom(
        params: PrincipleGetRandomParams,
        requestOptions: RequestOptions,
    ): CoachingPrinciple =
        // get /coaching/principles/random
        withRawResponse().getRandom(params, requestOptions).parse()

    class WithRawResponseImpl internal constructor(private val clientOptions: ClientOptions) :
        PrincipleServiceAsync.WithRawResponse {

        private val errorHandler: Handler<HttpResponse> =
            errorHandler(errorBodyHandler(clientOptions.jsonMapper))

        override fun withOptions(
            modifier: (ClientOptions.Builder) -> Unit
        ): PrincipleServiceAsync.WithRawResponse =
            PrincipleServiceAsyncImpl.WithRawResponseImpl(
                clientOptions.toBuilder().apply(modifier).build()
            )

        private val retrieveHandler: Handler<CoachingPrinciple> =
            jsonHandler<CoachingPrinciple>(clientOptions.jsonMapper)

        override suspend fun retrieve(
            params: PrincipleRetrieveParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<CoachingPrinciple> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("principleId", params.principleId())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("coaching", "principles", params._pathParam(0))
                    .build()
                    .prepareAsync(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            val response = clientOptions.httpClient.executeAsync(request, requestOptions)
            return errorHandler.handle(response).parseable {
                response
                    .use { retrieveHandler.handle(it) }
                    .also {
                        if (requestOptions.responseValidation!!) {
                            it.validate()
                        }
                    }
            }
        }

        private val listHandler: Handler<PrincipleListPageResponse> =
            jsonHandler<PrincipleListPageResponse>(clientOptions.jsonMapper)

        override suspend fun list(
            params: PrincipleListParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<PrincipleListPageAsync> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("coaching", "principles")
                    .build()
                    .prepareAsync(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            val response = clientOptions.httpClient.executeAsync(request, requestOptions)
            return errorHandler.handle(response).parseable {
                response
                    .use { listHandler.handle(it) }
                    .also {
                        if (requestOptions.responseValidation!!) {
                            it.validate()
                        }
                    }
                    .let {
                        PrincipleListPageAsync.builder()
                            .service(PrincipleServiceAsyncImpl(clientOptions))
                            .params(params)
                            .response(it)
                            .build()
                    }
            }
        }

        private val getRandomHandler: Handler<CoachingPrinciple> =
            jsonHandler<CoachingPrinciple>(clientOptions.jsonMapper)

        override suspend fun getRandom(
            params: PrincipleGetRandomParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<CoachingPrinciple> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("coaching", "principles", "random")
                    .build()
                    .prepareAsync(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            val response = clientOptions.httpClient.executeAsync(request, requestOptions)
            return errorHandler.handle(response).parseable {
                response
                    .use { getRandomHandler.handle(it) }
                    .also {
                        if (requestOptions.responseValidation!!) {
                            it.validate()
                        }
                    }
            }
        }
    }
}
