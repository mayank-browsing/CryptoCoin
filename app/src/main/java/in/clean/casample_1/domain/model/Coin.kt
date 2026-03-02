package `in`.clean.casample_1.domain.model

import androidx.room.Entity
import androidx.room.PrimaryKey

data class Coin(
    val id: String,
    val isActive: Boolean,
    val name: String,
    val rank: Int,
    val symbol: String
)