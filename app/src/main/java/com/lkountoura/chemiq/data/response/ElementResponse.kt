package com.lkountoura.chemiq.data.response

import kotlinx.serialization.Serializable

@Serializable
data class ElementResponse(
    val z: Int,
    val symbol: String,
    val nameGr: String,
    val period: Int,
    val groupNo: Int,
    val category: String
)