package com.example.mo_32_1_daniil_list.database

import android.content.Context
import com.example.mo_32_1_daniil_list.data.Faculty
import com.example.mo_32_1_daniil_list.data.Group
import com.example.mo_32_1_daniil_list.data.Student
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.TypeConverters

@Database(
    entities = [
        Faculty::class,
        Group::class,
        Student::class],
    version = 1,
    exportSchema = false
)
@TypeConverters(ListTypeConverters::class)

abstract class ListDatabase: RoomDatabase() {
    abstract fun listDAO(): ListDAO

    companion object {
        @Volatile
        private var INSTANCE: ListDatabase? = null

        fun getDatabase(context: Context): ListDatabase {
            return INSTANCE ?: synchronized(this) {
                buildDatabase(context).also {INSTANCE = it}
            }
        }

        /*
        val MIGRATION_2_3= object : Migration(2, 3) {
            override fun migrate(databaseL SupportSQLiteDatabase) {
            ...
            }
        }
        */

        private fun buildDatabase(context: Context) = Room.databaseBuilder(
            context,
            ListDatabase::class.java,
            "list_database"
        ).fallbackToDestructiveMigration(false)
            //.addMigrations(MIGRATION_2_3)
            .build()
    }
}