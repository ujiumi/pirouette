package live.ujiumi.priouette.utils

public open class Gradient(
    public val colors: List<Color>,
    type: GradientType
): ColorSource {
    public companion object {
        public enum class GradientType {

        }
    }

    init {
        require(colors.isNotEmpty()) { "Gradient must have an instance of at least 1 color!" }
    }

}