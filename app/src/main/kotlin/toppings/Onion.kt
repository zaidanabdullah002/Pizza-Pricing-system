package org.example.app

class Onion(plainPizza: Pizza,val cnt:Int) : DecoratedPizza(plainPizza)
{
    override fun getCost(): Double {
        return decoratedPizza.getCost() + 30*cnt
    }
}