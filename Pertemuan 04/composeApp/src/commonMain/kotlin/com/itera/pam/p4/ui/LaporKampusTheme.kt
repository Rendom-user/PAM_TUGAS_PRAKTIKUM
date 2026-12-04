package com.itera.pam.p4.ui

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

object LaporKampusColors {
    val Maroon = Color(0xFF164B60)
    val MaroonDark = Color(0xFF103649)
    val MaroonSoft = Color(0xFFDCEEF0)
    val Gold = Color(0xFF267D78)
    val GoldSoft = Color(0xFFD8F1E8)
    val WarmBg = Color(0xFFF3F8F8)
    val CreamSurface = Color(0xFFE5F2EF)
    val CardWhite = Color(0xFFFFFFFF)
    val BorderSand = Color(0xFFD4E4E4)
    val TextPrimary = Color(0xFF18343D)
    val TextMuted = Color(0xFF587077)
}

private val LaporKampusColorScheme = lightColorScheme(
    primary = LaporKampusColors.Maroon,
    onPrimary = Color.White,
    primaryContainer = LaporKampusColors.MaroonSoft,
    onPrimaryContainer = LaporKampusColors.MaroonDark,
    secondary = LaporKampusColors.Gold,
    onSecondary = Color.White,
    secondaryContainer = LaporKampusColors.GoldSoft,
    background = LaporKampusColors.WarmBg,
    onBackground = LaporKampusColors.TextPrimary,
    surface = LaporKampusColors.CardWhite,
    onSurface = LaporKampusColors.TextPrimary,
    surfaceVariant = LaporKampusColors.CreamSurface,
    onSurfaceVariant = LaporKampusColors.TextMuted,
    outline = LaporKampusColors.BorderSand
)

@Composable
fun LaporKampusTheme(content: @Composable () -> Unit) {
    MaterialTheme(colorScheme = LaporKampusColorScheme, content = content)
}

data class MenuItemData(
    val badge: String,
    val title: String,
    val subtitle: String,
    val icon: ImageVector,
    val onClick: () -> Unit
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LaporKampusScreenShell(
    title: String,
    subtitle: String? = null,
    canNavigateBack: Boolean,
    onBack: () -> Unit,
    content: @Composable () -> Unit
) {
    LaporKampusTheme {
        Scaffold(
            containerColor = LaporKampusColors.WarmBg,
            topBar = {
                TopAppBar(
                    title = {
                        Column {
                            Text(title, fontWeight = FontWeight.Bold, style = MaterialTheme.typography.titleMedium)
                            if (subtitle != null) {
                                Text(subtitle, style = MaterialTheme.typography.labelSmall, color = Color.White.copy(alpha = 0.85f))
                            }
                        }
                    },
                    navigationIcon = {
                        if (canNavigateBack) {
                            IconButton(onClick = onBack) {
                                Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Kembali")
                            }
                        }
                    },
                    colors = TopAppBarDefaults.topAppBarColors(
                        containerColor = LaporKampusColors.Maroon,
                        titleContentColor = Color.White,
                        navigationIconContentColor = Color.White
                    )
                )
            }
        ) { innerPadding ->
            Box(modifier = Modifier.fillMaxSize().padding(innerPadding)) {
                content()
            }
        }
    }
}

@Composable
fun LaporKampusMenuList(
    moduleTitle: String,
    moduleSubtitle: String,
    items: List<MenuItemData>
) {
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(24.dp),
                colors = CardDefaults.cardColors(containerColor = LaporKampusColors.Maroon)
            ) {
                Column(modifier = Modifier.padding(18.dp)) {
                    Surface(color = LaporKampusColors.Gold, shape = RoundedCornerShape(50)) {
                        Text(
                            text = "RUANG PRAKTIKUM • PAM",
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = FontWeight.Bold,
                            color = Color.White,
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                        )
                    }
                    Spacer(modifier = Modifier.height(10.dp))
                    Text(moduleTitle, style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold, color = Color.White)
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(moduleSubtitle, style = MaterialTheme.typography.bodySmall, color = Color.White.copy(alpha = 0.88f))
                }
            }
        }
        items(items) { item ->
            Card(
                modifier = Modifier.fillMaxWidth().clickable(onClick = item.onClick),
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = LaporKampusColors.CardWhite),
                border = BorderStroke(1.dp, LaporKampusColors.BorderSand),
                elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
            ) {
                Row(modifier = Modifier.fillMaxWidth().padding(14.dp), verticalAlignment = Alignment.CenterVertically) {
                    Box(
                        modifier = Modifier.size(44.dp).clip(CircleShape).background(LaporKampusColors.MaroonSoft),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(item.icon, contentDescription = null, tint = LaporKampusColors.Maroon, modifier = Modifier.size(22.dp))
                    }
                    Spacer(modifier = Modifier.width(12.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Surface(color = LaporKampusColors.CreamSurface, shape = RoundedCornerShape(50)) {
                            Text(
                                text = item.badge,
                                style = MaterialTheme.typography.labelSmall,
                                fontWeight = FontWeight.SemiBold,
                                color = LaporKampusColors.Maroon,
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp)
                            )
                        }
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(item.title, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold, color = LaporKampusColors.TextPrimary)
                        Text(item.subtitle, style = MaterialTheme.typography.bodySmall, color = LaporKampusColors.TextMuted)
                    }
                    Icon(Icons.AutoMirrored.Filled.KeyboardArrowRight, contentDescription = null, tint = LaporKampusColors.TextMuted)
                }
            }
        }
    }
}
