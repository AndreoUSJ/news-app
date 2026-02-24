package com.example.newsapp
import com.example.newsapp.R
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.DividerItemDecoration
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val recyclerView = findViewById<RecyclerView>(R.id.recyclerView)
        val layoutManager = LinearLayoutManager(this)
        recyclerView.layoutManager = layoutManager

        // Bonus Point 1: Add divider between items
        val divider = DividerItemDecoration(this, layoutManager.orientation)
        recyclerView.addItemDecoration(divider)

        // Bonus Point 2: Each item has different title, description, and image
        val newsList = listOf(
            NewsItem(
                title = "Breaking: Major Tech Summit Announced",
                description = "World leaders in technology gather to discuss the future of AI and its impact on society.",
                imageResId = R.drawable.ic_news_tech
            ),
            NewsItem(
                title = "Climate Conference Reaches New Agreement",
                description = "Nations pledge to reduce carbon emissions by 50% over the next decade in landmark deal.",
                imageResId = R.drawable.ic_news_climate
            ),
            NewsItem(
                title = "Space Mission Successfully Launches",
                description = "Astronauts aboard the new spacecraft are en route to the International Space Station.",
                imageResId = R.drawable.ic_news_space
            ),
            NewsItem(
                title = "Global Economy Shows Strong Recovery",
                description = "Markets surge as new economic data points to a robust post-pandemic recovery worldwide.",
                imageResId = R.drawable.ic_news_economy
            ),
            NewsItem(
                title = "Breakthrough in Medical Research",
                description = "Scientists develop a new treatment that shows promising results against rare diseases.",
                imageResId = R.drawable.ic_news_medical
            ),
            NewsItem(
                title = "Sports: Championship Finals This Weekend",
                description = "Fans are gearing up for the most anticipated sporting event of the year this Sunday.",
                imageResId = R.drawable.ic_news_sports
            )
        )

        recyclerView.adapter = NewsAdapter(newsList)
    }
}
