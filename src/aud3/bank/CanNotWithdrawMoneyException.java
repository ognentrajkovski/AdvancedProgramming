package aud3.bank;

public class CanNotWithdrawMoneyException extends Exception{
    public CanNotWithdrawMoneyException(double currentAmount, double amount) {
        super(String.format("Your current amount %.2f, and you cannot withdraw this amount %.2f.",
                currentAmount, amount));
    }
}
