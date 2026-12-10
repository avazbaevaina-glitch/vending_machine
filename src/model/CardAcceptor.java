package model;

import java.util.Scanner;

public class CardAcceptor implements PaymentAcceptor {
    private int amount;

    public CardAcceptor(int amount) {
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
        Scanner scanner = new Scanner(System.in);
        System.out.println("Введите номер банковской карты:");
        String cardNumber = scanner.nextLine();

        System.out.println("Введите одноразовый пароль из SMS:");
        String otp = scanner.nextLine();

        if (cardNumber.isBlank() || otp.isBlank()) {
            System.out.println("Ошибка оплаты: номер карты и пароль не могут быть пустыми.");
            return;
        }

        System.out.println("Введите сумму для списания с карты:");
        if (scanner.hasNextInt()) {
            int sum = scanner.nextInt();
            if (sum > 0) {
                amount += sum;
                System.out.println("Оплата по карте прошла успешно. Баланс пополнен на " + sum);
            } else {
                System.out.println("Сумма должна быть больше нуля.");
            }
        } else {
            System.out.println("Некорректная сумма.");
        }
    }

    @Override
    public String getBalanceMessage() {
        return "Средств на балансе (карта): " + amount;
    }
}

