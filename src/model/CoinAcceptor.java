package model;

import java.util.Scanner;

public class CoinAcceptor implements PaymentAcceptor {
    private int amount;

    public CoinAcceptor(int amount) {
        this.amount = amount;
    }

    @Override
    public int getAmount() {
        return amount;
    }

    @Override
    public void setAmount(int amount) {
        this.amount = amount;
    }

    @Override
    public void topUpBalance() {
        System.out.println("Введите сумму монет для пополнения:");
        Scanner scanner = new Scanner(System.in);
        if (scanner.hasNextInt()) {
            int addedCoins = scanner.nextInt();
            if (addedCoins > 0) {
                amount += addedCoins;
                System.out.println("Баланс пополнен на " + addedCoins);
            } else {
                System.out.println("Сумма должна быть больше нуля.");
            }
        } else {
            System.out.println("Некорректный ввод. Введите целое число.");
        }
    }

    @Override
    public String getBalanceMessage() {
        return "Монет на сумму: " + amount;
    }
}

