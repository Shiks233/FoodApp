package com.shiksha.foodapp.home

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.shiksha.foodapp.model.BurgerItem
import com.shiksha.foodapp.R

class HomeViewModel : ViewModel() {

    private val _burgerList = MutableLiveData<List<BurgerItem>>()
    val burgerList: LiveData<List<BurgerItem>> get() = _burgerList

    init {
        loadBurgers()
    }

    private fun loadBurgers() {
        _burgerList.value = listOf(
            BurgerItem(R.drawable.cheeseburger, "Cheeseburger", "Wendy's", "4.9"),
            BurgerItem(R.drawable.doublechickenburger, "Double Burger", "McDonald's", "4.7"),
            BurgerItem(R.drawable.veggieburger, "Veggie Burger", "Burger King", "4.6"),
            BurgerItem(R.drawable.chickenburger, "Chicken Burger", "KFC", "4.8")
        )
    }
}
