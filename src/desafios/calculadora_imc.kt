package desafios

import kotlin.math.pow

fun validateWeight(weight: Double?): Boolean {
    return weight != null && weight >= 0
}

fun validateHeight(height: Double?): Boolean {
    return height != null && height >= 0
}

fun calculateIMC(weight: Double, height: Double): Double{
    return weight / height.pow(2)
}

fun classifyingIMC(imc:Double): String{
    return when{
        imc < 18.5 -> "Abaixo do peso."
        imc in 18.5..24.9 -> "Peso ideal."
        imc in 25.0..29.9 -> "Sobrepeso."
        imc in 30.0..34.9 -> "Obesidade Grau 1."
        imc in 35.0..39.9 -> "Obesidade Grau 2."
        imc > 39.9 -> "Obesidade Grau 3."
        else -> "Desconhecido"
    }
}

fun main() {

    println("== Calculadora de IMC ==")
    print("Informe o seu peso em kg: ")

    val weight = readlnOrNull()?.toDoubleOrNull()

    if(!validateWeight(weight)){
        println("O peso inserido é inválido.")
        return
    }

    print("Informe o sua altura em kg: ")
    val height = readlnOrNull()?.toDoubleOrNull()

    if(!validateHeight(height)){
        println("A altura inserida é inválida.")
        return
    }

    val imc = calculateIMC(weight!!, height!!)
    val classification = classifyingIMC(imc)

    println("O seu IMC é ${"%.1f".format(imc)} e sua classificação é ${classification}")
}