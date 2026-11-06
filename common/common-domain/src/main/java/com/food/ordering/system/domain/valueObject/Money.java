package com.food.ordering.system.domain.valueObject;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Objects;

public class Money {
    private final BigDecimal amount;

    public static final Money zero = new Money(BigDecimal.ZERO);

    public Money(BigDecimal amount) {
        this.amount = amount;
    }

    public BigDecimal getAmount() {
        return amount;
    }
    public boolean isGreaterThan(Money money) {
        return  this.amount != null && money.amount.compareTo(this.amount) > 0;
    }
    public boolean isGreaterThanZero() {
        return  this.amount != null && this.amount.compareTo(BigDecimal.ZERO) > 0;
    }
    public Money multiply(int factor) {
         return new Money(this.amount.multiply(BigDecimal.valueOf(factor)));
    }
    public Money add(Money money) {
        return new Money(setScale(this.amount.add(money.amount)));
    }
    public Money subtract(Money money) {
        return new Money(setScale(this.amount.subtract(money.amount)));
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        if (!super.equals(o)) return false;
        Money money = (Money) o;
        return Objects.equals(amount, money.amount);
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), amount);
    }

    public BigDecimal setScale(BigDecimal amount) {
        return amount.setScale(2, RoundingMode.HALF_EVEN);
    }
}
