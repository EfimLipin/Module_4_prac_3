package com.example.module_4_prac_3

data class Repo(
    val id: Long,
    val full_name: String,
    val description: String,
    val stargazers_count: Int,
    val language: String
)