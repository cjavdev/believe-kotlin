// File generated from our OpenAPI spec by Stainless.

package dev.cjav.believe.services.async.client

import com.google.errorprone.annotations.MustBeClosed
import dev.cjav.believe.core.ClientOptions
import dev.cjav.believe.core.RequestOptions
import dev.cjav.believe.core.http.HttpResponse
import dev.cjav.believe.models.client.ws.WTestParams

/** WebSocket endpoints for real-time bidirectional communication - Live match simulation */
interface WServiceAsync {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: (ClientOptions.Builder) -> Unit): WServiceAsync

    /**
     * Simple WebSocket test endpoint for connectivity testing.
     *
     * Connect to test WebSocket functionality. The server will:
     * 1. Send a welcome message on connection
     * 2. Echo back any message you send
     *
     * ## Example
     *
     * ```javascript
     * const ws = new WebSocket('ws://localhost:8000/ws/test');
     * ws.onmessage = (event) => console.log(event.data);
     * ws.send('Hello!');  // Server responds with echo
     * ```
     */
    suspend fun test(
        params: WTestParams = WTestParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    )

    /** @see test */
    suspend fun test(requestOptions: RequestOptions) = test(WTestParams.none(), requestOptions)

    /** A view of [WServiceAsync] that provides access to raw HTTP responses for each method. */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(modifier: (ClientOptions.Builder) -> Unit): WServiceAsync.WithRawResponse

        /**
         * Returns a raw HTTP response for `get /ws/test`, but is otherwise the same as
         * [WServiceAsync.test].
         */
        @MustBeClosed
        suspend fun test(
            params: WTestParams = WTestParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponse

        /** @see test */
        @MustBeClosed
        suspend fun test(requestOptions: RequestOptions): HttpResponse =
            test(WTestParams.none(), requestOptions)
    }
}
