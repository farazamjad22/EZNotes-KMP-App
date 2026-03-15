package com.eznotes

import android.content.Context
import androidx.room.Room
import androidx.room.RoomDatabase
import com.eznotes.data.NoteDatabase

fun getDatabaseBuilder(context: Context): RoomDatabase.Builder<NoteDatabase> {
    val dbFile = context.applicationContext.getDatabasePath("eznotes.db")
    return Room.databaseBuilder<NoteDatabase>(
        context = context.applicationContext,
        name = dbFile.absolutePath
    )
}
