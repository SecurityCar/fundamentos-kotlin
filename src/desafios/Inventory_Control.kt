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

fun registerProduct(): Product{
    var id: Int? = null
    println("Insert the product's ID.")
    while(id == null){
        println("-> ")
        id = readlnOrNull()?.toIntOrNull()
        if(id == null){
            println("ID invalid, please try again.")
        }
    }

    var name: String? = null
    println("Insert the product's name.")
    while(name == null){
        println("-> ")
        name = readlnOrNull()
        if(name == null){
            println("Name invalid, please try again.")
        }
    }

    var price: Double? = null
    println("Insert the product's price.")
    while(price == null){
        println("-> R$")
        price = readlnOrNull()?.toDoubleOrNull()
        if(price == null){
            println("Price invalid, please try again.")
        }
    }

    var quantity: Int? = null
    println("Insert the product's quantity.")
    while(quantity == null){
        println("-> ")
        quantity = readlnOrNull()?.toIntOrNull()
        if(quantity == null || quantity < 0){
            println("Quantity invalid, please try again.")
        }
    }

    return Product(id, name, price, quantity)
}

fun updateProduct(target: Product): Product{
    var name: String? = null
    println("Insert the product's name.")
    while(name == null){
        println("-> ")
        name = readlnOrNull()?.ifEmpty { target.name }
        if(name == null){
            println("Name invalid, please try again.")
        }
    }

    var price: Double? = null
    println("Insert the product's price.")
    while(price == null){
        println("-> R$")
        price = readlnOrNull()?.ifEmpty { target.price.toString() }?.toDoubleOrNull()
        if(price == null){
            println("Price invalid, please try again.")
        }
    }

    var quantity: Int? = null
    println("Insert the product's quantity.")
    while(quantity == null){
        println("-> ")
        quantity = readlnOrNull()?.ifEmpty { target.quantity.toString() }?.toIntOrNull()
        if(quantity == null || quantity < 0){
            println("Quantity invalid, please try again.")
        }
    }

    return Product(target.id, name, price, quantity)
}

fun main() {
    val productInventory = ProductInventory()

    var action: Int? = null
    while(action != 5){
        println(
            """
                +-------------------------------+
                | Inventory Control - Products |
                +-------------------------------+
                | 1 - Add                       |
                | 2 - Update                    |
                | 3 - Search                    |
                | 4 - Delete                    |
                | 5 - Exit                      |
                +-------------------------------+
                """
        )
        println("CURRENT LIST OF PRODUCTS IN STOCK:")
        println(productInventory.searchAll().joinToString("\n").ifEmpty { "No products have been added to inventory" })
        println("-> ")

        action = readlnOrNull()?.toIntOrNull()

        when(action){
            1 ->{
                val product = registerProduct()
                productInventory.insert(product)
                println("The product was added!")
            }
            2 ->{
                var id: Int? = null
                println("Insert the product's ID that you want to update.")
                while(id == null){
                    println("-> ")
                    id = readlnOrNull()?.toIntOrNull()
                    if(id == null){
                        println("ID invalid, please try again.")
                    }
                }

                val target = productInventory.search(id)
                target?.let {
                    val updatedProduct = updateProduct(it)
                    productInventory.update(updatedProduct)
                    println("The product was updated!")
                }
            }
            3 -> {
                var id: Int? = null
                println("Insert the product's ID that you want to delete.")
                while(id == null){
                    println("-> ")
                    id = readlnOrNull()?.toIntOrNull()
                    if(id == null){
                        println("ID invalid, please try again.")
                    }
                }

                val target = productInventory.delete(id)
                println(
                    if(target) "The product was deleted!"
                    else "The ID provided is invalid."
                )
            }
            4 -> {
                var id: Int? = null
                println("Insert the product's ID that you want to search.")
                while(id == null){
                    println("-> ")
                    id = readlnOrNull()?.toIntOrNull()
                    if(id == null){
                        println("ID invalid, please try again.")
                    }
                }

                val target = productInventory.search(id)
                println(
                    if(target != null) "The product you searched is: $target"
                    else "The ID provided is invalid."
                )
            }
            5 -> {
                println("Thank you! Have a great day.")
            }
            else -> {
                println("Invalid input. Please try again.")
            }
        }
    }

}