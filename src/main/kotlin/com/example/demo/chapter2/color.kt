package com.example.demo.chapter2

// ❌ import java.awt.Color  <-- 전부 제거 (헷갈림 방지)

enum class Color(val r: Int, val g: Int, val b: Int) {
    RED(255, 0, 0),
    ORANGE(255, 165, 0),
    YELLOW(255, 255, 0),
    GREEN(0, 255, 0),
    BLUE(0, 0, 255),
    INDIGO(75, 0, 130),
    VIOLET(238, 130, 238);

    // 24bit RGB 조합 (양수 유지)
    fun rgb() = ((r and 0xFF) shl 16) or ((g and 0xFF) shl 8) or (b and 0xFF)

    // 보기 좋게 헥스 문자열도 하나
    val hex: String get() = "#%02X%02X%02X".format(r, g, b)
}

fun main() {
    println(Color.BLUE.rgb()) // ← 함수이므로 () 필요
    println(Color.BLUE.hex)   // → #0000FF
}
