package org.example.app

class PlainPizza(private val cost: Int) : Pizza {
    override fun getCost(): Double {
        return cost.toDouble()
    }
}