// File generated from our OpenAPI spec by Stainless.

package dev.cjav.believe.services.async.matches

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
import dev.cjav.believe.core.http.json
import dev.cjav.believe.core.http.parseable
import dev.cjav.believe.core.prepareAsync
import dev.cjav.believe.models.matches.commentary.CommentaryStreamParams
import dev.cjav.believe.models.matches.commentary.CommentaryStreamResponse

/** Server-Sent Events (SSE) streaming endpoints */
class CommentaryServiceAsyncImpl internal constructor(private val clientOptions: ClientOptions) :
    CommentaryServiceAsync {

    private val withRawResponse: CommentaryServiceAsync.WithRawResponse by lazy {
        WithRawResponseImpl(clientOptions)
    }

    override fun withRawResponse(): CommentaryServiceAsync.WithRawResponse = withRawResponse

    override fun withOptions(modifier: (ClientOptions.Builder) -> Unit): CommentaryServiceAsync =
        CommentaryServiceAsyncImpl(clientOptions.toBuilder().apply(modifier).build())

    override suspend fun stream(
        params: CommentaryStreamParams,
        requestOptions: RequestOptions,
    ): CommentaryStreamResponse =
        // post /matches/{match_id}/commentary/stream
        withRawResponse().stream(params, requestOptions).parse()

    class WithRawResponseImpl internal constructor(private val clientOptions: ClientOptions) :
        CommentaryServiceAsync.WithRawResponse {

        private val errorHandler: Handler<HttpResponse> =
            errorHandler(errorBodyHandler(clientOptions.jsonMapper))

        override fun withOptions(
            modifier: (ClientOptions.Builder) -> Unit
        ): CommentaryServiceAsync.WithRawResponse =
            CommentaryServiceAsyncImpl.WithRawResponseImpl(
                clientOptions.toBuilder().apply(modifier).build()
            )

        private val streamHandler: Handler<CommentaryStreamResponse> =
            jsonHandler<CommentaryStreamResponse>(clientOptions.jsonMapper)

        override suspend fun stream(
            params: CommentaryStreamParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<CommentaryStreamResponse> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("matchId", params.matchId())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.POST)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("matches", params._pathParam(0), "commentary", "stream")
                    .apply { params._body()?.let { body(json(clientOptions.jsonMapper, it)) } }
                    .build()
                    .prepareAsync(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            val response = clientOptions.httpClient.executeAsync(request, requestOptions)
            return errorHandler.handle(response).parseable {
                response
                    .use { streamHandler.handle(it) }
                    .also {
                        if (requestOptions.responseValidation!!) {
                            it.validate()
                        }
                    }
            }
        }
    }
}
