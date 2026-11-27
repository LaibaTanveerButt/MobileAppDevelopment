package com.example.taskflow.task.tasks

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.taskflow.ui.theme.*

@Composable
fun TaskCard(
    task: TaskItem,
    onTaskClick: (String) -> Unit,
    onDeleteClick: (TaskItem) -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        colors = CardDefaults.cardColors(
            containerColor = GlassySurfaceCard // Deep obsidian-slate container surface
        ),
        modifier = modifier
            .fillMaxWidth()
            .clickable { onTaskClick(task.id) }
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                // Task Title Header (Bold, Crisp Pure White for intense readability)
                Text(
                    text = task.title,
                    style = MaterialTheme.typography.titleLarge.copy(
                        fontWeight = androidx.compose.ui.text.font.FontWeight.Bold
                    ),
                    color = CrispWhiteText
                )

                // Task Category Badge Tag
                Text(
                    text = task.category,
                    style = MaterialTheme.typography.bodyMedium.copy(
                        fontWeight = androidx.compose.ui.text.font.FontWeight.SemiBold
                    ),
                    color = RoyalIndigoPrimary
                )

                // Task Due Date Tracker Text (Swapped from faint gray to bright high-visibility silver-white)
                Text(
                    text = task.deadline,
                    style = MaterialTheme.typography.bodySmall,
                    color = HighVisibilityLabel // ✅ FIXED: Clear, sharp, and perfectly readable text
                )
            }


            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                // Dynamic Dribbble Priority Tag Color Mapping
                val priorityBadgeColor = when (task.priority.lowercase()) {
                    "high" -> CoralOrangeSecondary  // Vibrant salmon red-orange
                    "medium" -> RoyalIndigoPrimary  // Premium royal purple
                    else -> ElectricTealAccent      // Clean completed teal
                }

                Surface(
                    shape = MaterialTheme.shapes.small,
                    color = priorityBadgeColor.copy(alpha = 0.15f),
                    contentColor = priorityBadgeColor
                ) {
                    Text(
                        text = task.priority,
                        style = MaterialTheme.typography.labelSmall.copy(
                            fontWeight = androidx.compose.ui.text.font.FontWeight.Medium
                        ),
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                    )
                }

                // Completion Radio Button Action
                RadioButton(
                    selected = task.status == "Completed",
                    onClick = { onDeleteClick(task) },
                    colors = RadioButtonDefaults.colors(
                        selectedColor = ElectricTealAccent,
                        unselectedColor = RoyalIndigoPrimary
                    )
                )
            }
        }
    }
}
