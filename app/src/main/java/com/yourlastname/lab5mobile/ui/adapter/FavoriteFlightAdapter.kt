package com.yourlastname.lab5mobile.ui.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.yourlastname.lab5mobile.R
import com.yourlastname.lab5mobile.domain.model.FavoriteFlight

class FavoriteFlightAdapter(
    private val onRemoveClick: (FavoriteFlight) -> Unit
) : RecyclerView.Adapter<FavoriteFlightAdapter.FavoriteViewHolder>() {

    private val favorites = mutableListOf<FavoriteFlight>()

    class FavoriteViewHolder(parent: ViewGroup) :
        RecyclerView.ViewHolder(
            LayoutInflater.from(parent.context)
                .inflate(R.layout.item_favorite_flight, parent, false)
        ) {
        val routeTextView: TextView = itemView.findViewById(R.id.favoriteRouteTextView)
        val removeButton: Button = itemView.findViewById(R.id.removeFavoriteButton)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): FavoriteViewHolder {
        return FavoriteViewHolder(parent)
    }

    override fun onBindViewHolder(holder: FavoriteViewHolder, position: Int) {
        val favorite = favorites[position]

        holder.routeTextView.text =
            "${favorite.departureCode} → ${favorite.destinationCode}"

        holder.removeButton.setOnClickListener {
            onRemoveClick(favorite)
        }
    }

    override fun getItemCount(): Int = favorites.size

    fun submitList(newFavorites: List<FavoriteFlight>) {
        favorites.clear()
        favorites.addAll(newFavorites)
        notifyDataSetChanged()
    }
}