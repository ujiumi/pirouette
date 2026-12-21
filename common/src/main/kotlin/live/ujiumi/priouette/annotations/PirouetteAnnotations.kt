package live.ujiumi.priouette.annotations

@DslMarker
public annotation class PirouetteDsl

@RequiresOptIn(
    "This class/function/method requires delicate care, and may be potentially modified in the future.",
    RequiresOptIn.Level.WARNING
)
public annotation class PirouetteExperimental(public val reason: String)

@RequiresOptIn(
    "This class/function/method requires delicate care, since it could result in massive negative performance" +
            "penalties. It's advised that you don't use this method unless you understand what you're doing.",
    RequiresOptIn.Level.ERROR
)
public annotation class PirouetteUnsafe(public val reason: String) {

}