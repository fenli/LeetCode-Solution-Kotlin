package p1904_second_largest_digit_in_a_string

class Solution {
    fun secondHighest(s: String): Int {
        var maxDigit = Char.MIN_VALUE
        var secondMaxDigit = Char.MIN_VALUE

        for(char in s) {
            if(!char.isDigit()) continue
            if(char > maxDigit) {
                secondMaxDigit = maxDigit
                maxDigit = char
            } else if(char < maxDigit && char > secondMaxDigit) {
                secondMaxDigit = char
            }
        }

        return if(secondMaxDigit == Char.MIN_VALUE) {
            -1
        } else {
            secondMaxDigit.digitToInt()
        }
    }
}
