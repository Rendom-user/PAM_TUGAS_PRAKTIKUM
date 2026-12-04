package com.example.myprofileapp

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewmodel.compose.viewModel
import org.jetbrains.compose.resources.painterResource
import myprofileapp.shared.generated.resources.Res
import myprofileapp.shared.generated.resources.foto_profil

data class ProfileData(
    val name: String = "Hezkiel",
    val bio: String = "Informatics Student | Mobile Developer Enthusiast",
    val email: String = "hezkiel.12140118@student.itera.ac.id",
    val phone: String = "089651482735",
    val location: String = "Lampung, Bandar Lampung"
)

data class ProfileUiState(
    val profile: ProfileData = ProfileData(),
    val draft: ProfileData = ProfileData(),
    val isEditing: Boolean = false,
    val darkMode: Boolean = false,
    val showContactInfo: Boolean = false
)

class ProfileViewModel : ViewModel() {
    var uiState by mutableStateOf(ProfileUiState())
        private set

    fun edit() { uiState = uiState.copy(isEditing = true, draft = uiState.profile) }
    fun updateDraft(profile: ProfileData) { uiState = uiState.copy(draft = profile) }
    fun save() { uiState = uiState.copy(profile = uiState.draft, isEditing = false) }
    fun cancel() { uiState = uiState.copy(isEditing = false, draft = uiState.profile) }
    fun setDarkMode(enabled: Boolean) { uiState = uiState.copy(darkMode = enabled) }
    fun toggleContactInfo() { uiState = uiState.copy(showContactInfo = !uiState.showContactInfo) }
}

@Composable
@Preview
fun App() {
    val model: ProfileViewModel = viewModel { ProfileViewModel() }
    val state = model.uiState
    MaterialTheme(colorScheme = if (state.darkMode) darkColorScheme() else lightColorScheme()) {
        // Layout 1: Column (Vertical Layout)
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(MaterialTheme.colorScheme.background)
                .safeContentPadding()
                .verticalScroll(rememberScrollState())
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text("Dark mode")
                Spacer(Modifier.width(8.dp))
                Switch(checked = state.darkMode, onCheckedChange = model::setDarkMode)
            }
            ProfileHeader(
                name = state.profile.name,
                bio = state.profile.bio,
                imageRes = Res.drawable.foto_profil 
            )
            
            Spacer(modifier = Modifier.height(32.dp))
            
            if (state.isEditing) {
                ProfileEditForm(
                    draft = state.draft,
                    onDraftChange = model::updateDraft,
                    onSave = model::save,
                    onCancel = model::cancel
                )
            } else {
                Button(onClick = model::edit) { Text("Edit profil") }
            }

            Button(
                onClick = model::toggleContactInfo,
                modifier = Modifier.fillMaxWidth(0.7f)
            ) {
                Text(if (state.showContactInfo) "Hide Contact Info" else "Show Contact Info")
            }
            
            Spacer(modifier = Modifier.height(24.dp))
            
            // Bonus (+10%): AnimatedVisibility
            AnimatedVisibility(visible = state.showContactInfo) {
                // Custom Composable 2: ProfileCard
                ProfileCard {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(20.dp),
                        verticalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        Text(
                            text = "Contact Information",
                            fontWeight = FontWeight.Bold,
                            fontSize = 18.sp,
                            modifier = Modifier.padding(bottom = 4.dp),
                            color = MaterialTheme.colorScheme.primary
                        )
                        
                        // Custom Composable 3: InfoItem
                        InfoItem(icon = "✉️", text = state.profile.email)
                        InfoItem(icon = "📞", text = state.profile.phone)
                        InfoItem(icon = "📍", text = state.profile.location)
                    }
                }
            }
        }
    }
}

@Composable
fun ProfileEditForm(
    draft: ProfileData,
    onDraftChange: (ProfileData) -> Unit,
    onSave: () -> Unit,
    onCancel: () -> Unit
) {
    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        OutlinedTextField(value = draft.name, onValueChange = { onDraftChange(draft.copy(name = it)) }, label = { Text("Nama") })
        OutlinedTextField(value = draft.bio, onValueChange = { onDraftChange(draft.copy(bio = it)) }, label = { Text("Bio") })
        OutlinedTextField(value = draft.email, onValueChange = { onDraftChange(draft.copy(email = it)) }, label = { Text("Email") })
        OutlinedTextField(value = draft.phone, onValueChange = { onDraftChange(draft.copy(phone = it)) }, label = { Text("Telepon") })
        OutlinedTextField(value = draft.location, onValueChange = { onDraftChange(draft.copy(location = it)) }, label = { Text("Lokasi") })
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            Button(onClick = onSave, enabled = draft.name.isNotBlank()) { Text("Simpan") }
            TextButton(onClick = onCancel) { Text("Batal") }
        }
    }
}

// -----------------------------------------------------
// 3 Reusable Composable Functions
// -----------------------------------------------------

@Composable
fun ProfileHeader(name: String, bio: String, imageRes: org.jetbrains.compose.resources.DrawableResource) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier.fillMaxWidth()
    ) {
        // Layout 2: Box (Stack Layout)
        Box(
            modifier = Modifier
                .size(140.dp)
                .clip(CircleShape)
                .background(MaterialTheme.colorScheme.primaryContainer),
            contentAlignment = Alignment.Center
        ) {
            // Required component: Image
            Image(
                painter = painterResource(imageRes),
                contentDescription = "Profile Picture",
                modifier = Modifier
                    .fillMaxSize()
                    .clip(CircleShape),
                contentScale = ContentScale.Crop
            )
        }
        
        Spacer(modifier = Modifier.height(20.dp))
        
        // Required component: Text
        Text(
            text = name,
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.onBackground
        )
        
        Spacer(modifier = Modifier.height(8.dp))
        
        Text(
            text = bio,
            fontSize = 16.sp,
            color = MaterialTheme.colorScheme.onBackground,
            textAlign = TextAlign.Center,
            modifier = Modifier.padding(horizontal = 16.dp)
        )
    }
}

@Composable
fun ProfileCard(content: @Composable () -> Unit) {
    // Required component: Card
    Card(
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(defaultElevation = 8.dp),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceVariant
        )
    ) {
        content()
    }
}

@Composable
fun InfoItem(icon: String, text: String) {
    // Layout 3: Row (Horizontal Layout)
    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier.fillMaxWidth()
    ) {
        Text(
            text = icon,
            fontSize = 24.sp
        )
        
        Spacer(modifier = Modifier.width(16.dp))
        
        Text(
            text = text,
            fontSize = 16.sp,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}
