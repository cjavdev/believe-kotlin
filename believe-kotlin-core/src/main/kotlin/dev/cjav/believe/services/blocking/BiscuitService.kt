// File generated from our OpenAPI spec by Stainless.

package dev.cjav.believe.services.blocking

import com.google.errorprone.annotations.MustBeClosed
import dev.cjav.believe.core.ClientOptions
import dev.cjav.believe.core.RequestOptions
import dev.cjav.believe.core.http.HttpResponseFor
import dev.cjav.believe.models.biscuits.Biscuit
import dev.cjav.believe.models.biscuits.BiscuitGetFreshParams
import dev.cjav.believe.models.biscuits.BiscuitListPage
import dev.cjav.believe.models.biscuits.BiscuitListParams
import dev.cjav.believe.models.biscuits.BiscuitRetrieveParams

/** Interactive endpoints for motivation and guidance */
interface BiscuitService {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: (ClientOptions.Builder) -> Unit): BiscuitService

    /** Get a specific type of biscuit by ID. */
    fun retrieve(
        biscuitId: String,
        params: BiscuitRetrieveParams = BiscuitRetrieveParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): Biscuit = retrieve(params.toBuilder().biscuitId(biscuitId).build(), requestOptions)

    /** @see retrieve */
    fun retrieve(
        params: BiscuitRetrieveParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): Biscuit

    /** @see retrieve */
    fun retrieve(biscuitId: String, requestOptions: RequestOptions): Biscuit =
        retrieve(biscuitId, BiscuitRetrieveParams.none(), requestOptions)

    /**
     * Get a paginated list of Ted's famous homemade biscuits! Each comes with a heartwarming
     * message.
     */
    fun list(
        params: BiscuitListParams = BiscuitListParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): BiscuitListPage

    /** @see list */
    fun list(requestOptions: RequestOptions): BiscuitListPage =
        list(BiscuitListParams.none(), requestOptions)

    /** Get a single fresh biscuit with a personalized message from Ted. */
    fun getFresh(
        params: BiscuitGetFreshParams = BiscuitGetFreshParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): Biscuit

    /** @see getFresh */
    fun getFresh(requestOptions: RequestOptions): Biscuit =
        getFresh(BiscuitGetFreshParams.none(), requestOptions)

    /** A view of [BiscuitService] that provides access to raw HTTP responses for each method. */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(modifier: (ClientOptions.Builder) -> Unit): BiscuitService.WithRawResponse

        /**
         * Returns a raw HTTP response for `get /biscuits/{biscuit_id}`, but is otherwise the same
         * as [BiscuitService.retrieve].
         */
        @MustBeClosed
        fun retrieve(
            biscuitId: String,
            params: BiscuitRetrieveParams = BiscuitRetrieveParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<Biscuit> =
            retrieve(params.toBuilder().biscuitId(biscuitId).build(), requestOptions)

        /** @see retrieve */
        @MustBeClosed
        fun retrieve(
            params: BiscuitRetrieveParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<Biscuit>

        /** @see retrieve */
        @MustBeClosed
        fun retrieve(biscuitId: String, requestOptions: RequestOptions): HttpResponseFor<Biscuit> =
            retrieve(biscuitId, BiscuitRetrieveParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `get /biscuits`, but is otherwise the same as
         * [BiscuitService.list].
         */
        @MustBeClosed
        fun list(
            params: BiscuitListParams = BiscuitListParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<BiscuitListPage>

        /** @see list */
        @MustBeClosed
        fun list(requestOptions: RequestOptions): HttpResponseFor<BiscuitListPage> =
            list(BiscuitListParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `get /biscuits/fresh`, but is otherwise the same as
         * [BiscuitService.getFresh].
         */
        @MustBeClosed
        fun getFresh(
            params: BiscuitGetFreshParams = BiscuitGetFreshParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<Biscuit>

        /** @see getFresh */
        @MustBeClosed
        fun getFresh(requestOptions: RequestOptions): HttpResponseFor<Biscuit> =
            getFresh(BiscuitGetFreshParams.none(), requestOptions)
    }
}
