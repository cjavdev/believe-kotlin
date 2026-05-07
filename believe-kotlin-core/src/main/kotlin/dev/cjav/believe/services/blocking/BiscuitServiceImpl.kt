// File generated from our OpenAPI spec by Stainless.

package dev.cjav.believe.services.blocking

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
import dev.cjav.believe.core.prepare
import dev.cjav.believe.models.biscuits.Biscuit
import dev.cjav.believe.models.biscuits.BiscuitGetFreshParams
import dev.cjav.believe.models.biscuits.BiscuitListPage
import dev.cjav.believe.models.biscuits.BiscuitListPageResponse
import dev.cjav.believe.models.biscuits.BiscuitListParams
import dev.cjav.believe.models.biscuits.BiscuitRetrieveParams

/** Interactive endpoints for motivation and guidance */
class BiscuitServiceImpl internal constructor(private val clientOptions: ClientOptions) :
    BiscuitService {

    private val withRawResponse: BiscuitService.WithRawResponse by lazy {
        WithRawResponseImpl(clientOptions)
    }

    override fun withRawResponse(): BiscuitService.WithRawResponse = withRawResponse

    override fun withOptions(modifier: (ClientOptions.Builder) -> Unit): BiscuitService =
        BiscuitServiceImpl(clientOptions.toBuilder().apply(modifier).build())

    override fun retrieve(params: BiscuitRetrieveParams, requestOptions: RequestOptions): Biscuit =
        // get /biscuits/{biscuit_id}
        withRawResponse().retrieve(params, requestOptions).parse()

    override fun list(params: BiscuitListParams, requestOptions: RequestOptions): BiscuitListPage =
        // get /biscuits
        withRawResponse().list(params, requestOptions).parse()

    override fun getFresh(params: BiscuitGetFreshParams, requestOptions: RequestOptions): Biscuit =
        // get /biscuits/fresh
        withRawResponse().getFresh(params, requestOptions).parse()

    class WithRawResponseImpl internal constructor(private val clientOptions: ClientOptions) :
        BiscuitService.WithRawResponse {

        private val errorHandler: Handler<HttpResponse> =
            errorHandler(errorBodyHandler(clientOptions.jsonMapper))

        override fun withOptions(
            modifier: (ClientOptions.Builder) -> Unit
        ): BiscuitService.WithRawResponse =
            BiscuitServiceImpl.WithRawResponseImpl(
                clientOptions.toBuilder().apply(modifier).build()
            )

        private val retrieveHandler: Handler<Biscuit> =
            jsonHandler<Biscuit>(clientOptions.jsonMapper)

        override fun retrieve(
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
                    .prepare(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            val response = clientOptions.httpClient.execute(request, requestOptions)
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

        override fun list(
            params: BiscuitListParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<BiscuitListPage> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("biscuits")
                    .build()
                    .prepare(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            val response = clientOptions.httpClient.execute(request, requestOptions)
            return errorHandler.handle(response).parseable {
                response
                    .use { listHandler.handle(it) }
                    .also {
                        if (requestOptions.responseValidation!!) {
                            it.validate()
                        }
                    }
                    .let {
                        BiscuitListPage.builder()
                            .service(BiscuitServiceImpl(clientOptions))
                            .params(params)
                            .response(it)
                            .build()
                    }
            }
        }

        private val getFreshHandler: Handler<Biscuit> =
            jsonHandler<Biscuit>(clientOptions.jsonMapper)

        override fun getFresh(
            params: BiscuitGetFreshParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<Biscuit> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("biscuits", "fresh")
                    .build()
                    .prepare(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            val response = clientOptions.httpClient.execute(request, requestOptions)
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
