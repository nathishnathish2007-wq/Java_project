package com.wipro.bank.acc;

public class RDAccount extends Account {

    public RDAccount(int tenure, float principal) {
        this.tenure = tenure;
        this.principal = principal;
    }

    @Override
    public float calculateAmountDepsoited() {
        return this.principal * this.tenure * 12;
    }

    @Override
    public float calculateInterest() {
        float totalAccumulatedAmount = 0.0f;
        float r = this.rateofInterest / 100.0f;
        float n = 4.0f;
        int totalMonths = this.tenure * 12;

        for (int i = 0; i < totalMonths; i++) {
            float t = (float) (totalMonths - i) / 12.0f;
            float baseFactor = 1.0f + (r / n);
            float exponent = n * t;
            float installmentMaturityValue = this.principal * (float) Math.pow(baseFactor, exponent);
            totalAccumulatedAmount += installmentMaturityValue;
        }

        return totalAccumulatedAmount - calculateAmountDepsoited();
    }

    @Override
    public float calculateMaturityAmount() {
        return calculateMaturityAmount(calculateAmountDepsoited(), calculateInterest());
    }
}
