package desafios

data class Product(
    val id: Int,
    val name: String,
    val price: Double,
    val quantity: Int
)

interface Inventory<T>{
    fun insert(item: T)
    fun update(item: T)
    fun delete(id: Int)
    fun search(id: Int)
    fun searchAll() : List<T>
}

class ProductInventory: Inventory<Product>{
    private val productList = mutableListOf<Product>()

    override fun insert(item: Product) {
        TODO("Not yet implemented")
    }

    override fun update(item: Product) {
        TODO("Not yet implemented")
    }

    override fun delete(id: Int) {
        TODO("Not yet implemented")
    }

    override fun search(id: Int) {
        TODO("Not yet implemented")
    }

    override fun searchAll(): List<Product> {
        TODO("Not yet implemented")
    }

}
fun main() {

}