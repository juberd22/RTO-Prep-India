package org.rtolibre.app.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.ArrowBack
import androidx.compose.material.icons.outlined.DeleteOutline
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import org.rtolibre.app.data.AppLanguage
import org.rtolibre.app.data.AppPreferences

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HistoryScreen(
    prefs: AppPreferences,
    onClearProgress: () -> Unit,
    onBack: () -> Unit
) {
    val isHi = prefs.language == AppLanguage.HINDI
    var showConfirm by remember { mutableStateOf(false) }
    val dateFormat = remember { SimpleDateFormat("dd MMM yyyy, HH:mm", Locale.getDefault()) }

    val accuracy = if (prefs.practicedCount > 0) {
        (prefs.practiceCorrectCount * 100) / prefs.practicedCount
    } else 0

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(if (isHi) "प्रगति और इतिहास" else "Progress & History") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Outlined.ArrowBack, contentDescription = "Back")
                    }
                },
                actions = {
                    if (prefs.examHistory.isNotEmpty() || prefs.practicedCount > 0) {
                        IconButton(onClick = { showConfirm = true }) {
                            Icon(Icons.Outlined.DeleteOutline, contentDescription = "Reset progress")
                        }
                    }
                }
            )
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item {
                Card(
                    shape = RoundedCornerShape(18.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(18.dp),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Text(
                                text = "${prefs.practicedCount}",
                                style = MaterialTheme.typography.headlineSmall,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = if (isHi) "अभ्यास उत्तर" else "Practiced",
                                style = MaterialTheme.typography.labelMedium
                            )
                        }
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Text(
                                text = "$accuracy%",
                                style = MaterialTheme.typography.headlineSmall,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = if (isHi) "सटीकता" else "Accuracy",
                                style = MaterialTheme.typography.labelMedium
                            )
                        }
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Text(
                                text = "${prefs.examHistory.count { it.passed }}/${prefs.examHistory.size}",
                                style = MaterialTheme.typography.headlineSmall,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = if (isHi) "उत्तीर्ण परीक्षा" else "Passed",
                                style = MaterialTheme.typography.labelMedium
                            )
                        }
                    }
                }
            }

            if (prefs.examHistory.isEmpty()) {
                item {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 40.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            text = if (isHi) "अभी कोई मॉक परीक्षा नहीं दी गई है।" else "No mock exams taken yet.",
                            style = MaterialTheme.typography.titleMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(
                            text = if (isHi) "आपका स्कोरकार्ड पूरी तरह ऑफ़लाइन यहीं दिखाई देगा।" else "Your scorecards will appear here, stored locally.",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            } else {
                items(prefs.examHistory, key = { it.id }, contentType = { "exam_result" }) { exam ->
                    Card(
                        shape = RoundedCornerShape(14.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(14.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column {
                                Text(
                                    text = "${exam.score} / ${exam.total}",
                                    style = MaterialTheme.typography.titleLarge,
                                    fontWeight = FontWeight.Bold
                                )
                                Text(
                                    text = dateFormat.format(Date(exam.timestampMillis)),
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                                Text(
                                    text = "${exam.timeTakenSeconds / 60}m ${exam.timeTakenSeconds % 60}s",
                                    style = MaterialTheme.typography.labelMedium,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                            Surface(
                                shape = RoundedCornerShape(10.dp),
                                color = if (exam.passed) MaterialTheme.colorScheme.tertiaryContainer else MaterialTheme.colorScheme.errorContainer
                            ) {
                                Text(
                                    text = if (exam.passed) {
                                        if (isHi) "उत्तीर्ण" else "PASSED"
                                    } else {
                                        if (isHi) "अनुत्तीर्ण" else "FAILED"
                                    },
                                    style = MaterialTheme.typography.labelLarge,
                                    color = if (exam.passed) MaterialTheme.colorScheme.onTertiaryContainer else MaterialTheme.colorScheme.onErrorContainer,
                                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                                )
                            }
                        }
                    }
                }
            }
        }
    }

    if (showConfirm) {
        AlertDialog(
            onDismissRequest = { showConfirm = false },
            title = { Text(if (isHi) "प्रगति रीसेट करें?" else "Reset progress?") },
            text = {
                Text(
                    if (isHi) "यह आपके सभी मॉक परीक्षा इतिहास और अभ्यास आँकड़ों को हटा देगा। बुकमार्क सुरक्षित रहेंगे।"
                    else "This will clear your mock exam history and practice statistics. Your bookmarks will be kept."
                )
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        onClearProgress()
                        showConfirm = false
                    }
                ) {
                    Text(if (isHi) "हटाएँ" else "Reset")
                }
            },
            dismissButton = {
                TextButton(onClick = { showConfirm = false }) {
                    Text(if (isHi) "रद्द करें" else "Cancel")
                }
            }
        )
    }
}
