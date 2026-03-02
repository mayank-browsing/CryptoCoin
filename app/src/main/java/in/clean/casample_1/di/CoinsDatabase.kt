package `in`.clean.casample_1.di

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import `in`.clean.casample_1.data.local.CoinsDao
import `in`.clean.casample_1.data.remote.dto.CoinDto

@Database(
    entities = [CoinDto::class],
    version = 0
)
abstract class CoinsDatabase: RoomDatabase() {

    abstract val dao: CoinsDao

}