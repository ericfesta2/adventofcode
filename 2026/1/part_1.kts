import java.io.File

typealias KMostCommonRecord = Pair<Int, Int>

fun generateNextKMostCommonList(
    lastKMostCommonList: List<KMostCommonRecord>,
    nextFreqRecord: KMostCommonRecord
): List<KMostCommonRecord> {
    val [num, freq] = nextFreqRecord
    val newKMostCommonList = MutableList<KMostCommonRecord>(lastKMostCommonList.size) { Pair(-1, -1) }

    // Find the first frequency in the previous k-most-common list that's less than the frequency of the next entry
    val currGreaterThanIdx = lastKMostCommonList.indexOfFirst { freq > it.second }

    return if (currGreaterThanIdx != -1) {
        // If this ID's frequency is higher than any of the currently-tracked k-most-common entries,
        // splice it into the running list and evict the previous kth-most-common entry
        for (i in (0..<currGreaterThanIdx)) {
            newKMostCommonList[i] = lastKMostCommonList[i]
        }

        newKMostCommonList[currGreaterThanIdx] = Pair(num, freq)

        for (i in (currGreaterThanIdx + 1..<lastKMostCommonList.size - 1)) {
            newKMostCommonList[i] = lastKMostCommonList[i]
        }

        newKMostCommonList
    } else {
        lastKMostCommonList
    }
}

fun getMostCommonIDs(k: Int, inputFilePath: String): List<Int> {
    val freqs = mutableMapOf<Int, Int>()

    File(inputFilePath).forEachLine { line ->
        val num = line.toInt()
        freqs[num] = (freqs[num] ?: 0) + 1
    }

    var kMostCommonList = List<KMostCommonRecord>(k) { Pair(-1, -1) }

    for ([num, freq] in freqs) {
        kMostCommonList = generateNextKMostCommonList(kMostCommonList, Pair(num, freq))
    }

    return kMostCommonList.map { [num, _] -> num }
}

println(getMostCommonIDs(3, "input.txt").fold(1) { acc, el -> acc * el })
