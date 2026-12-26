class TimeMap() {
    private val map: MutableMap<String, MutableMap<Int, String>> = mutableMapOf()

    fun set(key: String, value: String, timestamp: Int) {
        map.getOrPut(key) { mutableMapOf() }[timestamp] = value
    }

    fun get(key: String, timestamp: Int): String {
        val values = map[key] ?: return ""
        
        var start = timestamp
        while (start >= 0) {
            if (start in values) return values[start]!!
            start--
        }
        
        return ""
    }
}
