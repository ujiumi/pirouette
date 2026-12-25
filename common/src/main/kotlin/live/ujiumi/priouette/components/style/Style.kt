package live.ujiumi.priouette.components.style

/**
 * Components styler, similar to that of CSS.
 *
 * @since 0.0.1
 * @author umi
 */
public class Style {
    public operator fun <T: Style> T.invoke(builder: StyleBuilder.() -> (Unit) = {}): Style {

        return this@Style
    }
}