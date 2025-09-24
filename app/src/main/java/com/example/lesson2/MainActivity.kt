package com.example.lesson2

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.lesson2.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Load the initial fragment - ADD THIS LINE
        if (savedInstanceState == null) {
            replaceFragment(Home())
        }

        binding.bottomNavigationView.setOnItemSelectedListener { menuItem ->
            when (menuItem.itemId) {
                R.id.home -> replaceFragment(Home())
                R.id.redbull -> replaceFragment(Redbull())
                R.id.Mercedes -> replaceFragment(Mercedes())
                else -> {
                }
            }
            true
        }
    }

    private fun replaceFragment(fragment: androidx.fragment.app.Fragment) {
        val fragmentManager = supportFragmentManager
        val fragmentTransformation = fragmentManager.beginTransaction()
        fragmentTransformation.replace(R.id.frame_layout, fragment)
        fragmentTransformation.commit()
    }
}