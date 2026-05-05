// File generated from our OpenAPI spec by Stainless.

package dev.cjav.believe.services.async

import dev.cjav.believe.core.ClientOptions
import dev.cjav.believe.services.async.client.WServiceAsync

interface ClientServiceAsync {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: (ClientOptions.Builder) -> Unit): ClientServiceAsync

    /** WebSocket endpoints for real-time bidirectional communication - Live match simulation */
    fun ws(): WServiceAsync

    /**
     * A view of [ClientServiceAsync] that provides access to raw HTTP responses for each method.
     */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(
            modifier: (ClientOptions.Builder) -> Unit
        ): ClientServiceAsync.WithRawResponse

        /** WebSocket endpoints for real-time bidirectional communication - Live match simulation */
        fun ws(): WServiceAsync.WithRawResponse
    }
}
