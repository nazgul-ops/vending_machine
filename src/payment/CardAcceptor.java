package payment;

import java.util.Scanner;

public class CardAcceptor implements PaymentAcceptor {
    private int amount;
    private final Scanner scanner = new Scanner(System.in);

    public CardAcceptor(int amount) {
        this.amount = amount;
    }

    @Override
    public int getAmount() {
        return amount;
    }

    @Override
    public void addFunds() {
        System.out.println("Введите номер банковской карты:");
        String cardNumber = scanner.nextLine().trim();
        if (cardNumber.isEmpty()) {
            System.out.println("Номер карты не может быть пустым.");
            return;
        }

        System.out.println("Введите одноразовый пароль:");
        String oneTimeCode = scanner.nextLine().trim();
        if (oneTimeCode.isEmpty()) {
            System.out.println("Одноразовый пароль не может быть пустым.");
            return;
        }

        System.out.println("На какую сумму пополнить баланс карты?");
        String input = scanner.nextLine().trim();
        try {
            int added = Integer.parseInt(input);
            if (added > 0) {
                amount += added;
                System.out.println("Карта подтверждена. Баланс пополнен на " + added);
            } else {
                System.out.println("Сумма должна быть больше нуля.");
            }
        } catch (NumberFormatException e) {
            System.out.println("Некорректный ввод суммы.");
        }
    }

    @Override
    public boolean pay(int price) {
        if (amount >= price) {
            amount -= price;
            System.out.println("Оплата картой прошла успешно.");
            return true;
        }
        System.out.println("Недостаточно средств на карте.");
        return false;
    }
}