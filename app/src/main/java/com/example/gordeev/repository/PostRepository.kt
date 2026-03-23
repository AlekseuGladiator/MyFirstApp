package com.example.gordeev.repository


import androidx.lifecycle.LiveData
import com.example.gordeev.dto.Post

interface PostRepository {
    fun getAll(): LiveData<List<Post>>
    fun likeById(id: Long)
    fun shareById(id: Long)
    fun increaseViews(id: Long)
    fun save(post: Post): Post        // для создания и обновления
    fun removeById(id: Long)     // для удаления
}
