package live.ujiumi.priouette.components

import live.ujiumi.priouette.annotations.PirouetteDsl
import live.ujiumi.priouette.components.impl.Div
import live.ujiumi.priouette.components.style.Style
import kotlin.contracts.ExperimentalContracts
import kotlin.contracts.InvocationKind
import kotlin.contracts.contract

@PirouetteDsl
public class ComponentScope(public val parent: AbstractUIComponent) {
    public operator fun <T: AbstractUIComponent> T.invoke(builder: ComponentScope.() -> T): T {
        this@ComponentScope.parent.children.add(this)

        return this
    }

    @OptIn(ExperimentalContracts::class)
    public fun <T: AbstractUIComponent> T.div(style: Style, builder: ComponentScope.() -> T): T {
        contract {
            callsInPlace(builder, InvocationKind.EXACTLY_ONCE)
        }



        return this
    }
}