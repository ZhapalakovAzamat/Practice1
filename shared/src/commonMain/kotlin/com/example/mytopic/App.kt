package com.example.mytopic

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import mytopic.shared.generated.resources.Res
import mytopic.shared.generated.resources.quadrant_column_desc
import mytopic.shared.generated.resources.quadrant_column_title
import mytopic.shared.generated.resources.quadrant_image_desc
import mytopic.shared.generated.resources.quadrant_image_title
import mytopic.shared.generated.resources.quadrant_row_desc
import mytopic.shared.generated.resources.quadrant_row_title
import mytopic.shared.generated.resources.quadrant_text_desc
import mytopic.shared.generated.resources.quadrant_text_title
import org.jetbrains.compose.resources.stringResource

@Composable
fun ComposeQuadrantApp(modifier: Modifier = Modifier) {
    Column(modifier = modifier.fillMaxSize()) {
        Row(modifier = Modifier.weight(1f)) {
            ComposableIntoCard(
                title = stringResource(Res.string.quadrant_text_title),
                description = stringResource(Res.string.quadrant_text_desc),
                backgroundColor = Color(0xFFEADDFF),
                modifier = Modifier.weight(1f)
            )
            ComposableIntoCard(
                title = stringResource(Res.string.quadrant_image_title),
                description = stringResource(Res.string.quadrant_image_desc),
                backgroundColor = Color(0xFFD0BCFF),
                modifier = Modifier.weight(1f)
            )
        }
        Row(modifier = Modifier.weight(1f)) {
            ComposableIntoCard(
                title = stringResource(Res.string.quadrant_row_title),
                description = stringResource(Res.string.quadrant_row_desc),
                backgroundColor = Color(0xfffaddff),
                modifier = Modifier.weight(1f)
            )
            ComposableIntoCard(
                title = stringResource(Res.string.quadrant_column_title),
                description = stringResource(Res.string.quadrant_column_desc),
                backgroundColor = Color(0xFFF6EDFF),
                modifier = Modifier.weight(1f)
            )
        }
    }
}

@Composable
private fun ComposableIntoCard(
    title: String,
    description: String,
    backgroundColor: Color,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .background(backgroundColor)
            .padding(16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = title,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(bottom = 16.dp)
        )
        Text(
            text = description,
            textAlign = TextAlign.Justify
        )
    }
}