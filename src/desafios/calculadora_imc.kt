package desafios

import desafios.BMIClassification.Companion.generateClassification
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


enum class BMIClassification(val description: String){
    UNKNOWN("Desconhecido."),
    UNDERWEIGHT("Abaixo do peso."),
    IDEAL_WEIGHT("Peso ideal"),
    OVERWEIGHT("Sobrepeso."),
    CLASS_I_OBESITY("Obesidade Grau 1."),
    CLASS_II_OBESITY("Obesidade Grau 2."),
    CLASS_III_OBESITY("Obesidade Grau 3.");

    companion object{
        fun generateClassification(imc: Double): BMIClassification{
            return when {
                imc < 18.5 -> UNDERWEIGHT
                imc in 18.5..24.9 -> IDEAL_WEIGHT
                imc in 25.0..29.9 -> OVERWEIGHT
                imc in 30.0..34.9 -> CLASS_I_OBESITY
                imc in 35.0..39.9 -> CLASS_II_OBESITY
                imc > 39.9 -> CLASS_III_OBESITY
                else -> UNKNOWN
            }
        }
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

    val bmi = calculateIMC(weight!!, height!!)
    val classification = generateClassification(bmi)

    println("O seu IMC é ${"%.1f".format(bmi)} e sua classificação é ${classification.description}")
}