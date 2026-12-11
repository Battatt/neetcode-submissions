class Solution {
    fun carFleet(target: Int, position: IntArray, speed: IntArray): Int {
        val pairs: List<Pair<Int, Int>> = position.toList()
            .zip(speed.toList())
            .sortedByDescending { it.first }

        var fleetsCounter = 0
        var lastFleetTime = 0.0
        for ((pos, spd) in pairs) {
            val time = (target - pos).toDouble() / spd
            if (time > lastFleetTime) {
                fleetsCounter++
                lastFleetTime = time
            }
        }
        
        return fleetsCounter
    }
}
