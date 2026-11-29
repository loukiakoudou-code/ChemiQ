package com.lkountoura.chemiq.database.entities

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "element")
data class ElementEntity(
    @PrimaryKey
    val z: Int,
    val symbol: String,
    val nameGr: String,
    val period: Int,
    val groupNo: Int,
    val category: String
)