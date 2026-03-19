package com.example.gordeev.repository

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import com.example.gordeev.dto.Post

class PostRepositoryInMemoryImpl : PostRepository {

    // Теперь это список, а не один пост
    private var posts = listOf(
        Post(
            id = 1,
            author = "Привет, это новый взгляд на космос",
            content = "Когда-то мы думали, что Вселенная ограничена лишь нашей галактикой. Сегодня перед нами открыты бесконечные просторы Вселенной.",
            published = "21 мая в 18:36",
            likedByMe = false,
            likes = 999,
            shares = 25,
            views = 5700
        ),
        Post(
            id = 2,
            author = " Взрыв энергии в космической индустрии!",
            content = "От первого спутника до современных ракет SpaceX прошло много десятилетий инноваций и дерзких экспериментов.",
            published = "22 мая в 10:15",
            likedByMe = false,
            likes = 342,
            shares = 89,
            views = 2300
        ),
        Post(
            id = 3,
            author = "Пространства новых возможностей!",
            content = "Когда-то освоение космоса было уделом крупных держав и элитных научных организаций. Но теперь космическая отрасль открыта и доступна каждому энтузиасту..",
            published = "23 мая в 09:42",
            likedByMe = true,
            likes = 1250,
            shares = 420,
            views = 8900
        ),
        Post(
            id = 4,
            author = " Космос будущего здесь и сейчас!",
            content = "Изучение дальнего космоса позволяет нам раскрывать тайны мироздания, находить пригодные для жизни экзопланеты и готовиться к будущему человечеству вне Земли. ",
            published = "20 мая в 20:00",
            likedByMe = false,
            likes = 5678,
            shares = 1234,
            views = 45000
        )
    )

    private val _data = MutableLiveData(posts)

    override fun getAll(): LiveData<List<Post>> = _data

    override fun likeById(id: Long) {
        posts = posts.map { post ->
            if (post.id == id) {
                post.copy(
                    likedByMe = !post.likedByMe,
                    likes = if (post.likedByMe) post.likes - 1 else post.likes + 1
                )
            } else {
                post
            }
        }
        _data.value = posts
    }

    override fun shareById(id: Long) {
        posts = posts.map { post ->
            if (post.id == id) {
                post.copy(shares = post.shares + 1)
            } else {
                post
            }
        }
        _data.value = posts
    }

    override fun increaseViews(id: Long) {
        posts = posts.map { post ->
            if (post.id == id) {
                post.copy(views = post.views + 1)
            } else {
                post
            }
        }
        _data.value = posts
    }
}
