package p1307_ugly_number_iii

class Solution {
	fun nthUglyNumber(n: Int, _a: Int, _b: Int, _c: Int): Int {
		// intermediate results can be bigger than `Int.MAX_VALUE`
		// let's convert to `Long`
		val a = _a.toLong()
		val b = _b.toLong()
		val c = _c.toLong()

		// greatest common divisor
		fun gcd(a: Long, b: Long): Long = if (a == 0L) b else gcd(b % a, a)

		// least common multiple
		fun lcm(a: Long, b: Long): Long {
			return a * b / gcd(a, b)
		}

		val ab = lcm(a, b)
		val bc = lcm(b, c)
		val ac = lcm(a, c)
		// lcm(a, b, c) = lcm(lcm(a, b), c)
		val abc = lcm(ab, c)

		fun calc(n: Long): Long = n / a + n / b + n / c - n / ab - n / ac - n / bc + n / abc

		var l = 1L
		// Fact 1. As per description, result will fit into 2*10^9
		// Fact 2. We need n-th number which is divisible by either a, b or c. n * minOf(a, b, c) is guarantee to be 
		// equal or bigger than the result we are looking for.
		// Let's grab minimum out of those values to decrease range for search 
		var r = minOf(2_000_000_000L, n * minOf(a, b, c))

		while (l < r) {
			val mid = (l + r) / 2
			if (calc(mid) >= n) r = mid else l = mid + 1
		}

		return l.toInt()
	}
}
