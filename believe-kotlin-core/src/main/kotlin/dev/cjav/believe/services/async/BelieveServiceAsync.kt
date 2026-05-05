// File generated from our OpenAPI spec by Stainless.

package dev.cjav.believe.services.async

import com.google.errorprone.annotations.MustBeClosed
import dev.cjav.believe.core.ClientOptions
import dev.cjav.believe.core.RequestOptions
import dev.cjav.believe.core.http.HttpResponseFor
import dev.cjav.believe.models.believe.BelieveSubmitParams
import dev.cjav.believe.models.believe.BelieveSubmitResponse

/** Interactive endpoints for motivation and guidance */
interface BelieveServiceAsync {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: (ClientOptions.Builder) -> Unit): BelieveServiceAsync

    /** Submit your situation and receive Ted Lasso-style motivational guidance. */
    suspend fun submit(
        params: BelieveSubmitParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): BelieveSubmitResponse

    /**
     * A view of [BelieveServiceAsync] that provides access to raw HTTP responses for each method.
     */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(
            modifier: (ClientOptions.Builder) -> Unit
        ): BelieveServiceAsync.WithRawResponse

        /**
         * Returns a raw HTTP response for `post /believe`, but is otherwise the same as
         * [BelieveServiceAsync.submit].
         */
        @MustBeClosed
        suspend fun submit(
            params: BelieveSubmitParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<BelieveSubmitResponse>
    }
}
