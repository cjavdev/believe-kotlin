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
import dev.cjav.believe.models.teams.Team
import dev.cjav.believe.models.teams.TeamCreateParams
import dev.cjav.believe.models.teams.TeamDeleteParams
import dev.cjav.believe.models.teams.TeamGetCultureParams
import dev.cjav.believe.models.teams.TeamGetCultureResponse
import dev.cjav.believe.models.teams.TeamGetRivalsParams
import dev.cjav.believe.models.teams.TeamListLogosParams
import dev.cjav.believe.models.teams.TeamListPageAsync
import dev.cjav.believe.models.teams.TeamListPageResponse
import dev.cjav.believe.models.teams.TeamListParams
import dev.cjav.believe.models.teams.TeamRetrieveParams
import dev.cjav.believe.models.teams.TeamUpdateParams
import dev.cjav.believe.models.teams.logo.FileUpload
import dev.cjav.believe.services.async.teams.LogoServiceAsync
import dev.cjav.believe.services.async.teams.LogoServiceAsyncImpl

/** Operations related to football teams */
class TeamServiceAsyncImpl internal constructor(private val clientOptions: ClientOptions) :
    TeamServiceAsync {

    private val withRawResponse: TeamServiceAsync.WithRawResponse by lazy {
        WithRawResponseImpl(clientOptions)
    }

    private val logo: LogoServiceAsync by lazy { LogoServiceAsyncImpl(clientOptions) }

    override fun withRawResponse(): TeamServiceAsync.WithRawResponse = withRawResponse

    override fun withOptions(modifier: (ClientOptions.Builder) -> Unit): TeamServiceAsync =
        TeamServiceAsyncImpl(clientOptions.toBuilder().apply(modifier).build())

    /** Operations related to football teams */
    override fun logo(): LogoServiceAsync = logo

    override suspend fun create(params: TeamCreateParams, requestOptions: RequestOptions): Team =
        // post /teams
        withRawResponse().create(params, requestOptions).parse()

    override suspend fun retrieve(
        params: TeamRetrieveParams,
        requestOptions: RequestOptions,
    ): Team =
        // get /teams/{team_id}
        withRawResponse().retrieve(params, requestOptions).parse()

    override suspend fun update(params: TeamUpdateParams, requestOptions: RequestOptions): Team =
        // patch /teams/{team_id}
        withRawResponse().update(params, requestOptions).parse()

    override suspend fun list(
        params: TeamListParams,
        requestOptions: RequestOptions,
    ): TeamListPageAsync =
        // get /teams
        withRawResponse().list(params, requestOptions).parse()

    override suspend fun delete(params: TeamDeleteParams, requestOptions: RequestOptions) {
        // delete /teams/{team_id}
        withRawResponse().delete(params, requestOptions)
    }

    override suspend fun getCulture(
        params: TeamGetCultureParams,
        requestOptions: RequestOptions,
    ): TeamGetCultureResponse =
        // get /teams/{team_id}/culture
        withRawResponse().getCulture(params, requestOptions).parse()

    override suspend fun getRivals(
        params: TeamGetRivalsParams,
        requestOptions: RequestOptions,
    ): List<Team> =
        // get /teams/{team_id}/rivals
        withRawResponse().getRivals(params, requestOptions).parse()

    override suspend fun listLogos(
        params: TeamListLogosParams,
        requestOptions: RequestOptions,
    ): List<FileUpload> =
        // get /teams/{team_id}/logos
        withRawResponse().listLogos(params, requestOptions).parse()

    class WithRawResponseImpl internal constructor(private val clientOptions: ClientOptions) :
        TeamServiceAsync.WithRawResponse {

        private val errorHandler: Handler<HttpResponse> =
            errorHandler(errorBodyHandler(clientOptions.jsonMapper))

        private val logo: LogoServiceAsync.WithRawResponse by lazy {
            LogoServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        override fun withOptions(
            modifier: (ClientOptions.Builder) -> Unit
        ): TeamServiceAsync.WithRawResponse =
            TeamServiceAsyncImpl.WithRawResponseImpl(
                clientOptions.toBuilder().apply(modifier).build()
            )

        /** Operations related to football teams */
        override fun logo(): LogoServiceAsync.WithRawResponse = logo

        private val createHandler: Handler<Team> = jsonHandler<Team>(clientOptions.jsonMapper)

        override suspend fun create(
            params: TeamCreateParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<Team> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.POST)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("teams")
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

        private val retrieveHandler: Handler<Team> = jsonHandler<Team>(clientOptions.jsonMapper)

        override suspend fun retrieve(
            params: TeamRetrieveParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<Team> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("teamId", params.teamId())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("teams", params._pathParam(0))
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

        private val updateHandler: Handler<Team> = jsonHandler<Team>(clientOptions.jsonMapper)

        override suspend fun update(
            params: TeamUpdateParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<Team> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("teamId", params.teamId())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.PATCH)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("teams", params._pathParam(0))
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

        private val listHandler: Handler<TeamListPageResponse> =
            jsonHandler<TeamListPageResponse>(clientOptions.jsonMapper)

        override suspend fun list(
            params: TeamListParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<TeamListPageAsync> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("teams")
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
                        TeamListPageAsync.builder()
                            .service(TeamServiceAsyncImpl(clientOptions))
                            .params(params)
                            .response(it)
                            .build()
                    }
            }
        }

        private val deleteHandler: Handler<Void?> = emptyHandler()

        override suspend fun delete(
            params: TeamDeleteParams,
            requestOptions: RequestOptions,
        ): HttpResponse {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("teamId", params.teamId())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.DELETE)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("teams", params._pathParam(0))
                    .apply { params._body()?.let { body(json(clientOptions.jsonMapper, it)) } }
                    .build()
                    .prepareAsync(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            val response = clientOptions.httpClient.executeAsync(request, requestOptions)
            return errorHandler.handle(response).parseable {
                response.use { deleteHandler.handle(it) }
            }
        }

        private val getCultureHandler: Handler<TeamGetCultureResponse> =
            jsonHandler<TeamGetCultureResponse>(clientOptions.jsonMapper)

        override suspend fun getCulture(
            params: TeamGetCultureParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<TeamGetCultureResponse> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("teamId", params.teamId())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("teams", params._pathParam(0), "culture")
                    .build()
                    .prepareAsync(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            val response = clientOptions.httpClient.executeAsync(request, requestOptions)
            return errorHandler.handle(response).parseable {
                response
                    .use { getCultureHandler.handle(it) }
                    .also {
                        if (requestOptions.responseValidation!!) {
                            it.validate()
                        }
                    }
            }
        }

        private val getRivalsHandler: Handler<List<Team>> =
            jsonHandler<List<Team>>(clientOptions.jsonMapper)

        override suspend fun getRivals(
            params: TeamGetRivalsParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<List<Team>> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("teamId", params.teamId())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("teams", params._pathParam(0), "rivals")
                    .build()
                    .prepareAsync(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            val response = clientOptions.httpClient.executeAsync(request, requestOptions)
            return errorHandler.handle(response).parseable {
                response
                    .use { getRivalsHandler.handle(it) }
                    .also {
                        if (requestOptions.responseValidation!!) {
                            it.forEach { it.validate() }
                        }
                    }
            }
        }

        private val listLogosHandler: Handler<List<FileUpload>> =
            jsonHandler<List<FileUpload>>(clientOptions.jsonMapper)

        override suspend fun listLogos(
            params: TeamListLogosParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<List<FileUpload>> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("teamId", params.teamId())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("teams", params._pathParam(0), "logos")
                    .build()
                    .prepareAsync(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            val response = clientOptions.httpClient.executeAsync(request, requestOptions)
            return errorHandler.handle(response).parseable {
                response
                    .use { listLogosHandler.handle(it) }
                    .also {
                        if (requestOptions.responseValidation!!) {
                            it.forEach { it.validate() }
                        }
                    }
            }
        }
    }
}
