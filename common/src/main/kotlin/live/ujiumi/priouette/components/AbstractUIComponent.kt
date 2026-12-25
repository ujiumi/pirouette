package live.ujiumi.priouette.components

import live.ujiumi.priouette.components.utils.AbstractPirouetteDrawContext

public abstract class AbstractUIComponent() {
    /**
     * Parent function which can be pointed to during the drawing instance when we recursively call
     */
    public lateinit var parent: AbstractUIComponent

    /**
     * Components which are under the parent component, known as children components. Components within the parent
     * classes lambda are within the scope of the parent component, therefore they are considered to be child
     * components
     *
     * @see AbstractUIComponent
     *
     * @since 0.0.1
     * @author umi
     */
    public var children: MutableList<AbstractUIComponent> = mutableListOf()

    /**
     * Marks the given state of the component, indicating whether the component needs to be redrawn.
     *
     * **NOTE: You cannot set a value for this variable since it's meant to be modified within the lifetime of the
     * program. You can only get the state of the component, which you ideally shouldn't do unless you understand what
     * you're doing.**
     *
     * @see DirtyState
     *
     * @since 0.0.1
     * @author umi
     */
    public var dirtyState: DirtyState = DirtyState.NONE
        protected set

    public abstract fun draw(context: AbstractPirouetteDrawContext)
}