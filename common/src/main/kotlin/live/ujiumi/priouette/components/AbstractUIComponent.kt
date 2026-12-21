package live.ujiumi.priouette.components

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

    public var dirtyState: DirtyState = DirtyState.NONE
        private set
}