package com.example.myreciclerview.adapter

import android.view.View
import androidx.recyclerview.widget.RecyclerView
import com.example.myreciclerview.FootballPlayer
import com.bumptech.glide.Glide
import com.example.myreciclerview.databinding.ItemPlayerBinding


class FootballPlayerViewHolder(view: View) : RecyclerView.ViewHolder(view) {

    val binding = ItemPlayerBinding.bind(view)

    fun render(footballPlayerModel: FootballPlayer, onClickListener: (FootballPlayer) -> Unit) {
        binding.tvPlayerName.text = footballPlayerModel.player
        binding.tvDorsal.text = footballPlayerModel.dorsal
        binding.tvTeam.text = footballPlayerModel.team

        Glide.with(binding.ivPlayer).load(footballPlayerModel.photo).into(binding.ivPlayer)
        itemView.setOnClickListener { onClickListener(footballPlayerModel) }
    }
}