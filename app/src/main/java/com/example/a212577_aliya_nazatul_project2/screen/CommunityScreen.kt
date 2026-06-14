package com.example.a212577_aliya_nazatul_project2.screen

import androidx.compose.runtime.Composable
import androidx.compose.foundation.layout.*
import androidx.compose.runtime.remember
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.google.firebase.firestore.FirebaseFirestore

@Composable
fun CommunityScreen() {

    var postText by remember {
        mutableStateOf("")
    }

    val posts = remember {
        mutableStateListOf<String>()
    }

    val db = FirebaseFirestore.getInstance()

    // Load posts
    SideEffect {
        db.collection("posts")
            .get()
            .addOnSuccessListener { result ->

                posts.clear()

                for (document in result) {
                    val title =
                        document.getString("title") ?: ""

                    posts.add(title)
                }
            }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {

        Text(
            text = "Community Feed",
            style = MaterialTheme.typography.headlineSmall
        )

        Spacer(modifier = Modifier.height(16.dp))

        TextField(
            value = postText,
            onValueChange = { postText = it },
            label = { Text("Share a health tip") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(8.dp))

        Button(
            onClick = {

                val post = hashMapOf(
                    "title" to postText
                )

                db.collection("posts")
                    .add(post)
                    .addOnSuccessListener {

                        posts.add(postText)
                        postText = ""

                    }

            }
        ) {
            Text("Post")
        }

        Spacer(modifier = Modifier.height(16.dp))

        LazyColumn {

            items(posts) { post ->

                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 4.dp)
                ) {

                    Text(
                        text = post,
                        modifier = Modifier.padding(16.dp)
                    )

                }
            }
        }
    }
}