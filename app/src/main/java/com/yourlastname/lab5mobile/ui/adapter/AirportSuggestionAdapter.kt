package com.yourlastname.lab5mobile.ui.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.yourlastname.lab5mobile.R
import com.yourlastname.lab5mobile.domain.model.Airport

class AirportSuggestionAdapter(
    private val onAirportClick: (Airport) -> Unit
) : RecyclerView.Adapter<AirportSuggestionAdapter.AirportViewHolder>() {

    private val airports = mutableListOf<Airport>()

    class AirportViewHolder(parent: ViewGroup) :
        RecyclerView.ViewHolder(
            LayoutInflater.from(parent.context)
                .inflate(R.layout.item_airport_suggestion, parent, false)
        ) {
        val textView: TextView = itemView.findViewById(R.id.suggestionTextView)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): AirportViewHolder {
        return AirportViewHolder(parent)
    }

    override fun onBindViewHolder(holder: AirportViewHolder, position: Int) {
        val airport = airports[position]
        holder.textView.text = "${airport.iataCode} — ${airport.name}"

        holder.itemView.setOnClickListener {
            onAirportClick(airport)
        }
    }

    override fun getItemCount(): Int = airports.size

    fun submitList(newAirports: List<Airport>) {
        airports.clear()
        airports.addAll(newAirports)
        notifyDataSetChanged()
    }
}