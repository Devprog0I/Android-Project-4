package com.example.task4.data

import androidx.compose.ui.graphics.Color

object PlacesRepository {
    private val places = listOf(
        Place(
            1, "Кремль", "Достопримечательности", 
            "Исторический комплекс в центре Москвы, резиденция Президента РФ.", 
            rating = 4.9f, 
            imageUrl = "https://img.freepik.com/free-photo/view-of-moscow-kremlin-at-sunset-russia_268835-1153.jpg",
            color = Color(0xFFB71C1C)
        ),
        Place(
            2, "Храм Василия Блаженного", "Достопримечательности", 
            "Православный храм на Красной площади, памятник русской архитектуры.", 
            rating = 4.8f, 
            imageUrl = "https://img.freepik.com/free-photo/st-basils-cathedral-moscow-russia_268835-816.jpg",
            color = Color(0xFFD32F2F)
        ),
        Place(
            3, "Большой театр", "Достопримечательности", 
            "Один из крупнейших в России и один из самых значительных в мире театров оперы и балета.", 
            rating = 4.9f, 
            imageUrl = "https://img.freepik.com/free-photo/bolshoi-theatre-in-moscow_1127-3232.jpg",
            color = Color(0xFFF44336)
        ),
        Place(
            4, "Третьяковская галерея", "Достопримечательности", 
            "Художественный музей, основанный в 1856 году купцом Павлом Третьяковым.", 
            rating = 4.8f, 
            imageUrl = "https://img.freepik.com/free-photo/facade-of-tretyakov-gallery-in-moscow_1127-3316.jpg",
            color = Color(0xFFEF5350)
        ),
        Place(
            5, "Парк Горького", "Парки", 
            "Центральный парк культуры и отдыха имени Максима Горького.", 
            rating = 4.7f, 
            imageUrl = "https://img.freepik.com/free-photo/gorky-park-in-moscow_1127-3312.jpg",
            color = Color(0xFF2E7D32)
        ),
        Place(
            6, "Зарядье", "Парки", 
            "Современный парк с парящим мостом и разнообразными ландшафтными зонами.", 
            rating = 4.6f, 
            imageUrl = "https://img.freepik.com/free-photo/zaryadye-park-in-moscow_1127-3318.jpg",
            color = Color(0xFF388E3C)
        ),
        Place(
            7, "Аптекарский огород", "Парки", 
            "Старейший ботанический сад в России, основанный Петром I.", 
            rating = 4.7f, 
            imageUrl = "https://img.freepik.com/free-photo/botanical-garden_1127-3320.jpg",
            color = Color(0xFF43A047)
        ),
        Place(
            8, "ВДНХ", "Парки", 
            "Выставка достижений народного хозяйства, огромный парк с павильонами и фонтанами.", 
            rating = 4.8f, 
            imageUrl = "https://img.freepik.com/free-photo/vdnh-exhibition-in-moscow_1127-3322.jpg",
            color = Color(0xFF4CAF50)
        ),
        Place(
            9, "Кафе Пушкинъ", "Рестораны", 
            "Знаменитый ресторан русской дворянской кухни в особняке на Тверском бульваре.", 
            rating = 4.9f, 
            imageUrl = "https://img.freepik.com/free-photo/luxurious-restaurant-interior_1127-3324.jpg",
            color = Color(0xFF0277BD)
        ),
        Place(
            10, "White Rabbit", "Рестораны", 
            "Современный русский ресторан с панорамным видом на Москву.", 
            rating = 4.8f, 
            imageUrl = "https://img.freepik.com/free-photo/modern-restaurant-interior_1127-3326.jpg",
            color = Color(0xFF0288D1)
        )
    )

    fun getCategories(): List<String> = listOf("Достопримечательности", "Парки", "Рестораны")

    fun getPlacesByCategory(category: String): List<Place> = places.filter { it.category == category }
    
    fun getPlaceById(id: Int): Place? = places.find { it.id == id }
}
