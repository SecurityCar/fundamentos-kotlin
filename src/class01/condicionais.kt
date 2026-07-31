package class01

fun main(){
    val x = 100
    val y = 101

    if(x > y){
        println("O valor de x é maior que o valor de y")
    }else if(x < y){
        println("O valor de x é menor que o de y")
    }else{
        println("O valor de x e o valor de y são exatamente iguais")
    }

    var result = when(y){
        in 1..100 -> "1..100"
        100 -> "O valor de y é igual a 100"
        in 101..200 -> "101..200"
        else -> "else"
    }

    println(result)
}