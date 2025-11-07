package com.example.post5

import java.io.Serializable

data class Post(
    val title: String,
    val desc: String,
    val imageRes: Int
) : Serializable
