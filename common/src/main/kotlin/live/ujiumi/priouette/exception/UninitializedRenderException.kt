package live.ujiumi.priouette.exception

/**
 * In relation to [live.ujiumi.priouette.components.utils.AbstractPirouetteDrawContext], this error is primarily thrown if
 * there is no renderer supplementing the components, which should result in a non-operational renderer, resulting in
 * the interface not being drawn.
 *
 * @param message Message thrown if there is an error.
 * @param throwable Prints the stacktrace to the terminal.
 *
 * @since 0.0.1
 * @author umi
 */
public class UninitializedRenderException(
    message: String? = null,
    throwable: Throwable? = null
) : RuntimeException(message, throwable) {
    public constructor(message: String) : this(message, null)
}