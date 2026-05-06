// File generated from our OpenAPI spec by Stainless.

package dev.cjav.believe.services.async

import com.google.errorprone.annotations.MustBeClosed
import dev.cjav.believe.core.ClientOptions
import dev.cjav.believe.core.RequestOptions
import dev.cjav.believe.core.http.HttpResponseFor
import dev.cjav.believe.models.peptalk.PepTalkRetrieveParams
import dev.cjav.believe.models.peptalk.PepTalkRetrieveResponse

/** Server-Sent Events (SSE) streaming endpoints */
interface PepTalkServiceAsync {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: (ClientOptions.Builder) -> Unit): PepTalkServiceAsync

    /**
     * Get a motivational pep talk from Ted Lasso himself. By default returns the complete pep talk.
     * Add `?stream=true` to get Server-Sent Events (SSE) streaming the pep talk chunk by chunk.
     */
    suspend fun retrieve(
        params: PepTalkRetrieveParams = PepTalkRetrieveParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): PepTalkRetrieveResponse

    /** @see retrieve */
    suspend fun retrieve(requestOptions: RequestOptions): PepTalkRetrieveResponse =
        retrieve(PepTalkRetrieveParams.none(), requestOptions)

    /**
     * A view of [PepTalkServiceAsync] that provides access to raw HTTP responses for each method.
     */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(
            modifier: (ClientOptions.Builder) -> Unit
        ): PepTalkServiceAsync.WithRawResponse

        /**
         * Returns a raw HTTP response for `get /pep-talk`, but is otherwise the same as
         * [PepTalkServiceAsync.retrieve].
         */
        @MustBeClosed
        suspend fun retrieve(
            params: PepTalkRetrieveParams = PepTalkRetrieveParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<PepTalkRetrieveResponse>

        /** @see retrieve */
        @MustBeClosed
        suspend fun retrieve(
            requestOptions: RequestOptions
        ): HttpResponseFor<PepTalkRetrieveResponse> =
            retrieve(PepTalkRetrieveParams.none(), requestOptions)
    }
}
