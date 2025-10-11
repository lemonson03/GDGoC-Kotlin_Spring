package com.example.demo.chapter4

import com.example.demo.chapter2.Person
import java.io.File

interface Clickable{
    fun click()
}
interface Focusable{
    fun setFocus(b: Boolean) =
        println("I ${if (b) "got" else "lost"} focus.")
        fun showOff() = println("I'm focusable!")

}
class Button: Clickable{
    override fun click() = println("I was clicked")
}
class Customer (val name : String, val postalCode: Int){
    override fun toString() = "Customer (name = $name, postlCode = $postalCode)"



}
class Person(val name: String, val age: Int){
    override fun toString() = "Person (name = $name, age = $age)"

}
object CaseInsensitiveFileComparator : Comparator<File> {
    override fun compare(o1: File, o2: File): Int {
        return o1.path.compareTo(o2.path, ignoreCase = true)
    }
}
@JvmInline
value class UsdCent(val amount: Int)
fun main(){
    Button().click()

    val customer1 = Customer("John", 34)
    println(customer1)


}