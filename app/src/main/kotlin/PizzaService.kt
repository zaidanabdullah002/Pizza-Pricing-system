package org.example.app

import org.example.app.Toppings.CheeseBurst
import org.example.app.Toppings.Mushroom
import org.example.app.Toppings.Onion
import org.example.app.pizza.Pizza
import org.example.app.pizza.PizzaRepo
import org.example.app.pizza.PlainPizza

class PizzaService(
    basePrice: Int,
    val taxPercentage: Int,
    val size: String,
    val pizzaRepo: PizzaRepo,
    val pricingService: PricingService
) {
    private var currentPizza: Pizza = PlainPizza(basePrice)
    init {
        pizzaRepo.taxPercentage = taxPercentage.toDouble()
    }
    fun addTopping(topping: String, cnt: Int): Boolean {
        val mp = pizzaRepo.cntMap


        currentPizza = when (topping) {
            "cheeseburst" -> {
                if(mp.getOrDefault("mushroom",0) > 0) return false
                CheeseBurst(currentPizza, cnt)
            }
            "onion" -> {
                Onion(currentPizza, cnt)
            }
            "mushroom"-> {
                if(mp.getOrDefault("cheeseburst",0) > 0) return false
                Mushroom(currentPizza, cnt)
            }
            else -> {
                CheeseBurst(currentPizza, cnt)
            }
        }
        mp[topping] = mp.getOrDefault(topping, 0) + cnt
        return true
    }
    fun getFinalPrice(): Int {
        println("Final Pizza price : ")
        return pricingService.calculatePrice(currentPizza,pizzaRepo)
    }
}