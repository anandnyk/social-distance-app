package com.yourname.socialdistance

import android.app.Activity
import android.os.Bundle

class BlockActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        
        // Tells the activity to display our specific XML layout
        setContentView(R.layout.activity_block)
    }
}