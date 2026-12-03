package p1309_sort_items_by_groups_respecting_dependencies

class Solution {
    fun sortItems(n: Int, m: Int, group: IntArray, beforeItems: List<List<Int>>): IntArray {
        var groupId = m
        for (i in 0 until n) if (group[i] == -1) group[i] = groupId++

        val itemGraph = mutableMapOf<Int, MutableList<Int>>()
        val groupGraph = mutableMapOf<Int, MutableList<Int>>()
        val itemIndegree = IntArray(n)
        val groupIndegree = IntArray(groupId)
        for (i in 0 until n) itemGraph[i] = mutableListOf()
        for (i in 0 until groupId) groupGraph[i] = mutableListOf()

        for (curr in 0 until n) {
            for (prev in beforeItems[curr]) {
                itemGraph[prev]!!.add(curr)
                itemIndegree[curr]++
                if (group[curr] != group[prev]) {
                    groupGraph[group[prev]]!!.add(group[curr])
                    groupIndegree[group[curr]]++
                }
            }
        }

        val itemOrder = topologicalSort(itemGraph, itemIndegree)
        val groupOrder = topologicalSort(groupGraph, groupIndegree)
        if (itemOrder.isEmpty() || groupOrder.isEmpty()) return intArrayOf()

        val orderedGroups = mutableMapOf<Int, MutableList<Int>>()
        for (item in itemOrder) orderedGroups.computeIfAbsent(group[item]) { mutableListOf() }.add(item)

        val answerList = mutableListOf<Int>()
        for (groupIndex in groupOrder) answerList.addAll(orderedGroups.getOrDefault(groupIndex, mutableListOf()))

        return answerList.toIntArray()
    }

    private fun topologicalSort(graph: Map<Int, List<Int>>, indegree: IntArray): List<Int> {
        val visited = mutableListOf<Int>()
        val stack = ArrayDeque<Int>()
        for (key in graph.keys) if (indegree[key] == 0) stack.add(key)

        while (stack.isNotEmpty()) {
            val curr = stack.removeLast()
            visited.add(curr)
            for (next in graph[curr]!!) if (--indegree[next] == 0) stack.add(next)
        }

        return if (visited.size == graph.size) visited else emptyList()
    }
}
