package com.wipro.bank.acc;

public abstract class Account {
    int tenure;
    float principal;
    float rateofInterest;

    public void setInterest(int age, String gender) {
        if (gender.equalsIgnoreCase("Male") && age < 60) {
            rateofInterest = 9.8f;
        } else if (gender.equalsIgnoreCase("Male") && age >= 60) {
            rateofInterest = 10.5f;
        } else if (gender.equalsIgnoreCase("Female") && age < 58) {
            rateofInterest = 10.2f;
        } else if (gender.equalsIgnoreCase("Female") && age >= 58) {
            rateofInterest = 10.8f;
        }
    }

    public float calculateMaturityAmount(float totalPrincipleDeposited, float maturityInterest) {
        return totalPrincipleDeposited + maturityInterest;
    }

    public abstract float calculateInterest();
    public abstract float calculateAmountDepsoited();

    public float calculateMaturityAmount() {
        return 0;
    }
}
