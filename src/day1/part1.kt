package day1

import java.io.File
import java.io.FileInputStream
import java.nio.charset.Charset


fun main() {
    val data = FileInputStream(File("C:\\Users\\mint\\Desktop\\AdventOfCode\\resources\\data.txt")).bufferedReader(Charset.defaultCharset())
    val count = mutableMapOf<Int, Int>()

    data.forEachLine {
        count[it.toInt()] = count[it.toInt()]?.plus(1) ?: 1
    }

    val resultingCounts = count.toList().sortedByDescending { (_, value) -> value }.toMap()
    val wantedValues = resultingCounts.keys.chunked(3)[0]

    val result = wantedValues.reduce { acc, i -> acc * i }
    println(result)

}
