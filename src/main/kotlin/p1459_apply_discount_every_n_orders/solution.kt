package p1459_apply_discount_every_n_orders

class Cashier(
    private val n: Int,
    discount: Int,
    products: IntArray,
    prices: IntArray,
) {
    private var orderNumber = 0
    private val discount = 1 - discount / 100.0
    private val productPrice = IntArray(products.max() + 1)

    init {
        for ((i, id) in products.withIndex()) {
            productPrice[id] = prices[i]
        }
    }

    // Complexity:
    // Time O(N) and Space O(1) where N is the length of product.
    fun getBill(
        product: IntArray,
        amount: IntArray,
    ): Double {
        val subtotal =
            product.foldIndexed(0.0) { i, subtotal, id ->
                subtotal + productPrice[id] * amount[i]
            }
        orderNumber++
        return if (orderNumber % n == 0) subtotal * discount else subtotal
    }
}

/**
 * Your Cashier object will be instantiated and called as such:
 * var obj = Cashier(n, discount, products, prices)
 * var param_1 = obj.getBill(product,amount)
 */
