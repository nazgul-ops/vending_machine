package model;

import payment.PaymentAcceptor;

import java.util.Scanner;

public class CoinAcceptor implements PaymentAcceptor {
    private int amount;
    private final Scanner scanner = new Scanner(System.in);

    public CoinAcceptor(int amount) {
        this.amount = amount;
    }

    @Override
    public int getAmount() {
        return amount;
    }

    @Override
    public void addFunds() {
        System.out.println("Введите сумму монет для пополнения (например, 10):");
        String input = scanner.nextLine().trim();
        try {
            int added = Integer.parseInt(input);
            if (added > 0) {
                amount += added;
                System.out.println("Баланс пополнен на " + added);
            } else {
                System.out.println("Сумма должна быть больше нуля.");
            }
        } catch (NumberFormatException e) {
            System.out.println("Некорректный ввод. Попробуйте снова.");
        }
    }

    @Override
    public boolean pay(int price) {
        if (amount >= price) {
            amount -= price;
            return true;
        }
        return false;
    }
}