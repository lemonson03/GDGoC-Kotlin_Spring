package com.example.demo.coroutine

import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking

import kotlin.concurrent.thread
import kotlin.time.Duration.Companion.milliseconds


fun main() = runBlocking{
 println  {"FIRST COROUTINE"}
    launch{
        println("SECOND COROUTINE")
        delay(100.milliseconds)
        println("THE SECOND COROUTINE IS DOING")
    }
    launch{
        println("THE THIRD COROUTINE RUN")
    }
    println("THE FIRST COROUTINE HAS LAUNCHED 2 more coroutines END")
}