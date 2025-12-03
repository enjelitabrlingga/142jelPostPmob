package com.example.a142jelpostpmob

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Toast
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.a142jelpostpmob.databinding.ActivityMainBinding
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.rvPosts.layoutManager = LinearLayoutManager(this)
        fetchData()
    }

    private fun fetchData() {
        RetrofitClient.instance.getPosts()
            .enqueue(object : Callback<List<BookResponse>> {

                override fun onResponse(
                    call: Call<List<BookResponse>>,
                    response: Response<List<BookResponse>>
                ) {
                    val books = response.body() ?: emptyList()

                    val posts = books.map {
                        Post(
                            title = it.title,
                            imageUrl = it.cover,
                            author = it.originalTitle,
                            date = it.releaseDate,
                            body = it.description
                        )
                    }

                    binding.rvPosts.adapter = PostAdapter(posts)
                }

                override fun onFailure(call: Call<List<BookResponse>>, t: Throwable) {
                    Toast.makeText(this@MainActivity, t.message, Toast.LENGTH_SHORT).show()
                }
            })
    }
}
