package `in`.clean.casample_1.data.remote.dto

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.google.gson.annotations.SerializedName
import `in`.clean.casample_1.commons.Constants.COINS_TABLE
import `in`.clean.casample_1.domain.model.Coin


@Entity(tableName = COINS_TABLE)
data class CoinDto(
    @PrimaryKey
    val id: String,
    @SerializedName("is_active")
    val isActive: Boolean,
    @SerializedName("is_new")
    val isNew: Boolean,
    val name: String,
    val rank: Int,
    val symbol: String,
    val type: String
)

fun CoinDto.toCoin(): Coin {
    return Coin(
        id = id,
        isActive = isActive,
        name = name,
        rank = rank,
        symbol = symbol
    )
}