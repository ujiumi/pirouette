package live.ujiumi.priouette

import live.ujiumi.priouette.utils.Pixel

public abstract class PirouetteWindowInstance(
    public val width: Pixel,
    public val height: Pixel,
    drawingInstance: PirouetteDrawingInstance
) {
    /**
     * Sets the title of the windowed instance.
     *
     * @since 0.0.1
     * @author umi
     */
    // We aren't going to need this for my exact use case, which is why it's down here and not a required instance.
    public val title: String? = null
}