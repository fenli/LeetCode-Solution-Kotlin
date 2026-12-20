package p0791_split_bst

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
    fun splitBST(root: TreeNode?, V: Int): Array<TreeNode?> {
        if (root == null) {
            return arrayOf(null, null)
        }   
        val rootVal = root.`val`
        if (rootVal <= V) {
            val splitSubtree = splitBST(root.right, V)
            root.right = splitSubtree.get(0)
            return arrayOf(root, splitSubtree.get(1))
        } else {
            val splitSubtree = splitBST(root.left, V)
            root.left = splitSubtree.get(1)
            return arrayOf(splitSubtree.get(0), root)
        }
    }
}
