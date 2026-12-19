package live.ujiumi.priouette.utils

// Platform independent code needs to be isolated since different methods are not compatible with each other, which
// is why this exists in the first place. I wish it didn't, but Bill Gates and Linus Torvalds never made out so.
public enum class Platform {
    WINDOWS,
    MACOS,
    LINUX;

    public companion object {

    }
}