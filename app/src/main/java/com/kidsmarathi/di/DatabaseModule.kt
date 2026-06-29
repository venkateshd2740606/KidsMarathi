package com.kidsmarathi.di

import android.content.Context
import androidx.room.Room
import com.kidsmarathi.data.local.database.KidsMarathiDatabase
import com.kidsmarathi.data.local.database.dao.AchievementDao
import com.kidsmarathi.data.local.database.dao.ChallengeDao
import com.kidsmarathi.data.local.database.dao.EconomyDao
import com.kidsmarathi.data.local.database.dao.GameDao
import com.kidsmarathi.data.local.database.dao.ProfileDao
import com.kidsmarathi.data.local.database.dao.StatsDao
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Provides
    @Singleton
    fun provideDatabase(@ApplicationContext context: Context): KidsMarathiDatabase =
        Room.databaseBuilder(context, KidsMarathiDatabase::class.java, "kidsmarathi.db")
            .fallbackToDestructiveMigration()
            .build()

    @Provides fun provideGameDao(db: KidsMarathiDatabase): GameDao = db.gameDao()
    @Provides fun provideStatsDao(db: KidsMarathiDatabase): StatsDao = db.statsDao()
    @Provides fun provideAchievementDao(db: KidsMarathiDatabase): AchievementDao = db.achievementDao()
    @Provides fun provideChallengeDao(db: KidsMarathiDatabase): ChallengeDao = db.challengeDao()
    @Provides fun provideEconomyDao(db: KidsMarathiDatabase): EconomyDao = db.economyDao()
    @Provides fun provideProfileDao(db: KidsMarathiDatabase): ProfileDao = db.profileDao()
}
