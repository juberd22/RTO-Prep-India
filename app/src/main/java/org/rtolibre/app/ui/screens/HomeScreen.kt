package org.rtolibre.app.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.BookmarkBorder
import androidx.compose.material.icons.outlined.Gavel
import androidx.compose.material.icons.outlined.History
import androidx.compose.material.icons.automirrored.outlined.LibraryBooks
import androidx.compose.material.icons.automirrored.outlined.MenuBook
import androidx.compose.material.icons.outlined.Quiz
import androidx.compose.material.icons.outlined.Settings
import androidx.compose.material.icons.outlined.Timer
import androidx.compose.material.icons.outlined.Traffic
import androidx.compose.material.icons.outlined.Translate
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilledTonalIconButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import org.rtolibre.app.data.AppLanguage
import org.rtolibre.app.data.AppPreferences
import org.rtolibre.app.data.QuestionBank
import org.rtolibre.app.data.RoadSignsData
import org.rtolibre.app.ui.components.bouncyClickable

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    prefs: AppPreferences,
    onToggleLanguage: () -> Unit,
    onNavigate: (String) -> Unit
) {
    val lang = prefs.language
    val isHi = lang == AppLanguage.HINDI
    val totalExams = prefs.examHistory.size
    val passedExams = prefs.examHistory.count { it.passed }
    val bestScore = prefs.examHistory.maxOfOrNull { it.score } ?: 0

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text(
                            text = "RTO Prep India",
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = if (isHi) "विज्ञापन-मुक्त • 100% ऑफ़लाइन • ओपन सोर्स" else "Ad-free • 100% Offline • Open Source",
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                },
                actions = {
                    FilledTonalIconButton(onClick = onToggleLanguage) {
                        Icon(
                            imageVector = Icons.Outlined.Translate,
                            contentDescription = "Switch language"
                        )
                    }
                    IconButton(onClick = { onNavigate("settings") }) {
                        Icon(
                            imageVector = Icons.Outlined.Settings,
                            contentDescription = "Settings"
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.background
                )
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 16.dp, vertical = 8.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            // Privacy & Progress Hero Card
            Card(
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer
                ),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(18.dp)) {
                    Text(
                        text = if (isHi) "आपकी तैयारी की स्थिति" else "Your Preparation",
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.onPrimaryContainer
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        StatPill(
                            label = if (isHi) "अभ्यास प्रश्न" else "Practiced",
                            value = "${prefs.practicedCount}",
                            color = MaterialTheme.colorScheme.onPrimaryContainer
                        )
                        StatPill(
                            label = if (isHi) "बुकमार्क" else "Saved",
                            value = "${prefs.bookmarkedIds.size}",
                            color = MaterialTheme.colorScheme.onPrimaryContainer
                        )
                        StatPill(
                            label = if (isHi) "मॉक टेस्ट" else "Exams",
                            value = "$passedExams/$totalExams",
                            color = MaterialTheme.colorScheme.onPrimaryContainer
                        )
                        StatPill(
                            label = if (isHi) "सर्वश्रेष्ठ" else "Best",
                            value = if (totalExams > 0) "$bestScore/15" else "—",
                            color = MaterialTheme.colorScheme.onPrimaryContainer
                        )
                    }
                }
            }

            // Main Action Grid
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                FeatureTile(
                    modifier = Modifier.weight(1f),
                    icon = Icons.AutoMirrored.Outlined.LibraryBooks,
                    title = if (isHi) "प्रश्न बैंक" else "Question Bank",
                    subtitle = if (isHi) "${QuestionBank.allQuestions.size} प्रश्न और उत्तर" else "${QuestionBank.allQuestions.size} Q&As",
                    tint = MaterialTheme.colorScheme.primary,
                    onClick = { onNavigate("question_bank") }
                )
                FeatureTile(
                    modifier = Modifier.weight(1f),
                    icon = Icons.Outlined.Traffic,
                    title = if (isHi) "सड़क संकेत" else "Road Signs",
                    subtitle = if (isHi) "${RoadSignsData.allSigns.size} वेक्टर चिन्ह" else "${RoadSignsData.allSigns.size} vector signs",
                    tint = MaterialTheme.colorScheme.secondary,
                    onClick = { onNavigate("road_signs") }
                )
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                FeatureTile(
                    modifier = Modifier.weight(1f),
                    icon = Icons.AutoMirrored.Outlined.MenuBook,
                    title = if (isHi) "अभ्यास मोड" else "Practice",
                    subtitle = if (isHi) "तुरंत सही उत्तर" else "Instant feedback",
                    tint = MaterialTheme.colorScheme.tertiary,
                    onClick = { onNavigate("practice") }
                )
                FeatureTile(
                    modifier = Modifier.weight(1f),
                    icon = Icons.Outlined.Timer,
                    title = if (isHi) "मॉक परीक्षा" else "Mock Exam",
                    subtitle = if (isHi) "15 प्रश्न • 30 से./प्रश्न" else "15 Qs • 30s each",
                    tint = Color(0xFF8E44AD),
                    onClick = { onNavigate("mock_exam") }
                )
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                FeatureTile(
                    modifier = Modifier.weight(1f),
                    icon = Icons.Outlined.Gavel,
                    title = if (isHi) "RTO और कानून" else "RTO & Laws",
                    subtitle = if (isHi) "36 राज्य कोड व नियम" else "36 states & fines",
                    tint = Color(0xFF2874A6),
                    onClick = { onNavigate("rto_guide") }
                )
                FeatureTile(
                    modifier = Modifier.weight(1f),
                    icon = Icons.Outlined.History,
                    title = if (isHi) "इतिहास" else "History",
                    subtitle = if (isHi) "पिछले परिणाम देखें" else "Exam scorecards",
                    tint = Color(0xFFCA6F1E),
                    onClick = { onNavigate("history") }
                )
            }

            // Quick Links
            Card(
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                modifier = Modifier
                    .fillMaxWidth()
                    .bouncyClickable { onNavigate("question_bank_saved") }
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = Icons.Outlined.BookmarkBorder,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.secondary
                    )
                    Spacer(modifier = Modifier.width(12.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = if (isHi) "सहेजे गए प्रश्न" else "Bookmarked Questions",
                            style = MaterialTheme.typography.titleMedium
                        )
                        Text(
                            text = if (isHi) "दोहराने के लिए ${prefs.bookmarkedIds.size} प्रश्न सहेजे गए" else "${prefs.bookmarkedIds.size} questions saved for quick revision",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                    Icon(
                        imageVector = Icons.Outlined.Quiz,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            // Footer badge
            Surface(
                shape = RoundedCornerShape(12.dp),
                color = MaterialTheme.colorScheme.surfaceVariant,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    text = if (isHi) {
                        "गोपनीयता: इस ऐप में कोई विज्ञापन, कोई एनालिटिक्स और कोई इंटरनेट अनुमति नहीं है।"
                    } else {
                        "Privacy: Zero ads, zero analytics, and zero internet permissions requested."
                    },
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp)
                )
            }

            Spacer(modifier = Modifier.height(8.dp))
        }
    }
}

@Composable
private fun StatPill(label: String, value: String, color: Color) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(
            text = value,
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.Bold,
            color = color
        )
        Text(
            text = label,
            style = MaterialTheme.typography.labelMedium,
            color = color.copy(alpha = 0.8f)
        )
    }
}

@Composable
private fun FeatureTile(
    modifier: Modifier = Modifier,
    icon: ImageVector,
    title: String,
    subtitle: String,
    tint: Color,
    onClick: () -> Unit
) {
    Card(
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp),
        modifier = modifier.bouncyClickable(onClick = onClick)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Surface(
                shape = RoundedCornerShape(12.dp),
                color = tint.copy(alpha = 0.14f),
                modifier = Modifier.size(44.dp)
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    tint = tint,
                    modifier = Modifier.padding(10.dp)
                )
            }
            Spacer(modifier = Modifier.height(12.dp))
            Text(
                text = title,
                style = MaterialTheme.typography.titleMedium
            )
            Spacer(modifier = Modifier.height(2.dp))
            Text(
                text = subtitle,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}
