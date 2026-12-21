package live.ujiumi.priouette.components

/**
 * Modification state for each respective component.
 *
 * By default, Pirouette caches the component state of every single component, which makes it so if there are
 * any changes to the state of a component, only the components which are changed (or in this case, marked dirty), are
 * the only components which are re-rendered. This makes it so it's less taxing to render components, and uses less
 * resources in general.
 *
 * @since 0.0.1
 * @author umi
 */
public enum class DirtyState {
    /**
     * Indicates that the component does not require a re-render, meaning that no state change as occurred.
     *
     * @since 0.0.1
     * @author umi
     */
    NONE,

    /**
     * Indicates that the component has switched parent components, or has added another child component.
     *
     * @since 0.0.1
     * @author umi
     */
    STRUCTURE,

    /**
     * Indicates that the component has switched color.
     *
     * @since 0.0.1
     * @author umi
     */
    PAINT,

    /**
     * Indicates that a new component has been introduced.
     *
     * @since 0.0.1
     * @author umi
     */
    FULL
}