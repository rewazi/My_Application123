package com.example.myapplication123.core.navigation

object AppDestanation {
    const val HOME = "home"
    const val CREATE = "create"
    const val  PROFILE = "profile"

    const val POST_DETAIL = "post/{postId}"

    fun postDetailRoute(postId: Long): String = "post_detail/$postId"
}