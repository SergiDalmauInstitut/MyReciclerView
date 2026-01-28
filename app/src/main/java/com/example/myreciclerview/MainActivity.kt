package com.example.myreciclerview

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.myreciclerview.adapter.FootballPlayerAdapter
import com.example.myreciclerview.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        initRecyclerView()
    }

    fun initRecyclerView() {
        binding.recyclerPlayer.layoutManager = LinearLayoutManager(this)
        binding.recyclerPlayer.adapter =
            FootballPlayerAdapter(FootballPlayerProvider.footballPlayerLists) { superHero ->
                onItemSelected(superHero)
            }
    }

    fun onItemSelected(footballPlayer: FootballPlayer) {
        val intent = Intent(this, DescriptionActivity::class.java)
        intent.putExtra("EXTRA_NAME", footballPlayer.player)
        intent.putExtra("EXTRA_TEAM", footballPlayer.team)
        intent.putExtra("EXTRA_DORSAL", footballPlayer.dorsal)
        intent.putExtra("EXTRA_PHOTO", footballPlayer.photo)
        intent.putExtra("EXTRA_DESC", footballPlayer.description)
        startActivity(intent)
    }
}