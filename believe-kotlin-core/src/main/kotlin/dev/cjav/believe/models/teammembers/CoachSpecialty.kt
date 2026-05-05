// File generated from our OpenAPI spec by Stainless.

package dev.cjav.believe.models.teammembers

import com.fasterxml.jackson.annotation.JsonCreator
import dev.cjav.believe.core.Enum
import dev.cjav.believe.core.JsonField
import dev.cjav.believe.errors.BelieveInvalidDataException

/** Coaching specialties. */
class CoachSpecialty @JsonCreator private constructor(private val value: JsonField<String>) : Enum {

    /**
     * Returns this class instance's raw value.
     *
     * This is usually only useful if this instance was deserialized from data that doesn't match
     * any known member, and you want to know that value. For example, if the SDK is on an older
     * version than the API, then the API may respond with new members that the SDK is unaware of.
     */
    @com.fasterxml.jackson.annotation.JsonValue fun _value(): JsonField<String> = value

    companion object {

        val HEAD_COACH = of("head_coach")

        val ASSISTANT_COACH = of("assistant_coach")

        val GOALKEEPING_COACH = of("goalkeeping_coach")

        val FITNESS_COACH = of("fitness_coach")

        val TACTICAL_ANALYST = of("tactical_analyst")

        fun of(value: String) = CoachSpecialty(JsonField.of(value))
    }

    /** An enum containing [CoachSpecialty]'s known values. */
    enum class Known {
        HEAD_COACH,
        ASSISTANT_COACH,
        GOALKEEPING_COACH,
        FITNESS_COACH,
        TACTICAL_ANALYST,
    }

    /**
     * An enum containing [CoachSpecialty]'s known values, as well as an [_UNKNOWN] member.
     *
     * An instance of [CoachSpecialty] can contain an unknown value in a couple of cases:
     * - It was deserialized from data that doesn't match any known member. For example, if the SDK
     *   is on an older version than the API, then the API may respond with new members that the SDK
     *   is unaware of.
     * - It was constructed with an arbitrary value using the [of] method.
     */
    enum class Value {
        HEAD_COACH,
        ASSISTANT_COACH,
        GOALKEEPING_COACH,
        FITNESS_COACH,
        TACTICAL_ANALYST,
        /**
         * An enum member indicating that [CoachSpecialty] was instantiated with an unknown value.
         */
        _UNKNOWN,
    }

    /**
     * Returns an enum member corresponding to this class instance's value, or [Value._UNKNOWN] if
     * the class was instantiated with an unknown value.
     *
     * Use the [known] method instead if you're certain the value is always known or if you want to
     * throw for the unknown case.
     */
    fun value(): Value =
        when (this) {
            HEAD_COACH -> Value.HEAD_COACH
            ASSISTANT_COACH -> Value.ASSISTANT_COACH
            GOALKEEPING_COACH -> Value.GOALKEEPING_COACH
            FITNESS_COACH -> Value.FITNESS_COACH
            TACTICAL_ANALYST -> Value.TACTICAL_ANALYST
            else -> Value._UNKNOWN
        }

    /**
     * Returns an enum member corresponding to this class instance's value.
     *
     * Use the [value] method instead if you're uncertain the value is always known and don't want
     * to throw for the unknown case.
     *
     * @throws BelieveInvalidDataException if this class instance's value is a not a known member.
     */
    fun known(): Known =
        when (this) {
            HEAD_COACH -> Known.HEAD_COACH
            ASSISTANT_COACH -> Known.ASSISTANT_COACH
            GOALKEEPING_COACH -> Known.GOALKEEPING_COACH
            FITNESS_COACH -> Known.FITNESS_COACH
            TACTICAL_ANALYST -> Known.TACTICAL_ANALYST
            else -> throw BelieveInvalidDataException("Unknown CoachSpecialty: $value")
        }

    /**
     * Returns this class instance's primitive wire representation.
     *
     * This differs from the [toString] method because that method is primarily for debugging and
     * generally doesn't throw.
     *
     * @throws BelieveInvalidDataException if this class instance's value does not have the expected
     *   primitive type.
     */
    fun asString(): String =
        _value().asString() ?: throw BelieveInvalidDataException("Value is not a String")

    private var validated: Boolean = false

    /**
     * Validates that the types of all values in this object match their expected types recursively.
     *
     * This method is _not_ forwards compatible with new types from the API for existing fields.
     *
     * @throws BelieveInvalidDataException if any value type in this object doesn't match its
     *   expected type.
     */
    fun validate(): CoachSpecialty = apply {
        if (validated) {
            return@apply
        }

        known()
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
    internal fun validity(): Int = if (value() == Value._UNKNOWN) 0 else 1

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is CoachSpecialty && value == other.value
    }

    override fun hashCode() = value.hashCode()

    override fun toString() = value.toString()
}
