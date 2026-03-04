package org.example.app

import org.example.app.pizza.PizzaRepo

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
fun main() {
    val pizzaRepo = PizzaRepo()
    val pricingService = PricingService()
    val p = PizzaService(200, 10, "small",
        pizzaRepo,pricingService
        )
    p.addTopping("cheeseburst", 1);   // true, tax 10 → 13 (one-time uplift)
    p.addTopping("onion", 2);

    println(p.getFinalPrice())

    val p1 = PizzaService(350, 8, "medium",
        pizzaRepo,pricingService)
    p1.addTopping("mushroom", 2);      // true (2×40=80)
    p1.addTopping("cheeseburst", 1);   // false (blocked by mutual exclusion)
    val price = p1.getFinalPrice();
    println(price)
}
