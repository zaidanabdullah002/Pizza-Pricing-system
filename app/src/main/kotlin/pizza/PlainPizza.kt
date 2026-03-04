package org.example.app.pizza

class PlainPizza(private val cost: Int) : Pizza {
    override fun getCost(): Double {
        return cost.toDouble()
    }
}