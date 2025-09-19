package com.example.socialmedia.ui.component

import android.widget.ImageView
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.viewinterop.AndroidView
import androidx.navigation.NavController
import com.example.socialmedia.R
import com.example.socialmedia.model.Story
import com.example.socialmedia.ui.theme.Purple40
import com.example.socialmedia.ui.theme.RedColor
import com.example.socialmedia.ui.theme.ShadowColor
import com.squareup.picasso.Picasso

@Composable
fun StoriesView(stories: ArrayList<Story>, navController: NavController) {
    LazyRow {
        item {
            MyStoryView()
        }
        items(stories.size) {
            StoryItem(stories[it], navController)
        }
    }
}

@Composable
fun StoryItem(story: Story, navController: NavController) {
    Card(
        shape = RoundedCornerShape(10.dp),
        modifier = Modifier.padding(7.dp),
        border = BorderStroke(2.dp, if (story.isLive) RedColor else Purple40),
        onClick = {
            navController.navigate("showStory/${story.id}")
        }
    ) {
        Box(
            modifier = Modifier
                .width(70.dp)
                .height(100.dp)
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

            Box(
                Modifier//for putting shadow on the picture
                    .fillMaxSize()
                    .background(ShadowColor)
            )

            Text(
                story.username,
                color = Color.White,
                fontSize = 12.sp,
                textAlign = TextAlign.Center,
                modifier = Modifier.align(
                    Alignment.Center
                )
            )

            if (story.isLive) {
                Text(
                    "LIVE",
                    color = Color.White,
                    fontSize = 8.sp,
                    modifier = Modifier
                        .background(RedColor)
                        .align(Alignment.BottomCenter)
                        .padding(3.dp, 1.dp)
                )
            }
        }
    }
}

@Composable
fun MyStoryView() {
    val story = Story(0,"coldcmb", "https://kelassyar.ir/static/assets/img/brand/header.png", false)
    Card(
        shape = RoundedCornerShape(10.dp),
        modifier = Modifier.padding(7.dp)
    ) {
        Box(
            modifier = Modifier
                .width(70.dp)
                .height(100.dp)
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
            Box(
                Modifier//for putting shadow on the picture
                    .fillMaxSize()
                    .background(ShadowColor)
            )
            Icon(
                painterResource(R.drawable.baseline_add_circle_outline_24),
                contentDescription = story.username,
                tint = Color.White,//color icon
                modifier = Modifier
                    .align(Alignment.Center)
                    .size(34.dp)
            )
        }
    }
}