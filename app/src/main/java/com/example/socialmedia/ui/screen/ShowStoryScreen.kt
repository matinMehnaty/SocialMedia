package com.example.socialmedia.ui.screen

import android.widget.ImageView
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.viewinterop.AndroidView
import com.example.socialmedia.R
import com.example.socialmedia.data.MockData
import com.example.socialmedia.model.Story
import com.example.socialmedia.ui.theme.ShadowColor
import com.squareup.picasso.Picasso

@Composable
fun ShowStoryScreen(id: Int) {
    //val story = MockData.stories[id - 1]
    val story = MockData.stories.find { x -> x.id == id }
    StoryView(story!!)
}

@Composable
fun StoryView(story: Story) {
    Card(
        modifier = Modifier.fillMaxSize(),
        shape = RoundedCornerShape(0.dp)
    ) {
        Box(
            modifier = Modifier.fillMaxSize()
        ) {
            AndroidView(//we use picasso for load image url
                factory = { context ->
                    ImageView(context).apply {
                        scaleType = ImageView.ScaleType.CENTER_CROP
                        Picasso.get()
                            .load(story.profile)
                            .placeholder(R.drawable.baseline_downloading_24)
                            .into(this)
                    }
                },
                modifier = Modifier.fillMaxSize()
            )
            Row(
                modifier = Modifier
                    .background(ShadowColor)
                    .padding(4.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Card(
                    modifier = Modifier.size(40.dp),
                    shape = RoundedCornerShape(10.dp),
                    elevation = CardDefaults.cardElevation(8.dp)
                ) {
                    AndroidView(//we use picasso for load image url
                        factory = { context ->
                            ImageView(context).apply {
                                scaleType = ImageView.ScaleType.CENTER_CROP
                                Picasso.get()
                                    .load(story.profile)
                                    .placeholder(R.drawable.baseline_downloading_24)
                                    .into(this)
                            }
                        }
                    )
                }
                Spacer(modifier = Modifier.width(10.dp))
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        story.username,
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Bold
                    )

                }
                IconButton(onClick = {}) {
                    Icon(
                        Icons.Filled.MoreVert,
                        contentDescription = "",
                        modifier = Modifier.size(26.dp)
                    )
                }
            }
        }
    }
}