package com.example.demo.week4
import kotlinx.html.stream.createHTML
import kotlinx.html.*


fun createAnotherTable() = createHTML().table{
    val numbers = mapOf(1 to "one", 2 to "two", 3 to "three")
    for((num, string) in numbers){
        tr{
            td{+ "$num"}
            td{+string}
        }

    }

}

fun buildString(
    builderAction: (StringBuilder) -> Unit
): String
{
    val sb = StringBuilder()
    builderAction(sb)
    return sb.toString()


}
val appendExcl: StringBuilder.() -> Unit = {
    {this.append("Hello, ")}
}
fun main(){
    val s = buildString {
        it.append("Hello, ")
        it.append("World!")
    }
    val StringB = StringBuilder("Q")
    StringB.appendExcl()
    println(StringB)
    println(s)

}

