package com.example.zd2_siver

import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.ListView
import androidx.appcompat.app.AppCompatActivity

class ChatListScreen : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_chat_list_screen)

        val seriesList = listOf("Lucifer", "The Witcher", "LOST", "The Magicians")
        val listView = findViewById<ListView>(R.id.chatListView)

        val adapter = ArrayAdapter(
            this,
            R.layout.list_item_white_text,
            seriesList
        )

        listView.adapter = adapter
    }
}