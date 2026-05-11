// File generated from our OpenAPI spec by Stainless.

package dev.cjav.believe.models.quotes

import com.fasterxml.jackson.annotation.JsonCreator
import dev.cjav.believe.core.Enum
import dev.cjav.believe.core.JsonField
import dev.cjav.believe.errors.BelieveInvalidDataException

/** Themes that quotes can be categorized under. */
class QuoteTheme @JsonCreator private constructor(private val value: JsonField<String>) : Enum {

    /**
     * Returns this class instance's raw value.
     *
     * This is usually only useful if this instance was deserialized from data that doesn't match
     * any known member, and you want to know that value. For example, if the SDK is on an older
     * version than the API, then the API may respond with new members that the SDK is unaware of.
     */
    @com.fasterxml.jackson.annotation.JsonValue fun _value(): JsonField<String> = value

    companion object {

        val BELIEF = of("belief")

        val TEAMWORK = of("teamwork")

        val CURIOSITY = of("curiosity")

        val KINDNESS = of("kindness")

        val RESILIENCE = of("resilience")

        val VULNERABILITY = of("vulnerability")

        val GROWTH = of("growth")

        val HUMOR = of("humor")

        val WISDOM = of("wisdom")

        val LEADERSHIP = of("leadership")

        val LOVE = of("love")

        val FORGIVENESS = of("forgiveness")

        val PHILOSOPHY = of("philosophy")

        val ROMANCE = of("romance")

        val CULTURAL_PRIDE = of("cultural-pride")

        val CULTURAL_DIFFERENCES = of("cultural-differences")

        val ANTAGONISM = of("antagonism")

        val CELEBRATION = of("celebration")

        val IDENTITY = of("identity")

        val ISOLATION = of("isolation")

        val POWER = of("power")

        val SACRIFICE = of("sacrifice")

        val STANDARDS = of("standards")

        val CONFIDENCE = of("confidence")

        val CONFLICT = of("conflict")

        val HONESTY = of("honesty")

        val INTEGRITY = of("integrity")

        val INTIMIDATION = of("intimidation")

        val AMBITION = of("ambition")

        val NARCISSISM = of("narcissism")

        val MATURITY = of("maturity")

        fun of(value: String) = QuoteTheme(JsonField.of(value))
    }

    /** An enum containing [QuoteTheme]'s known values. */
    enum class Known {
        BELIEF,
        TEAMWORK,
        CURIOSITY,
        KINDNESS,
        RESILIENCE,
        VULNERABILITY,
        GROWTH,
        HUMOR,
        WISDOM,
        LEADERSHIP,
        LOVE,
        FORGIVENESS,
        PHILOSOPHY,
        ROMANCE,
        CULTURAL_PRIDE,
        CULTURAL_DIFFERENCES,
        ANTAGONISM,
        CELEBRATION,
        IDENTITY,
        ISOLATION,
        POWER,
        SACRIFICE,
        STANDARDS,
        CONFIDENCE,
        CONFLICT,
        HONESTY,
        INTEGRITY,
        INTIMIDATION,
        AMBITION,
        NARCISSISM,
        MATURITY,
    }

