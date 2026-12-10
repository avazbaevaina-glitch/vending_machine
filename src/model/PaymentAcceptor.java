package model;

public interface PaymentAcceptor {
    int getAmount();
    void setAmount(int amount);
    void topUpBalance();
    String getBalanceMessage();
}

