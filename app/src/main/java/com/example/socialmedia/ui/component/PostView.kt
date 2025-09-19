package com.example.socialmedia.ui.component

import android.widget.ImageView
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.Send
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material.icons.outlined.Send
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.viewinterop.AndroidView
import com.example.socialmedia.R
import com.example.socialmedia.model.Post
import com.squareup.picasso.Picasso

@Composable
fun PostView(posts: ArrayList<Post>) {
    LazyColumn {
        items(posts.size) {
            PostItem(posts[it])
        }
    }
}

@Composable
fun PostItem(post: Post) {
    var stateLike by remember { mutableStateOf(false) }//we make a state value for changing like shape
    Column(modifier = Modifier.padding(10.dp)) {
        Row {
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
                                .load(post.user.image)
                                .placeholder(R.drawable.baseline_downloading_24)
                                .into(this)
                        }
                    }
                )
            }
            Spacer(modifier = Modifier.width(10.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    "${post.user.username} ${post.user.lastname}",
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold
                )
                Spacer(modifier = Modifier.height(1.dp))
                Text(post.location, fontSize = 12.sp, color = Color.Gray)
            }
            IconButton(onClick = {}) {
                Icon(
                    Icons.Filled.MoreVert,
                    contentDescription = "",
                    modifier = Modifier.size(26.dp)
                )
            }
        }
        Card(
            modifier = Modifier.height(400.dp),
            shape = RoundedCornerShape(10.dp),
            elevation = CardDefaults.cardElevation(8.dp)
        ) {
            AndroidView(//we use picasso for load image url
                factory = { context ->
                    ImageView(context).apply {
                        scaleType = ImageView.ScaleType.CENTER_CROP
                        Picasso.get()
                            .load(post.image)
                            .placeholder(R.drawable.baseline_downloading_24)
                            .into(this)
                    }
                },
                modifier = Modifier.fillMaxSize()
            )
        }
        Spacer(Modifier.height(8.dp))
        Row {
            IconButton(onClick = { stateLike = !stateLike }) {
                Icon(
                    if (stateLike) Icons.Filled.Favorite else Icons.Outlined.FavoriteBorder,
                    contentDescription = "",
                    Modifier.size(28.dp),
                    tint = if (stateLike) Color.Red else Color.Gray
                )
            }
            IconButton(onClick = {}) {
                Icon(
                    Icons.AutoMirrored.Outlined.Send,
                    contentDescription = "",
                    Modifier.size(28.dp),
                    tint = Color.Gray
                )
            }
        }
        Spacer(Modifier.height(8.dp))
        Text(post.caption, fontSize = 12.sp, textAlign = TextAlign.Justify, color = Color.Gray)
    }
}