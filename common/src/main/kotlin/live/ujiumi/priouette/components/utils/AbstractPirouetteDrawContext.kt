package live.ujiumi.priouette.components.utils

import live.ujiumi.priouette.exception.UninitializedRenderException
import live.ujiumi.priouette.utils.Color

/**
 * An abstract, low level adaptation which will be used to implement the components. This is a very bare metal
 * implementation used across different renderers (i.e. wgpu via wgpu4k or Skia via Skiko). This is meant to be a
 * universally shared interface in order to guarantee compatibility between different window managers and graphics
 * APIs.
 *
 * @since 0.0.1
 * @author umi
 */
public interface AbstractPirouetteDrawContext {
    public companion object {
        public val NO_OP: AbstractPirouetteDrawContext = object : AbstractPirouetteDrawContext {
            private val reason = """
                Renderer has not been initialized, therefore no GUI can be provided.
            """.trimIndent()

            override fun rect(
                posX: Int,
                posY: Int,
                width: Int,
                height: Int,
                color: Color?
            ) {
                throw UninitializedRenderException(reason)
            }

            override fun rrect(
                posX: Int,
                posY: Int,
                width: Int,
                height: Int,
                radius: Int,
                color: Color?
            ) {
                throw UninitializedRenderException(reason)
            }

            override fun hollowRect(
                posX: Int,
                posY: Int,
                width: Int,
                height: Int,
                thickness: Int,
                color: Color?
            ) {
                throw UninitializedRenderException(reason)
            }

            override fun hollowRrect(
                posX: Int,
                posY: Int,
                width: Int,
                height: Int,
                radius: Int,
                thickness: Int,
                color: Color?
            ) {
                throw UninitializedRenderException(reason)
            }

            override fun circle(
                posX: Int,
                posY: Int,
                radius: Int,
                color: Color?
            ) {
                throw UninitializedRenderException(reason)
            }
        }
    }

    /**
     * Draws a rectangle.
     *
     * @param posX Position on the X-axis.
     * @param posY Position on the Y-axis.
     * @param width Width of the rectangle.
     * @param height Height of the rectangle.
     * @param color Color of the rectangle.
     *
     * @since 0.0.1
     * @author umi
     */
    public fun rect(posX: Int, posY: Int, width: Int, height: Int, color: Color?)

    /**
     * Draws a rounded rectangle.
     *
     * @param posX Position on the X-axis.
     * @param posY Position on the Y-axis.
     * @param width Width of the rectangle.
     * @param height Height of the rectangle.
     * @param radius Curvature of the rectangle's corners.
     *
     * @since 0.0.1
     * @author umi
     */
    public fun rrect(posX: Int, posY: Int, width: Int, height: Int, radius: Int, color: Color?)

    /**
     * Draws a hollow rectangle (rectangle with no inner area).
     *
     * @param posX Position on the X-axis.
     * @param posY Position on the Y-axis.
     * @param width Width of the rectangle.
     * @param height Height of the rectangle.
     * @param thickness Thickness of the rectangle in pixels.
     * @param color Color of the hollowed rectangle.
     *
     * @since 0.0.1
     * @author umi
     */
    public fun hollowRect(posX: Int, posY: Int, width: Int, height: Int, thickness: Int, color: Color?)

    /**
     * Draws a hollow rounded rectangle (rectangle with no inner area with the corners curved with respect to the radius).
     *
     * @param posX Position on the X-axis.
     * @param posY Position on the Y-axis.
     * @param width With of the rectangle.
     * @param height Height of the rectangle.
     * @param radius Curvature of the rectangle's corners.
     * @param thickness Thickness of the rectangle in pixels.
     * @param color Color of the hollowed rounded rectangle.
     *
     * @since 0.0.1
     * @author umi
     */
    public fun hollowRrect(
        posX: Int,
        posY: Int,
        width: Int,
        height: Int,
        radius: Int,
        thickness: Int,
        color: Color?
    )

    /**
     * Draws a circle.
     *
     * @param posX Position on the X-axis.
     * @param posY Position on the Y-axis.
     * @param radius Radius of the circle.
     * @param color Color of the circle.
     *
     * @since 0.0.1
     * @author umi
     */
    public fun circle(
        posX: Int,
        posY: Int,
        radius: Int,
        color: Color?
    )
}