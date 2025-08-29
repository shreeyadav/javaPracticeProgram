package org.example.strategy;

public class FlatDiscount implements StrategyDiscount{
    @Override
    public void giveDiscount() {
        System.out.println("Flat Discount");
    }
}
