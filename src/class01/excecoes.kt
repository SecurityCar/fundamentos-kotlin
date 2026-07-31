package class01

fun main(){

    var x = 1

    try {
        x = 1/0
    }catch (e: ArithmeticException){
        println("Arithmetic expression error.")
    }finally {
        println("The sky is really blue today.")
    }
}