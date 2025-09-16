package com.example.demo.chapter2

import java.awt.Color
import java.awt.Color.BLUE
import java.awt.Color.ORANGE

class color {
}
enum class Color(
    val r: Int, val g: Int, val b: Int
){
    RED (255,0,0),
    ORANGE(255,165,0),
    YELLOW(255,255,0),
    GREEN(0,255,0),
    BLUE(0, 255,0),
    INDIGO(0,255,0),
    VIOLET(1,255,0);

}
fun getMnemonic(color: Color) =
    when (color) {
        Color.RED -> "Richard"
        Color.ORANGE -> "Of"
        Color.GREEN -> "Gave"
        Color.BLUE -> "Battle"
        Color.CYAN -> "Cave"
        Color.YELLOW -> "Yell"
        else -> "Unknown"
    }

fun mix(c1:Color, c2:Color) =
    when (setOf(c1, c2)) {
        setOf(Color.RED, Color.YELLOW) -> Color.ORANGE
        setOf(Color.YELLOW, Color.BLUE) -> Color.GREEN

        else -> "Dirty Color"
    }
fun main(){
    println(mix(BLUE,ORANGE))
}