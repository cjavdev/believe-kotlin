// File generated from our OpenAPI spec by Stainless.

package dev.cjav.believe.client

import dev.cjav.believe.core.ClientOptions
import dev.cjav.believe.core.RequestOptions
import dev.cjav.believe.core.getPackageVersion
import dev.cjav.believe.core.handlers.errorBodyHandler
import dev.cjav.believe.core.handlers.errorHandler
import dev.cjav.believe.core.handlers.jsonHandler
import dev.cjav.believe.core.http.HttpMethod
import dev.cjav.believe.core.http.HttpRequest
import dev.cjav.believe.core.http.HttpResponse
import dev.cjav.believe.core.http.HttpResponse.Handler
import dev.cjav.believe.core.http.HttpResponseFor
import dev.cjav.believe.core.http.parseable
import dev.cjav.believe.core.prepareAsync
import dev.cjav.believe.models.ClientGetWelcomeParams
import dev.cjav.believe.models.ClientGetWelcomeResponse
import dev.cjav.believe.services.async.BelieveServiceAsync
import dev.cjav.believe.services.async.BelieveServiceAsyncImpl
import dev.cjav.believe.services.async.BiscuitServiceAsync
import dev.cjav.believe.services.async.BiscuitServiceAsyncImpl
import dev.cjav.believe.services.async.CharacterServiceAsync
import dev.cjav.believe.services.async.CharacterServiceAsyncImpl
import dev.cjav.believe.services.async.ClientServiceAsync
import dev.cjav.believe.services.async.ClientServiceAsyncImpl
import dev.cjav.believe.services.async.CoachingServiceAsync
import dev.cjav.believe.services.async.CoachingServiceAsyncImpl
import dev.cjav.believe.services.async.ConflictServiceAsync
import dev.cjav.believe.services.async.ConflictServiceAsyncImpl
import dev.cjav.believe.services.async.EpisodeServiceAsync
import dev.cjav.believe.services.async.EpisodeServiceAsyncImpl
import dev.cjav.believe.services.async.HealthServiceAsync
import dev.cjav.believe.services.async.HealthServiceAsyncImpl
import dev.cjav.believe.services.async.MatchServiceAsync
import dev.cjav.believe.services.async.MatchServiceAsyncImpl
import dev.cjav.believe.services.async.PepTalkServiceAsync
import dev.cjav.believe.services.async.PepTalkServiceAsyncImpl
import dev.cjav.believe.services.async.PressServiceAsync
import dev.cjav.believe.services.async.PressServiceAsyncImpl
import dev.cjav.believe.services.async.QuoteServiceAsync
import dev.cjav.believe.services.async.QuoteServiceAsyncImpl
import dev.cjav.believe.services.async.ReframeServiceAsync
import dev.cjav.believe.services.async.ReframeServiceAsyncImpl
import dev.cjav.believe.services.async.StreamServiceAsync
import dev.cjav.believe.services.async.StreamServiceAsyncImpl
import dev.cjav.believe.services.async.TeamMemberServiceAsync
import dev.cjav.believe.services.async.TeamMemberServiceAsyncImpl
import dev.cjav.believe.services.async.TeamServiceAsync
import dev.cjav.believe.services.async.TeamServiceAsyncImpl
import dev.cjav.believe.services.async.TicketSaleServiceAsync
import dev.cjav.believe.services.async.TicketSaleServiceAsyncImpl
import dev.cjav.believe.services.async.VersionServiceAsync
import dev.cjav.believe.services.async.VersionServiceAsyncImpl
import dev.cjav.believe.services.async.WebhookServiceAsync
import dev.cjav.believe.services.async.WebhookServiceAsyncImpl

class BelieveClientAsyncImpl(private val clientOptions: ClientOptions) : BelieveClientAsync {

    private val clientOptionsWithUserAgent =
        if (clientOptions.headers.names().contains("User-Agent")) clientOptions
        else
            clientOptions
                .toBuilder()
                .putHeader("User-Agent", "${javaClass.simpleName}/Kotlin ${getPackageVersion()}")
                .build()

    // Pass the original clientOptions so that this client sets its own User-Agent.
    private val sync: BelieveClient by lazy { BelieveClientImpl(clientOptions) }

    private val withRawResponse: BelieveClientAsync.WithRawResponse by lazy {
        WithRawResponseImpl(clientOptions)
    }

