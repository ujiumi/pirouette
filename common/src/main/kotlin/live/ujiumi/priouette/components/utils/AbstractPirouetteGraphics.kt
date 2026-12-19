package live.ujiumi.priouette.components.utils

import live.ujiumi.priouette.exception.UninitializedRenderException

/**
 * An abstract, low level adaptation which will be used to implement the components. This is a very bare metal
 * implementation used across different renderers (i.e. wgpu via wgpu4k or Skia via Skiko). This is meant to be a
 * universally shared interface in order to guarantee compatibility between different window managers and graphics
 * APIs.
 *
 * @since 0.0.1
 * @author umi
 */
public interface AbstractPirouetteGraphics {
    public companion object {
        public val NO_OP: AbstractPirouetteGraphics = object : AbstractPirouetteGraphics {
            private val reason = """
                Renderer has not been initialized, therefore no GUI can be provided.
            """.trimIndent()

            override fun rect(
                posX: Int,
                posY: Int,
                width: Int,
                height: Int
            ) {
                throw UninitializedRenderException(reason)
            }

            override fun rrect(
                posX: Int,
                posY: Int,
                width: Int,
                height: Int,
                radius: Int
            ) {
                throw UninitializedRenderException(reason)
            }
        }
    }

    public fun rect(posX: Int, posY: Int, width: Int, height: Int)

    /**
     * Draws a rounded rectangle.
     *
     * @param posX Position on the X-axis
     * @param posY Position on the Y-axis
     * @param width Width of the rectangle
     * @param height Height of the rectangle
     * @param radius Curvature of the rectangle's corners
     */
    public fun rrect(posX: Int, posY: Int, width: Int, height: Int, radius: Int)

    
}