package org.example.strategy;

public class StrategyPatternDiscount implements StrategyDiscount{
    @Override
    public void giveDiscount() {
        System.out.println("StrategyPatternDiscount");
    }
}
