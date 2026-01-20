package com.tanish.counterapp

import android.os.Bundle
import android.util.Log
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.tanish.counterapp.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    lateinit var binding: ActivityMainBinding
    var count = 0   // count variable, public so fragments can sync

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // Initialize count display
//        binding.center.text = count.toString()
    }

    //  Function to update count
    fun updateCount(isPlus: Boolean) {
        if (isPlus == true) {
            count++
            binding.center.text = count.toString()
        } else if (count > 0 && isPlus == false) {
            count--
            binding.center.text = count.toString()
        }

        // Update Activity center TextView
//        binding.center.text = count.toString()
    }
}
