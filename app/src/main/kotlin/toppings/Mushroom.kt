package org.example.app

class Mushroom(plainPizza: Pizza,val cnt:Int) : DecoratedPizza(plainPizza) {
    override fun getCost(): Double {
        return decoratedPizza.getCost() + 50*cnt
    }
}