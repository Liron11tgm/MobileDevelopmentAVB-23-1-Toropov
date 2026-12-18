package com.example.lab6.data

import com.example.lab6.R
import com.example.lab6.model.Topic

class DataSource {
    fun loadTopics(): List<Topic> {
        return listOf(
            Topic(R.string.architecture, 58, R.drawable.architecture),
            Topic(R.string.automotive, 30, R.drawable.automotive),
            Topic(R.string.biology, 17, R.drawable.biology),
            Topic(R.string.business, 100, R.drawable.business),
            Topic(R.string.crafts, 121, R.drawable.crafts),
            Topic(R.string.culinary, 20, R.drawable.culinary),
            Topic(R.string.design, 78, R.drawable.design),
            Topic(R.string.drawing, 91, R.drawable.drawing),
            Topic(R.string.ecology, 10, R.drawable.ecology),
            Topic(R.string.engineering, 30, R.drawable.engineering),
            Topic(R.string.fashion, 42, R.drawable.fashion),
            Topic(R.string.film, 70, R.drawable.film),
            Topic(R.string.finance, 57, R.drawable.finance),
            Topic(R.string.gaming, 66, R.drawable.gaming),
            Topic(R.string.geology, 23, R.drawable.geology),
            Topic(R.string.history, 64, R.drawable.history),
            Topic(R.string.journalism, 52, R.drawable.journalism),
            Topic(R.string.law, 34, R.drawable.law),
            Topic(R.string.lifestyle, 80, R.drawable.lifestyle),
            Topic(R.string.music, 90, R.drawable.music),
            Topic(R.string.painting, 63, R.drawable.painting),
            Topic(R.string.photography, 58, R.drawable.photography),
            Topic(R.string.physics, 28, R.drawable.physics),
            Topic(R.string.tech, 71, R.drawable.tech)
        )
    }
}
