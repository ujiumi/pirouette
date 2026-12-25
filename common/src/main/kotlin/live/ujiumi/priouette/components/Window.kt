package live.ujiumi.priouette.components

import live.ujiumi.priouette.components.utils.AbstractPirouetteDrawContext

public class Window(): AbstractUIComponent() {
    override fun draw(context: AbstractPirouetteDrawContext) {
        TODO("Not yet implemented")
    }

    init {
        // this is the parent window, which means no components can be the parents as long as this exists.
        parent = this
    }
}