package com.skyscanner.flightscry

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle

/**
 * MainActivity for the Flightscry application.
 *
 * Flightscry is a proof-of-concept mobile flight itinerary app built for
 * Skyscanner's Forage virtual work experience programme (Task 3).
 *
 * The UI is built using Backpack, Skyscanner's custom Android UI library,
 * and displays dummy flight data for a hypothetical user's upcoming flight.
 *
 * Flight Details (Dummy Data):
 *  - Flight Number : SK 4821
 *  - Route         : LHR (London Heathrow) → CDG (Paris Charles de Gaulle)
 *  - Departure     : 08:30, Terminal 2, Gate B14
 *  - Arrival       : 11:15, Terminal 2E, Belt 7
 *  - Passenger     : Alex Johnson, Seat 22A, Booking Ref SKY7X2Q
 */
class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
    }
}
