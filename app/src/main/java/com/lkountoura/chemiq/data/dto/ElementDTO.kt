package com.lkountoura.chemiq.data.dto

data class ElementDTO(
    val z: Int,
    val symbol: String,
    val name: String,
    val period: Int,
    val group: Int,
    val category: String
)