package class01

class Person(val name: String, val age: Int){
    fun work(){
        println("Working...")
    }
}

fun main(){

    val jose: Person = Person("Jose", 19)
    println(jose)
    jose.work()
}