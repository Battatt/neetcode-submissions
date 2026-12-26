class TimeMap() {
    private data class Record(
        val value: String,
        val timestamp: Int
    )

    private val map: MutableMap<String, MutableList<Record>> = mutableMapOf()

    fun set(key: String, value: String, timestamp: Int) {
        map
            .getOrPut(key) { mutableListOf() }
            .add(Record(value, timestamp))
    }

    fun get(key: String, timestamp: Int): String {
        val pairs = map[key] ?: return ""

        var left = 0
        var right = pairs.lastIndex
        while (left <= right) {
            val middle = left + (right - left) / 2
            val middlePair = pairs[middle]
            if (middlePair.timestamp == timestamp) return middlePair.value
            else if (middlePair.timestamp > timestamp) right = middle - 1
            else left = middle + 1
        }
        
        if (right < 0) return ""
        else return pairs[right].value
    }
}
