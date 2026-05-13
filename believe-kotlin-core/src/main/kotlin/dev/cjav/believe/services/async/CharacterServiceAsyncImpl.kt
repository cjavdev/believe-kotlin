// File generated from our OpenAPI spec by Stainless.

package dev.cjav.believe.services.async

import dev.cjav.believe.core.ClientOptions
import dev.cjav.believe.core.RequestOptions
import dev.cjav.believe.core.checkRequired
import dev.cjav.believe.core.handlers.emptyHandler
import dev.cjav.believe.core.handlers.errorBodyHandler
import dev.cjav.believe.core.handlers.errorHandler
import dev.cjav.believe.core.handlers.jsonHandler
import dev.cjav.believe.core.http.HttpMethod
import dev.cjav.believe.core.http.HttpRequest
import dev.cjav.believe.core.http.HttpResponse
import dev.cjav.believe.core.http.HttpResponse.Handler
import dev.cjav.believe.core.http.HttpResponseFor
import dev.cjav.believe.core.http.json
import dev.cjav.believe.core.http.parseable
import dev.cjav.believe.core.prepareAsync
import dev.cjav.believe.models.characters.Character
import dev.cjav.believe.models.characters.CharacterCreateParams
import dev.cjav.believe.models.characters.CharacterDeleteParams
import dev.cjav.believe.models.characters.CharacterGetQuotesParams
import dev.cjav.believe.models.characters.CharacterListPageAsync
import dev.cjav.believe.models.characters.CharacterListPageResponse
import dev.cjav.believe.models.characters.CharacterListParams
import dev.cjav.believe.models.characters.CharacterRetrieveParams
import dev.cjav.believe.models.characters.CharacterUpdateParams

/** Operations related to Ted Lasso characters */
class CharacterServiceAsyncImpl internal constructor(private val clientOptions: ClientOptions) :
    CharacterServiceAsync {

    private val withRawResponse: CharacterServiceAsync.WithRawResponse by lazy {
        WithRawResponseImpl(clientOptions)
    }

    override fun withRawResponse(): CharacterServiceAsync.WithRawResponse = withRawResponse

    override fun withOptions(modifier: (ClientOptions.Builder) -> Unit): CharacterServiceAsync =
        CharacterServiceAsyncImpl(clientOptions.toBuilder().apply(modifier).build())

    override suspend fun create(
        params: CharacterCreateParams,
        requestOptions: RequestOptions,
    ): Character =
        // post /characters
        withRawResponse().create(params, requestOptions).parse()

    override suspend fun retrieve(
        params: CharacterRetrieveParams,
        requestOptions: RequestOptions,
    ): Character =
        // get /characters/{character_id}
        withRawResponse().retrieve(params, requestOptions).parse()

    override suspend fun update(
        params: CharacterUpdateParams,
        requestOptions: RequestOptions,
    ): Character =
        // patch /characters/{character_id}
        withRawResponse().update(params, requestOptions).parse()

    override suspend fun list(
        params: CharacterListParams,
        requestOptions: RequestOptions,
    ): CharacterListPageAsync =
        // get /characters
        withRawResponse().list(params, requestOptions).parse()

    override suspend fun delete(params: CharacterDeleteParams, requestOptions: RequestOptions) {
        // delete /characters/{character_id}
        withRawResponse().delete(params, requestOptions)
    }

    override suspend fun getQuotes(
        params: CharacterGetQuotesParams,
        requestOptions: RequestOptions,
    ): List<String> =
        // get /characters/{character_id}/quotes
        withRawResponse().getQuotes(params, requestOptions).parse()

    class WithRawResponseImpl internal constructor(private val clientOptions: ClientOptions) :
        CharacterServiceAsync.WithRawResponse {

        private val errorHandler: Handler<HttpResponse> =
            errorHandler(errorBodyHandler(clientOptions.jsonMapper))

        override fun withOptions(
            modifier: (ClientOptions.Builder) -> Unit
        ): CharacterServiceAsync.WithRawResponse =
            CharacterServiceAsyncImpl.WithRawResponseImpl(
                clientOptions.toBuilder().apply(modifier).build()
            )

        private val createHandler: Handler<Character> =
            jsonHandler<Character>(clientOptions.jsonMapper)

        override suspend fun create(
            params: CharacterCreateParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<Character> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.POST)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("characters")
                    .body(json(clientOptions.jsonMapper, params._body()))
                    .build()
                    .prepareAsync(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            val response = clientOptions.httpClient.executeAsync(request, requestOptions)
            return errorHandler.handle(response).parseable {
                response
                    .use { createHandler.handle(it) }
                    .also {
                        if (requestOptions.responseValidation!!) {
                            it.validate()
                        }
                    }
            }
        }

        private val retrieveHandler: Handler<Character> =
            jsonHandler<Character>(clientOptions.jsonMapper)

        override suspend fun retrieve(
            params: CharacterRetrieveParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<Character> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("characterId", params.characterId())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("characters", params._pathParam(0))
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

        private val updateHandler: Handler<Character> =
            jsonHandler<Character>(clientOptions.jsonMapper)

        override suspend fun update(
            params: CharacterUpdateParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<Character> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("characterId", params.characterId())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.PATCH)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("characters", params._pathParam(0))
                    .body(json(clientOptions.jsonMapper, params._body()))
                    .build()
                    .prepareAsync(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            val response = clientOptions.httpClient.executeAsync(request, requestOptions)
            return errorHandler.handle(response).parseable {
                response
                    .use { updateHandler.handle(it) }
                    .also {
                        if (requestOptions.responseValidation!!) {
                            it.validate()
                        }
                    }
            }
        }

        private val listHandler: Handler<CharacterListPageResponse> =
            jsonHandler<CharacterListPageResponse>(clientOptions.jsonMapper)

        override suspend fun list(
            params: CharacterListParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<CharacterListPageAsync> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("characters")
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
                        CharacterListPageAsync.builder()
                            .service(CharacterServiceAsyncImpl(clientOptions))
                            .params(params)
                            .response(it)
                            .build()
                    }
            }
        }

        private val deleteHandler: Handler<Void?> = emptyHandler()

        override suspend fun delete(
            params: CharacterDeleteParams,
            requestOptions: RequestOptions,
        ): HttpResponse {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("characterId", params.characterId())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.DELETE)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("characters", params._pathParam(0))
                    .apply { params._body()?.let { body(json(clientOptions.jsonMapper, it)) } }
                    .build()
                    .prepareAsync(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            val response = clientOptions.httpClient.executeAsync(request, requestOptions)
            return errorHandler.handle(response).parseable {
                response.use { deleteHandler.handle(it) }
            }
        }

        private val getQuotesHandler: Handler<List<String>> =
            jsonHandler<List<String>>(clientOptions.jsonMapper)

        override suspend fun getQuotes(
            params: CharacterGetQuotesParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<List<String>> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("characterId", params.characterId())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("characters", params._pathParam(0), "quotes")
                    .build()
                    .prepareAsync(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            val response = clientOptions.httpClient.executeAsync(request, requestOptions)
            return errorHandler.handle(response).parseable {
                response.use { getQuotesHandler.handle(it) }
            }
        }
    }
}
