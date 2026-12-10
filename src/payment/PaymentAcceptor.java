package payment;

public interface PaymentAcceptor {
    int getAmount();

    void addFunds();

    boolean pay(int price);
}