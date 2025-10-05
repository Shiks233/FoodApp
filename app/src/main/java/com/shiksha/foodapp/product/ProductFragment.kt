package com.shiksha.foodapp.product

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.SeekBar
import android.widget.Toast
import androidx.fragment.app.Fragment
import com.shiksha.foodapp.databinding.FragmentProductBinding

class ProductFragment : Fragment() {

    private var _binding: FragmentProductBinding? = null
    private val binding get() = _binding!!

    private var quantity = 1

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentProductBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val args = arguments
        args?.let {
            val imageRes = it.getInt("imageRes")
            val name = it.getString("name")
            val brand = it.getString("brand")
            val rating = it.getString("rating")
            val price = it.getString("price")
            val description = it.getString("description")

            binding.burgerImageDetail.setImageResource(imageRes)
            binding.burgerNameDetail.text = "$name - $brand"
            binding.burgerRatingDetail.text = rating
            binding.burgerDescriptionDetail.text = description
            binding.burgerPriceDetail.text = price
        }

        // Handle spicy level change (optional visual feedback)
        binding.spicySeekBar.setOnSeekBarChangeListener(object : SeekBar.OnSeekBarChangeListener {
            override fun onProgressChanged(seekBar: SeekBar?, progress: Int, fromUser: Boolean) {
                // You can add logic if needed (like changing text color)
            }
            override fun onStartTrackingTouch(seekBar: SeekBar?) {}
            override fun onStopTrackingTouch(seekBar: SeekBar?) {}
        })

        // Quantity buttons
        binding.btnIncrease.setOnClickListener {
            quantity++
            binding.tvQuantity.text = quantity.toString()
        }

        binding.btnDecrease.setOnClickListener {
            if (quantity > 1) quantity--
            binding.tvQuantity.text = quantity.toString()
        }

        // Order Now button click
        binding.orderNowButton.setOnClickListener {
            Toast.makeText(requireContext(), "Ordered $quantity item(s)!", Toast.LENGTH_SHORT).show()
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}