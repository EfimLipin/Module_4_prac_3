package com.example.module_4_prac_3

import android.content.Context
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken

object RepoRepository {

    fun loadRepos(context: Context): List<Repo> {
        val jsonString = context.assets.open("github_repos.json")
            .bufferedReader()
            .use { it.readText() }

        val type = object : TypeToken<List<Repo>>() {}.type
        return Gson().fromJson(jsonString, type)
    }
}