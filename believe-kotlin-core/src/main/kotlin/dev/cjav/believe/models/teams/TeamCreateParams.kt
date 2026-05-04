// File generated from our OpenAPI spec by Stainless.

package dev.cjav.believe.models.teams

import com.fasterxml.jackson.annotation.JsonAnyGetter
import com.fasterxml.jackson.annotation.JsonAnySetter
import com.fasterxml.jackson.annotation.JsonCreator
import com.fasterxml.jackson.annotation.JsonProperty
import com.fasterxml.jackson.core.JsonGenerator
import com.fasterxml.jackson.core.ObjectCodec
import com.fasterxml.jackson.databind.JsonNode
import com.fasterxml.jackson.databind.SerializerProvider
import com.fasterxml.jackson.databind.annotation.JsonDeserialize
import com.fasterxml.jackson.databind.annotation.JsonSerialize
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import dev.cjav.believe.core.BaseDeserializer
import dev.cjav.believe.core.BaseSerializer
import dev.cjav.believe.core.ExcludeMissing
import dev.cjav.believe.core.JsonField
import dev.cjav.believe.core.JsonMissing
import dev.cjav.believe.core.JsonValue
import dev.cjav.believe.core.Params
import dev.cjav.believe.core.allMaxBy
import dev.cjav.believe.core.checkKnown
import dev.cjav.believe.core.checkRequired
import dev.cjav.believe.core.getOrThrow
import dev.cjav.believe.core.http.Headers
import dev.cjav.believe.core.http.QueryParams
import dev.cjav.believe.core.toImmutable
import dev.cjav.believe.errors.BelieveInvalidDataException
import java.util.Collections
import java.util.Objects

