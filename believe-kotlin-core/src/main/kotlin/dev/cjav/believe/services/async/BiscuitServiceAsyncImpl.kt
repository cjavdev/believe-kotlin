// File generated from our OpenAPI spec by Stainless.

package dev.cjav.believe.services.async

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
import dev.cjav.believe.models.biscuits.Biscuit
import dev.cjav.believe.models.biscuits.BiscuitGetFreshParams
import dev.cjav.believe.models.biscuits.BiscuitListPageAsync
import dev.cjav.believe.models.biscuits.BiscuitListPageResponse
import dev.cjav.believe.models.biscuits.BiscuitListParams
import dev.cjav.believe.models.biscuits.BiscuitRetrieveParams

/** Interactive endpoints for motivation and guidance */
class BiscuitServiceAsyncImpl internal constructor(private val clientOptions: ClientOptions) :
    BiscuitServiceAsync {

    private val withRawResponse: BiscuitServiceAsync.WithRawResponse by lazy {
        WithRawResponseImpl(clientOptions)
    }

    override fun withRawResponse(): BiscuitServiceAsync.WithRawResponse = withRawResponse

    override fun withOptions(modifier: (ClientOptions.Builder) -> Unit): BiscuitServiceAsync =
        BiscuitServiceAsyncImpl(clientOptions.toBuilder().apply(modifier).build())

    override suspend fun retrieve(
        params: BiscuitRetrieveParams,
        requestOptions: RequestOptions,
    ): Biscuit =
        // get /biscuits/{biscuit_id}
        withRawResponse().retrieve(params, requestOptions).parse()

    override suspend fun list(
        params: BiscuitListParams,
        requestOptions: RequestOptions,
    ): BiscuitListPageAsync =
        // get /biscuits
        withRawResponse().list(params, requestOptions).parse()

    override suspend fun getFresh(
        params: BiscuitGetFreshParams,
        requestOptions: RequestOptions,
    ): Biscuit =
        // get /biscuits/fresh
        withRawResponse().getFresh(params, requestOptions).parse()

    class WithRawResponseImpl internal constructor(private val clientOptions: ClientOptions) :
        BiscuitServiceAsync.WithRawResponse {

        private val errorHandler: Handler<HttpResponse> =
            errorHandler(errorBodyHandler(clientOptions.jsonMapper))

        override fun withOptions(
            modifier: (ClientOptions.Builder) -> Unit
        ): BiscuitServiceAsync.WithRawResponse =
            BiscuitServiceAsyncImpl.WithRawResponseImpl(
                clientOptions.toBuilder().apply(modifier).build()
            )

        private val retrieveHandler: Handler<Biscuit> =
            jsonHandler<Biscuit>(clientOptions.jsonMapper)

        override suspend fun retrieve(
            params: BiscuitRetrieveParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<Biscuit> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("biscuitId", params.biscuitId())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("biscuits", params._pathParam(0))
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

        private val listHandler: Handler<BiscuitListPageResponse> =
            jsonHandler<BiscuitListPageResponse>(clientOptions.jsonMapper)

        override suspend fun list(
            params: BiscuitListParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<BiscuitListPageAsync> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("biscuits")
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
                        BiscuitListPageAsync.builder()
                            .service(BiscuitServiceAsyncImpl(clientOptions))
                            .params(params)
                            .response(it)
                            .build()
                    }
            }
        }

        private val getFreshHandler: Handler<Biscuit> =
            jsonHandler<Biscuit>(clientOptions.jsonMapper)

        override suspend fun getFresh(
            params: BiscuitGetFreshParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<Biscuit> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("biscuits", "fresh")
                    .build()
                    .prepareAsync(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            val response = clientOptions.httpClient.executeAsync(request, requestOptions)
            return errorHandler.handle(response).parseable {
                response
                    .use { getFreshHandler.handle(it) }
                    .also {
                        if (requestOptions.responseValidation!!) {
                            it.validate()
                        }
                    }
            }
        }
    }
}
