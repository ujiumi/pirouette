package live.ujiumi.priouette.components.style

/**
 * Display type corresponding to the specifications of CSS documentation.
 *
 * @see <a href="https://tailwindcss.com/docs/display"> TailwindCSS Documentation </a>
 *
 * @since 0.0.1
 * @author umi
 */
public enum class DisplayType {
    /**
     * Sets the display type to follow the block layout algorithm.
     *
     * @since 0.0.1
     * @author umi
     */
    BLOCK,

    /**
     * Sets the display type to follow the flexbox layout algorithm.
     *
     * @since 0.0.1
     * @author umi
     */
    FLEX,

    /**
     * Sets the display type to follow the CSS grid layout algorithm.
     *
     * @since 0.0.1
     * @author umi
     */
    GRID,

    /**
     * Sets the display type to not be laid out, and follow absolute positioning.
     *
     * @since 0.0.1
     * @author umi
     */
    NONE;

    public companion object {
        public fun <T: StyleBuilder> T.block(): T {
            return this
        }

        public fun <T: StyleBuilder> T.flex(): T {
            return this
        }

        public fun <T: StyleBuilder> T.grid(): T {
            return this
        }

        public fun <T: StyleBuilder> T.none(): T {
            return this
        }
    }
}