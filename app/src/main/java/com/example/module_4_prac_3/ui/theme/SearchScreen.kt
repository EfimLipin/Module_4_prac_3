package com.example.module_4_prac_3.ui.theme

import android.content.Context
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.module_4_prac_3.Repo
import com.example.module_4_prac_3.RepoRepository
import kotlinx.coroutines.*

@Composable
fun SearchScreen(context: Context) {

    val scope = rememberCoroutineScope()

    var query by remember { mutableStateOf("") }
    var results by remember { mutableStateOf(listOf<Repo>()) }
    var isLoading by remember { mutableStateOf(false) }
    var searchJob by remember { mutableStateOf<Job?>(null) }

    val allRepos = remember {
        RepoRepository.loadRepos(context)
    }

    Column(modifier = Modifier.fillMaxSize()) {

        OutlinedTextField(
            value = query,
            onValueChange = { newText ->
                query = newText

                searchJob?.cancel()

                searchJob = scope.launch {

                    isLoading = true

                    delay(500)

                    val deferred = async {
                        withContext(Dispatchers.Default) {
                            if (query.isBlank()) {
                                emptyList()
                            } else {
                                allRepos.filter {
                                    it.full_name.contains(query, true) ||
                                            it.description?.contains(query, true) == true ||
                                            it.language?.contains(query, true) == true
                                }
                            }
                        }
                    }

                    results = deferred.await()

                    isLoading = false
                }
            },
            label = { Text("Search GitHub repos") },
            modifier = Modifier
                .fillMaxWidth()
                .padding(8.dp)
        )

        if (isLoading) {
            CircularProgressIndicator(
                modifier = Modifier.padding(16.dp)
            )
        }

        LazyColumn {
            items(results) { repo ->
                RepoItem(repo)
            }
        }
    }
}