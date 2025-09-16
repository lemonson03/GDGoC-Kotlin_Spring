package com.example.demo.chapter2;

fun main(){
    val person = Person("BB",true)
    println(person.name)
    println(person.isStudent)
    person.isStudent=false
    println(person.isStudent)
}
