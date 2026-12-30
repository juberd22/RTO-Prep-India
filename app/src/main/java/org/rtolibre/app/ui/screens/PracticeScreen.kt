package org.rtolibre.app.ui.screens

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.ArrowBack
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.outlined.BookmarkBorder
import androidx.compose.material.icons.outlined.CheckCircle
import androidx.compose.material.icons.outlined.Cancel
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import org.rtolibre.app.data.AppLanguage
import org.rtolibre.app.data.QuestionBank
import org.rtolibre.app.ui.components.RoadSignCanvas

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PracticeScreen(
    language: AppLanguage,
    bookmarkedIds: Set<Int>,
    onToggleBookmark: (Int) -> Unit,
    onRecordAnswer: (Boolean) -> Unit,
    onBack: () -> Unit
) {
    val isHi = language == AppLanguage.HINDI
    val questions = remember { QuestionBank.allQuestions }
    var index by remember { mutableIntStateOf(0) }
    val answersByIndex = remember { mutableStateMapOf<Int, Int>() }

    val question = questions[index]
    val isBookmarked = question.id in bookmarkedIds

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(if (isHi) "अभ्यास मोड (${index + 1}/${questions.size})" else "Practice (${index + 1}/${questions.size})")
                },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Outlined.ArrowBack, contentDescription = "Back")
                    }
                },
                actions = {
                    IconButton(onClick = { onToggleBookmark(question.id) }) {
                        Icon(
                            imageVector = if (isBookmarked) Icons.Filled.Bookmark else Icons.Outlined.BookmarkBorder,
                            contentDescription = "Bookmark",
                            tint = if (isBookmarked) MaterialTheme.colorScheme.secondary else MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            val animatedProgress by animateFloatAsState(
                targetValue = (index + 1f) / questions.size,
                animationSpec = tween(220, easing = FastOutSlowInEasing),
                label = "practice_progress"
            )
            LinearProgressIndicator(
                progress = { animatedProgress },
                modifier = Modifier.fillMaxWidth()
            )

            AnimatedContent(
                targetState = index,
                transitionSpec = {
                    val forward = targetState >= initialState
                    val slideIn = slideInHorizontally(tween(200, easing = FastOutSlowInEasing)) { w ->
                        if (forward) (w * 0.16f).toInt() else -(w * 0.16f).toInt()
                    }
                    val slideOut = slideOutHorizontally(tween(160, easing = FastOutSlowInEasing)) { w ->
                        if (forward) -(w * 0.10f).toInt() else (w * 0.10f).toInt()
                    }
                    (slideIn + fadeIn(tween(180))) togetherWith (slideOut + fadeOut(tween(120)))
                },
                label = "practice_question"
            ) { qIndex ->
                val activeQuestion = questions[qIndex]
                val selectedOption = answersByIndex[qIndex]
                val answered = selectedOption != null
                Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    Surface(
                        shape = RoundedCornerShape(8.dp),
                        color = MaterialTheme.colorScheme.primaryContainer
                    ) {
                        Text(
                            text = activeQuestion.category.label.get(language),
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.onPrimaryContainer,
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                        )
                    }

                    Card(
                        shape = RoundedCornerShape(18.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(
                            modifier = Modifier.padding(18.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            if (activeQuestion.signId != null) {
                                RoadSignCanvas(signId = activeQuestion.signId, size = 104.dp)
                                Spacer(modifier = Modifier.height(14.dp))
                            }
                            Text(
                                text = activeQuestion.text.get(language),
                                style = MaterialTheme.typography.titleLarge,
                                modifier = Modifier.fillMaxWidth()
                            )
                        }
                    }

                    activeQuestion.options.forEachIndexed { optIdx, option ->
                        val isSelected = selectedOption == optIdx
                        val isCorrect = optIdx == activeQuestion.correctIndex

                        val targetContainerColor = when {
                            !answered -> MaterialTheme.colorScheme.surface
                            isCorrect -> MaterialTheme.colorScheme.tertiaryContainer
                            isSelected -> MaterialTheme.colorScheme.errorContainer
                            else -> MaterialTheme.colorScheme.surface
                        }
                        val targetBorderColor = when {
                            !answered -> MaterialTheme.colorScheme.outline
                            isCorrect -> MaterialTheme.colorScheme.tertiary
                            isSelected -> MaterialTheme.colorScheme.error
                            else -> MaterialTheme.colorScheme.outline.copy(alpha = 0.4f)
                        }
                        val containerColor by animateColorAsState(targetContainerColor, tween(160), label = "opt_bg")
                        val borderColor by animateColorAsState(targetBorderColor, tween(160), label = "opt_border")

                        Card(
                            shape = RoundedCornerShape(14.dp),
                            colors = CardDefaults.cardColors(containerColor = containerColor),
                            border = BorderStroke(if (answered && (isCorrect || isSelected)) 2.dp else 1.dp, borderColor),
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable(enabled = !answered) {
                                    answersByIndex[qIndex] = optIdx
                                    onRecordAnswer(optIdx == activeQuestion.correctIndex)
                                }
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(14.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = "${'A' + optIdx}.",
                                    fontWeight = FontWeight.Bold,
                                    style = MaterialTheme.typography.titleMedium
                                )
                                Spacer(modifier = Modifier.width(10.dp))
                                Text(
                                    text = option.get(language),
                                    style = MaterialTheme.typography.bodyLarge,
                                    modifier = Modifier.weight(1f)
                                )
                                if (answered && isCorrect) {
                                    Icon(
                                        Icons.Outlined.CheckCircle,
                                        contentDescription = null,
                                        tint = MaterialTheme.colorScheme.tertiary
                                    )
                                } else if (answered && isSelected && !isCorrect) {
                                    Icon(
                                        Icons.Outlined.Cancel,
                                        contentDescription = null,
                                        tint = MaterialTheme.colorScheme.error
                                    )
                                }
                            }
                        }
                    }

                    AnimatedVisibility(
                        visible = answered,
                        enter = expandVertically(tween(180)) + fadeIn(tween(180)),
                        exit = fadeOut(tween(100))
                    ) {
                        val correct = selectedOption == activeQuestion.correctIndex
                        Surface(
                            shape = RoundedCornerShape(14.dp),
                            color = if (correct) MaterialTheme.colorScheme.tertiaryContainer else MaterialTheme.colorScheme.secondaryContainer,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(modifier = Modifier.padding(14.dp)) {
                                Text(
                                    text = if (correct) {
                                        if (isHi) "सही उत्तर!" else "Correct!"
                                    } else {
                                        if (isHi) "सही उत्तर: ${'A' + activeQuestion.correctIndex}" else "Correct answer: ${'A' + activeQuestion.correctIndex}"
                                    },
                                    fontWeight = FontWeight.Bold,
                                    style = MaterialTheme.typography.titleMedium
                                )
                                Spacer(modifier = Modifier.height(4.dp))
                                Text(
                                    text = activeQuestion.explanation.get(language),
                                    style = MaterialTheme.typography.bodyMedium
                                )
                            }
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(4.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                OutlinedButton(
                    onClick = {
                        if (index > 0) index--
                    },
                    enabled = index > 0,
                    modifier = Modifier.weight(1f)
                ) {
                    Text(if (isHi) "पिछला" else "Previous")
                }
                Button(
                    onClick = {
                        if (index < questions.lastIndex) {
                            index++
                        } else {
                            answersByIndex.clear()
                            index = 0
                        }
                    },
                    modifier = Modifier.weight(1f)
                ) {
                    Text(
                        if (index < questions.lastIndex) {
                            if (isHi) "अगला" else "Next"
                        } else {
                            if (isHi) "फिर से शुरू" else "Restart"
                        }
                    )
                }
            }
        }
    }
}
