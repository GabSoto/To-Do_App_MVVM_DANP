package com.example.todoapp.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

/**
 * Base de datos Room.
 * Principio SRP: gestiona únicamente la instancia de la base de datos.
 * Patrón Singleton para evitar múltiples instancias.
 */
@Database(
    entities = [TareaEntity::class],
    version = 1,
    exportSchema = false
)
abstract class TareaDatabase : RoomDatabase() {

    abstract fun tareaDao(): TareaDao

    companion object {
        @Volatile
        private var INSTANCE: TareaDatabase? = null

        fun getInstance(context: Context): TareaDatabase {
            return INSTANCE ?: synchronized(this) {
                Room.databaseBuilder(
                    context.applicationContext,
                    TareaDatabase::class.java,
                    "tarea_database"
                ).build().also { INSTANCE = it }
            }
        }
    }
}