package live.ujiumi.priouette.components

public class Window(): AbstractUIComponent() {
    init {
        // this is the parent window, which means no components can be the parents as long as this exists.
        parent = this
    }
}