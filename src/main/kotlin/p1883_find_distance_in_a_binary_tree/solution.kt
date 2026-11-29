package p1883_find_distance_in_a_binary_tree

/**
 * Example:
 * var ti = TreeNode(5)
 * var v = ti.`val`
 * Definition for a binary tree node.
 * class TreeNode(var `val`: Int) {
 *     var left: TreeNode? = null
 *     var right: TreeNode? = null
 * }
 */
/**
 * Example:
 * var ti = TreeNode(5)
 * var v = ti.`val`
 * Definition for a binary tree node.
 * class TreeNode(var `val`: Int) {
 *     var left: TreeNode? = null
 *     var right: TreeNode? = null
 * }
 */
class Solution {
    fun findDistance(root: TreeNode?, p: Int, q: Int): Int {
        val lca = findLca(root, p, q)

        val pDistance = findDepth(lca, p)
        val qDistance = findDepth(lca, q)

        return pDistance + qDistance
    }

    private fun findDepth(root: TreeNode?, target: Int): Int {
        if (root == null) return 0

        val queue = ArrayDeque<Pair<TreeNode, Int>>()
        queue.addLast(root to 0)

        while (queue.isNotEmpty()) {
            val (node, depth) = queue.removeFirst()

            if (node.`val` == target) {
                return depth
            }

            node.left?.let {
                queue.addLast(it to depth + 1)
            }
            node.right?.let {
                queue.addLast(it to depth + 1)
            }
        }

        return 0
    }

    private fun findLca(node: TreeNode?, p: Int, q: Int): TreeNode? {
        if (node == null || node.`val` == p || node.`val` == q) {
            return node
        }

        val left = findLca(node.left, p, q)
        val right = findLca(node.right, p, q)

        return if (left != null && right != null) {
            node
        } else {
            left ?: right
        }
    }
}
