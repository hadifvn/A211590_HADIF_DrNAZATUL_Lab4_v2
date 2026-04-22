package com.example.a211590_hadif_drnazatul_lab4.screen

data class Lab4Data(
    val title: String = "",
    val content: String = ""
)

fun generateContent(title: String): String {
    if (title.isBlank()) return "Please enter a title."

    return """
CHAPTER 1: INTRODUCTION

1.1 Background of Study
This study focuses on "$title". The purpose of this research is to explore and analyze the topic.

1.2 Problem Statement
Students often face difficulties understanding "$title", which affects their academic performance.

1.3 Objectives
- To study "$title"
- To identify challenges
- To propose solutions
    """.trimIndent()
}
