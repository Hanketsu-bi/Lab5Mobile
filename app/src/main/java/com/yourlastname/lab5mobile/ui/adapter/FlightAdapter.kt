package com.yourlastname.lab5mobile.ui.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.yourlastname.lab5mobile.R
import com.yourlastname.lab5mobile.domain.model.Flight

class FlightAdapter(
    private val onFavoriteClick: (Flight) -> Unit
) : RecyclerView.Adapter<FlightAdapter.FlightViewHolder>() {

    private val flights = mutableListOf<Flight>()

    class FlightViewHolder(parent: ViewGroup) :
        RecyclerView.ViewHolder(
            LayoutInflater.from(parent.context)
                .inflate(R.layout.item_flight, parent, false)
        ) {
        val routeTextView: TextView = itemView.findViewById(R.id.routeTextView)
        val airportNameTextView: TextView = itemView.findViewById(R.id.airportNameTextView)
        val favoriteButton: Button = itemView.findViewById(R.id.favoriteButton)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): FlightViewHolder {
        return FlightViewHolder(parent)
    }

    override fun onBindViewHolder(holder: FlightViewHolder, position: Int) {
        val flight = flights[position]

        holder.routeTextView.text = "${flight.departureCode} → ${flight.destinationCode}"
        holder.airportNameTextView.text = flight.destinationName
        holder.favoriteButton.text = if (flight.isFavorite) "Удалить" else "В избранное"

        holder.favoriteButton.setOnClickListener {
            onFavoriteClick(flight)
        }
    }

    override fun getItemCount(): Int = flights.size

    fun submitList(newFlights: List<Flight>) {
        flights.clear()
        flights.addAll(newFlights)
        notifyDataSetChanged()
    }
}