    private val characters: CharacterServiceAsync by lazy {
        CharacterServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val teams: TeamServiceAsync by lazy { TeamServiceAsyncImpl(clientOptionsWithUserAgent) }

    private val matches: MatchServiceAsync by lazy {
        MatchServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val episodes: EpisodeServiceAsync by lazy {
        EpisodeServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val quotes: QuoteServiceAsync by lazy {
        QuoteServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val believe: BelieveServiceAsync by lazy {
        BelieveServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val conflicts: ConflictServiceAsync by lazy {
        ConflictServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val reframe: ReframeServiceAsync by lazy {
        ReframeServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val press: PressServiceAsync by lazy {
        PressServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val coaching: CoachingServiceAsync by lazy {
        CoachingServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val biscuits: BiscuitServiceAsync by lazy {
        BiscuitServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val pepTalk: PepTalkServiceAsync by lazy {
        PepTalkServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val stream: StreamServiceAsync by lazy {
        StreamServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val teamMembers: TeamMemberServiceAsync by lazy {
        TeamMemberServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val webhooks: WebhookServiceAsync by lazy {
        WebhookServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val ticketSales: TicketSaleServiceAsync by lazy {
        TicketSaleServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val health: HealthServiceAsync by lazy {
        HealthServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val version: VersionServiceAsync by lazy {
        VersionServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val client: ClientServiceAsync by lazy {
        ClientServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    override fun sync(): BelieveClient = sync

    override fun withRawResponse(): BelieveClientAsync.WithRawResponse = withRawResponse

    override fun withOptions(modifier: (ClientOptions.Builder) -> Unit): BelieveClientAsync =
        BelieveClientAsyncImpl(clientOptions.toBuilder().apply(modifier).build())

    /** Operations related to Ted Lasso characters */
    override fun characters(): CharacterServiceAsync = characters

    /** Operations related to football teams */
    override fun teams(): TeamServiceAsync = teams

    override fun matches(): MatchServiceAsync = matches

    /** Operations related to TV episodes */
    override fun episodes(): EpisodeServiceAsync = episodes

    /** Memorable quotes from the show */
    override fun quotes(): QuoteServiceAsync = quotes

    /** Interactive endpoints for motivation and guidance */
    override fun believe(): BelieveServiceAsync = believe

    /** Interactive endpoints for motivation and guidance */
    override fun conflicts(): ConflictServiceAsync = conflicts

    /** Interactive endpoints for motivation and guidance */
    override fun reframe(): ReframeServiceAsync = reframe

    /** Interactive endpoints for motivation and guidance */
    override fun press(): PressServiceAsync = press

    override fun coaching(): CoachingServiceAsync = coaching

    /** Interactive endpoints for motivation and guidance */
    override fun biscuits(): BiscuitServiceAsync = biscuits

    /** Server-Sent Events (SSE) streaming endpoints */
    override fun pepTalk(): PepTalkServiceAsync = pepTalk

    /** Server-Sent Events (SSE) streaming endpoints */
    override fun stream(): StreamServiceAsync = stream

    /**
     * Team members with union types (oneOf) - Players, Coaches, Medical Staff, Equipment Managers
     */
    override fun teamMembers(): TeamMemberServiceAsync = teamMembers

    /** Register webhook endpoints and trigger events for testing */
    override fun webhooks(): WebhookServiceAsync = webhooks

    /** Ticket sales with 300 records for practicing pagination, filtering, and financial data */
    override fun ticketSales(): TicketSaleServiceAsync = ticketSales

    override fun health(): HealthServiceAsync = health

    override fun version(): VersionServiceAsync = version

    override fun client(): ClientServiceAsync = client

    override suspend fun getWelcome(
        params: ClientGetWelcomeParams,
        requestOptions: RequestOptions,
    ): ClientGetWelcomeResponse =
        // get /
        withRawResponse().getWelcome(params, requestOptions).parse()

    override fun close() = clientOptions.close()

    class WithRawResponseImpl internal constructor(private val clientOptions: ClientOptions) :
        BelieveClientAsync.WithRawResponse {

        private val errorHandler: Handler<HttpResponse> =
            errorHandler(errorBodyHandler(clientOptions.jsonMapper))

        private val characters: CharacterServiceAsync.WithRawResponse by lazy {
            CharacterServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val teams: TeamServiceAsync.WithRawResponse by lazy {
            TeamServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val matches: MatchServiceAsync.WithRawResponse by lazy {
            MatchServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val episodes: EpisodeServiceAsync.WithRawResponse by lazy {
            EpisodeServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val quotes: QuoteServiceAsync.WithRawResponse by lazy {
            QuoteServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val believe: BelieveServiceAsync.WithRawResponse by lazy {
            BelieveServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val conflicts: ConflictServiceAsync.WithRawResponse by lazy {
            ConflictServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val reframe: ReframeServiceAsync.WithRawResponse by lazy {
            ReframeServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val press: PressServiceAsync.WithRawResponse by lazy {
            PressServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val coaching: CoachingServiceAsync.WithRawResponse by lazy {
            CoachingServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val biscuits: BiscuitServiceAsync.WithRawResponse by lazy {
            BiscuitServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val pepTalk: PepTalkServiceAsync.WithRawResponse by lazy {
            PepTalkServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val stream: StreamServiceAsync.WithRawResponse by lazy {
            StreamServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val teamMembers: TeamMemberServiceAsync.WithRawResponse by lazy {
            TeamMemberServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val webhooks: WebhookServiceAsync.WithRawResponse by lazy {
            WebhookServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val ticketSales: TicketSaleServiceAsync.WithRawResponse by lazy {
            TicketSaleServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val health: HealthServiceAsync.WithRawResponse by lazy {
            HealthServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val version: VersionServiceAsync.WithRawResponse by lazy {
            VersionServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val client: ClientServiceAsync.WithRawResponse by lazy {
            ClientServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        override fun withOptions(
            modifier: (ClientOptions.Builder) -> Unit
        ): BelieveClientAsync.WithRawResponse =
            BelieveClientAsyncImpl.WithRawResponseImpl(
                clientOptions.toBuilder().apply(modifier).build()
            )

        /** Operations related to Ted Lasso characters */
        override fun characters(): CharacterServiceAsync.WithRawResponse = characters

        /** Operations related to football teams */
        override fun teams(): TeamServiceAsync.WithRawResponse = teams

        override fun matches(): MatchServiceAsync.WithRawResponse = matches

        /** Operations related to TV episodes */
        override fun episodes(): EpisodeServiceAsync.WithRawResponse = episodes

        /** Memorable quotes from the show */
        override fun quotes(): QuoteServiceAsync.WithRawResponse = quotes

        /** Interactive endpoints for motivation and guidance */
        override fun believe(): BelieveServiceAsync.WithRawResponse = believe

        /** Interactive endpoints for motivation and guidance */
        override fun conflicts(): ConflictServiceAsync.WithRawResponse = conflicts

        /** Interactive endpoints for motivation and guidance */
        override fun reframe(): ReframeServiceAsync.WithRawResponse = reframe

        /** Interactive endpoints for motivation and guidance */
        override fun press(): PressServiceAsync.WithRawResponse = press

        override fun coaching(): CoachingServiceAsync.WithRawResponse = coaching

        /** Interactive endpoints for motivation and guidance */
        override fun biscuits(): BiscuitServiceAsync.WithRawResponse = biscuits

        /** Server-Sent Events (SSE) streaming endpoints */
        override fun pepTalk(): PepTalkServiceAsync.WithRawResponse = pepTalk

        /** Server-Sent Events (SSE) streaming endpoints */
        override fun stream(): StreamServiceAsync.WithRawResponse = stream

        /**
         * Team members with union types (oneOf) - Players, Coaches, Medical Staff, Equipment
         * Managers
         */
        override fun teamMembers(): TeamMemberServiceAsync.WithRawResponse = teamMembers

        /** Register webhook endpoints and trigger events for testing */
        override fun webhooks(): WebhookServiceAsync.WithRawResponse = webhooks

        /**
         * Ticket sales with 300 records for practicing pagination, filtering, and financial data
         */
        override fun ticketSales(): TicketSaleServiceAsync.WithRawResponse = ticketSales

        override fun health(): HealthServiceAsync.WithRawResponse = health

        override fun version(): VersionServiceAsync.WithRawResponse = version

        override fun client(): ClientServiceAsync.WithRawResponse = client

        private val getWelcomeHandler: Handler<ClientGetWelcomeResponse> =
            jsonHandler<ClientGetWelcomeResponse>(clientOptions.jsonMapper)

        override suspend fun getWelcome(
            params: ClientGetWelcomeParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<ClientGetWelcomeResponse> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("")
                    .build()
                    .prepareAsync(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            val response = clientOptions.httpClient.executeAsync(request, requestOptions)
            return errorHandler.handle(response).parseable {
                response
                    .use { getWelcomeHandler.handle(it) }
                    .also {
                        if (requestOptions.responseValidation!!) {
                            it.validate()
                        }
                    }
            }
        }
    }
}
