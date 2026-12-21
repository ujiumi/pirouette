package live.ujiumi.priouette.utils

import java.awt.Color

// I need to do this or else I'll be confused for no reason
public typealias JavaColor = Color

/**
 * Pirouette's own color implementation. Since we plan on possibly plan on implementing multiplatform functionality,
 * we will need to make our own color implementation.
 *
 * @since 0.0.1
 * @author umi
 */
@JvmInline
public value class Color(public val rgba: Int): ColorSource {
    public constructor(red: Int, green: Int, blue: Int): this(rgba(red, green, blue, 1.0f))
    public constructor(red: Int, green: Int, blue: Int, alpha: Float): this(rgba(red, green, blue, alpha))

    /**
     * Retrieves the red integer value of the given color.
     *
     * @since 0.0.1
     * @author umi
     */
    public val red: Int
        get() = rgba shr 24 and 0xFF

    /**
     * Retrieves the blue integer value of the given color.
     *
     * @since 0.0.1
     * @author umi
     */
    public val green: Int
        get() = rgba shr 16 and 0xFF

    /**
     * Retrieves the alpha integer value of the given color.
     *
     * @since 0.0.1
     * @author umi
     */
    public val blue: Int
        get() = rgba shr 8 and 0xFF

    /**
     * Retrieves the alpha integer value of the given color.
     *
     * @since 0.0.1
     * @author umi
     */
    public val alpha: Float
        get() = (rgba and 0xFF) / 255.0f

    public val hex: String
        get() = rgba.toHexString()

    public companion object {
        /**
         * Implements the color based on the given 8-bit color range (0 to 255), for red, green, blue, and the colors
         * transparency (alpha).
         *
         * @param red The 8-bit color efficacy on the red range.
         * @param green The 8-bit color efficacy on the green range.
         * @param blue The 8-bit color efficacy on the blue range.
         * @param alpha The 8-bit color for the alpha/transparency of the color.
         *
         * @since 0.0.1
         * @author umi
         */
        public fun rgba(red: Int, green: Int, blue: Int, alpha: Float): Int {
            check(red in 0..255) { "Red must be within an 8-bit range (0 to 255)!" }
            check(green in 0..255) { "Green must be within an 8-bit range (0 to 255)" }
            check(blue in 0..255) { "Blue must be within an 8-bit range (0 to 255)" }
            check(alpha in 0f..1f) { "Alpha must be within an 8-bit range (0 to 255)" }

            return red shl 24 or
                    (green shl 16) or
                    (blue shl 8) or
                    (alpha * 255).toInt()
        }

        /**
         * Converts the given color to Java's [java.awt.Color] implementation, in case you will need to
         * do anything with Java's own standard library.
         *
         * @since 0.0.1
         * @author umi
         */
        public fun Color.toJavaColor(): JavaColor = JavaColor(red, green, blue, alpha)
    }
}