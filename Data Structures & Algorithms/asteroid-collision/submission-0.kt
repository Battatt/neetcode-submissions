class Solution {
    fun asteroidCollision(asteroids: IntArray): IntArray {
        val stack = ArrayDeque<Int>(asteroids.size)

        for (asteroid in asteroids) {
            var survived = true

            while (
                stack.isNotEmpty() &&
                stack.last() > 0 &&
                asteroid < 0
            ) {
                when {
                    (-asteroid) > stack.last() -> stack.removeLast()
                    (-asteroid) == stack.last() -> {
                        stack.removeLast()
                        survived = false
                        break
                    }
                    else -> {
                        survived = false
                        break
                    }
                }
            }

            if (survived) stack.addLast(asteroid)
        }

        return stack.toIntArray()
    }
}
