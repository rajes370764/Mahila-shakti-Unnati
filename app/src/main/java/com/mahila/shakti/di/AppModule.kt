package com.mahila.shakti.di

import android.app.Application
import androidx.room.Room
import com.mahila.shakti.data.local.AppDatabase
import com.mahila.shakti.data.local.dao.LoanDao
import com.mahila.shakti.data.local.dao.MemberDao
import com.mahila.shakti.data.local.dao.SavingsDao
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    @Provides
    @Singleton
    fun provideDatabase(
        app: Application
    ): AppDatabase {
        return Room.databaseBuilder(
            app,
            AppDatabase::class.java,
            "mahila_db"
        ).build()
    }

    @Provides
    fun provideMemberDao(db: AppDatabase): MemberDao = db.memberDao()

    @Provides
    fun provideLoanDao(db: AppDatabase): LoanDao = db.loanDao()

    @Provides
    fun provideSavingsDao(db: AppDatabase): SavingsDao = db.savingsDao()
}
