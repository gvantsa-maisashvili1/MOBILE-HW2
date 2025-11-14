package com.example.btumidterm

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.btumidterm.databinding.ActivityProductBinding

class ProductActivity : AppCompatActivity() {
    private lateinit var binding: ActivityProductBinding

    val productPrice = 220.00
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityProductBinding.inflate(layoutInflater)

        enableEdgeToEdge()
        setContentView(binding.root)
        binding.btnAddToCart.setOnClickListener {
            Intent(this,MyCartActivity::class.java)
                .apply {
                    putExtra(MyCartActivity.PRODUCT_PRICE_TAG, productPrice)
                }.also {
                startActivity(it)
            }

        }
    }
}