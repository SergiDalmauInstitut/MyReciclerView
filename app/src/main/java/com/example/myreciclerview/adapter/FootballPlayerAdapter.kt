package com.example.myreciclerview.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.myreciclerview.FootballPlayer
import com.example.myreciclerview.R

class FootballPlayerAdapter(
    private val footballPlayerList: List<FootballPlayer>,
    private val onClickListener: (FootballPlayer) -> Unit
) : RecyclerView.Adapter<FootballPlayerViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): FootballPlayerViewHolder {
        val layoutInflater = LayoutInflater.from(parent.context)

        return FootballPlayerViewHolder(layoutInflater.inflate(R.layout.item_player, parent, false))
    }

    override fun onBindViewHolder(holder: FootballPlayerViewHolder, position: Int) {
        val item = footballPlayerList[position]

        holder.render(item, onClickListener)
    }

    override fun getItemCount(): Int = footballPlayerList.size

}