/** Add a new team to the league. */
class TeamCreateParams
private constructor(
    private val body: Body,
    private val additionalHeaders: Headers,
    private val additionalQueryParams: QueryParams,
) : Params {

    /**
     * Team culture/morale score (0-100)
     *
     * @throws BelieveInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun cultureScore(): Long = body.cultureScore()

    /**
     * Year the club was founded
     *
     * @throws BelieveInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun foundedYear(): Long = body.foundedYear()

    /**
     * Current league
     *
     * @throws BelieveInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun league(): League = body.league()

    /**
     * Team name
     *
     * @throws BelieveInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun name(): String = body.name()

    /**
     * Home stadium name
     *
     * @throws BelieveInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun stadium(): String = body.stadium()

    /**
     * Team's core values
     *
     * @throws BelieveInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun values(): TeamValues = body.values()

    /**
     * Annual budget in GBP
     *
     * @throws BelieveInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun annualBudgetGbp(): AnnualBudgetGbp? = body.annualBudgetGbp()

    /**
     * Average match attendance
     *
     * @throws BelieveInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun averageAttendance(): Double? = body.averageAttendance()

    /**
     * Team contact email
     *
     * @throws BelieveInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun contactEmail(): String? = body.contactEmail()

    /**
     * Whether the team is currently active
     *
     * @throws BelieveInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun isActive(): Boolean? = body.isActive()

    /**
     * Team nickname
     *
     * @throws BelieveInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun nickname(): String? = body.nickname()

    /**
     * Primary team color (hex)
     *
     * @throws BelieveInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun primaryColor(): String? = body.primaryColor()

    /**
     * List of rival team IDs
     *
     * @throws BelieveInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun rivalTeams(): List<String>? = body.rivalTeams()

    /**
     * Secondary team color (hex)
     *
     * @throws BelieveInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun secondaryColor(): String? = body.secondaryColor()

    /**
     * Geographic coordinates for a location.
     *
     * @throws BelieveInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun stadiumLocation(): GeoLocation? = body.stadiumLocation()

    /**
     * Official team website
     *
     * @throws BelieveInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun website(): String? = body.website()

    /**
     * Season win percentage
     *
     * @throws BelieveInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun winPercentage(): Double? = body.winPercentage()

    /**
     * Returns the raw JSON value of [cultureScore].
     *
     * Unlike [cultureScore], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _cultureScore(): JsonField<Long> = body._cultureScore()

    /**
     * Returns the raw JSON value of [foundedYear].
     *
     * Unlike [foundedYear], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _foundedYear(): JsonField<Long> = body._foundedYear()

    /**
     * Returns the raw JSON value of [league].
     *
     * Unlike [league], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _league(): JsonField<League> = body._league()

    /**
     * Returns the raw JSON value of [name].
     *
     * Unlike [name], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _name(): JsonField<String> = body._name()

    /**
     * Returns the raw JSON value of [stadium].
     *
     * Unlike [stadium], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _stadium(): JsonField<String> = body._stadium()

    /**
     * Returns the raw JSON value of [values].
     *
     * Unlike [values], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _values(): JsonField<TeamValues> = body._values()

    /**
     * Returns the raw JSON value of [annualBudgetGbp].
     *
     * Unlike [annualBudgetGbp], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _annualBudgetGbp(): JsonField<AnnualBudgetGbp> = body._annualBudgetGbp()

    /**
     * Returns the raw JSON value of [averageAttendance].
     *
     * Unlike [averageAttendance], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    fun _averageAttendance(): JsonField<Double> = body._averageAttendance()

    /**
     * Returns the raw JSON value of [contactEmail].
     *
     * Unlike [contactEmail], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _contactEmail(): JsonField<String> = body._contactEmail()

    /**
     * Returns the raw JSON value of [isActive].
     *
     * Unlike [isActive], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _isActive(): JsonField<Boolean> = body._isActive()

    /**
     * Returns the raw JSON value of [nickname].
     *
     * Unlike [nickname], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _nickname(): JsonField<String> = body._nickname()

    /**
     * Returns the raw JSON value of [primaryColor].
     *
     * Unlike [primaryColor], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _primaryColor(): JsonField<String> = body._primaryColor()

    /**
     * Returns the raw JSON value of [rivalTeams].
     *
     * Unlike [rivalTeams], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _rivalTeams(): JsonField<List<String>> = body._rivalTeams()

    /**
     * Returns the raw JSON value of [secondaryColor].
     *
     * Unlike [secondaryColor], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _secondaryColor(): JsonField<String> = body._secondaryColor()

    /**
     * Returns the raw JSON value of [stadiumLocation].
     *
     * Unlike [stadiumLocation], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _stadiumLocation(): JsonField<GeoLocation> = body._stadiumLocation()

    /**
     * Returns the raw JSON value of [website].
     *
     * Unlike [website], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _website(): JsonField<String> = body._website()

    /**
     * Returns the raw JSON value of [winPercentage].
     *
     * Unlike [winPercentage], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _winPercentage(): JsonField<Double> = body._winPercentage()

    fun _additionalBodyProperties(): Map<String, JsonValue> = body._additionalProperties()

    /** Additional headers to send with the request. */
    fun _additionalHeaders(): Headers = additionalHeaders

    /** Additional query param to send with the request. */
    fun _additionalQueryParams(): QueryParams = additionalQueryParams

    fun toBuilder() = Builder().from(this)

    companion object {

        /**
         * Returns a mutable builder for constructing an instance of [TeamCreateParams].
         *
         * The following fields are required:
         * ```kotlin
         * .cultureScore()
         * .foundedYear()
         * .league()
         * .name()
         * .stadium()
         * .values()
         * ```
         */
        fun builder() = Builder()
    }

    /** A builder for [TeamCreateParams]. */
    class Builder internal constructor() {

        private var body: Body.Builder = Body.builder()
        private var additionalHeaders: Headers.Builder = Headers.builder()
        private var additionalQueryParams: QueryParams.Builder = QueryParams.builder()

        internal fun from(teamCreateParams: TeamCreateParams) = apply {
            body = teamCreateParams.body.toBuilder()
            additionalHeaders = teamCreateParams.additionalHeaders.toBuilder()
            additionalQueryParams = teamCreateParams.additionalQueryParams.toBuilder()
        }

        /**
         * Sets the entire request body.
         *
         * This is generally only useful if you are already constructing the body separately.
         * Otherwise, it's more convenient to use the top-level setters instead:
         * - [cultureScore]
         * - [foundedYear]
         * - [league]
         * - [name]
         * - [stadium]
         * - etc.
         */
        fun body(body: Body) = apply { this.body = body.toBuilder() }

        /** Team culture/morale score (0-100) */
        fun cultureScore(cultureScore: Long) = apply { body.cultureScore(cultureScore) }

        /**
         * Sets [Builder.cultureScore] to an arbitrary JSON value.
         *
         * You should usually call [Builder.cultureScore] with a well-typed [Long] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun cultureScore(cultureScore: JsonField<Long>) = apply { body.cultureScore(cultureScore) }

        /** Year the club was founded */
        fun foundedYear(foundedYear: Long) = apply { body.foundedYear(foundedYear) }

        /**
         * Sets [Builder.foundedYear] to an arbitrary JSON value.
         *
         * You should usually call [Builder.foundedYear] with a well-typed [Long] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun foundedYear(foundedYear: JsonField<Long>) = apply { body.foundedYear(foundedYear) }

        /** Current league */
        fun league(league: League) = apply { body.league(league) }

        /**
         * Sets [Builder.league] to an arbitrary JSON value.
         *
         * You should usually call [Builder.league] with a well-typed [League] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun league(league: JsonField<League>) = apply { body.league(league) }

        /** Team name */
        fun name(name: String) = apply { body.name(name) }

        /**
         * Sets [Builder.name] to an arbitrary JSON value.
         *
         * You should usually call [Builder.name] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun name(name: JsonField<String>) = apply { body.name(name) }

        /** Home stadium name */
        fun stadium(stadium: String) = apply { body.stadium(stadium) }

        /**
         * Sets [Builder.stadium] to an arbitrary JSON value.
         *
         * You should usually call [Builder.stadium] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun stadium(stadium: JsonField<String>) = apply { body.stadium(stadium) }

        /** Team's core values */
        fun values(values: TeamValues) = apply { body.values(values) }

        /**
         * Sets [Builder.values] to an arbitrary JSON value.
         *
         * You should usually call [Builder.values] with a well-typed [TeamValues] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun values(values: JsonField<TeamValues>) = apply { body.values(values) }

        /** Annual budget in GBP */
        fun annualBudgetGbp(annualBudgetGbp: AnnualBudgetGbp?) = apply {
            body.annualBudgetGbp(annualBudgetGbp)
        }

        /**
         * Sets [Builder.annualBudgetGbp] to an arbitrary JSON value.
         *
         * You should usually call [Builder.annualBudgetGbp] with a well-typed [AnnualBudgetGbp]
         * value instead. This method is primarily for setting the field to an undocumented or not
         * yet supported value.
         */
        fun annualBudgetGbp(annualBudgetGbp: JsonField<AnnualBudgetGbp>) = apply {
            body.annualBudgetGbp(annualBudgetGbp)
        }

        /** Alias for calling [annualBudgetGbp] with `AnnualBudgetGbp.ofDouble(double)`. */
        fun annualBudgetGbp(double: Double) = apply { body.annualBudgetGbp(double) }

        /** Alias for calling [annualBudgetGbp] with `AnnualBudgetGbp.ofString(string)`. */
        fun annualBudgetGbp(string: String) = apply { body.annualBudgetGbp(string) }

        /** Average match attendance */
        fun averageAttendance(averageAttendance: Double?) = apply {
            body.averageAttendance(averageAttendance)
        }

        /**
         * Alias for [Builder.averageAttendance].
         *
         * This unboxed primitive overload exists for backwards compatibility.
         */
        fun averageAttendance(averageAttendance: Double) =
            averageAttendance(averageAttendance as Double?)

        /**
         * Sets [Builder.averageAttendance] to an arbitrary JSON value.
         *
         * You should usually call [Builder.averageAttendance] with a well-typed [Double] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun averageAttendance(averageAttendance: JsonField<Double>) = apply {
            body.averageAttendance(averageAttendance)
        }

        /** Team contact email */
        fun contactEmail(contactEmail: String?) = apply { body.contactEmail(contactEmail) }

        /**
         * Sets [Builder.contactEmail] to an arbitrary JSON value.
         *
         * You should usually call [Builder.contactEmail] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun contactEmail(contactEmail: JsonField<String>) = apply {
            body.contactEmail(contactEmail)
        }

        /** Whether the team is currently active */
        fun isActive(isActive: Boolean) = apply { body.isActive(isActive) }

        /**
         * Sets [Builder.isActive] to an arbitrary JSON value.
         *
         * You should usually call [Builder.isActive] with a well-typed [Boolean] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun isActive(isActive: JsonField<Boolean>) = apply { body.isActive(isActive) }

        /** Team nickname */
        fun nickname(nickname: String?) = apply { body.nickname(nickname) }

        /**
         * Sets [Builder.nickname] to an arbitrary JSON value.
         *
         * You should usually call [Builder.nickname] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun nickname(nickname: JsonField<String>) = apply { body.nickname(nickname) }

        /** Primary team color (hex) */
        fun primaryColor(primaryColor: String?) = apply { body.primaryColor(primaryColor) }

        /**
         * Sets [Builder.primaryColor] to an arbitrary JSON value.
         *
         * You should usually call [Builder.primaryColor] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun primaryColor(primaryColor: JsonField<String>) = apply {
            body.primaryColor(primaryColor)
        }

        /** List of rival team IDs */
        fun rivalTeams(rivalTeams: List<String>) = apply { body.rivalTeams(rivalTeams) }

        /**
         * Sets [Builder.rivalTeams] to an arbitrary JSON value.
         *
         * You should usually call [Builder.rivalTeams] with a well-typed `List<String>` value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun rivalTeams(rivalTeams: JsonField<List<String>>) = apply { body.rivalTeams(rivalTeams) }

        /**
         * Adds a single [String] to [rivalTeams].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addRivalTeam(rivalTeam: String) = apply { body.addRivalTeam(rivalTeam) }

        /** Secondary team color (hex) */
        fun secondaryColor(secondaryColor: String?) = apply { body.secondaryColor(secondaryColor) }

        /**
         * Sets [Builder.secondaryColor] to an arbitrary JSON value.
         *
         * You should usually call [Builder.secondaryColor] with a well-typed [String] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun secondaryColor(secondaryColor: JsonField<String>) = apply {
            body.secondaryColor(secondaryColor)
        }

        /** Geographic coordinates for a location. */
        fun stadiumLocation(stadiumLocation: GeoLocation?) = apply {
            body.stadiumLocation(stadiumLocation)
        }

        /**
         * Sets [Builder.stadiumLocation] to an arbitrary JSON value.
         *
         * You should usually call [Builder.stadiumLocation] with a well-typed [GeoLocation] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun stadiumLocation(stadiumLocation: JsonField<GeoLocation>) = apply {
            body.stadiumLocation(stadiumLocation)
        }

        /** Official team website */
        fun website(website: String?) = apply { body.website(website) }

        /**
         * Sets [Builder.website] to an arbitrary JSON value.
         *
         * You should usually call [Builder.website] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun website(website: JsonField<String>) = apply { body.website(website) }

        /** Season win percentage */
        fun winPercentage(winPercentage: Double?) = apply { body.winPercentage(winPercentage) }

        /**
         * Alias for [Builder.winPercentage].
         *
         * This unboxed primitive overload exists for backwards compatibility.
         */
        fun winPercentage(winPercentage: Double) = winPercentage(winPercentage as Double?)

        /**
         * Sets [Builder.winPercentage] to an arbitrary JSON value.
         *
         * You should usually call [Builder.winPercentage] with a well-typed [Double] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun winPercentage(winPercentage: JsonField<Double>) = apply {
            body.winPercentage(winPercentage)
        }

        fun additionalBodyProperties(additionalBodyProperties: Map<String, JsonValue>) = apply {
            body.additionalProperties(additionalBodyProperties)
        }

        fun putAdditionalBodyProperty(key: String, value: JsonValue) = apply {
            body.putAdditionalProperty(key, value)
        }

        fun putAllAdditionalBodyProperties(additionalBodyProperties: Map<String, JsonValue>) =
            apply {
                body.putAllAdditionalProperties(additionalBodyProperties)
            }

        fun removeAdditionalBodyProperty(key: String) = apply { body.removeAdditionalProperty(key) }

        fun removeAllAdditionalBodyProperties(keys: Set<String>) = apply {
            body.removeAllAdditionalProperties(keys)
        }

        fun additionalHeaders(additionalHeaders: Headers) = apply {
            this.additionalHeaders.clear()
            putAllAdditionalHeaders(additionalHeaders)
        }

        fun additionalHeaders(additionalHeaders: Map<String, Iterable<String>>) = apply {
            this.additionalHeaders.clear()
            putAllAdditionalHeaders(additionalHeaders)
        }

        fun putAdditionalHeader(name: String, value: String) = apply {
            additionalHeaders.put(name, value)
        }

        fun putAdditionalHeaders(name: String, values: Iterable<String>) = apply {
            additionalHeaders.put(name, values)
        }

        fun putAllAdditionalHeaders(additionalHeaders: Headers) = apply {
            this.additionalHeaders.putAll(additionalHeaders)
        }

        fun putAllAdditionalHeaders(additionalHeaders: Map<String, Iterable<String>>) = apply {
            this.additionalHeaders.putAll(additionalHeaders)
        }

        fun replaceAdditionalHeaders(name: String, value: String) = apply {
            additionalHeaders.replace(name, value)
        }

        fun replaceAdditionalHeaders(name: String, values: Iterable<String>) = apply {
            additionalHeaders.replace(name, values)
        }

        fun replaceAllAdditionalHeaders(additionalHeaders: Headers) = apply {
            this.additionalHeaders.replaceAll(additionalHeaders)
        }

        fun replaceAllAdditionalHeaders(additionalHeaders: Map<String, Iterable<String>>) = apply {
            this.additionalHeaders.replaceAll(additionalHeaders)
        }

        fun removeAdditionalHeaders(name: String) = apply { additionalHeaders.remove(name) }

        fun removeAllAdditionalHeaders(names: Set<String>) = apply {
            additionalHeaders.removeAll(names)
        }

        fun additionalQueryParams(additionalQueryParams: QueryParams) = apply {
            this.additionalQueryParams.clear()
            putAllAdditionalQueryParams(additionalQueryParams)
        }

        fun additionalQueryParams(additionalQueryParams: Map<String, Iterable<String>>) = apply {
            this.additionalQueryParams.clear()
            putAllAdditionalQueryParams(additionalQueryParams)
        }

        fun putAdditionalQueryParam(key: String, value: String) = apply {
            additionalQueryParams.put(key, value)
        }

        fun putAdditionalQueryParams(key: String, values: Iterable<String>) = apply {
            additionalQueryParams.put(key, values)
        }

        fun putAllAdditionalQueryParams(additionalQueryParams: QueryParams) = apply {
            this.additionalQueryParams.putAll(additionalQueryParams)
        }

        fun putAllAdditionalQueryParams(additionalQueryParams: Map<String, Iterable<String>>) =
            apply {
                this.additionalQueryParams.putAll(additionalQueryParams)
            }

        fun replaceAdditionalQueryParams(key: String, value: String) = apply {
            additionalQueryParams.replace(key, value)
        }

        fun replaceAdditionalQueryParams(key: String, values: Iterable<String>) = apply {
            additionalQueryParams.replace(key, values)
        }

        fun replaceAllAdditionalQueryParams(additionalQueryParams: QueryParams) = apply {
            this.additionalQueryParams.replaceAll(additionalQueryParams)
        }

        fun replaceAllAdditionalQueryParams(additionalQueryParams: Map<String, Iterable<String>>) =
            apply {
                this.additionalQueryParams.replaceAll(additionalQueryParams)
            }

        fun removeAdditionalQueryParams(key: String) = apply { additionalQueryParams.remove(key) }

        fun removeAllAdditionalQueryParams(keys: Set<String>) = apply {
            additionalQueryParams.removeAll(keys)
        }

        /**
         * Returns an immutable instance of [TeamCreateParams].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```kotlin
         * .cultureScore()
         * .foundedYear()
         * .league()
         * .name()
         * .stadium()
         * .values()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): TeamCreateParams =
            TeamCreateParams(body.build(), additionalHeaders.build(), additionalQueryParams.build())
    }

    fun _body(): Body = body

    override fun _headers(): Headers = additionalHeaders

    override fun _queryParams(): QueryParams = additionalQueryParams

    /** Model for creating a new team. */
    class Body
    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
    private constructor(
        private val cultureScore: JsonField<Long>,
        private val foundedYear: JsonField<Long>,
        private val league: JsonField<League>,
        private val name: JsonField<String>,
        private val stadium: JsonField<String>,
        private val values: JsonField<TeamValues>,
        private val annualBudgetGbp: JsonField<AnnualBudgetGbp>,
        private val averageAttendance: JsonField<Double>,
        private val contactEmail: JsonField<String>,
        private val isActive: JsonField<Boolean>,
        private val nickname: JsonField<String>,
        private val primaryColor: JsonField<String>,
        private val rivalTeams: JsonField<List<String>>,
        private val secondaryColor: JsonField<String>,
        private val stadiumLocation: JsonField<GeoLocation>,
        private val website: JsonField<String>,
        private val winPercentage: JsonField<Double>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("culture_score")
            @ExcludeMissing
            cultureScore: JsonField<Long> = JsonMissing.of(),
            @JsonProperty("founded_year")
            @ExcludeMissing
            foundedYear: JsonField<Long> = JsonMissing.of(),
            @JsonProperty("league") @ExcludeMissing league: JsonField<League> = JsonMissing.of(),
            @JsonProperty("name") @ExcludeMissing name: JsonField<String> = JsonMissing.of(),
            @JsonProperty("stadium") @ExcludeMissing stadium: JsonField<String> = JsonMissing.of(),
            @JsonProperty("values")
            @ExcludeMissing
            values: JsonField<TeamValues> = JsonMissing.of(),
            @JsonProperty("annual_budget_gbp")
            @ExcludeMissing
            annualBudgetGbp: JsonField<AnnualBudgetGbp> = JsonMissing.of(),
            @JsonProperty("average_attendance")
            @ExcludeMissing
            averageAttendance: JsonField<Double> = JsonMissing.of(),
            @JsonProperty("contact_email")
            @ExcludeMissing
            contactEmail: JsonField<String> = JsonMissing.of(),
            @JsonProperty("is_active")
            @ExcludeMissing
            isActive: JsonField<Boolean> = JsonMissing.of(),
            @JsonProperty("nickname")
            @ExcludeMissing
            nickname: JsonField<String> = JsonMissing.of(),
            @JsonProperty("primary_color")
            @ExcludeMissing
            primaryColor: JsonField<String> = JsonMissing.of(),
            @JsonProperty("rival_teams")
            @ExcludeMissing
            rivalTeams: JsonField<List<String>> = JsonMissing.of(),
            @JsonProperty("secondary_color")
            @ExcludeMissing
            secondaryColor: JsonField<String> = JsonMissing.of(),
            @JsonProperty("stadium_location")
            @ExcludeMissing
            stadiumLocation: JsonField<GeoLocation> = JsonMissing.of(),
            @JsonProperty("website") @ExcludeMissing website: JsonField<String> = JsonMissing.of(),
            @JsonProperty("win_percentage")
            @ExcludeMissing
            winPercentage: JsonField<Double> = JsonMissing.of(),
        ) : this(
            cultureScore,
            foundedYear,
            league,
            name,
            stadium,
            values,
            annualBudgetGbp,
            averageAttendance,
            contactEmail,
            isActive,
            nickname,
            primaryColor,
            rivalTeams,
            secondaryColor,
            stadiumLocation,
            website,
            winPercentage,
            mutableMapOf(),
        )

        /**
         * Team culture/morale score (0-100)
         *
         * @throws BelieveInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun cultureScore(): Long = cultureScore.getRequired("culture_score")

        /**
         * Year the club was founded
         *
         * @throws BelieveInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun foundedYear(): Long = foundedYear.getRequired("founded_year")

        /**
         * Current league
         *
         * @throws BelieveInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun league(): League = league.getRequired("league")

        /**
         * Team name
         *
         * @throws BelieveInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun name(): String = name.getRequired("name")

        /**
         * Home stadium name
         *
         * @throws BelieveInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun stadium(): String = stadium.getRequired("stadium")

        /**
         * Team's core values
         *
         * @throws BelieveInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun values(): TeamValues = values.getRequired("values")

        /**
         * Annual budget in GBP
         *
         * @throws BelieveInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun annualBudgetGbp(): AnnualBudgetGbp? = annualBudgetGbp.getNullable("annual_budget_gbp")

        /**
         * Average match attendance
         *
         * @throws BelieveInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun averageAttendance(): Double? = averageAttendance.getNullable("average_attendance")

        /**
         * Team contact email
         *
         * @throws BelieveInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun contactEmail(): String? = contactEmail.getNullable("contact_email")

        /**
         * Whether the team is currently active
         *
         * @throws BelieveInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun isActive(): Boolean? = isActive.getNullable("is_active")

        /**
         * Team nickname
         *
         * @throws BelieveInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun nickname(): String? = nickname.getNullable("nickname")

        /**
         * Primary team color (hex)
         *
         * @throws BelieveInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun primaryColor(): String? = primaryColor.getNullable("primary_color")

        /**
         * List of rival team IDs
         *
         * @throws BelieveInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun rivalTeams(): List<String>? = rivalTeams.getNullable("rival_teams")

        /**
         * Secondary team color (hex)
         *
         * @throws BelieveInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun secondaryColor(): String? = secondaryColor.getNullable("secondary_color")

        /**
         * Geographic coordinates for a location.
         *
         * @throws BelieveInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun stadiumLocation(): GeoLocation? = stadiumLocation.getNullable("stadium_location")

        /**
         * Official team website
         *
         * @throws BelieveInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun website(): String? = website.getNullable("website")

        /**
         * Season win percentage
         *
         * @throws BelieveInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun winPercentage(): Double? = winPercentage.getNullable("win_percentage")

        /**
         * Returns the raw JSON value of [cultureScore].
         *
         * Unlike [cultureScore], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("culture_score")
        @ExcludeMissing
        fun _cultureScore(): JsonField<Long> = cultureScore

        /**
         * Returns the raw JSON value of [foundedYear].
         *
         * Unlike [foundedYear], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("founded_year")
        @ExcludeMissing
        fun _foundedYear(): JsonField<Long> = foundedYear

        /**
         * Returns the raw JSON value of [league].
         *
         * Unlike [league], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("league") @ExcludeMissing fun _league(): JsonField<League> = league

        /**
         * Returns the raw JSON value of [name].
         *
         * Unlike [name], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("name") @ExcludeMissing fun _name(): JsonField<String> = name

        /**
         * Returns the raw JSON value of [stadium].
         *
         * Unlike [stadium], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("stadium") @ExcludeMissing fun _stadium(): JsonField<String> = stadium

        /**
         * Returns the raw JSON value of [values].
         *
         * Unlike [values], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("values") @ExcludeMissing fun _values(): JsonField<TeamValues> = values

        /**
         * Returns the raw JSON value of [annualBudgetGbp].
         *
         * Unlike [annualBudgetGbp], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("annual_budget_gbp")
        @ExcludeMissing
        fun _annualBudgetGbp(): JsonField<AnnualBudgetGbp> = annualBudgetGbp

        /**
         * Returns the raw JSON value of [averageAttendance].
         *
         * Unlike [averageAttendance], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("average_attendance")
        @ExcludeMissing
        fun _averageAttendance(): JsonField<Double> = averageAttendance

        /**
         * Returns the raw JSON value of [contactEmail].
         *
         * Unlike [contactEmail], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("contact_email")
        @ExcludeMissing
        fun _contactEmail(): JsonField<String> = contactEmail

        /**
         * Returns the raw JSON value of [isActive].
         *
         * Unlike [isActive], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("is_active") @ExcludeMissing fun _isActive(): JsonField<Boolean> = isActive

        /**
         * Returns the raw JSON value of [nickname].
         *
         * Unlike [nickname], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("nickname") @ExcludeMissing fun _nickname(): JsonField<String> = nickname

        /**
         * Returns the raw JSON value of [primaryColor].
         *
         * Unlike [primaryColor], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("primary_color")
        @ExcludeMissing
        fun _primaryColor(): JsonField<String> = primaryColor

        /**
         * Returns the raw JSON value of [rivalTeams].
         *
         * Unlike [rivalTeams], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("rival_teams")
        @ExcludeMissing
        fun _rivalTeams(): JsonField<List<String>> = rivalTeams

        /**
         * Returns the raw JSON value of [secondaryColor].
         *
         * Unlike [secondaryColor], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("secondary_color")
        @ExcludeMissing
        fun _secondaryColor(): JsonField<String> = secondaryColor

        /**
         * Returns the raw JSON value of [stadiumLocation].
         *
         * Unlike [stadiumLocation], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("stadium_location")
        @ExcludeMissing
        fun _stadiumLocation(): JsonField<GeoLocation> = stadiumLocation

        /**
         * Returns the raw JSON value of [website].
         *
         * Unlike [website], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("website") @ExcludeMissing fun _website(): JsonField<String> = website

        /**
         * Returns the raw JSON value of [winPercentage].
         *
         * Unlike [winPercentage], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("win_percentage")
        @ExcludeMissing
        fun _winPercentage(): JsonField<Double> = winPercentage

        @JsonAnySetter
        private fun putAdditionalProperty(key: String, value: JsonValue) {
            additionalProperties.put(key, value)
        }

        @JsonAnyGetter
        @ExcludeMissing
        fun _additionalProperties(): Map<String, JsonValue> =
            Collections.unmodifiableMap(additionalProperties)

        fun toBuilder() = Builder().from(this)

        companion object {

            /**
             * Returns a mutable builder for constructing an instance of [Body].
             *
             * The following fields are required:
             * ```kotlin
             * .cultureScore()
             * .foundedYear()
             * .league()
             * .name()
             * .stadium()
             * .values()
             * ```
             */
            fun builder() = Builder()
        }

        /** A builder for [Body]. */
        class Builder internal constructor() {

            private var cultureScore: JsonField<Long>? = null
            private var foundedYear: JsonField<Long>? = null
            private var league: JsonField<League>? = null
            private var name: JsonField<String>? = null
            private var stadium: JsonField<String>? = null
            private var values: JsonField<TeamValues>? = null
            private var annualBudgetGbp: JsonField<AnnualBudgetGbp> = JsonMissing.of()
            private var averageAttendance: JsonField<Double> = JsonMissing.of()
            private var contactEmail: JsonField<String> = JsonMissing.of()
            private var isActive: JsonField<Boolean> = JsonMissing.of()
            private var nickname: JsonField<String> = JsonMissing.of()
            private var primaryColor: JsonField<String> = JsonMissing.of()
            private var rivalTeams: JsonField<MutableList<String>>? = null
            private var secondaryColor: JsonField<String> = JsonMissing.of()
            private var stadiumLocation: JsonField<GeoLocation> = JsonMissing.of()
            private var website: JsonField<String> = JsonMissing.of()
            private var winPercentage: JsonField<Double> = JsonMissing.of()
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            internal fun from(body: Body) = apply {
                cultureScore = body.cultureScore
                foundedYear = body.foundedYear
                league = body.league
                name = body.name
                stadium = body.stadium
                values = body.values
                annualBudgetGbp = body.annualBudgetGbp
                averageAttendance = body.averageAttendance
                contactEmail = body.contactEmail
                isActive = body.isActive
                nickname = body.nickname
                primaryColor = body.primaryColor
                rivalTeams = body.rivalTeams.map { it.toMutableList() }
                secondaryColor = body.secondaryColor
                stadiumLocation = body.stadiumLocation
                website = body.website
                winPercentage = body.winPercentage
                additionalProperties = body.additionalProperties.toMutableMap()
            }

            /** Team culture/morale score (0-100) */
            fun cultureScore(cultureScore: Long) = cultureScore(JsonField.of(cultureScore))

            /**
             * Sets [Builder.cultureScore] to an arbitrary JSON value.
             *
             * You should usually call [Builder.cultureScore] with a well-typed [Long] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun cultureScore(cultureScore: JsonField<Long>) = apply {
                this.cultureScore = cultureScore
            }

            /** Year the club was founded */
            fun foundedYear(foundedYear: Long) = foundedYear(JsonField.of(foundedYear))

            /**
             * Sets [Builder.foundedYear] to an arbitrary JSON value.
             *
             * You should usually call [Builder.foundedYear] with a well-typed [Long] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun foundedYear(foundedYear: JsonField<Long>) = apply { this.foundedYear = foundedYear }

            /** Current league */
            fun league(league: League) = league(JsonField.of(league))

            /**
             * Sets [Builder.league] to an arbitrary JSON value.
             *
             * You should usually call [Builder.league] with a well-typed [League] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun league(league: JsonField<League>) = apply { this.league = league }

            /** Team name */
            fun name(name: String) = name(JsonField.of(name))

            /**
             * Sets [Builder.name] to an arbitrary JSON value.
             *
             * You should usually call [Builder.name] with a well-typed [String] value instead. This
             * method is primarily for setting the field to an undocumented or not yet supported
             * value.
             */
            fun name(name: JsonField<String>) = apply { this.name = name }

            /** Home stadium name */
            fun stadium(stadium: String) = stadium(JsonField.of(stadium))

            /**
             * Sets [Builder.stadium] to an arbitrary JSON value.
             *
             * You should usually call [Builder.stadium] with a well-typed [String] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun stadium(stadium: JsonField<String>) = apply { this.stadium = stadium }

            /** Team's core values */
            fun values(values: TeamValues) = values(JsonField.of(values))

            /**
             * Sets [Builder.values] to an arbitrary JSON value.
             *
             * You should usually call [Builder.values] with a well-typed [TeamValues] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun values(values: JsonField<TeamValues>) = apply { this.values = values }

            /** Annual budget in GBP */
            fun annualBudgetGbp(annualBudgetGbp: AnnualBudgetGbp?) =
                annualBudgetGbp(JsonField.ofNullable(annualBudgetGbp))

            /**
             * Sets [Builder.annualBudgetGbp] to an arbitrary JSON value.
             *
             * You should usually call [Builder.annualBudgetGbp] with a well-typed [AnnualBudgetGbp]
             * value instead. This method is primarily for setting the field to an undocumented or
             * not yet supported value.
             */
            fun annualBudgetGbp(annualBudgetGbp: JsonField<AnnualBudgetGbp>) = apply {
                this.annualBudgetGbp = annualBudgetGbp
            }

            /** Alias for calling [annualBudgetGbp] with `AnnualBudgetGbp.ofDouble(double)`. */
            fun annualBudgetGbp(double: Double) = annualBudgetGbp(AnnualBudgetGbp.ofDouble(double))

            /** Alias for calling [annualBudgetGbp] with `AnnualBudgetGbp.ofString(string)`. */
            fun annualBudgetGbp(string: String) = annualBudgetGbp(AnnualBudgetGbp.ofString(string))

            /** Average match attendance */
            fun averageAttendance(averageAttendance: Double?) =
                averageAttendance(JsonField.ofNullable(averageAttendance))

            /**
             * Alias for [Builder.averageAttendance].
             *
             * This unboxed primitive overload exists for backwards compatibility.
             */
            fun averageAttendance(averageAttendance: Double) =
                averageAttendance(averageAttendance as Double?)

            /**
             * Sets [Builder.averageAttendance] to an arbitrary JSON value.
             *
             * You should usually call [Builder.averageAttendance] with a well-typed [Double] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun averageAttendance(averageAttendance: JsonField<Double>) = apply {
                this.averageAttendance = averageAttendance
            }

            /** Team contact email */
            fun contactEmail(contactEmail: String?) =
                contactEmail(JsonField.ofNullable(contactEmail))

            /**
             * Sets [Builder.contactEmail] to an arbitrary JSON value.
             *
             * You should usually call [Builder.contactEmail] with a well-typed [String] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun contactEmail(contactEmail: JsonField<String>) = apply {
                this.contactEmail = contactEmail
            }

            /** Whether the team is currently active */
            fun isActive(isActive: Boolean) = isActive(JsonField.of(isActive))

            /**
             * Sets [Builder.isActive] to an arbitrary JSON value.
             *
             * You should usually call [Builder.isActive] with a well-typed [Boolean] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun isActive(isActive: JsonField<Boolean>) = apply { this.isActive = isActive }

            /** Team nickname */
            fun nickname(nickname: String?) = nickname(JsonField.ofNullable(nickname))

            /**
             * Sets [Builder.nickname] to an arbitrary JSON value.
             *
             * You should usually call [Builder.nickname] with a well-typed [String] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun nickname(nickname: JsonField<String>) = apply { this.nickname = nickname }

            /** Primary team color (hex) */
            fun primaryColor(primaryColor: String?) =
                primaryColor(JsonField.ofNullable(primaryColor))

            /**
             * Sets [Builder.primaryColor] to an arbitrary JSON value.
             *
             * You should usually call [Builder.primaryColor] with a well-typed [String] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun primaryColor(primaryColor: JsonField<String>) = apply {
                this.primaryColor = primaryColor
            }

            /** List of rival team IDs */
            fun rivalTeams(rivalTeams: List<String>) = rivalTeams(JsonField.of(rivalTeams))

            /**
             * Sets [Builder.rivalTeams] to an arbitrary JSON value.
             *
             * You should usually call [Builder.rivalTeams] with a well-typed `List<String>` value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun rivalTeams(rivalTeams: JsonField<List<String>>) = apply {
                this.rivalTeams = rivalTeams.map { it.toMutableList() }
            }

            /**
             * Adds a single [String] to [rivalTeams].
             *
             * @throws IllegalStateException if the field was previously set to a non-list.
             */
            fun addRivalTeam(rivalTeam: String) = apply {
                rivalTeams =
                    (rivalTeams ?: JsonField.of(mutableListOf())).also {
                        checkKnown("rivalTeams", it).add(rivalTeam)
                    }
            }

            /** Secondary team color (hex) */
            fun secondaryColor(secondaryColor: String?) =
                secondaryColor(JsonField.ofNullable(secondaryColor))

            /**
             * Sets [Builder.secondaryColor] to an arbitrary JSON value.
             *
             * You should usually call [Builder.secondaryColor] with a well-typed [String] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun secondaryColor(secondaryColor: JsonField<String>) = apply {
                this.secondaryColor = secondaryColor
            }

            /** Geographic coordinates for a location. */
            fun stadiumLocation(stadiumLocation: GeoLocation?) =
                stadiumLocation(JsonField.ofNullable(stadiumLocation))

            /**
             * Sets [Builder.stadiumLocation] to an arbitrary JSON value.
             *
             * You should usually call [Builder.stadiumLocation] with a well-typed [GeoLocation]
             * value instead. This method is primarily for setting the field to an undocumented or
             * not yet supported value.
             */
            fun stadiumLocation(stadiumLocation: JsonField<GeoLocation>) = apply {
                this.stadiumLocation = stadiumLocation
            }

            /** Official team website */
            fun website(website: String?) = website(JsonField.ofNullable(website))

            /**
             * Sets [Builder.website] to an arbitrary JSON value.
             *
             * You should usually call [Builder.website] with a well-typed [String] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun website(website: JsonField<String>) = apply { this.website = website }

            /** Season win percentage */
            fun winPercentage(winPercentage: Double?) =
                winPercentage(JsonField.ofNullable(winPercentage))

            /**
             * Alias for [Builder.winPercentage].
             *
             * This unboxed primitive overload exists for backwards compatibility.
             */
            fun winPercentage(winPercentage: Double) = winPercentage(winPercentage as Double?)

            /**
             * Sets [Builder.winPercentage] to an arbitrary JSON value.
             *
             * You should usually call [Builder.winPercentage] with a well-typed [Double] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun winPercentage(winPercentage: JsonField<Double>) = apply {
                this.winPercentage = winPercentage
            }

            fun additionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
                this.additionalProperties.clear()
                putAllAdditionalProperties(additionalProperties)
            }

            fun putAdditionalProperty(key: String, value: JsonValue) = apply {
                additionalProperties.put(key, value)
            }

            fun putAllAdditionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
                this.additionalProperties.putAll(additionalProperties)
            }

            fun removeAdditionalProperty(key: String) = apply { additionalProperties.remove(key) }

            fun removeAllAdditionalProperties(keys: Set<String>) = apply {
                keys.forEach(::removeAdditionalProperty)
            }

            /**
             * Returns an immutable instance of [Body].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             *
             * The following fields are required:
             * ```kotlin
             * .cultureScore()
             * .foundedYear()
             * .league()
             * .name()
             * .stadium()
             * .values()
             * ```
             *
             * @throws IllegalStateException if any required field is unset.
             */
            fun build(): Body =
                Body(
                    checkRequired("cultureScore", cultureScore),
                    checkRequired("foundedYear", foundedYear),
                    checkRequired("league", league),
                    checkRequired("name", name),
                    checkRequired("stadium", stadium),
                    checkRequired("values", values),
                    annualBudgetGbp,
                    averageAttendance,
                    contactEmail,
                    isActive,
                    nickname,
                    primaryColor,
                    (rivalTeams ?: JsonMissing.of()).map { it.toImmutable() },
                    secondaryColor,
                    stadiumLocation,
                    website,
                    winPercentage,
                    additionalProperties.toMutableMap(),
                )
        }

        private var validated: Boolean = false

        /**
         * Validates that the types of all values in this object match their expected types
         * recursively.
         *
         * This method is _not_ forwards compatible with new types from the API for existing fields.
         *
         * @throws BelieveInvalidDataException if any value type in this object doesn't match its
         *   expected type.
         */
        fun validate(): Body = apply {
            if (validated) {
                return@apply
            }

            cultureScore()
            foundedYear()
            league().validate()
            name()
            stadium()
            values().validate()
            annualBudgetGbp()?.validate()
            averageAttendance()
            contactEmail()
            isActive()
            nickname()
            primaryColor()
            rivalTeams()
            secondaryColor()
            stadiumLocation()?.validate()
            website()
            winPercentage()
            validated = true
        }

        fun isValid(): Boolean =
            try {
                validate()
                true
            } catch (e: BelieveInvalidDataException) {
                false
            }

        /**
         * Returns a score indicating how many valid values are contained in this object
         * recursively.
         *
         * Used for best match union deserialization.
         */
        internal fun validity(): Int =
            (if (cultureScore.asKnown() == null) 0 else 1) +
                (if (foundedYear.asKnown() == null) 0 else 1) +
                (league.asKnown()?.validity() ?: 0) +
                (if (name.asKnown() == null) 0 else 1) +
                (if (stadium.asKnown() == null) 0 else 1) +
                (values.asKnown()?.validity() ?: 0) +
                (annualBudgetGbp.asKnown()?.validity() ?: 0) +
                (if (averageAttendance.asKnown() == null) 0 else 1) +
                (if (contactEmail.asKnown() == null) 0 else 1) +
                (if (isActive.asKnown() == null) 0 else 1) +
                (if (nickname.asKnown() == null) 0 else 1) +
                (if (primaryColor.asKnown() == null) 0 else 1) +
                (rivalTeams.asKnown()?.size ?: 0) +
                (if (secondaryColor.asKnown() == null) 0 else 1) +
                (stadiumLocation.asKnown()?.validity() ?: 0) +
                (if (website.asKnown() == null) 0 else 1) +
                (if (winPercentage.asKnown() == null) 0 else 1)

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is Body &&
                cultureScore == other.cultureScore &&
                foundedYear == other.foundedYear &&
                league == other.league &&
                name == other.name &&
                stadium == other.stadium &&
                values == other.values &&
                annualBudgetGbp == other.annualBudgetGbp &&
                averageAttendance == other.averageAttendance &&
                contactEmail == other.contactEmail &&
                isActive == other.isActive &&
                nickname == other.nickname &&
                primaryColor == other.primaryColor &&
                rivalTeams == other.rivalTeams &&
                secondaryColor == other.secondaryColor &&
                stadiumLocation == other.stadiumLocation &&
                website == other.website &&
                winPercentage == other.winPercentage &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy {
            Objects.hash(
                cultureScore,
                foundedYear,
                league,
                name,
                stadium,
                values,
                annualBudgetGbp,
                averageAttendance,
                contactEmail,
                isActive,
                nickname,
                primaryColor,
                rivalTeams,
                secondaryColor,
                stadiumLocation,
                website,
                winPercentage,
                additionalProperties,
            )
        }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "Body{cultureScore=$cultureScore, foundedYear=$foundedYear, league=$league, name=$name, stadium=$stadium, values=$values, annualBudgetGbp=$annualBudgetGbp, averageAttendance=$averageAttendance, contactEmail=$contactEmail, isActive=$isActive, nickname=$nickname, primaryColor=$primaryColor, rivalTeams=$rivalTeams, secondaryColor=$secondaryColor, stadiumLocation=$stadiumLocation, website=$website, winPercentage=$winPercentage, additionalProperties=$additionalProperties}"
    }

    /** Annual budget in GBP */
    @JsonDeserialize(using = AnnualBudgetGbp.Deserializer::class)
    @JsonSerialize(using = AnnualBudgetGbp.Serializer::class)
    class AnnualBudgetGbp
    private constructor(
        private val double: Double? = null,
        private val string: String? = null,
        private val _json: JsonValue? = null,
    ) {

        fun double(): Double? = double

        fun string(): String? = string

        fun isDouble(): Boolean = double != null

        fun isString(): Boolean = string != null

        fun asDouble(): Double = double.getOrThrow("double")

        fun asString(): String = string.getOrThrow("string")

        fun _json(): JsonValue? = _json

        /**
         * Maps this instance's current variant to a value of type [T] using the given [visitor].
         *
         * Note that this method is _not_ forwards compatible with new variants from the API, unless
         * [visitor] overrides [Visitor.unknown]. To handle variants not known to this version of
         * the SDK gracefully, consider overriding [Visitor.unknown]:
         * ```kotlin
         * import dev.cjav.believe.core.JsonValue
         *
         * val result: String? = annualBudgetGbp.accept(object : AnnualBudgetGbp.Visitor<String?> {
         *     override fun visitDouble(double: Double): String? = double.toString()
         *
         *     // ...
         *
         *     override fun unknown(json: JsonValue?): String? {
         *         // Or inspect the `json`.
         *         return null
         *     }
         * })
         * ```
         *
         * @throws BelieveInvalidDataException if [Visitor.unknown] is not overridden in [visitor]
         *   and the current variant is unknown.
         */
        fun <T> accept(visitor: Visitor<T>): T =
            when {
                double != null -> visitor.visitDouble(double)
                string != null -> visitor.visitString(string)
                else -> visitor.unknown(_json)
            }

        private var validated: Boolean = false

        /**
         * Validates that the types of all values in this object match their expected types
         * recursively.
         *
         * This method is _not_ forwards compatible with new types from the API for existing fields.
         *
         * @throws BelieveInvalidDataException if any value type in this object doesn't match its
         *   expected type.
         */
        fun validate(): AnnualBudgetGbp = apply {
            if (validated) {
                return@apply
            }

            accept(
                object : Visitor<Unit> {
                    override fun visitDouble(double: Double) {}

                    override fun visitString(string: String) {}
                }
            )
            validated = true
        }

        fun isValid(): Boolean =
            try {
                validate()
                true
            } catch (e: BelieveInvalidDataException) {
                false
            }

        /**
         * Returns a score indicating how many valid values are contained in this object
         * recursively.
         *
         * Used for best match union deserialization.
         */
        internal fun validity(): Int =
            accept(
                object : Visitor<Int> {
                    override fun visitDouble(double: Double) = 1

                    override fun visitString(string: String) = 1

                    override fun unknown(json: JsonValue?) = 0
                }
            )

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is AnnualBudgetGbp && double == other.double && string == other.string
        }

        override fun hashCode(): Int = Objects.hash(double, string)

        override fun toString(): String =
            when {
                double != null -> "AnnualBudgetGbp{double=$double}"
                string != null -> "AnnualBudgetGbp{string=$string}"
                _json != null -> "AnnualBudgetGbp{_unknown=$_json}"
                else -> throw IllegalStateException("Invalid AnnualBudgetGbp")
            }

        companion object {

            fun ofDouble(double: Double) = AnnualBudgetGbp(double = double)

            fun ofString(string: String) = AnnualBudgetGbp(string = string)
        }

        /**
         * An interface that defines how to map each variant of [AnnualBudgetGbp] to a value of type
         * [T].
         */
        interface Visitor<out T> {

            fun visitDouble(double: Double): T

            fun visitString(string: String): T

            /**
             * Maps an unknown variant of [AnnualBudgetGbp] to a value of type [T].
             *
             * An instance of [AnnualBudgetGbp] can contain an unknown variant if it was
             * deserialized from data that doesn't match any known variant. For example, if the SDK
             * is on an older version than the API, then the API may respond with new variants that
             * the SDK is unaware of.
             *
             * @throws BelieveInvalidDataException in the default implementation.
             */
            fun unknown(json: JsonValue?): T {
                throw BelieveInvalidDataException("Unknown AnnualBudgetGbp: $json")
            }
        }

        internal class Deserializer : BaseDeserializer<AnnualBudgetGbp>(AnnualBudgetGbp::class) {

            override fun ObjectCodec.deserialize(node: JsonNode): AnnualBudgetGbp {
                val json = JsonValue.fromJsonNode(node)

                val bestMatches =
                    sequenceOf(
                            tryDeserialize(node, jacksonTypeRef<String>())?.let {
                                AnnualBudgetGbp(string = it, _json = json)
                            },
                            tryDeserialize(node, jacksonTypeRef<Double>())?.let {
                                AnnualBudgetGbp(double = it, _json = json)
                            },
                        )
                        .filterNotNull()
                        .allMaxBy { it.validity() }
                        .toList()
                return when (bestMatches.size) {
                    // This can happen if what we're deserializing is completely incompatible with
                    // all the possible variants (e.g. deserializing from boolean).
                    0 -> AnnualBudgetGbp(_json = json)
                    1 -> bestMatches.single()
                    // If there's more than one match with the highest validity, then use the first
                    // completely valid match, or simply the first match if none are completely
                    // valid.
                    else -> bestMatches.firstOrNull { it.isValid() } ?: bestMatches.first()
                }
            }
        }

        internal class Serializer : BaseSerializer<AnnualBudgetGbp>(AnnualBudgetGbp::class) {

            override fun serialize(
                value: AnnualBudgetGbp,
                generator: JsonGenerator,
                provider: SerializerProvider,
            ) {
                when {
                    value.double != null -> generator.writeObject(value.double)
                    value.string != null -> generator.writeObject(value.string)
                    value._json != null -> generator.writeObject(value._json)
                    else -> throw IllegalStateException("Invalid AnnualBudgetGbp")
                }
            }
        }
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is TeamCreateParams &&
            body == other.body &&
            additionalHeaders == other.additionalHeaders &&
            additionalQueryParams == other.additionalQueryParams
    }

    override fun hashCode(): Int = Objects.hash(body, additionalHeaders, additionalQueryParams)

    override fun toString() =
        "TeamCreateParams{body=$body, additionalHeaders=$additionalHeaders, additionalQueryParams=$additionalQueryParams}"
}
