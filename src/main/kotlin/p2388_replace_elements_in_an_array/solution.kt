package p2388_replace_elements_in_an_array

class Solution {
    fun arrayChange(nums: IntArray, operations: Array<IntArray>): IntArray {
        val hashMap = HashMap<Int, Int>()
        for (i in nums.indices) hashMap[nums[i]] = i
        for (i in operations) {
            val index = hashMap[i[0]]
            nums[index!!] = i[1]
            hashMap.remove(i[0])
            hashMap[i[1]] = index
        }
        return nums
    }
}
