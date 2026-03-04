package org.example.app

import org.example.app.pizza.Pizza
import org.example.app.pizza.PizzaRepo

class PricingService {
    fun calculatePrice(currentPizza: Pizza, pizzaRepo: PizzaRepo): Int {
        var currentPrice = currentPizza.getCost()
        val mp = pizzaRepo.cntMap
        var tax = pizzaRepo.taxPercentage
        val cnt = mp.getOrDefault("cheeseburst",0)
        if(cnt > 0){
            currentPrice-=(cnt-1)*30
            tax+=(tax*0.30)
        }
        val finalPrice = currentPrice + (currentPrice * tax/100)
        return (finalPrice+0.5).toInt()
    }
}