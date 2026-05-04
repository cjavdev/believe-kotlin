// File generated from our OpenAPI spec by Stainless.

package dev.cjav.believe.models.webhooks

import com.fasterxml.jackson.core.JsonGenerator
import com.fasterxml.jackson.core.ObjectCodec
import com.fasterxml.jackson.databind.JsonNode
import com.fasterxml.jackson.databind.SerializerProvider
import com.fasterxml.jackson.databind.annotation.JsonDeserialize
import com.fasterxml.jackson.databind.annotation.JsonSerialize
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import dev.cjav.believe.core.BaseDeserializer
import dev.cjav.believe.core.BaseSerializer
import dev.cjav.believe.core.JsonValue
import dev.cjav.believe.core.allMaxBy
import dev.cjav.believe.core.getOrThrow
import dev.cjav.believe.errors.BelieveInvalidDataException
import java.util.Objects

/** Webhook event sent when a match completes. */
@JsonDeserialize(using = UnwrapWebhookEvent.Deserializer::class)
@JsonSerialize(using = UnwrapWebhookEvent.Serializer::class)
class UnwrapWebhookEvent
private constructor(
    private val matchCompleted: MatchCompletedWebhookEvent? = null,
    private val teamMemberTransferred: TeamMemberTransferredWebhookEvent? = null,
    private val _json: JsonValue? = null,
) {

    /** Webhook event sent when a match completes. */
    fun matchCompleted(): MatchCompletedWebhookEvent? = matchCompleted

    /** Webhook event sent when a team member (player, coach, staff) transfers between teams. */
    fun teamMemberTransferred(): TeamMemberTransferredWebhookEvent? = teamMemberTransferred

    fun isMatchCompleted(): Boolean = matchCompleted != null

    fun isTeamMemberTransferred(): Boolean = teamMemberTransferred != null

    /** Webhook event sent when a match completes. */
    fun asMatchCompleted(): MatchCompletedWebhookEvent = matchCompleted.getOrThrow("matchCompleted")

    /** Webhook event sent when a team member (player, coach, staff) transfers between teams. */
    fun asTeamMemberTransferred(): TeamMemberTransferredWebhookEvent =
        teamMemberTransferred.getOrThrow("teamMemberTransferred")

    fun _json(): JsonValue? = _json

    /**
     * Maps this instance's current variant to a value of type [T] using the given [visitor].
     *
     * Note that this method is _not_ forwards compatible with new variants from the API, unless
     * [visitor] overrides [Visitor.unknown]. To handle variants not known to this version of the
     * SDK gracefully, consider overriding [Visitor.unknown]:
     * ```kotlin
     * import dev.cjav.believe.core.JsonValue
     *
     * val result: String? = unwrapWebhookEvent.accept(object : UnwrapWebhookEvent.Visitor<String?> {
     *     override fun visitMatchCompleted(matchCompleted: MatchCompletedWebhookEvent): String? = matchCompleted.toString()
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
     * @throws BelieveInvalidDataException if [Visitor.unknown] is not overridden in [visitor] and
     *   the current variant is unknown.
     */
    fun <T> accept(visitor: Visitor<T>): T =
        when {
            matchCompleted != null -> visitor.visitMatchCompleted(matchCompleted)
            teamMemberTransferred != null ->
                visitor.visitTeamMemberTransferred(teamMemberTransferred)
            else -> visitor.unknown(_json)
        }

    private var validated: Boolean = false

    /**
     * Validates that the types of all values in this object match their expected types recursively.
     *
     * This method is _not_ forwards compatible with new types from the API for existing fields.
     *
     * @throws BelieveInvalidDataException if any value type in this object doesn't match its
     *   expected type.
     */
    fun validate(): UnwrapWebhookEvent = apply {
        if (validated) {
            return@apply
        }

        accept(
            object : Visitor<Unit> {
                override fun visitMatchCompleted(matchCompleted: MatchCompletedWebhookEvent) {
                    matchCompleted.validate()
                }

                override fun visitTeamMemberTransferred(
                    teamMemberTransferred: TeamMemberTransferredWebhookEvent
                ) {
                    teamMemberTransferred.validate()
                }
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
     * Returns a score indicating how many valid values are contained in this object recursively.
     *
     * Used for best match union deserialization.
     */
    internal fun validity(): Int =
        accept(
            object : Visitor<Int> {
                override fun visitMatchCompleted(matchCompleted: MatchCompletedWebhookEvent) =
                    matchCompleted.validity()

                override fun visitTeamMemberTransferred(
                    teamMemberTransferred: TeamMemberTransferredWebhookEvent
                ) = teamMemberTransferred.validity()

                override fun unknown(json: JsonValue?) = 0
            }
        )

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is UnwrapWebhookEvent &&
            matchCompleted == other.matchCompleted &&
            teamMemberTransferred == other.teamMemberTransferred
    }

    override fun hashCode(): Int = Objects.hash(matchCompleted, teamMemberTransferred)

    override fun toString(): String =
        when {
            matchCompleted != null -> "UnwrapWebhookEvent{matchCompleted=$matchCompleted}"
            teamMemberTransferred != null ->
                "UnwrapWebhookEvent{teamMemberTransferred=$teamMemberTransferred}"
            _json != null -> "UnwrapWebhookEvent{_unknown=$_json}"
            else -> throw IllegalStateException("Invalid UnwrapWebhookEvent")
        }

    companion object {

        /** Webhook event sent when a match completes. */
        fun ofMatchCompleted(matchCompleted: MatchCompletedWebhookEvent) =
            UnwrapWebhookEvent(matchCompleted = matchCompleted)

        /** Webhook event sent when a team member (player, coach, staff) transfers between teams. */
        fun ofTeamMemberTransferred(teamMemberTransferred: TeamMemberTransferredWebhookEvent) =
            UnwrapWebhookEvent(teamMemberTransferred = teamMemberTransferred)
    }

    /**
     * An interface that defines how to map each variant of [UnwrapWebhookEvent] to a value of type
     * [T].
     */
    interface Visitor<out T> {

        /** Webhook event sent when a match completes. */
        fun visitMatchCompleted(matchCompleted: MatchCompletedWebhookEvent): T

        /** Webhook event sent when a team member (player, coach, staff) transfers between teams. */
        fun visitTeamMemberTransferred(teamMemberTransferred: TeamMemberTransferredWebhookEvent): T

        /**
         * Maps an unknown variant of [UnwrapWebhookEvent] to a value of type [T].
         *
         * An instance of [UnwrapWebhookEvent] can contain an unknown variant if it was deserialized
         * from data that doesn't match any known variant. For example, if the SDK is on an older
         * version than the API, then the API may respond with new variants that the SDK is unaware
         * of.
         *
         * @throws BelieveInvalidDataException in the default implementation.
         */
        fun unknown(json: JsonValue?): T {
            throw BelieveInvalidDataException("Unknown UnwrapWebhookEvent: $json")
        }
    }

    internal class Deserializer : BaseDeserializer<UnwrapWebhookEvent>(UnwrapWebhookEvent::class) {

        override fun ObjectCodec.deserialize(node: JsonNode): UnwrapWebhookEvent {
            val json = JsonValue.fromJsonNode(node)

            val bestMatches =
                sequenceOf(
                        tryDeserialize(node, jacksonTypeRef<MatchCompletedWebhookEvent>())?.let {
                            UnwrapWebhookEvent(matchCompleted = it, _json = json)
                        },
                        tryDeserialize(node, jacksonTypeRef<TeamMemberTransferredWebhookEvent>())
                            ?.let { UnwrapWebhookEvent(teamMemberTransferred = it, _json = json) },
                    )
                    .filterNotNull()
                    .allMaxBy { it.validity() }
                    .toList()
            return when (bestMatches.size) {
                // This can happen if what we're deserializing is completely incompatible with all
                // the possible variants (e.g. deserializing from boolean).
                0 -> UnwrapWebhookEvent(_json = json)
                1 -> bestMatches.single()
                // If there's more than one match with the highest validity, then use the first
                // completely valid match, or simply the first match if none are completely valid.
                else -> bestMatches.firstOrNull { it.isValid() } ?: bestMatches.first()
            }
        }
    }

    internal class Serializer : BaseSerializer<UnwrapWebhookEvent>(UnwrapWebhookEvent::class) {

        override fun serialize(
            value: UnwrapWebhookEvent,
            generator: JsonGenerator,
            provider: SerializerProvider,
        ) {
            when {
                value.matchCompleted != null -> generator.writeObject(value.matchCompleted)
                value.teamMemberTransferred != null ->
                    generator.writeObject(value.teamMemberTransferred)
                value._json != null -> generator.writeObject(value._json)
                else -> throw IllegalStateException("Invalid UnwrapWebhookEvent")
            }
        }
    }
}
