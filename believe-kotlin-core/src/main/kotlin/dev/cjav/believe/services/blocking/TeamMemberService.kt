// File generated from our OpenAPI spec by Stainless.

package dev.cjav.believe.services.blocking

import com.google.errorprone.annotations.MustBeClosed
import dev.cjav.believe.core.ClientOptions
import dev.cjav.believe.core.RequestOptions
import dev.cjav.believe.core.http.HttpResponse
import dev.cjav.believe.core.http.HttpResponseFor
import dev.cjav.believe.models.teammembers.TeamMemberCreateParams
import dev.cjav.believe.models.teammembers.TeamMemberCreateResponse
import dev.cjav.believe.models.teammembers.TeamMemberDeleteParams
import dev.cjav.believe.models.teammembers.TeamMemberListCoachesPage
import dev.cjav.believe.models.teammembers.TeamMemberListCoachesParams
import dev.cjav.believe.models.teammembers.TeamMemberListPage
import dev.cjav.believe.models.teammembers.TeamMemberListParams
import dev.cjav.believe.models.teammembers.TeamMemberListPlayersPage
import dev.cjav.believe.models.teammembers.TeamMemberListPlayersParams
import dev.cjav.believe.models.teammembers.TeamMemberListStaffPage
import dev.cjav.believe.models.teammembers.TeamMemberListStaffParams
import dev.cjav.believe.models.teammembers.TeamMemberRetrieveParams
import dev.cjav.believe.models.teammembers.TeamMemberRetrieveResponse
import dev.cjav.believe.models.teammembers.TeamMemberUpdateParams
import dev.cjav.believe.models.teammembers.TeamMemberUpdateResponse

