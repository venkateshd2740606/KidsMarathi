package com.kidsmarathi.engine

import com.kidsmarathi.domain.model.MarathiAlphabetEntry

object MarathiAlphabetBank {

    val all: List<MarathiAlphabetEntry> = listOf(
        entry("अ", "a", "अंजीर", "Fig", "🍇", listOf("आ", "इ", "उ")),
        entry("आ", "aa", "आई", "Mother", "👩", listOf("अ", "ई", "ऊ")),
        entry("इ", "i", "इमारत", "Building", "🏢", listOf("ई", "ए", "अ")),
        entry("ई", "ii", "ईड", "Brick", "🧱", listOf("इ", "ऐ", "ओ")),
        entry("उ", "u", "उंबर", "Fig tree", "🌳", listOf("ऊ", "अ", "ए")),
        entry("ऊ", "uu", "ऊन", "Wool", "🧶", listOf("उ", "ओ", "आ")),
        entry("ए", "e", "एरंड", "Castor", "🌱", listOf("ऐ", "इ", "ओ")),
        entry("ऐ", "ai", "ऐनक", "Glasses", "👓", listOf("ए", "ओ", "ई")),
        entry("ओ", "o", "ओळ", "Cave", "🕳️", listOf("औ", "उ", "ए")),
        entry("औ", "au", "औषध", "Medicine", "💊", listOf("ओ", "आ", "ऐ")),
        entry("क", "ka", "कमळ", "Lotus", "🪷", listOf("ख", "ग", "च")),
        entry("ख", "kha", "खजूर", "Dates", "🌴", listOf("क", "ग", "घ")),
        entry("ग", "ga", "गाय", "Cow", "🐄", listOf("क", "ख", "घ"),),
    )

    fun byIndex(index: Int): MarathiAlphabetEntry = all[index.coerceIn(0, all.lastIndex)]

    fun byLetter(letter: String): MarathiAlphabetEntry? =
        all.firstOrNull { it.letter == letter }

    private fun entry(
        letter: String,
        romanization: String,
        exampleWord: String,
        meaning: String,
        emoji: String,
        distractors: List<String>
    ): MarathiAlphabetEntry = MarathiAlphabetEntry(
        letter = letter,
        romanization = romanization,
        exampleWord = exampleWord,
        meaning = meaning,
        emoji = emoji,
        quizDistractors = distractors
    )
}
