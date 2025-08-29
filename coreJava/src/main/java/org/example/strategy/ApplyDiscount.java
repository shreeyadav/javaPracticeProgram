package org.example.strategy;

public class ApplyDiscount {
    StrategyDiscount strategyDiscount;
    public ApplyDiscount(StrategyDiscount strategyDiscount){
        this.strategyDiscount = strategyDiscount;
    }
    void getDiscount(){
        strategyDiscount.giveDiscount();
    }
    void setStrategyDiscount(StrategyDiscount strategyDiscount){
        this.strategyDiscount = strategyDiscount;
    }
}
