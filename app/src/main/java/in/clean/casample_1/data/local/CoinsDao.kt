package `in`.clean.casample_1.data.local

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Query
import androidx.room.Upsert
import `in`.clean.casample_1.data.remote.dto.CoinDto
import kotlinx.coroutines.flow.Flow
import java.lang.annotation.RetentionPolicy

@Dao
interface CoinsDao {

    @Upsert
    suspend fun upsertCoin(coin: CoinDto)

    @Delete
    suspend fun deleteCoin(id: Int)

    @Query("SELECT * From coins_table ORDER BY name DESC")
    fun getCoinsList(): Flow<List<CoinDto>>

}