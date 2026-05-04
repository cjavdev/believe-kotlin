// File generated from our OpenAPI spec by Stainless.

package dev.cjav.believe.services.blocking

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
import dev.cjav.believe.core.prepare
import dev.cjav.believe.models.teams.Team
import dev.cjav.believe.models.teams.TeamCreateParams
import dev.cjav.believe.models.teams.TeamDeleteParams
import dev.cjav.believe.models.teams.TeamGetCultureParams
import dev.cjav.believe.models.teams.TeamGetCultureResponse
import dev.cjav.believe.models.teams.TeamGetRivalsParams
import dev.cjav.believe.models.teams.TeamListLogosParams
import dev.cjav.believe.models.teams.TeamListPage
import dev.cjav.believe.models.teams.TeamListPageResponse
import dev.cjav.believe.models.teams.TeamListParams
import dev.cjav.believe.models.teams.TeamRetrieveParams
import dev.cjav.believe.models.teams.TeamUpdateParams
import dev.cjav.believe.models.teams.logo.FileUpload
import dev.cjav.believe.services.blocking.teams.LogoService
import dev.cjav.believe.services.blocking.teams.LogoServiceImpl

/** Operations related to football teams */
class TeamServiceImpl internal constructor(private val clientOptions: ClientOptions) : TeamService {

    private val withRawResponse: TeamService.WithRawResponse by lazy {
        WithRawResponseImpl(clientOptions)
    }

    private val logo: LogoService by lazy { LogoServiceImpl(clientOptions) }

    override fun withRawResponse(): TeamService.WithRawResponse = withRawResponse

    override fun withOptions(modifier: (ClientOptions.Builder) -> Unit): TeamService =
        TeamServiceImpl(clientOptions.toBuilder().apply(modifier).build())

    /** Operations related to football teams */
    override fun logo(): LogoService = logo

    override fun create(params: TeamCreateParams, requestOptions: RequestOptions): Team =
        // post /teams
        withRawResponse().create(params, requestOptions).parse()

    override fun retrieve(params: TeamRetrieveParams, requestOptions: RequestOptions): Team =
        // get /teams/{team_id}
        withRawResponse().retrieve(params, requestOptions).parse()

    override fun update(params: TeamUpdateParams, requestOptions: RequestOptions): Team =
        // patch /teams/{team_id}
        withRawResponse().update(params, requestOptions).parse()

    override fun list(params: TeamListParams, requestOptions: RequestOptions): TeamListPage =
        // get /teams
        withRawResponse().list(params, requestOptions).parse()

    override fun delete(params: TeamDeleteParams, requestOptions: RequestOptions) {
        // delete /teams/{team_id}
        withRawResponse().delete(params, requestOptions)
    }

    override fun getCulture(
        params: TeamGetCultureParams,
        requestOptions: RequestOptions,
    ): TeamGetCultureResponse =
        // get /teams/{team_id}/culture
        withRawResponse().getCulture(params, requestOptions).parse()

    override fun getRivals(
        params: TeamGetRivalsParams,
        requestOptions: RequestOptions,
    ): List<Team> =
        // get /teams/{team_id}/rivals
        withRawResponse().getRivals(params, requestOptions).parse()

    override fun listLogos(
        params: TeamListLogosParams,
        requestOptions: RequestOptions,
    ): List<FileUpload> =
        // get /teams/{team_id}/logos
        withRawResponse().listLogos(params, requestOptions).parse()

    class WithRawResponseImpl internal constructor(private val clientOptions: ClientOptions) :
        TeamService.WithRawResponse {

        private val errorHandler: Handler<HttpResponse> =
            errorHandler(errorBodyHandler(clientOptions.jsonMapper))

        private val logo: LogoService.WithRawResponse by lazy {
            LogoServiceImpl.WithRawResponseImpl(clientOptions)
        }

        override fun withOptions(
            modifier: (ClientOptions.Builder) -> Unit
        ): TeamService.WithRawResponse =
            TeamServiceImpl.WithRawResponseImpl(clientOptions.toBuilder().apply(modifier).build())

        /** Operations related to football teams */
        override fun logo(): LogoService.WithRawResponse = logo

        private val createHandler: Handler<Team> = jsonHandler<Team>(clientOptions.jsonMapper)

        override fun create(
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
                    .prepare(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            val response = clientOptions.httpClient.execute(request, requestOptions)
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

        override fun retrieve(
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
                    .prepare(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            val response = clientOptions.httpClient.execute(request, requestOptions)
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

        override fun update(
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
                    .prepare(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            val response = clientOptions.httpClient.execute(request, requestOptions)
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

        override fun list(
            params: TeamListParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<TeamListPage> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("teams")
                    .build()
                    .prepare(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            val response = clientOptions.httpClient.execute(request, requestOptions)
            return errorHandler.handle(response).parseable {
                response
                    .use { listHandler.handle(it) }
                    .also {
                        if (requestOptions.responseValidation!!) {
                            it.validate()
                        }
                    }
                    .let {
                        TeamListPage.builder()
                            .service(TeamServiceImpl(clientOptions))
                            .params(params)
                            .response(it)
                            .build()
                    }
            }
        }

        private val deleteHandler: Handler<Void?> = emptyHandler()

        override fun delete(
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
                    .prepare(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            val response = clientOptions.httpClient.execute(request, requestOptions)
            return errorHandler.handle(response).parseable {
                response.use { deleteHandler.handle(it) }
            }
        }

        private val getCultureHandler: Handler<TeamGetCultureResponse> =
            jsonHandler<TeamGetCultureResponse>(clientOptions.jsonMapper)

        override fun getCulture(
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
                    .prepare(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            val response = clientOptions.httpClient.execute(request, requestOptions)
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

        override fun getRivals(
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
                    .prepare(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            val response = clientOptions.httpClient.execute(request, requestOptions)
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

        override fun listLogos(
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
                    .prepare(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            val response = clientOptions.httpClient.execute(request, requestOptions)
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
