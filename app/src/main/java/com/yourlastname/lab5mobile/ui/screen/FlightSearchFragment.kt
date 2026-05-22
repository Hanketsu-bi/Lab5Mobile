package com.yourlastname.lab5mobile.ui.screen

import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.View
import android.widget.EditText
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.yourlastname.lab5mobile.R
import com.yourlastname.lab5mobile.data.repository.FlightRepository
import com.yourlastname.lab5mobile.ui.adapter.AirportSuggestionAdapter
import com.yourlastname.lab5mobile.ui.adapter.FavoriteFlightAdapter
import com.yourlastname.lab5mobile.ui.adapter.FlightAdapter
import com.yourlastname.lab5mobile.ui.viewmodel.FlightSearchViewModel
import com.yourlastname.lab5mobile.ui.viewmodel.FlightSearchViewModelFactory
import kotlinx.coroutines.launch

class FlightSearchFragment : Fragment(R.layout.fragment_flight_search) {

    private val viewModel: FlightSearchViewModel by viewModels {
        FlightSearchViewModelFactory(
            FlightRepository()
        )
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val searchEditText = view.findViewById<EditText>(R.id.searchEditText)
        val titleTextView = view.findViewById<TextView>(R.id.titleTextView)

        val suggestionsRecyclerView =
            view.findViewById<RecyclerView>(R.id.suggestionsRecyclerView)

        val resultsRecyclerView =
            view.findViewById<RecyclerView>(R.id.resultsRecyclerView)

        val suggestionAdapter = AirportSuggestionAdapter { airport ->
            viewModel.onAirportSelected(airport)
        }

        val flightAdapter = FlightAdapter { flight ->
            viewModel.toggleFavorite(flight)
        }

        val favoriteAdapter = FavoriteFlightAdapter { favoriteFlight ->
            viewModel.removeFavorite(favoriteFlight)
        }

        suggestionsRecyclerView.layoutManager = LinearLayoutManager(requireContext())
        suggestionsRecyclerView.adapter = suggestionAdapter

        resultsRecyclerView.layoutManager = LinearLayoutManager(requireContext())

        searchEditText.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(
                text: CharSequence?,
                start: Int,
                count: Int,
                after: Int
            ) = Unit

            override fun onTextChanged(
                text: CharSequence?,
                start: Int,
                before: Int,
                count: Int
            ) {
                viewModel.onSearchQueryChanged(text.toString())
            }

            override fun afterTextChanged(editable: Editable?) = Unit
        })

        lifecycleScope.launch {
            viewModel.searchQuery.collect { query ->
                if (searchEditText.text.toString() != query) {
                    searchEditText.setText(query)
                    searchEditText.setSelection(query.length)
                }

                if (query.isBlank()) {
                    titleTextView.text = getString(R.string.favorites_title)
                    resultsRecyclerView.adapter = favoriteAdapter
                } else {
                    titleTextView.text = getString(R.string.flights_title)
                    resultsRecyclerView.adapter = flightAdapter
                }
            }
        }

        lifecycleScope.launch {
            viewModel.airportSuggestions.collect { airports ->
                suggestionAdapter.submitList(airports)
            }
        }

        lifecycleScope.launch {
            viewModel.flights.collect { flights ->
                flightAdapter.submitList(flights)
            }
        }

        lifecycleScope.launch {
            viewModel.favoriteFlights.collect { favorites ->
                favoriteAdapter.submitList(favorites)
            }
        }
    }
}