package aud3.bank;

public abstract class Account {
    private String accountOwner;
    private int id;
    private static int idSeed = 1;
    private double currentAmount;
    private AccountType accountType;

    public Account(String accountOwner, double currentAmount) {
        this.accountOwner = accountOwner;
        this.id = idSeed;
        idSeed++;
        this.currentAmount = currentAmount;

    }

    public double getCurrentAmount() {
        return currentAmount;
    }

    public void addAmount(double amount) {
        currentAmount += amount;
    }

    public abstract AccountType getAccountType();

    public void withdrawAmount(double amount) throws CanNotWithdrawMoneyException {
        if (currentAmount < amount)
            throw new CanNotWithdrawMoneyException(currentAmount, amount);
        currentAmount -= amount;

    }

    @Override
    public String toString() {
        return String.format("%d: %02f", id, currentAmount);
    }
}
