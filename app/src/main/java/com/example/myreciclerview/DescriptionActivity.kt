package com.example.myreciclerview

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.bumptech.glide.Glide
import com.example.myreciclerview.databinding.ActivityDescriptionBinding

private lateinit var binding: ActivityDescriptionBinding
class DescriptionActivity() : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDescriptionBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val name = intent.getStringExtra("EXTRA_NAME").orEmpty()
        val team = intent.getStringExtra("EXTRA_TEAM").orEmpty()
        val dorsal = intent.getStringExtra("EXTRA_DORSAL").orEmpty()
        val photo = intent.getStringExtra("EXTRA_PHOTO").orEmpty()
        val desc = intent.getStringExtra("EXTRA_DESC").orEmpty()

        initUi(name, team, dorsal, photo, desc)
    }

    private fun initUi(name: String, team: String, dorsal: String, photo: String, desc: String) {
        binding.tvNomDorsal.text = "$name, $dorsal"
        binding.tvEquip.text = team
        binding.tvDescripcio.text = desc
        Glide.with(this).load(photo).into(binding.ivImatge)
    }
}