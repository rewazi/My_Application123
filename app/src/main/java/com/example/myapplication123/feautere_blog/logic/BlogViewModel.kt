package com.example.myapplication123.feautere_blog.logic

import androidx.lifecycle.ViewModel
import com.example.myapplication123.data.model.BlogPost

class BlogViewModel: ViewModel() {
    val posts =mutableListOf<BlogPost>()

    fun getPostId(postId: Long): BlogPost? {
        return posts.find { it.id == postId }
    }


    fun addPost(title: String,content: String){
        val cleanTitle = title.trim()
        val cleanContent = content.trim()
        if(cleanTitle.isEmpty()|| cleanContent.isEmpty()) return

        posts.add(
            0,
            BlogPost(
                id = System.currentTimeMillis(),
                    title=cleanTitle,
                    content=cleanContent,
                    createdAt = System.currentTimeMillis()
            )
        )

    }
}