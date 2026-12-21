package live.ujiumi.priouette.components

/**
 * A unique component ID. Each component maintains it during its lifetime in order to be tracked in the cache for
 * rendering purposes.
 *
 * @param componentId The 64-bit unique identifier for the specific component.
 *
 * @since 0.0.1
 * @author umi
 */
@JvmInline
public value class ComponentId(public val componentId: Long) {

}