/** Team members with union types (oneOf) - Players, Coaches, Medical Staff, Equipment Managers */
interface TeamMemberService {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: (ClientOptions.Builder) -> Unit): TeamMemberService

    /**
     * Add a new team member to a team.
     *
     * The request body is a **union type (oneOf)** - you must include the `member_type`
     * discriminator field:
     * - `"member_type": "player"` - Creates a player (requires position, jersey_number, etc.)
     * - `"member_type": "coach"` - Creates a coach (requires specialty, etc.)
     * - `"member_type": "medical_staff"` - Creates medical staff (requires medical specialty, etc.)
     * - `"member_type": "equipment_manager"` - Creates equipment manager (requires
     *   responsibilities, etc.)
     *
     * The `character_id` field references an existing character from `/characters/{id}`.
     *
     * **Example for creating a player:**
     *
     * ```json
     * {
     *   "member_type": "player",
     *   "character_id": "sam-obisanya",
     *   "team_id": "afc-richmond",
     *   "years_with_team": 2,
     *   "position": "midfielder",
     *   "jersey_number": 24,
     *   "goals_scored": 12,
     *   "assists": 15
     * }
     * ```
     */
    fun create(
        params: TeamMemberCreateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): TeamMemberCreateResponse

    /** @see create */
    fun create(
        member: TeamMemberCreateParams.Member,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): TeamMemberCreateResponse =
        create(TeamMemberCreateParams.builder().member(member).build(), requestOptions)

    /** @see create */
    fun create(
        player: TeamMemberCreateParams.Member.Player,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): TeamMemberCreateResponse =
        create(TeamMemberCreateParams.Member.ofPlayer(player), requestOptions)

    /** @see create */
    fun create(
        coach: TeamMemberCreateParams.Member.Coach,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): TeamMemberCreateResponse =
        create(TeamMemberCreateParams.Member.ofCoach(coach), requestOptions)

    /** @see create */
    fun create(
        medicalStaff: TeamMemberCreateParams.Member.MedicalStaff,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): TeamMemberCreateResponse =
        create(TeamMemberCreateParams.Member.ofMedicalStaff(medicalStaff), requestOptions)

    /** @see create */
    fun create(
        equipmentManager: TeamMemberCreateParams.Member.EquipmentManager,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): TeamMemberCreateResponse =
        create(TeamMemberCreateParams.Member.ofEquipmentManager(equipmentManager), requestOptions)

    /**
     * Retrieve detailed information about a specific team member.
     *
     * The response is a **union type (oneOf)** - the actual shape depends on the member's type:
     * - **player**: Includes position, jersey_number, goals_scored, assists, is_captain
     * - **coach**: Includes specialty, certifications, win_rate
     * - **medical_staff**: Includes specialty, qualifications, license_number
     * - **equipment_manager**: Includes responsibilities, is_head_kitman
     *
     * Use `character_id` to fetch full character details from `/characters/{character_id}`.
     */
    fun retrieve(
        memberId: String,
        params: TeamMemberRetrieveParams = TeamMemberRetrieveParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): TeamMemberRetrieveResponse =
        retrieve(params.toBuilder().memberId(memberId).build(), requestOptions)

    /** @see retrieve */
    fun retrieve(
        params: TeamMemberRetrieveParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): TeamMemberRetrieveResponse

    /** @see retrieve */
    fun retrieve(memberId: String, requestOptions: RequestOptions): TeamMemberRetrieveResponse =
        retrieve(memberId, TeamMemberRetrieveParams.none(), requestOptions)

    /** Update specific fields of an existing team member. Fields vary by member type. */
    fun update(
        memberId: String,
        params: TeamMemberUpdateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): TeamMemberUpdateResponse =
        update(params.toBuilder().memberId(memberId).build(), requestOptions)

    /** @see update */
    fun update(
        params: TeamMemberUpdateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): TeamMemberUpdateResponse

    /**
     * Get a paginated list of all team members.
     *
     * This endpoint demonstrates **union types (oneOf)** in the response. Each team member can be
     * one of: Player, Coach, MedicalStaff, or EquipmentManager. The `member_type` field acts as a
     * discriminator to determine the shape of each object.
     */
    fun list(
        params: TeamMemberListParams = TeamMemberListParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): TeamMemberListPage

    /** @see list */
    fun list(requestOptions: RequestOptions): TeamMemberListPage =
        list(TeamMemberListParams.none(), requestOptions)

    /** Remove a team member from the roster. */
    fun delete(
        memberId: String,
        params: TeamMemberDeleteParams = TeamMemberDeleteParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ) = delete(params.toBuilder().memberId(memberId).build(), requestOptions)

    /** @see delete */
    fun delete(
        params: TeamMemberDeleteParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    )

    /** @see delete */
    fun delete(memberId: String, requestOptions: RequestOptions) =
        delete(memberId, TeamMemberDeleteParams.none(), requestOptions)

    /** Get only coaches (filtered subset of team members). */
    fun listCoaches(
        params: TeamMemberListCoachesParams = TeamMemberListCoachesParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): TeamMemberListCoachesPage

    /** @see listCoaches */
    fun listCoaches(requestOptions: RequestOptions): TeamMemberListCoachesPage =
        listCoaches(TeamMemberListCoachesParams.none(), requestOptions)

    /** Get only players (filtered subset of team members). */
    fun listPlayers(
        params: TeamMemberListPlayersParams = TeamMemberListPlayersParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): TeamMemberListPlayersPage

    /** @see listPlayers */
    fun listPlayers(requestOptions: RequestOptions): TeamMemberListPlayersPage =
        listPlayers(TeamMemberListPlayersParams.none(), requestOptions)

    /**
     * Get all staff members (medical staff and equipment managers).
     *
     * This demonstrates a **narrower union type** - the response is oneOf MedicalStaff or
     * EquipmentManager.
     */
    fun listStaff(
        params: TeamMemberListStaffParams = TeamMemberListStaffParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): TeamMemberListStaffPage

    /** @see listStaff */
    fun listStaff(requestOptions: RequestOptions): TeamMemberListStaffPage =
        listStaff(TeamMemberListStaffParams.none(), requestOptions)

    /** A view of [TeamMemberService] that provides access to raw HTTP responses for each method. */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(
            modifier: (ClientOptions.Builder) -> Unit
        ): TeamMemberService.WithRawResponse

        /**
         * Returns a raw HTTP response for `post /team-members`, but is otherwise the same as
         * [TeamMemberService.create].
         */
        @MustBeClosed
        fun create(
            params: TeamMemberCreateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<TeamMemberCreateResponse>

        /** @see create */
        @MustBeClosed
        fun create(
            member: TeamMemberCreateParams.Member,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<TeamMemberCreateResponse> =
            create(TeamMemberCreateParams.builder().member(member).build(), requestOptions)

        /** @see create */
        @MustBeClosed
        fun create(
            player: TeamMemberCreateParams.Member.Player,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<TeamMemberCreateResponse> =
            create(TeamMemberCreateParams.Member.ofPlayer(player), requestOptions)

        /** @see create */
        @MustBeClosed
        fun create(
            coach: TeamMemberCreateParams.Member.Coach,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<TeamMemberCreateResponse> =
            create(TeamMemberCreateParams.Member.ofCoach(coach), requestOptions)

        /** @see create */
        @MustBeClosed
        fun create(
            medicalStaff: TeamMemberCreateParams.Member.MedicalStaff,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<TeamMemberCreateResponse> =
            create(TeamMemberCreateParams.Member.ofMedicalStaff(medicalStaff), requestOptions)

        /** @see create */
        @MustBeClosed
        fun create(
            equipmentManager: TeamMemberCreateParams.Member.EquipmentManager,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<TeamMemberCreateResponse> =
            create(
                TeamMemberCreateParams.Member.ofEquipmentManager(equipmentManager),
                requestOptions,
            )

        /**
         * Returns a raw HTTP response for `get /team-members/{member_id}`, but is otherwise the
         * same as [TeamMemberService.retrieve].
         */
        @MustBeClosed
        fun retrieve(
            memberId: String,
            params: TeamMemberRetrieveParams = TeamMemberRetrieveParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<TeamMemberRetrieveResponse> =
            retrieve(params.toBuilder().memberId(memberId).build(), requestOptions)

        /** @see retrieve */
        @MustBeClosed
        fun retrieve(
            params: TeamMemberRetrieveParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<TeamMemberRetrieveResponse>

        /** @see retrieve */
        @MustBeClosed
        fun retrieve(
            memberId: String,
            requestOptions: RequestOptions,
        ): HttpResponseFor<TeamMemberRetrieveResponse> =
            retrieve(memberId, TeamMemberRetrieveParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `patch /team-members/{member_id}`, but is otherwise the
         * same as [TeamMemberService.update].
         */
        @MustBeClosed
        fun update(
            memberId: String,
            params: TeamMemberUpdateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<TeamMemberUpdateResponse> =
            update(params.toBuilder().memberId(memberId).build(), requestOptions)

        /** @see update */
        @MustBeClosed
        fun update(
            params: TeamMemberUpdateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<TeamMemberUpdateResponse>

        /**
         * Returns a raw HTTP response for `get /team-members`, but is otherwise the same as
         * [TeamMemberService.list].
         */
        @MustBeClosed
        fun list(
            params: TeamMemberListParams = TeamMemberListParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<TeamMemberListPage>

        /** @see list */
        @MustBeClosed
        fun list(requestOptions: RequestOptions): HttpResponseFor<TeamMemberListPage> =
            list(TeamMemberListParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `delete /team-members/{member_id}`, but is otherwise the
         * same as [TeamMemberService.delete].
         */
        @MustBeClosed
        fun delete(
            memberId: String,
            params: TeamMemberDeleteParams = TeamMemberDeleteParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponse = delete(params.toBuilder().memberId(memberId).build(), requestOptions)

        /** @see delete */
        @MustBeClosed
        fun delete(
            params: TeamMemberDeleteParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponse

        /** @see delete */
        @MustBeClosed
        fun delete(memberId: String, requestOptions: RequestOptions): HttpResponse =
            delete(memberId, TeamMemberDeleteParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `get /team-members/coaches/`, but is otherwise the same
         * as [TeamMemberService.listCoaches].
         */
        @MustBeClosed
        fun listCoaches(
            params: TeamMemberListCoachesParams = TeamMemberListCoachesParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<TeamMemberListCoachesPage>

        /** @see listCoaches */
        @MustBeClosed
        fun listCoaches(
            requestOptions: RequestOptions
        ): HttpResponseFor<TeamMemberListCoachesPage> =
            listCoaches(TeamMemberListCoachesParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `get /team-members/players/`, but is otherwise the same
         * as [TeamMemberService.listPlayers].
         */
        @MustBeClosed
        fun listPlayers(
            params: TeamMemberListPlayersParams = TeamMemberListPlayersParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<TeamMemberListPlayersPage>

        /** @see listPlayers */
        @MustBeClosed
        fun listPlayers(
            requestOptions: RequestOptions
        ): HttpResponseFor<TeamMemberListPlayersPage> =
            listPlayers(TeamMemberListPlayersParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `get /team-members/staff/`, but is otherwise the same as
         * [TeamMemberService.listStaff].
         */
        @MustBeClosed
        fun listStaff(
            params: TeamMemberListStaffParams = TeamMemberListStaffParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<TeamMemberListStaffPage>

        /** @see listStaff */
        @MustBeClosed
        fun listStaff(requestOptions: RequestOptions): HttpResponseFor<TeamMemberListStaffPage> =
            listStaff(TeamMemberListStaffParams.none(), requestOptions)
    }
}
