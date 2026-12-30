package org.rtolibre.app.ui.screens

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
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
import androidx.compose.material.icons.outlined.Cancel
import androidx.compose.material.icons.outlined.CheckCircle
import androidx.compose.material.icons.outlined.Timer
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
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.delay
import org.rtolibre.app.data.AppLanguage
import org.rtolibre.app.data.Question
import org.rtolibre.app.data.QuestionBank
import org.rtolibre.app.ui.components.RoadSignCanvas

private const val EXAM_QUESTION_COUNT = 15
private const val SECONDS_PER_QUESTION = 30
private const val PASS_MARK = 9

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MockExamScreen(
    language: AppLanguage,
    onExamFinished: (score: Int, total: Int, passed: Boolean, timeTakenSeconds: Int) -> Unit,
    onBack: () -> Unit
) {
    val isHi = language == AppLanguage.HINDI
    var attemptSeed by remember { mutableIntStateOf(0) }
    val examQuestions = remember(attemptSeed) {
        QuestionBank.allQuestions.shuffled().take(EXAM_QUESTION_COUNT)
    }

    var started by remember(attemptSeed) { mutableStateOf(false) }
    var finished by remember(attemptSeed) { mutableStateOf(false) }
    var currentIndex by remember(attemptSeed) { mutableIntStateOf(0) }
    var timeLeft by remember(attemptSeed) { mutableIntStateOf(SECONDS_PER_QUESTION) }
    var totalElapsed by remember(attemptSeed) { mutableIntStateOf(0) }
    val selectedAnswers = remember(attemptSeed) { mutableStateListOf<Int?>().apply { repeat(EXAM_QUESTION_COUNT) { add(null) } } }

    fun finishExam() {
        if (!finished) {
            finished = true
            val score = examQuestions.indices.count { selectedAnswers[it] == examQuestions[it].correctIndex }
            onExamFinished(score, EXAM_QUESTION_COUNT, score >= PASS_MARK, totalElapsed)
        }
    }

    fun advanceOrFinish() {
        if (currentIndex < examQuestions.lastIndex) {
            currentIndex++
            timeLeft = SECONDS_PER_QUESTION
        } else {
            finishExam()
        }
    }

    LaunchedEffect(started, finished, currentIndex, attemptSeed) {
        if (started && !finished) {
            while (timeLeft > 0) {
                delay(1000L)
                timeLeft--
                totalElapsed++
            }
            advanceOrFinish()
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(if (isHi) "मॉक परीक्षा" else "Mock Exam") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Outlined.ArrowBack, contentDescription = "Back")
                    }
                },
                actions = {
                    if (started && !finished) {
                        Surface(
                            shape = RoundedCornerShape(12.dp),
                            color = if (timeLeft <= 7) MaterialTheme.colorScheme.errorContainer else MaterialTheme.colorScheme.secondaryContainer,
                            modifier = Modifier.padding(end = 12.dp)
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Icon(
                                    Icons.Outlined.Timer,
                                    contentDescription = null,
                                    tint = if (timeLeft <= 7) MaterialTheme.colorScheme.error else MaterialTheme.colorScheme.onSecondaryContainer
                                )
                                Spacer(modifier = Modifier.width(4.dp))
                                Text(
                                    text = "${timeLeft}s",
                                    fontWeight = FontWeight.Bold,
                                    color = if (timeLeft <= 7) MaterialTheme.colorScheme.error else MaterialTheme.colorScheme.onSecondaryContainer
                                )
                            }
                        }
                    }
                }
            )
        }
    ) { padding ->
        when {
            !started -> ExamIntro(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding),
                isHi = isHi,
                onStart = { started = true }
            )

            finished -> ExamResultView(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding),
                isHi = isHi,
                language = language,
                questions = examQuestions,
                answers = selectedAnswers,
                timeTakenSeconds = totalElapsed,
                onRetake = { attemptSeed++ },
                onDone = onBack
            )

            else -> {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(padding)
                        .verticalScroll(rememberScrollState())
                        .padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Text(
                        text = if (isHi) "प्रश्न ${currentIndex + 1} / $EXAM_QUESTION_COUNT" else "Question ${currentIndex + 1} of $EXAM_QUESTION_COUNT",
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.primary
                    )
                    val animatedProgress by animateFloatAsState(
                        targetValue = (currentIndex + 1f) / EXAM_QUESTION_COUNT,
                        animationSpec = tween(220, easing = FastOutSlowInEasing),
                        label = "exam_progress"
                    )
                    LinearProgressIndicator(
                        progress = { animatedProgress },
                        modifier = Modifier.fillMaxWidth()
                    )

                    AnimatedContent(
                        targetState = currentIndex,
                        transitionSpec = {
                            val slideIn = slideInHorizontally(tween(190, easing = FastOutSlowInEasing)) { w -> (w * 0.16f).toInt() }
                            val slideOut = slideOutHorizontally(tween(140, easing = FastOutSlowInEasing)) { w -> -(w * 0.10f).toInt() }
                            (slideIn + fadeIn(tween(160))) togetherWith (slideOut + fadeOut(tween(100)))
                        },
                        label = "exam_question"
                    ) { qIdx ->
                        val activeQ = examQuestions[qIdx]
                        val activeChosen = selectedAnswers[qIdx]
                        Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                            Card(
                                shape = RoundedCornerShape(18.dp),
                                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Column(
                                    modifier = Modifier.padding(18.dp),
                                    horizontalAlignment = Alignment.CenterHorizontally
                                ) {
                                    if (activeQ.signId != null) {
                                        RoadSignCanvas(signId = activeQ.signId, size = 104.dp)
                                        Spacer(modifier = Modifier.height(14.dp))
                                    }
                                    Text(
                                        text = activeQ.text.get(language),
                                        style = MaterialTheme.typography.titleLarge,
                                        modifier = Modifier.fillMaxWidth()
                                    )
                                }
                            }

                            activeQ.options.forEachIndexed { optIdx, option ->
                                val isSelected = activeChosen == optIdx
                                Card(
                                    shape = RoundedCornerShape(14.dp),
                                    colors = CardDefaults.cardColors(
                                        containerColor = if (isSelected) MaterialTheme.colorScheme.primaryContainer else MaterialTheme.colorScheme.surface
                                    ),
                                    border = BorderStroke(
                                        width = if (isSelected) 2.dp else 1.dp,
                                        color = if (isSelected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.outline
                                    ),
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .clickable { selectedAnswers[qIdx] = optIdx }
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
                                            style = MaterialTheme.typography.bodyLarge
                                        )
                                    }
                                }
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(8.dp))

                    Button(
                        onClick = { advanceOrFinish() },
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(
                            if (currentIndex < examQuestions.lastIndex) {
                                if (isHi) "अगला प्रश्न" else "Next Question"
                            } else {
                                if (isHi) "परीक्षा समाप्त करें" else "Submit Exam"
                            }
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun ExamIntro(
    modifier: Modifier,
    isHi: Boolean,
    onStart: () -> Unit
) {
    Column(
        modifier = modifier.padding(20.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Card(
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                modifier = Modifier.padding(22.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Text(
                    text = if (isHi) "आधिकारिक शैली मॉक परीक्षा" else "Official-Style Mock Exam",
                    style = MaterialTheme.typography.headlineSmall
                )
                Text(
                    text = if (isHi) {
                        "• कुल प्रश्न: $EXAM_QUESTION_COUNT\n• समय सीमा: $SECONDS_PER_QUESTION सेकंड प्रति प्रश्न\n• उत्तीर्ण अंक: $PASS_MARK / $EXAM_QUESTION_COUNT (60%)\n• परिणाम आपके फ़ोन पर ही सहेजा जाएगा।"
                    } else {
                        "• Total Questions: $EXAM_QUESTION_COUNT\n• Time Limit: $SECONDS_PER_QUESTION seconds per question\n• Pass Mark: $PASS_MARK / $EXAM_QUESTION_COUNT (60%)\n• Results are saved strictly on your device."
                    },
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Spacer(modifier = Modifier.height(8.dp))
                Button(
                    onClick = onStart,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(if (isHi) "परीक्षा शुरू करें" else "Start Exam")
                }
            }
        }
    }
}

@Composable
private fun ExamResultView(
    modifier: Modifier,
    isHi: Boolean,
    language: AppLanguage,
    questions: List<Question>,
    answers: List<Int?>,
    timeTakenSeconds: Int,
    onRetake: () -> Unit,
    onDone: () -> Unit
) {
    val score = questions.indices.count { answers[it] == questions[it].correctIndex }
    val passed = score >= PASS_MARK
    val mins = timeTakenSeconds / 60
    val secs = timeTakenSeconds % 60

    Column(
        modifier = modifier
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Card(
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(
                containerColor = if (passed) MaterialTheme.colorScheme.tertiaryContainer else MaterialTheme.colorScheme.errorContainer
            ),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(20.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = if (passed) {
                        if (isHi) "बधाई हो! आप उत्तीर्ण हुए" else "Congratulations! Passed"
                    } else {
                        if (isHi) "अनुत्तीर्ण — फिर से अभ्यास करें" else "Not Passed — Keep Practicing"
                    },
                    style = MaterialTheme.typography.headlineSmall,
                    color = if (passed) MaterialTheme.colorScheme.onTertiaryContainer else MaterialTheme.colorScheme.onErrorContainer
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = "$score / ${questions.size}",
                    style = MaterialTheme.typography.headlineLarge,
                    fontWeight = FontWeight.Bold,
                    color = if (passed) MaterialTheme.colorScheme.onTertiaryContainer else MaterialTheme.colorScheme.onErrorContainer
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = if (isHi) "समय: ${mins}m ${secs}s • उत्तीर्ण अंक: $PASS_MARK" else "Time: ${mins}m ${secs}s • Pass mark: $PASS_MARK",
                    style = MaterialTheme.typography.bodyMedium,
                    color = if (passed) MaterialTheme.colorScheme.onTertiaryContainer else MaterialTheme.colorScheme.onErrorContainer
                )
            }
        }

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            OutlinedButton(onClick = onDone, modifier = Modifier.weight(1f)) {
                Text(if (isHi) "होम" else "Home")
            }
            Button(onClick = onRetake, modifier = Modifier.weight(1f)) {
                Text(if (isHi) "पुनः प्रयास" else "Retake")
            }
        }

        Text(
            text = if (isHi) "उत्तर समीक्षा" else "Answer Review",
            style = MaterialTheme.typography.titleLarge,
            modifier = Modifier.padding(top = 6.dp)
        )

        questions.forEachIndexed { idx, q ->
            val userAns = answers[idx]
            val correct = userAns == q.correctIndex
            Card(
                shape = RoundedCornerShape(14.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(14.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            imageVector = if (correct) Icons.Outlined.CheckCircle else Icons.Outlined.Cancel,
                            contentDescription = null,
                            tint = if (correct) MaterialTheme.colorScheme.tertiary else MaterialTheme.colorScheme.error
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = "${idx + 1}. ${q.text.get(language)}",
                            style = MaterialTheme.typography.titleMedium,
                            modifier = Modifier.weight(1f)
                        )
                    }
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = "${if (isHi) "आपका उत्तर" else "Your answer"}: ${userAns?.let { q.options[it].get(language) } ?: if (isHi) "छोड़ा गया" else "Skipped"}",
                        style = MaterialTheme.typography.bodyMedium,
                        color = if (correct) MaterialTheme.colorScheme.tertiary else MaterialTheme.colorScheme.error
                    )
                    if (!correct) {
                        Text(
                            text = "${if (isHi) "सही उत्तर" else "Correct"}: ${q.options[q.correctIndex].get(language)}",
                            style = MaterialTheme.typography.bodyMedium,
                            fontWeight = FontWeight.SemiBold,
                            color = MaterialTheme.colorScheme.tertiary
                        )
                    }
                }
            }
        }
    }
}
