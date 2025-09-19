package com.example.socialmedia.ui.component

import androidx.compose.foundation.background
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Send
import androidx.compose.material3.Card
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.socialmedia.ui.theme.Purple40
import com.example.socialmedia.ui.theme.RedColor

@Preview
@Composable
fun TopAppView() {
    Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.padding(10.dp)) {
        Text(
            text = "Social Media",
            fontFamily = FontFamily.Cursive,
            color = if (isSystemInDarkTheme()) Color.White else Purple40,
            modifier = Modifier.weight(1f),//تا جایی که می تواند فضا می گیرد
            fontSize = 21.sp
        )
        IconButton(onClick = {}) {
            Box(contentAlignment = Alignment.BottomEnd) {
                Icon(Icons.AutoMirrored.Filled.Send, contentDescription = "Messages")
                Card(shape = RoundedCornerShape(50), modifier = Modifier.size(14.dp)) {
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .background(RedColor),
                        contentAlignment = Alignment.TopCenter
                    ) {
                        Text(
                            text = "4",
                            color = Color.White,
                            fontSize = 8.sp,
                            textAlign = TextAlign.Center
                        )
                    }
                }
            }
        }
    }
}