    /**
     * An enum containing [QuoteTheme]'s known values, as well as an [_UNKNOWN] member.
     *
     * An instance of [QuoteTheme] can contain an unknown value in a couple of cases:
     * - It was deserialized from data that doesn't match any known member. For example, if the SDK
     *   is on an older version than the API, then the API may respond with new members that the SDK
     *   is unaware of.
     * - It was constructed with an arbitrary value using the [of] method.
     */
    enum class Value {
        BELIEF,
        TEAMWORK,
        CURIOSITY,
        KINDNESS,
        RESILIENCE,
        VULNERABILITY,
        GROWTH,
        HUMOR,
        WISDOM,
        LEADERSHIP,
        LOVE,
        FORGIVENESS,
        PHILOSOPHY,
        ROMANCE,
        CULTURAL_PRIDE,
        CULTURAL_DIFFERENCES,
        ANTAGONISM,
        CELEBRATION,
        IDENTITY,
        ISOLATION,
        POWER,
        SACRIFICE,
        STANDARDS,
        CONFIDENCE,
        CONFLICT,
        HONESTY,
        INTEGRITY,
        INTIMIDATION,
        AMBITION,
        NARCISSISM,
        MATURITY,
        /** An enum member indicating that [QuoteTheme] was instantiated with an unknown value. */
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
            BELIEF -> Value.BELIEF
            TEAMWORK -> Value.TEAMWORK
            CURIOSITY -> Value.CURIOSITY
            KINDNESS -> Value.KINDNESS
            RESILIENCE -> Value.RESILIENCE
            VULNERABILITY -> Value.VULNERABILITY
            GROWTH -> Value.GROWTH
            HUMOR -> Value.HUMOR
            WISDOM -> Value.WISDOM
            LEADERSHIP -> Value.LEADERSHIP
            LOVE -> Value.LOVE
            FORGIVENESS -> Value.FORGIVENESS
            PHILOSOPHY -> Value.PHILOSOPHY
            ROMANCE -> Value.ROMANCE
            CULTURAL_PRIDE -> Value.CULTURAL_PRIDE
            CULTURAL_DIFFERENCES -> Value.CULTURAL_DIFFERENCES
            ANTAGONISM -> Value.ANTAGONISM
            CELEBRATION -> Value.CELEBRATION
            IDENTITY -> Value.IDENTITY
            ISOLATION -> Value.ISOLATION
            POWER -> Value.POWER
            SACRIFICE -> Value.SACRIFICE
            STANDARDS -> Value.STANDARDS
            CONFIDENCE -> Value.CONFIDENCE
            CONFLICT -> Value.CONFLICT
            HONESTY -> Value.HONESTY
            INTEGRITY -> Value.INTEGRITY
            INTIMIDATION -> Value.INTIMIDATION
            AMBITION -> Value.AMBITION
            NARCISSISM -> Value.NARCISSISM
            MATURITY -> Value.MATURITY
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
            BELIEF -> Known.BELIEF
            TEAMWORK -> Known.TEAMWORK
            CURIOSITY -> Known.CURIOSITY
            KINDNESS -> Known.KINDNESS
            RESILIENCE -> Known.RESILIENCE
            VULNERABILITY -> Known.VULNERABILITY
            GROWTH -> Known.GROWTH
            HUMOR -> Known.HUMOR
            WISDOM -> Known.WISDOM
            LEADERSHIP -> Known.LEADERSHIP
            LOVE -> Known.LOVE
            FORGIVENESS -> Known.FORGIVENESS
            PHILOSOPHY -> Known.PHILOSOPHY
            ROMANCE -> Known.ROMANCE
            CULTURAL_PRIDE -> Known.CULTURAL_PRIDE
            CULTURAL_DIFFERENCES -> Known.CULTURAL_DIFFERENCES
            ANTAGONISM -> Known.ANTAGONISM
            CELEBRATION -> Known.CELEBRATION
            IDENTITY -> Known.IDENTITY
            ISOLATION -> Known.ISOLATION
            POWER -> Known.POWER
            SACRIFICE -> Known.SACRIFICE
            STANDARDS -> Known.STANDARDS
            CONFIDENCE -> Known.CONFIDENCE
            CONFLICT -> Known.CONFLICT
            HONESTY -> Known.HONESTY
            INTEGRITY -> Known.INTEGRITY
            INTIMIDATION -> Known.INTIMIDATION
            AMBITION -> Known.AMBITION
            NARCISSISM -> Known.NARCISSISM
            MATURITY -> Known.MATURITY
            else -> throw BelieveInvalidDataException("Unknown QuoteTheme: $value")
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
    fun validate(): QuoteTheme = apply {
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

        return other is QuoteTheme && value == other.value
    }

    override fun hashCode() = value.hashCode()

    override fun toString() = value.toString()
}
