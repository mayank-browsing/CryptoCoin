package `in`.clean.casample_1.di

import android.content.Context
import androidx.room.Room
import androidx.room.RoomDatabase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import `in`.clean.casample_1.commons.ApiEndPoints
import `in`.clean.casample_1.data.local.CoinsDao
import `in`.clean.casample_1.data.remote.PaprikaApiClient
import `in`.clean.casample_1.data.repository.CoinRepositoryImpl
import `in`.clean.casample_1.domain.repository.CoinsRepository
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    @Provides
    @Singleton
    fun providesApiClient(): PaprikaApiClient {
        return Retrofit.Builder()
            .baseUrl(ApiEndPoints.BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(PaprikaApiClient::class.java)
    }

    @Provides
    @Singleton
    fun providesCoinRepository(apiClient: PaprikaApiClient): CoinsRepository {
        return CoinRepositoryImpl(apiClient)
    }

    @Provides
    @Singleton
    fun provideDatabase(
        @ApplicationContext context: Context
    ): CoinsDatabase {
        return Room.databaseBuilder(
            context,
            CoinsDatabase::class.java,
            "coins.db"
        ).build()
    }

    @Provides
    fun provideCoinsDao(
        database: CoinsDatabase
    ): CoinsDao {
        return database.dao
    }

}