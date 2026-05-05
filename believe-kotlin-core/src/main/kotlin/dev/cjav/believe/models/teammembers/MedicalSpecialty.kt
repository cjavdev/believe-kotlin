// File generated from our OpenAPI spec by Stainless.

package dev.cjav.believe.models.teammembers

import com.fasterxml.jackson.annotation.JsonCreator
import dev.cjav.believe.core.Enum
import dev.cjav.believe.core.JsonField
import dev.cjav.believe.errors.BelieveInvalidDataException

/** Medical staff specialties. */
class MedicalSpecialty @JsonCreator private constructor(private val value: JsonField<String>) :
    Enum {

    /**
     * Returns this class instance's raw value.
     *
     * This is usually only useful if this instance was deserialized from data that doesn't match
     * any known member, and you want to know that value. For example, if the SDK is on an older
     * version than the API, then the API may respond with new members that the SDK is unaware of.
     */
    @com.fasterxml.jackson.annotation.JsonValue fun _value(): JsonField<String> = value

    companion object {

        val TEAM_DOCTOR = of("team_doctor")

        val PHYSIOTHERAPIST = of("physiotherapist")

        val SPORTS_PSYCHOLOGIST = of("sports_psychologist")

        val NUTRITIONIST = of("nutritionist")

        val MASSAGE_THERAPIST = of("massage_therapist")

        fun of(value: String) = MedicalSpecialty(JsonField.of(value))
    }

    /** An enum containing [MedicalSpecialty]'s known values. */
    enum class Known {
        TEAM_DOCTOR,
        PHYSIOTHERAPIST,
        SPORTS_PSYCHOLOGIST,
        NUTRITIONIST,
        MASSAGE_THERAPIST,
    }

    /**
     * An enum containing [MedicalSpecialty]'s known values, as well as an [_UNKNOWN] member.
     *
     * An instance of [MedicalSpecialty] can contain an unknown value in a couple of cases:
     * - It was deserialized from data that doesn't match any known member. For example, if the SDK
     *   is on an older version than the API, then the API may respond with new members that the SDK
     *   is unaware of.
     * - It was constructed with an arbitrary value using the [of] method.
     */
    enum class Value {
        TEAM_DOCTOR,
        PHYSIOTHERAPIST,
        SPORTS_PSYCHOLOGIST,
        NUTRITIONIST,
        MASSAGE_THERAPIST,
        /**
         * An enum member indicating that [MedicalSpecialty] was instantiated with an unknown value.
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
            TEAM_DOCTOR -> Value.TEAM_DOCTOR
            PHYSIOTHERAPIST -> Value.PHYSIOTHERAPIST
            SPORTS_PSYCHOLOGIST -> Value.SPORTS_PSYCHOLOGIST
            NUTRITIONIST -> Value.NUTRITIONIST
            MASSAGE_THERAPIST -> Value.MASSAGE_THERAPIST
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
            TEAM_DOCTOR -> Known.TEAM_DOCTOR
            PHYSIOTHERAPIST -> Known.PHYSIOTHERAPIST
            SPORTS_PSYCHOLOGIST -> Known.SPORTS_PSYCHOLOGIST
            NUTRITIONIST -> Known.NUTRITIONIST
            MASSAGE_THERAPIST -> Known.MASSAGE_THERAPIST
            else -> throw BelieveInvalidDataException("Unknown MedicalSpecialty: $value")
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
    fun validate(): MedicalSpecialty = apply {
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

        return other is MedicalSpecialty && value == other.value
    }

    override fun hashCode() = value.hashCode()

    override fun toString() = value.toString()
}
