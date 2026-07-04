package com.hussaintt55.rickmorty.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "characters")
data class CharacterEntity(
    @PrimaryKey
    val id: Int,
    val name: String,
    val status: String,
    val species: String,
    val gender: String,
    val image: String,
    val originId: Int,
    val originName: String,
    val locationId: Int,
    val locationName: String
)
