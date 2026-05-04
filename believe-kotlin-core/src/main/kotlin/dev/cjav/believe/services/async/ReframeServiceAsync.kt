// File generated from our OpenAPI spec by Stainless.

package dev.cjav.believe.services.async

import com.google.errorprone.annotations.MustBeClosed
import dev.cjav.believe.core.ClientOptions
import dev.cjav.believe.core.RequestOptions
import dev.cjav.believe.core.http.HttpResponseFor
import dev.cjav.believe.models.reframe.ReframeTransformNegativeThoughtsParams
import dev.cjav.believe.models.reframe.ReframeTransformNegativeThoughtsResponse

/** Interactive endpoints for motivation and guidance */
interface ReframeServiceAsync {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: (ClientOptions.Builder) -> Unit): ReframeServiceAsync

    /** Transform negative thoughts into positive perspectives with Ted's help. */
    suspend fun transformNegativeThoughts(
        params: ReframeTransformNegativeThoughtsParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): ReframeTransformNegativeThoughtsResponse

    /**
     * A view of [ReframeServiceAsync] that provides access to raw HTTP responses for each method.
     */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(
            modifier: (ClientOptions.Builder) -> Unit
        ): ReframeServiceAsync.WithRawResponse

        /**
         * Returns a raw HTTP response for `post /reframe`, but is otherwise the same as
         * [ReframeServiceAsync.transformNegativeThoughts].
         */
        @MustBeClosed
        suspend fun transformNegativeThoughts(
            params: ReframeTransformNegativeThoughtsParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<ReframeTransformNegativeThoughtsResponse>
    }
}
