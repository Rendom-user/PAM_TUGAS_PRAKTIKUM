package com.example.myprofileapp

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertTrue

class ProfileViewModelTest {
    @Test
    fun editSaveCancelAndTheme() {
        val model = ProfileViewModel()
        model.edit()
        model.updateDraft(model.uiState.draft.copy(name = "Nama baru"))
        assertEquals("Hezkiel", model.uiState.profile.name)
        model.save()
        assertEquals("Nama baru", model.uiState.profile.name)
        assertFalse(model.uiState.isEditing)
        model.edit()
        model.updateDraft(model.uiState.draft.copy(name = "Dibatalkan"))
        model.cancel()
        assertEquals("Nama baru", model.uiState.profile.name)
        model.setDarkMode(true)
        assertTrue(model.uiState.darkMode)
    }
}
