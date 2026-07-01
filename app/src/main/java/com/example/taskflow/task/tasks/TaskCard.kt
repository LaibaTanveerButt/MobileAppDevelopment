package com.example.taskflow.ui.task

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.taskflow.task.tasks.TaskItem
import com.example.taskflow.ui.theme.FocusBluePrimary
import com.example.taskflow.ui.theme.FocusTextDark
import com.example.taskflow.ui.theme.FocusTextHint

@Composable
fun TaskCard(
    task: TaskItem,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    // Figma uses rounded borders with plenty of internal padding
    Surface(
        onClick = onClick,
        modifier = modifier
            .fillMaxWidth()
            .padding(vertical = 6.dp),
        shape = RoundedCornerShape(12.dp),
        border = BorderStroke(1.dp, FocusTextHint.copy(alpha = 0.4f)),
        color = MaterialTheme.colorScheme.surface
    ) {
        Row(
            modifier = Modifier
                .padding(horizontal = 20.dp, vertical = 18.dp)
                .fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                text = task.title,
                style = MaterialTheme.typography.bodyLarge.copy(
                    color = FocusTextDark
                )
            )

            // Minimalist arrow icon pointing to details, matching your design aesthetic
            Text(
                text = "➔",
                color = FocusBluePrimary,
                style = MaterialTheme.typography.titleMedium
            )
        }
    }
}
