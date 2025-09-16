package com.example.demo.chapter2

import java.io.BufferedReader

interface Expr
class Num(val value: Int) : Expr
class Sum(val left: Expr, val right: Expr) : Expr


fun eval(e: Expr): Int {
    if(e is Num){
        val n = e as Num
        return n.value

    }
    if(e is Sum){
        return eval(e.right) + eval(e.left)

    }
throw IllegalArgumentException("Unknown expression")
}

fun evalWithLogging(e: Expr): Int =
    when(e){
        is Num -> {
            println("num: ${e.value}")
            e.value
        }
        is Sum -> {
            val left = evalWithLogging(e.left)
            val right = evalWithLogging(e.right)
            println("sum: $left + $right")
            left + right
        }
        else-> throw IllegalArgumentException("Unknown expression")
    }

fun fizzBuzz(i: Int)= when{
    i%15==0 -> "FizzBuzz"
    i%3==0 -> "Fizz"
    else -> "$i";
}
fun recognize(c:Char) = when(c){
    in '0'..'9' -> "It's a digit!"
    in 'a'..'f' -> "It's a letter!"
    else -> "I don't know"


}
fun readNumber(reader: BufferedReader) : Int? {
    try{
        val line = reader.readLine()
        return Integer.parseInt(line)
    }
    catch(e:Exception){
        return null
    }
    finally {
        reader.close()
    }
}
fun trySick(reader: BufferedReader) {
    val number = try{
        Integer.parseInt(reader.readLine())
    }
    catch(e:Exception){
        return
    }
    println(number)
}

fun main(){
  val binaryReps = mutableMapOf<Char, String>()
    for(char in 'A'..'F'){
        val binary = char.code.toString(radix=2)
        binaryReps[char] = binary
    }
    for((letter,binary) in binaryReps){
        println("$letter = $binary")
    }
}