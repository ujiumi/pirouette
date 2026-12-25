package live.ujiumi.priouette.utils

@JvmInline
public value class Pixel(public val value: Int) {
    public operator fun compareTo(that: Pixel): Int = value.compareTo(that.value)

    public operator fun plus(that: Pixel): Pixel = Pixel(value + that.value)

    public operator fun minus(that: Pixel): Pixel = Pixel(value - that.value)

    public operator fun times(that: Pixel): Pixel = Pixel(value * that.value)

    public operator fun div(that: Pixel): Pixel = Pixel(value / that.value)

    public operator fun rem(that: Pixel): Pixel = Pixel(value % that.value)
}

public val Int.px: Pixel
    get() = Pixel(this)