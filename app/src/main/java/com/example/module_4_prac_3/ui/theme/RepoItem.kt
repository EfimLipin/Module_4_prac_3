package com.example.module_4_prac_3.ui.theme

import androidx.compose.foundation.layout.*
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.module_4_prac_3.Repo

@Composable
fun RepoItem(repo: Repo) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp)
    ) {

        Text(
            text = repo.full_name,
            style = MaterialTheme.typography.titleMedium
        )

        Text(text = repo.description ?: "")

        Row {
            Text("⭐ ${repo.stargazers_count}")
            Spacer(modifier = Modifier.width(8.dp))
            Text(repo.language ?: "")
        }
    }
}