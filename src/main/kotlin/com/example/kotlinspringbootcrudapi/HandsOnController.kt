package com.example.kotlinspringbootcrudapi

import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.RequestParam
import org.springframework.web.bind.annotation.RestController
import java.time.LocalDate
import java.time.LocalDateTime

@RestController
class HandsOnController {
    @GetMapping("/")
    fun getHello(): String {
        return "Hello World!"
    }

    // 変数定義の例
    @GetMapping("/var")
    fun variableSample(): String {
        val name: String = "Kotlin"
        var count: Int = 1
        count += 1
        return "name=$name, count=$count"
    }

    // 配列（リスト）作成と操作の例
    @GetMapping("/list")
    fun listSample(): String {
        val fruits = mutableListOf("apple", "banana")
        fruits.add("orange")
        fruits.remove("banana")
        val first = fruits[0]
        return first
    }

    // 配列のループ処理の例
    @GetMapping("/loop")
    fun loopSample(): Int {
        val nums = listOf(1, 2, 3)
        var sum = 0
        for (n in nums) {
            sum += n
        }
        return sum
    }

    // Boolean型の例
    @GetMapping("/bool")
    fun boolSample(): Boolean {
        val isActive = true
        return isActive
    }

    // LocalDate, LocalDateTime型の例
    @GetMapping("/date")
    fun dateSample(): String {
        val today = LocalDate.now()
        val now = LocalDateTime.now()
        return "today=$today, now=$now"
    }

    // Map型の例
    @GetMapping("/map")
    fun mapSample(): Map<String, Any>? {
        val user = mapOf(
            "id" to 1,
            "name" to "Taro"
        )
        val book = mapOf(
            "title" to "Kotlin Programming",
            "author" to "John Doe",
            "price" to 2999
        )
        return mapOf("user" to user, "book" to book)
    }

    // Data classの例
    data class User(
        val id: Int,
        val name: String,
        val email: String
    )

    @GetMapping("/user")
    fun userSample(): User {
        return User(1, "Taro", "taro@example.com")
    }

    // Data classのリストを返す（一覧API）
    @GetMapping("/users")
    fun usersSample(): List<User> {
        return listOf(
            User(1, "Taro", "taro@example.com"),
            User(2, "Jiro", "jiro@example.com"),
            User(3, "Hanako", "hanako@example.com")
        )
    }

    // リストの検索・フィルタ
    @GetMapping("/user/search")
    // クエリパラメータを使ってユーザーを検索
    // 例: /user/search?name=Taro
    fun searchUser(@RequestParam name: String): User? {
        val users = listOf(
            User(1, "Taro", "taro@example.com"),
            User(2, "Jiro", "jiro@example.com"),
            User(3, "Hanako", "hanako@example.com")
        )
        return users.find { it.name == name }
    }

    @GetMapping("/user/{id}")
    // パスパラメータを使ってユーザーを取得
    // 例: /user/1
    fun getUserById(@PathVariable id: Int): User? {
        val users = listOf(
            User(1, "Taro", "taro@example.com"),
            User(2, "Jiro", "jiro@example.com"),
            User(3, "Hanako", "hanako@example.com"),
        )
        return users.find { it.id == id }
    }

}