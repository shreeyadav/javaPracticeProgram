package org.example.strategy;

public class StrategyDesignPattern {
    public static void main(String[] args) {
        ApplyDiscount applyDiscount = new ApplyDiscount(new FlatDiscount());
        applyDiscount.getDiscount();
        applyDiscount.setStrategyDiscount(new CashBackDiscount());
        applyDiscount.getDiscount();
    }
}
