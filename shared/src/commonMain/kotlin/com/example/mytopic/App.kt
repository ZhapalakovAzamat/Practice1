package com.example.mytopic

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import mytopic.shared.generated.resources.Res
import mytopic.shared.generated.resources.article_long_desc
import mytopic.shared.generated.resources.article_short_desc
import mytopic.shared.generated.resources.article_title
import mytopic.shared.generated.resources.bg_compose_background
import mytopic.shared.generated.resources.ic_task_completed
import mytopic.shared.generated.resources.nice_work
import mytopic.shared.generated.resources.task_completed
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.resources.stringResource

@Composable
fun TaskCompletedScreen(modifier: Modifier = Modifier) {
    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Image(
            painter = painterResource(Res.drawable.ic_task_completed),
            contentDescription = null
        )
        Text(
            text = stringResource(Res.string.task_completed),
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(top = 24.dp, bottom = 8.dp)
        )
        Text(
            text = stringResource(Res.string.nice_work),
            fontSize = 16.sp
        )
    }
}