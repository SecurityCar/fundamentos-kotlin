package desafios

fun main(){
    println("Insira o preço por litro da GASOLINA: ")
    print("R$")
    val gasPrice = readlnOrNull()?.toDoubleOrNull()

    println("Insira o preço por litro do ETANOL: ")
    print("R$")
    val etanolPrice = readlnOrNull()?.toDoubleOrNull()

    if(gasPrice == null || etanolPrice == null){
        println("Os valores inseridos são inválidos.")
        return
    }

    val fuelRatio = etanolPrice / gasPrice
    println (when {
        fuelRatio < 0.7 -> "Etanol é mais econômico."
        fuelRatio > 0.7 -> "Gasolina é mais econômico."
        else -> "Ambos os combustíveis possuem o mesmo custo-benefício."
    })
}