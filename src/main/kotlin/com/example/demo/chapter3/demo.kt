package com.example.demo.chapter3

fun main(){
    val set = setOf(1,1,1)
    val list = listOf(1,2,3,4)
    val map = listOf(1 to "one", 2 to "two", 3 to "three")
    println(set.javaClass)
    println(list.javaClass)
    println(map.javaClass)
    val strings = listOf("one", "two", "three")
    strings.last()
    val numbers = setOf(1,2,3,4)
    println(numbers.sum())
}