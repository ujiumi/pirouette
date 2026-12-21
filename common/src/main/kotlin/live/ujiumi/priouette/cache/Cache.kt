package live.ujiumi.priouette.cache

/**
 * An abstract implementation of a cache.
 */
public interface Cache<K: Any, V: Any> {
    public operator fun get(key: K): V

    public operator fun set(key: K, value: V)

    public fun remove(key: K)

    public fun clear()

    public fun containsKey(key: K): Boolean

    public fun containsValue(value: V): Boolean

    public fun getOrElse(key: K, defaultValue: () -> V): V

    public fun getOrElseGet(key: K, defaultValue: () -> V): V

    public fun getOrPut(key: K, defaultValue: () -> V): V

    public fun getOrPutGet(key: K, defaultValue: () -> V): V

    public fun invalidate(key: K)

    public fun invalidateAll()

}