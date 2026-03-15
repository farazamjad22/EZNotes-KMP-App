package com.eznotes.ui.addnote

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.eznotes.data.NoteDao
import com.eznotes.data.NoteEntity
import kotlinx.coroutines.launch
import kotlinx.datetime.Clock

class AddNoteViewModel(
    private val noteDao: NoteDao,
    savedStateHandle: SavedStateHandle
) : ViewModel() {

    private val noteId: Long = savedStateHandle.get<Long>("noteId") ?: -1L
    val isEditMode: Boolean = noteId != -1L

    var title by mutableStateOf("")
        private set

    var content by mutableStateOf("")
        private set

    private var originalCreatedAt: Long = 0L

    init {
        if (isEditMode) {
            viewModelScope.launch {
                noteDao.getNoteById(noteId)?.let { note ->
                    title = note.title
                    content = note.content
                    originalCreatedAt = note.createdAt
                }
            }
        }
    }

    fun onTitleChange(newTitle: String) {
        title = newTitle
    }

    fun onContentChange(newContent: String) {
        content = newContent
    }

    fun saveNote(onSaved: () -> Unit) {
        if (title.isBlank() && content.isBlank()) return

        viewModelScope.launch {
            if (isEditMode) {
                val note = NoteEntity(
                    id = noteId,
                    title = title.trim().ifBlank { "Untitled" },
                    content = content.trim(),
                    createdAt = originalCreatedAt
                )
                noteDao.upsertNote(note)
            } else {
                val note = NoteEntity(
                    title = title.trim().ifBlank { "Untitled" },
                    content = content.trim(),
                    createdAt = Clock.System.now().toEpochMilliseconds()
                )
                noteDao.insertNote(note)
            }
            onSaved()
        }
    }
}
