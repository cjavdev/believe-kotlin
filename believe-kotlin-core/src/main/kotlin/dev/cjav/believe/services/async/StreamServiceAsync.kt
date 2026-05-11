// File generated from our OpenAPI spec by Stainless.

package dev.cjav.believe.services.async

import com.google.errorprone.annotations.MustBeClosed
import dev.cjav.believe.core.ClientOptions
import dev.cjav.believe.core.RequestOptions
import dev.cjav.believe.core.http.HttpResponseFor
import dev.cjav.believe.models.stream.StreamTestConnectionParams
import dev.cjav.believe.models.stream.StreamTestConnectionResponse

/** Server-Sent Events (SSE) streaming endpoints */
interface StreamServiceAsync {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: (ClientOptions.Builder) -> Unit): StreamServiceAsync

    /** A simple SSE test endpoint that streams numbers 1-5. */
    suspend fun testConnection(
        params: StreamTestConnectionParams = StreamTestConnectionParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): StreamTestConnectionResponse

    /** @see testConnection */
    suspend fun testConnection(requestOptions: RequestOptions): StreamTestConnectionResponse =
        testConnection(StreamTestConnectionParams.none(), requestOptions)

    /**
     * A view of [StreamServiceAsync] that provides access to raw HTTP responses for each method.
     */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(
            modifier: (ClientOptions.Builder) -> Unit
        ): StreamServiceAsync.WithRawResponse

        /**
         * Returns a raw HTTP response for `get /stream/test`, but is otherwise the same as
         * [StreamServiceAsync.testConnection].
         */
        @MustBeClosed
        suspend fun testConnection(
            params: StreamTestConnectionParams = StreamTestConnectionParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<StreamTestConnectionResponse>

        /** @see testConnection */
        @MustBeClosed
        suspend fun testConnection(
            requestOptions: RequestOptions
        ): HttpResponseFor<StreamTestConnectionResponse> =
            testConnection(StreamTestConnectionParams.none(), requestOptions)
    }
}
