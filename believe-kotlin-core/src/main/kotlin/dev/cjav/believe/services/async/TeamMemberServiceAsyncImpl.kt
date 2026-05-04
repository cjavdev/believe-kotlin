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
import dev.cjav.believe.models.teammembers.TeamMemberCreateParams
import dev.cjav.believe.models.teammembers.TeamMemberCreateResponse
import dev.cjav.believe.models.teammembers.TeamMemberDeleteParams
import dev.cjav.believe.models.teammembers.TeamMemberListCoachesPageAsync
import dev.cjav.believe.models.teammembers.TeamMemberListCoachesPageResponse
import dev.cjav.believe.models.teammembers.TeamMemberListCoachesParams
import dev.cjav.believe.models.teammembers.TeamMemberListPageAsync
import dev.cjav.believe.models.teammembers.TeamMemberListPageResponse
import dev.cjav.believe.models.teammembers.TeamMemberListParams
import dev.cjav.believe.models.teammembers.TeamMemberListPlayersPageAsync
import dev.cjav.believe.models.teammembers.TeamMemberListPlayersPageResponse
import dev.cjav.believe.models.teammembers.TeamMemberListPlayersParams
import dev.cjav.believe.models.teammembers.TeamMemberListStaffPageAsync
import dev.cjav.believe.models.teammembers.TeamMemberListStaffPageResponse
import dev.cjav.believe.models.teammembers.TeamMemberListStaffParams
import dev.cjav.believe.models.teammembers.TeamMemberRetrieveParams
import dev.cjav.believe.models.teammembers.TeamMemberRetrieveResponse
import dev.cjav.believe.models.teammembers.TeamMemberUpdateParams
import dev.cjav.believe.models.teammembers.TeamMemberUpdateResponse

