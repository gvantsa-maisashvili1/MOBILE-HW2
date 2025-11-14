package com.example.btumidterm

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.example.btumidterm.databinding.ActivityMyCartBinding
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch

class MyCartActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMyCartBinding

    private val count = MutableStateFlow(1)
    private var productPrice: Double = 0.0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMyCartBinding.inflate(layoutInflater)
        setContentView(binding.root)

        productPrice = intent.getDoubleExtra(PRODUCT_PRICE_TAG, 0.0)
        binding.txtPrice.text = productPrice.toString()

        lifecycleScope.launch {
            count.collectLatest {
                binding.txtQuantity.text  = it.toString()
                binding.txtTotal.text = "${productPrice * it} $"
            }
        }

        binding.btnIncrease.setOnClickListener {
            count.value = count.value + 1
        }

        binding.btnDecrease.setOnClickListener {
            if (count.value > 1) {
                count.value = count.value - 1
            }
        }

        binding.btnPlaceOrder.setOnClickListener {
            Intent(this, ResultActivity::class.java).also { startActivity(it) }
        }
    }

    companion object {
        const val PRODUCT_PRICE_TAG = "ProductPriceTag"
    }
}
