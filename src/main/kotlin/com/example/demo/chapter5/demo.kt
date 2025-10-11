package com.example.demo.chapter5

fun alphabet() = with(StringBuilder()){
    for (letter in 'A'..'Z') {
        append(letter)
    }
    append("\nNow I know the alphabet!")
    toString()
}
fun applyalpha () = StringBuilder().apply{
    for (letter in 'A'..'Z') {
        append(letter)
    }
    append("\nNow I know the alphabet!")
}.toString()

fun main(){
    val fruits = listOf("Apple", "Bannana", "Cherry")
    val uppercaseFruits = mutableListOf<String>()
    val reversedLongFruits = fruits.map {it.uppercase()}
        .also{uppercaseFruits.addAll(it)}
        .filter{it.length>3}
        .also{println(it)}
        .reversed()
}