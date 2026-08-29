package desafios

data class Product(
    val id: Int,
    val name: String,
    val price: Double,
    val quantity: Int
)

interface Inventory<T>{
    fun insert(item: T)
    fun update(item: T): Boolean
    fun delete(id: Int): Boolean
    fun search(id: Int): T?
    fun searchAll() : List<T>
}

class ProductInventory: Inventory<Product>{
    private val productList = mutableListOf<Product>()

    override fun insert(item: Product) {
        productList.add(item)
    }

    override fun update(item: Product): Boolean {
        val index = productList.indexOfFirst { it.id == item.id }
        return if (index != -1){
            productList[index] = item
            true
        }else{
            false
        }
    }

    override fun delete(id: Int): Boolean {
        return productList.removeIf { it.id == id }
    }

    override fun search(id: Int): Product? {
        return productList.find { it.id == id }
    }

    override fun searchAll(): List<Product> {
        return productList.toList()
    }

}
fun main() {

}