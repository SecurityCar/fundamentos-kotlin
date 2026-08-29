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
fun main() {

}