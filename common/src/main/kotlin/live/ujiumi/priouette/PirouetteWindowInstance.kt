package live.ujiumi.priouette

import live.ujiumi.priouette.annotations.PirouetteExperimental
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

    /**
     * Permits for renders to be cached in-memory. This makes it so components which are not altered will have their ID
     * changed will have their state preserved, while those which are changed are marked "dirty", and re-rendered
     * accordingly. This option has the downside of using more memory during runtime.
     *
     * Disabling this option will result in the entire frame being re-rendered.
     *
     * @see [live.ujiumi.priouette.cache.Cache]
     *
     * @since 0.0.1
     * @author umi
     */
    @PirouetteExperimental("""
        This option is not fine tuned, and can result in memory leaks because of memory mismanagement in wgpu4k, since
        we need to manually manage the release of memory. 
    """)
    public val allowCacheImplementation: Boolean = false
}