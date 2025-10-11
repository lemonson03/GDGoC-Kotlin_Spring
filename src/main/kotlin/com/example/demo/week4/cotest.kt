package com.example.demo.week4

import kotlin.time.Duration
import kotlin.time.DurationUnit
import kotlin.time.toDuration


infix fun <T> T.should(matcher: Matcher<T>) = matcher.test(this)

interface Matcher<T> {
    fun test(value: T)
}
fun startWith(prefix: String): Matcher<String>  {

    return object: Matcher<String> {
        override fun test(value: String) {
            if(!value.startsWith(prefix)){
                throw AssertionError();
            }
        }
    }

}

val Int.days: Duration
    get() = this.toDuration(DurationUnit.DAYS)
val Int.hours: Duration
    get()= this.toDuration(DurationUnit.HOURS)