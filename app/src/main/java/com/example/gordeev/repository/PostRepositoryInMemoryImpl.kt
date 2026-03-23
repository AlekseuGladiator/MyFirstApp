package  com.example.gordeev.repository

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import  com.example.gordeev.dto.Post
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
class PostRepositoryInMemoryImpl : PostRepository {

    // Счетчик для генерации ID
    private var nextId = 5L

    // Текущий пользователь (для демонстрации)
    private val currentUserId = 1L
    private val currentUserName = "Я"

    private var posts = listOf(
        Post(
            id = 1,
            author = "Бесконечность за горизонтом",
            authorId = 2,
            content = "Когда-то человечество считало, что Вселенная ограничивается только нашей галактикой — Млечным Путём. Все звёзды, которые мы видели на ночном небе, воспринимались как часть одного огромного, но конечного мира. Однако с развитием астрономии и технологий стало ясно: наша галактика — лишь одна из миллиардов, разбросанных по бескрайним просторам космоса. Сегодня мы знаем, что Вселенная не только невероятно велика, но и постоянно расширяется. В ней существуют миллиарды галактик, каждая из которых содержит сотни миллиардов звёзд. Некоторые из этих звёзд имеют собственные планеты, и среди них могут быть миры, похожие на Землю. Современные телескопы позволяют заглядывать всё дальше в прошлое — к моменту Большого взрыва, когда зародилось всё, что нас окружает.",
            published = "21 мая в 18:36",
            likedByMe = false,
            likes = 999,
            shares = 25,
            views = 5700,
                    video = null

        ),
        Post(
            id = 2,
            author = "Эра космических открытий",
            authorId = 3,
            content = "Мы живём в удивительное время, когда космос перестаёт быть чем-то далёким и абстрактным. Каждый год приносит новые открытия: мы находим планеты в «зоне жизни», изучаем чёрные дыры, отправляем аппараты к другим планетам. Космические телескопы позволяют нам видеть галактики такими, какими они были миллиарды лет назад. Это не просто наука — это путешествие во времени и пространстве, в котором может участвовать каждый, кто смотрит на звёзды..",
            published = "22 мая в 10:15",
            likedByMe = false,
            likes = 342,
            shares = 89,
            views = 2300,
                    video = null
        ),
        Post(
            id = 3,
            author = "Звёзды — не просто свет",
            authorId = 4,
            content = "Каждая точка на ночном небе — это целый мир. За мерцающим светом скрываются гигантские огненные шары или холодные карлики, системы планет и облака космической пыли. Звёзды рождаются и умирают в грандиозных взрывах, выбрасывая в космос элементы, из которых формируются новые планеты и даже живые существа. Глядя на звёзды, мы видим не просто свет, а историю Вселенной..",
            published = "23 мая в 09:42",
            likedByMe = true,
            likes = 1250,
            shares = 420,
            views = 8900,
                    video = null
        ),
        Post(
            id = 4,
            author = "Поиск нового дома",
            authorId = 5,
            content = "4. \uD83E\uDE90 Поиск нового дома\n" +
                    "Земля — наш уютный дом, но космос зовёт нас дальше. Марс с его красными пустынями, ледяные океаны Европы или далёкие экзопланеты — возможно, именно там начнётся новая глава истории человечества. Поиск нового дома — это не только вопрос выживания, но и стремление к развитию, к тому, чтобы стать межпланетным видом.",
            published = "20 мая в 20:00",
            likedByMe = false,
            likes = 5678,
            shares = 1234,
            views = 45000,
                    video = "https://rutube.ru/video/a872dd1fcd75872ad2053bece4c5c5a7/"
        ),
        Post(
            id = 2,
            author = "Тёмная сторона Вселенной",
            authorId = 3,
            content = "Большая часть космоса состоит из тёмной материи и энергии — загадочных сил, которые мы пока не можем объяснить, но которые определяют судьбу всего сущего. Они невидимы для наших глаз и приборов, но их влияние ощущается в движении галактик и расширении Вселенной. Тёмная сторона Вселенной напоминает нам о том, как мало мы ещё знаем.",
            published = "22 мая в 10:15",
            likedByMe = false,
            likes = 342,
            shares = 89,
            views = 2300,
                    video = "https://rutube.ru/video/8823cdafa21c1c6f3fd29c1f1d992a48/"
        ),
        Post(
            id = 3,
            author = "Космос внутри нас",
            authorId = 4,
            content = "Все атомы нашего тела когда-то были частью звёзд. Мы — дети Вселенной, и каждый наш вдох связан с её историей. Углерод в наших клетках, кислород в лёгких, железо в крови — всё это было создано в недрах звёзд и выброшено в космос после их гибели. Мы буквально состоим из звёздной пыли..",
            published = "23 мая в 09:42",
            likedByMe = true,
            likes = 1250,
            shares = 420,
            views = 8900,
                    video = "https://rutube.ru/video/49b840169d9ce9bab170bb51c65d8fa6/"
        ),
        Post(
            id = 4,
            author = "Космос: новые горизонты для человечества",
            authorId = 5,
            content = "Введение\n" +
                    "Космос всегда манил человечество своей загадочностью и бескрайними просторами. Сегодня мы стоим на пороге новой эры: технологии развиваются стремительными темпами, и освоение космоса становится всё более реальным.",
            published = "20 мая в 20:00",
            likedByMe = false,
            likes = 56738,
            shares = 12324,
            views = 4000,
                    video = null
        ),
        Post(
            id = 3,
            author = "Будущее начинается сейчас",
            authorId = 4,
            content = "Космические технологии меняют нашу жизнь: спутники помогают общаться, исследовать климат и даже предсказывать будущее. Навигация, интернет, прогнозы погоды — всё это стало возможным благодаря освоению космоса. Но это только начало: впереди — орбитальные города, добыча ресурсов на астероидах и путешествия к другим звёздам.",
            published = "23 мая в 09:42",
            likedByMe = true,
            likes = 1250,
            shares = 420,
            views = 8900,
                    video = "https://rutube.ru/video/49b840169d9ce9bab170bb51c65d8fa6/"
        ),
        Post(
            id = 4,
            author = "Мы не одни?",
            authorId = 5,
            content = "АВ бескрайнем космосе миллиарды планет. Неужели среди них нет других разумных существ? Этот вопрос вдохновляет учёных и мечтателей по всему миру. Поиск внеземных цивилизаций — это не только научная задача, но и попытка понять самих себя: кто мы такие и каково наше место во Вселенной?",
            published = "20 мая в 20:00",
            likedByMe = false,
            likes = 5678,
            shares = 1234,
            views = 45000,
                    video = null
        ),

        Post(
            id = 2,
            author = "Космос — это вызов",
            authorId = 3,
            content = "Исследование Вселенной требует от нас смелости, знаний и единства. Только вместе мы сможем покорить новые горизонты. Космос объединяет людей: учёные разных стран работают над международными проектами, а успехи в освоении космоса становятся достоянием всего человечества..",
            published = "22 мая в 10:15",
            likedByMe = false,
            likes = 342,
            shares = 89,
            views = 2300,
                    video = null
        ),

        Post(
            id = 2,
            author = "Вселенная как вдохновение",
            authorId = 3,
            content = "Космос учит нас мечтать, искать ответы и не бояться неизвестности. Он — бесконечный источник вдохновения для науки, искусства и каждого из нас. Глядя на звёзды, мы понимаем, что возможности человека безграничны, а впереди — целая Вселенная для открытий.\n" +
                    "\n" +
                    "Каждый из этих текстов можно использовать для статьи, блога или выступления — они помогут взглянуть на космос по-новому!",
            published = "22 мая в 10:15",
            likedByMe = false,
            likes = 342,
            shares = 89,
            views = 2300,
                    video = null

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

    override fun save(post: Post): Post {
        if (post.id == 0L) {
            // Создание нового поста
            val newPost = post.copy(
                id = nextId++,
                author = currentUserName,
                authorId = currentUserId,
                published = formatDate(Date()),
                likedByMe = false,
                likes = 0,
                shares = 0,
                views = 0
            )
            posts = listOf(newPost) + posts
        } else {
            // Обновление существующего поста
            posts = posts.map { existingPost ->
                if (existingPost.id == post.id) {
                    // Сохраняем автора, дату и счетчики, обновляем только контент
                    existingPost.copy(content = post.content)
                } else {
                    existingPost
                }
            }
        }
        _data.value = posts
        return TODO("Provide the return value")
    }

    override fun removeById(id: Long) {
        posts = posts.filter { it.id != id }
        _data.value = posts
    }

    private fun formatDate(date: Date): String {
        val format = SimpleDateFormat("d MMM в HH:mm", Locale("ru"))
        return format.format(date)
    }
}
