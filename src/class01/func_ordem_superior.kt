package class01

fun sum(a: Int, b: Int): Int = a + b
fun subtraction(a: Int, b: Int): Int = a - b
fun multiply(a: Int, b: Int): Int = a * b

fun mathOperation(a: Int, b: Int, operation: (Int, Int) -> Int): Int {
    return operation(a,b)
}

fun main(){
    println(mathOperation(a = 10, b = 23, operation = ::sum))
    println(mathOperation(a = 10, b = 23, operation = ::subtraction))
    println(mathOperation(a = 10, b = 23, operation = ::multiply))
}