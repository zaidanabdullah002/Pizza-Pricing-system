package org.example.app

class CheeseBurst(plainPizza: Pizza,val cnt:Int) : DecoratedPizza(plainPizza) {

    override fun getCost(): Double {
       return decoratedPizza.getCost() + 100*cnt
    }
}