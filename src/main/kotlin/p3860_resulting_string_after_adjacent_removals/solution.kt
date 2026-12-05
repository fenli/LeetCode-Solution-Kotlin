package p3860_resulting_string_after_adjacent_removals

class Solution {
    fun resultingString(s: String): String {
        val stack = StringBuilder()

        for (currentCharacter in s) {
            if (stack.isNotEmpty()) {
                val topCharacter = stack[stack.length - 1]
                val difference = currentCharacter - topCharacter
                val areConsecutive =
                    difference == 1 || difference == -1 ||
                    difference == 25 || difference == -25

                if (areConsecutive) {
                    stack.deleteCharAt(stack.length - 1)
                    continue
                }
            }

            stack.append(currentCharacter)
        }

        return stack.toString()
    }
}
