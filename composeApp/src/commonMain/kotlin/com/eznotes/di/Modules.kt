package com.eznotes.di

import androidx.room.RoomDatabase
import androidx.sqlite.driver.bundled.BundledSQLiteDriver
import com.eznotes.data.NoteDatabase
import com.eznotes.ui.addnote.AddNoteViewModel
import com.eznotes.ui.home.HomeViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.IO
import org.koin.core.module.Module
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

fun databaseModule(builder: RoomDatabase.Builder<NoteDatabase>) = module {
    single<NoteDatabase> {
        builder
            .fallbackToDestructiveMigrationOnDowngrade(true)
            .setDriver(BundledSQLiteDriver())
            .setQueryCoroutineContext(Dispatchers.IO)
            .build()
    }
    single { get<NoteDatabase>().noteDao() }
}

val viewModelModule = module {
    viewModelOf(::HomeViewModel)
    viewModelOf(::AddNoteViewModel)
}

fun appModules(builder: RoomDatabase.Builder<NoteDatabase>): List<Module> {
    return listOf(databaseModule(builder), viewModelModule)
}
