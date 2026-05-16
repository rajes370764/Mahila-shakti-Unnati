package com.mahila.shakti.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.mahila.shakti.data.local.dao.LoanDao
import com.mahila.shakti.data.local.dao.MemberDao
import com.mahila.shakti.data.local.dao.SavingsDao
import com.mahila.shakti.data.local.entity.LoanEntity
import com.mahila.shakti.data.local.entity.MemberEntity
import com.mahila.shakti.data.local.entity.SavingsEntity

@Database(
    entities = [
        MemberEntity::class,
        LoanEntity::class,
        SavingsEntity::class
    ],
    version = 1,
    exportSchema = false
)
@TypeConverters(Converters::class)
abstract class AppDatabase : RoomDatabase() {
    abstract fun memberDao(): MemberDao
    abstract fun loanDao(): LoanDao
    abstract fun savingsDao(): SavingsDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getDatabase(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "mahila_db"
                ).build()
                INSTANCE = instance
                instance
            }
        }
    }
}
