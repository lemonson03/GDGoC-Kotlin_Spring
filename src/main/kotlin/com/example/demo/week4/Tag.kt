package com.example.demo.week4

import kotlinx.html.stream.createHTML
import kotlinx.html.table
import kotlinx.html.td
import kotlinx.html.tr

open class Tag {
    val children = mutableListOf<Tag>()

    protected fun <T : Tag> initTag(tag: T, init: T.() -> Unit): T {
        tag.init()
        children.add(tag)
        return tag
    }
}

class Table : Tag() {
    fun tr(init: Tr.() -> Unit) = initTag(Tr(), init)
}

class Tr : Tag() {
    fun td(init: Td.() -> Unit) = initTag(Td(), init)
}

class Td : Tag() {
    var text: String = ""
}

// DSL entry
fun table(init: Table.() -> Unit): Table = Table().apply(init)

fun createSimpleTable() = createHTML().table{
    this@table.tr {
        (this@tr).td{
            + "cell"
        }
    }
}
// 사용 예
fun demo() {
    val t = table {
        tr {
            td { text = "hello" }
            td { text = "world" }
        }
    }
    println(t.children.size) // 1 (TR 하나)
}
