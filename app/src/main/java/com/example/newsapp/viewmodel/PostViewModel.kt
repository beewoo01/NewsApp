package com.example.newsapp.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.newsapp.repository.PostRepository
import com.example.newsapp.retrofit.Post
import kotlinx.coroutines.launch

class PostViewModel() : ViewModel() {
    private val repository = PostRepository()

    var posts by mutableStateOf<List<Post>>(emptyList())
        private set


    init {
        viewModelScope.launch {
            val fetchedPosts = repository.getPosts()
            posts = fetchedPosts
        }
    }

}