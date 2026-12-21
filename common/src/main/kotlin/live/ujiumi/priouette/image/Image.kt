package live.ujiumi.priouette.image

/**
 * @param id The unique ID attached to the image.
 */
public open class Image(
    public val id: Int
) {
    public companion object {
        public enum class ImageFormat() {

        }
    }
}