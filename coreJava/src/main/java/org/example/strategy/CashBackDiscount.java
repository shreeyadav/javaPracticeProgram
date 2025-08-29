package org.example.strategy;

public class CashBackDiscount implements StrategyDiscount{
    @Override
    public void giveDiscount() {
        System.out.println("Cashback Discount");
    }
}
