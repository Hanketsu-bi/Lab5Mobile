package com.yourlastname.lab5mobile

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.yourlastname.lab5mobile.ui.screen.FlightSearchFragment

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        if (savedInstanceState == null) {
            supportFragmentManager.beginTransaction()
                .replace(R.id.mainContainer, FlightSearchFragment())
                .commit()
        }
    }
}