package org.rtolibre.app.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.ArrowBack
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.outlined.BookmarkBorder
import androidx.compose.material.icons.outlined.Clear
import androidx.compose.material.icons.outlined.Search
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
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
import org.rtolibre.app.data.AppLanguage
import org.rtolibre.app.data.Question
import org.rtolibre.app.data.QuestionBank
import org.rtolibre.app.data.QuestionCategory
import org.rtolibre.app.ui.components.RoadSignCanvas

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun QuestionBankScreen(
    language: AppLanguage,
    bookmarkedIds: Set<Int>,
    initialBookmarksOnly: Boolean = false,
    onToggleBookmark: (Int) -> Unit,
    onBack: () -> Unit
) {
    val isHi = language == AppLanguage.HINDI
    var searchQuery by remember { mutableStateOf("") }
    var selectedCategory by remember { mutableStateOf<QuestionCategory?>(null) }
    var showBookmarksOnly by remember { mutableStateOf(initialBookmarksOnly) }
    var expandedId by remember { mutableStateOf<Int?>(null) }

    val filtered = remember(searchQuery, selectedCategory, showBookmarksOnly, bookmarkedIds, language) {
        QuestionBank.allQuestions.filter { q ->
            val matchesCat = selectedCategory == null || q.category == selectedCategory
            val matchesBookmark = !showBookmarksOnly || q.id in bookmarkedIds
            val matchesSearch = searchQuery.isBlank() ||
                q.text.get(language).contains(searchQuery, ignoreCase = true) ||
                q.options.any { it.get(language).contains(searchQuery, ignoreCase = true) } ||
                q.explanation.get(language).contains(searchQuery, ignoreCase = true)
            matchesCat && matchesBookmark && matchesSearch
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(if (isHi) "प्रश्न बैंक" else "Question Bank")
                },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Outlined.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
        ) {
            OutlinedTextField(
                value = searchQuery,
                onValueChange = { searchQuery = it },
                placeholder = { Text(if (isHi) "प्रश्न खोजें..." else "Search questions...") },
                leadingIcon = { Icon(Icons.Outlined.Search, contentDescription = null) },
                trailingIcon = {
                    if (searchQuery.isNotEmpty()) {
                        IconButton(onClick = { searchQuery = "" }) {
                            Icon(Icons.Outlined.Clear, contentDescription = "Clear")
                        }
                    }
                },
                singleLine = true,
                shape = RoundedCornerShape(14.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp)
            )

            Spacer(modifier = Modifier.height(8.dp))

            Row(
                modifier = Modifier
                    .horizontalScroll(rememberScrollState())
                    .padding(horizontal = 16.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                FilterChip(
                    selected = showBookmarksOnly,
                    onClick = { showBookmarksOnly = !showBookmarksOnly },
                    label = {
                        Text(if (isHi) "सहेजे गए (${bookmarkedIds.size})" else "Saved (${bookmarkedIds.size})")
                    }
                )
                FilterChip(
                    selected = selectedCategory == null,
                    onClick = { selectedCategory = null },
                    label = { Text(if (isHi) "सभी" else "All") }
                )
                QuestionCategory.entries.forEach { cat ->
                    FilterChip(
                        selected = selectedCategory == cat,
                        onClick = {
                            selectedCategory = if (selectedCategory == cat) null else cat
                        },
                        label = { Text(cat.label.get(language)) }
                    )
                }
            }

            if (filtered.isEmpty()) {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(32.dp),
                    verticalArrangement = Arrangement.Center,
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = if (isHi) "कोई प्रश्न नहीं मिला।" else "No matching questions found.",
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            } else {
                LazyColumn(
                    contentPadding = PaddingValues(16.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    items(filtered, key = { it.id }, contentType = { "question" }) { q ->
                        QuestionCard(
                            question = q,
                            language = language,
                            isBookmarked = q.id in bookmarkedIds,
                            isExpanded = expandedId == q.id,
                            onToggleExpand = {
                                expandedId = if (expandedId == q.id) null else q.id
                            },
                            onToggleBookmark = { onToggleBookmark(q.id) }
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun QuestionCard(
    question: Question,
    language: AppLanguage,
    isBookmarked: Boolean,
    isExpanded: Boolean,
    onToggleExpand: () -> Unit,
    onToggleBookmark: () -> Unit
) {
    val isHi = language == AppLanguage.HINDI
    Card(
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp),
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onToggleExpand)
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            Row(
                verticalAlignment = Alignment.Top,
                horizontalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier.fillMaxWidth()
            ) {
                Surface(
                    shape = RoundedCornerShape(8.dp),
                    color = MaterialTheme.colorScheme.primaryContainer
                ) {
                    Text(
                        text = "#${question.id} • ${question.category.label.get(language)}",
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.onPrimaryContainer,
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                    )
                }
                IconButton(onClick = onToggleBookmark) {
                    Icon(
                        imageVector = if (isBookmarked) Icons.Filled.Bookmark else Icons.Outlined.BookmarkBorder,
                        contentDescription = "Bookmark",
                        tint = if (isBookmarked) MaterialTheme.colorScheme.secondary else MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.fillMaxWidth()
            ) {
                if (question.signId != null) {
                    RoadSignCanvas(signId = question.signId, size = 56.dp)
                    Spacer(modifier = Modifier.width(12.dp))
                }
                Text(
                    text = question.text.get(language),
                    style = MaterialTheme.typography.titleMedium,
                    modifier = Modifier.weight(1f)
                )
            }

            Spacer(modifier = Modifier.height(8.dp))

            // Always show the correct answer concisely
            Surface(
                shape = RoundedCornerShape(10.dp),
                color = MaterialTheme.colorScheme.tertiaryContainer,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    text = "${if (isHi) "उत्तर" else "Answer"}: ${question.options[question.correctIndex].get(language)}",
                    style = MaterialTheme.typography.bodyMedium,
                    fontWeight = FontWeight.SemiBold,
                    color = MaterialTheme.colorScheme.onTertiaryContainer,
                    modifier = Modifier.padding(10.dp)
                )
            }

            AnimatedVisibility(visible = isExpanded) {
                Column(modifier = Modifier.padding(top = 10.dp)) {
                    question.options.forEachIndexed { idx, opt ->
                        val correct = idx == question.correctIndex
                        Text(
                            text = "${('A' + idx)}. ${opt.get(language)}",
                            style = MaterialTheme.typography.bodyMedium,
                            fontWeight = if (correct) FontWeight.Bold else FontWeight.Normal,
                            color = if (correct) MaterialTheme.colorScheme.tertiary else MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.padding(vertical = 2.dp)
                        )
                    }
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = question.explanation.get(language),
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }
    }
}
