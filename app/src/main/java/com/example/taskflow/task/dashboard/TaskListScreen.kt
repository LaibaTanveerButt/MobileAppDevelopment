package com.example.taskflow.task.dashboard

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.taskflow.task.tasks.TaskViewModel
import com.example.taskflow.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TaskListScreen(
    viewModel: TaskViewModel,
    onNavigateBack: () -> Unit,
    onNavigateToTaskDetails: (taskId: String) -> Unit
) {
    val liveTasks by viewModel.tasks.collectAsState()

    val emptyStateMessage = "No recorded items found.\nCreate items from your Home core hub panel."
    val screenTitle = "Task Directory"
    val bannerHeader = "LISTED TASKS"

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = screenTitle,
                        style = TextStyle(
                            color = CrispWhiteText,
                            fontWeight = FontWeight.Bold,
                            fontSize = 20.sp
                        )
                    )
                },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        Icon(
                            imageVector = Icons.Default.ArrowBack,
                            contentDescription = "Back",
                            tint = CrispWhiteText
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = DeepVelvetBackdrop,
                    titleContentColor = CrispWhiteText
                )
            )
        },
        containerColor = DeepVelvetBackdrop
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(horizontal = 20.dp)
        ) {
            Spacer(modifier = Modifier.height(8.dp))

            // Premium Dribbble Royal Purple Banner Headboard
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(64.dp),
                shape = RoundedCornerShape(12.dp),
                colors = CardDefaults.cardColors(containerColor = RoyalIndigoPrimary)
            ) {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.CenterStart
                ) {
                    Text(
                        text = bannerHeader,
                        style = TextStyle(
                            color = CrispWhiteText,
                            fontSize = 16.sp,
                            fontWeight = FontWeight.ExtraBold,
                            letterSpacing = 1.5.sp
                        ),
                        modifier = Modifier.padding(start = 24.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            // Render Stack list or clean empty workspace state
            if (liveTasks.isEmpty()) {
                Box(
                    modifier = Modifier.fillMaxWidth().weight(1f),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = emptyStateMessage,
                        style = TextStyle(
                            color = SoftMutedGrayText,
                            fontSize = 14.sp,
                            textAlign = TextAlign.Center
                        )
                    )
                }
            } else {
                LazyColumn(
                    verticalArrangement = Arrangement.spacedBy(14.dp),
                    modifier = Modifier.fillMaxWidth().weight(1f)
                ) {
                    items(liveTasks) { task ->
                        val isDelayed = task.status == "Delayed"

                        // Premium Theme Color Adaptive Mapping Rules
                        val statusAccentColor = if (isDelayed) CoralOrangeSecondary else RoyalIndigoPrimary
                        val cardBorderColor = if (isDelayed) CoralOrangeSecondary.copy(alpha = 0.6f) else GlassySurfaceCard

                        val cleanStatusString = if (task.status.isNullOrBlank()) {
                            "PENDING"
                        } else {
                            task.status.uppercase()
                        }

                        val taskTitleText = task.title
                        val taskDeadlineText = task.deadline

                        // Premium Card Row
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .background(GlassySurfaceCard, RoundedCornerShape(12.dp))
                                .border(1.dp, cardBorderColor, RoundedCornerShape(12.dp))
                                .clickable { onNavigateToTaskDetails(task.id) }
                                .padding(horizontal = 20.dp, vertical = 18.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            // Custom Status Indicator Ring Anchor Node
                            Box(
                                modifier = Modifier
                                    .size(16.dp)
                                    .border(2.dp, statusAccentColor, RoundedCornerShape(6.dp))
                            )

                            Spacer(modifier = Modifier.width(20.dp))

                            // Task Text Information Column
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = taskTitleText,
                                    style = TextStyle(
                                        color = CrispWhiteText,
                                        fontSize = 16.sp,
                                        fontWeight = FontWeight.Bold
                                    )
                                )

                                // Clear, non-blurry due date tracking subtitle
                                Text(
                                    text = taskDeadlineText,
                                    style = TextStyle(
                                        color = HighVisibilityLabel,
                                        fontSize = 13.sp
                                    ),
                                    modifier = Modifier.padding(top = 4.dp)
                                )
                            }

                            // Minimalist Custom Badging Chip Label Container
                            Box(
                                modifier = Modifier
                                    .background(
                                        color = statusAccentColor.copy(alpha = 0.15f),
                                        shape = RoundedCornerShape(6.dp)
                                    )
                                    .padding(horizontal = 10.dp, vertical = 6.dp)
                            ) {
                                Text(
                                    text = cleanStatusString,
                                    style = TextStyle(
                                        color = statusAccentColor,
                                        fontSize = 11.sp,
                                        fontWeight = FontWeight.Bold
                                    )
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}