/** Team members with union types (oneOf) - Players, Coaches, Medical Staff, Equipment Managers */
class TeamMemberServiceAsyncImpl internal constructor(private val clientOptions: ClientOptions) :
    TeamMemberServiceAsync {

    private val withRawResponse: TeamMemberServiceAsync.WithRawResponse by lazy {
        WithRawResponseImpl(clientOptions)
    }

    override fun withRawResponse(): TeamMemberServiceAsync.WithRawResponse = withRawResponse

    override fun withOptions(modifier: (ClientOptions.Builder) -> Unit): TeamMemberServiceAsync =
        TeamMemberServiceAsyncImpl(clientOptions.toBuilder().apply(modifier).build())

    override suspend fun create(
        params: TeamMemberCreateParams,
        requestOptions: RequestOptions,
    ): TeamMemberCreateResponse =
        // post /team-members
        withRawResponse().create(params, requestOptions).parse()

    override suspend fun retrieve(
        params: TeamMemberRetrieveParams,
        requestOptions: RequestOptions,
    ): TeamMemberRetrieveResponse =
        // get /team-members/{member_id}
        withRawResponse().retrieve(params, requestOptions).parse()

    override suspend fun update(
        params: TeamMemberUpdateParams,
        requestOptions: RequestOptions,
    ): TeamMemberUpdateResponse =
        // patch /team-members/{member_id}
        withRawResponse().update(params, requestOptions).parse()

    override suspend fun list(
        params: TeamMemberListParams,
        requestOptions: RequestOptions,
    ): TeamMemberListPageAsync =
        // get /team-members
        withRawResponse().list(params, requestOptions).parse()

    override suspend fun delete(params: TeamMemberDeleteParams, requestOptions: RequestOptions) {
        // delete /team-members/{member_id}
        withRawResponse().delete(params, requestOptions)
    }

    override suspend fun listCoaches(
        params: TeamMemberListCoachesParams,
        requestOptions: RequestOptions,
    ): TeamMemberListCoachesPageAsync =
        // get /team-members/coaches/
        withRawResponse().listCoaches(params, requestOptions).parse()

    override suspend fun listPlayers(
        params: TeamMemberListPlayersParams,
        requestOptions: RequestOptions,
    ): TeamMemberListPlayersPageAsync =
        // get /team-members/players/
        withRawResponse().listPlayers(params, requestOptions).parse()

    override suspend fun listStaff(
        params: TeamMemberListStaffParams,
        requestOptions: RequestOptions,
    ): TeamMemberListStaffPageAsync =
        // get /team-members/staff/
        withRawResponse().listStaff(params, requestOptions).parse()

    class WithRawResponseImpl internal constructor(private val clientOptions: ClientOptions) :
        TeamMemberServiceAsync.WithRawResponse {

        private val errorHandler: Handler<HttpResponse> =
            errorHandler(errorBodyHandler(clientOptions.jsonMapper))

        override fun withOptions(
            modifier: (ClientOptions.Builder) -> Unit
        ): TeamMemberServiceAsync.WithRawResponse =
            TeamMemberServiceAsyncImpl.WithRawResponseImpl(
                clientOptions.toBuilder().apply(modifier).build()
            )

        private val createHandler: Handler<TeamMemberCreateResponse> =
            jsonHandler<TeamMemberCreateResponse>(clientOptions.jsonMapper)

        override suspend fun create(
            params: TeamMemberCreateParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<TeamMemberCreateResponse> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.POST)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("team-members")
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

        private val retrieveHandler: Handler<TeamMemberRetrieveResponse> =
            jsonHandler<TeamMemberRetrieveResponse>(clientOptions.jsonMapper)

        override suspend fun retrieve(
            params: TeamMemberRetrieveParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<TeamMemberRetrieveResponse> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("memberId", params.memberId())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("team-members", params._pathParam(0))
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

        private val updateHandler: Handler<TeamMemberUpdateResponse> =
            jsonHandler<TeamMemberUpdateResponse>(clientOptions.jsonMapper)

        override suspend fun update(
            params: TeamMemberUpdateParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<TeamMemberUpdateResponse> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("memberId", params.memberId())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.PATCH)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("team-members", params._pathParam(0))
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

        private val listHandler: Handler<TeamMemberListPageResponse> =
            jsonHandler<TeamMemberListPageResponse>(clientOptions.jsonMapper)

        override suspend fun list(
            params: TeamMemberListParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<TeamMemberListPageAsync> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("team-members")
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
                        TeamMemberListPageAsync.builder()
                            .service(TeamMemberServiceAsyncImpl(clientOptions))
                            .params(params)
                            .response(it)
                            .build()
                    }
            }
        }

        private val deleteHandler: Handler<Void?> = emptyHandler()

        override suspend fun delete(
            params: TeamMemberDeleteParams,
            requestOptions: RequestOptions,
        ): HttpResponse {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("memberId", params.memberId())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.DELETE)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("team-members", params._pathParam(0))
                    .apply { params._body()?.let { body(json(clientOptions.jsonMapper, it)) } }
                    .build()
                    .prepareAsync(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            val response = clientOptions.httpClient.executeAsync(request, requestOptions)
            return errorHandler.handle(response).parseable {
                response.use { deleteHandler.handle(it) }
            }
        }

        private val listCoachesHandler: Handler<TeamMemberListCoachesPageResponse> =
            jsonHandler<TeamMemberListCoachesPageResponse>(clientOptions.jsonMapper)

        override suspend fun listCoaches(
            params: TeamMemberListCoachesParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<TeamMemberListCoachesPageAsync> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("team-members", "coaches", "")
                    .build()
                    .prepareAsync(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            val response = clientOptions.httpClient.executeAsync(request, requestOptions)
            return errorHandler.handle(response).parseable {
                response
                    .use { listCoachesHandler.handle(it) }
                    .also {
                        if (requestOptions.responseValidation!!) {
                            it.validate()
                        }
                    }
                    .let {
                        TeamMemberListCoachesPageAsync.builder()
                            .service(TeamMemberServiceAsyncImpl(clientOptions))
                            .params(params)
                            .response(it)
                            .build()
                    }
            }
        }

        private val listPlayersHandler: Handler<TeamMemberListPlayersPageResponse> =
            jsonHandler<TeamMemberListPlayersPageResponse>(clientOptions.jsonMapper)

        override suspend fun listPlayers(
            params: TeamMemberListPlayersParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<TeamMemberListPlayersPageAsync> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("team-members", "players", "")
                    .build()
                    .prepareAsync(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            val response = clientOptions.httpClient.executeAsync(request, requestOptions)
            return errorHandler.handle(response).parseable {
                response
                    .use { listPlayersHandler.handle(it) }
                    .also {
                        if (requestOptions.responseValidation!!) {
                            it.validate()
                        }
                    }
                    .let {
                        TeamMemberListPlayersPageAsync.builder()
                            .service(TeamMemberServiceAsyncImpl(clientOptions))
                            .params(params)
                            .response(it)
                            .build()
                    }
            }
        }

        private val listStaffHandler: Handler<TeamMemberListStaffPageResponse> =
            jsonHandler<TeamMemberListStaffPageResponse>(clientOptions.jsonMapper)

        override suspend fun listStaff(
            params: TeamMemberListStaffParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<TeamMemberListStaffPageAsync> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("team-members", "staff", "")
                    .build()
                    .prepareAsync(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            val response = clientOptions.httpClient.executeAsync(request, requestOptions)
            return errorHandler.handle(response).parseable {
                response
                    .use { listStaffHandler.handle(it) }
                    .also {
                        if (requestOptions.responseValidation!!) {
                            it.validate()
                        }
                    }
                    .let {
                        TeamMemberListStaffPageAsync.builder()
                            .service(TeamMemberServiceAsyncImpl(clientOptions))
                            .params(params)
                            .response(it)
                            .build()
                    }
            }
        }
    }
}
