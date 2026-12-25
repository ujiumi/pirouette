package live.ujiumi.priouette.components.impl

import live.ujiumi.priouette.components.AbstractUIComponent
import live.ujiumi.priouette.components.style.Style
import live.ujiumi.priouette.components.utils.AbstractPirouetteDrawContext

public class Div(public val style: Style): AbstractUIComponent() {
    override fun draw(context: AbstractPirouetteDrawContext) {

    }

    public inner class DivBuilder() {

    }
}