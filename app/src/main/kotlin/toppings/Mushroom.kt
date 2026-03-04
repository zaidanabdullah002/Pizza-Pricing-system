package org.example.app.Toppings

import org.example.app.pizza.Pizza

class Mushroom(plainPizza: Pizza, val cnt:Int) : DecoratedPizza(plainPizza) {
    override fun getCost(): Double {
        return decoratedPizza.getCost() + 50*cnt
    }
}