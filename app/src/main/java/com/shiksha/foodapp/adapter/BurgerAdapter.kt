package com.shiksha.foodapp.adapter

import android.os.Bundle
import androidx.fragment.app.FragmentActivity
import androidx.recyclerview.widget.RecyclerView
import android.view.LayoutInflater
import android.view.ViewGroup
import com.shiksha.foodapp.model.ProductItem
import com.shiksha.foodapp.databinding.ItemProductBinding
import com.shiksha.foodapp.ProductDetailFragment
import com.shiksha.foodapp.R

class BurgerAdapter(private val burgerList: List<ProductItem>) :
    RecyclerView.Adapter<BurgerAdapter.BurgerViewHolder>() {

    inner class BurgerViewHolder(val binding: ItemProductBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): BurgerViewHolder {
        val binding = ItemBurgerBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return BurgerViewHolder(binding)
    }

    override fun getItemCount(): Int = burgerList.size

    override fun onBindViewHolder(holder: BurgerViewHolder, position: Int) {
        val item = burgerList[position]
        holder.binding.burgerImage.setImageResource(item.imageRes)
        holder.binding.burgerName.text = item.name
        holder.binding.burgerBrand.text = item.brand
        holder.binding.burgerRating.text = item.rating

        // On click → navigate to ProductDetailFragment
        holder.itemView.setOnClickListener {
            val activity = it.context as FragmentActivity
            val bundle = Bundle().apply {
                putInt("imageRes", item.imageRes)
                putString("name", item.name)
                putString("brand", item.brand)
                putString("rating", item.rating)
                putString("price", item.price)
                putString("description", item.description)
            }

            val fragment = ProductDetailFragment()
            fragment.arguments = bundle

            activity.supportFragmentManager.beginTransaction()
                .replace(R.id.fragment_container, fragment)
                .addToBackStack(null)
                .commit()
        }
    }
}
