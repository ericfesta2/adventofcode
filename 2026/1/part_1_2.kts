import java.io.File

typealias KMostCommonRecord = Pair<Int, Int>

fun getMostCommonIDs(inputFilePath: String): List<Int> {
    val freqs = mutableMapOf<Int, Int>()

    File(inputFilePath).forEachLine { line ->
        val num = line.toInt()
        freqs[num] = (freqs[num] ?: 0) + 1
    }

    return freqs.toList().sortedByDescending { [_, value] -> value }.map { [num, _] -> num }
}

val mostCommonIDsByFreq = getMostCommonIDs("input.txt")

println("Product of most frequent IDs: ${mostCommonIDsByFreq.take(3).fold(1) { acc, el -> acc * el }}")
println("Product of least frequent IDs: ${mostCommonIDsByFreq.takeLast(3).fold(1) { acc, el -> acc * el }}")
