package Day5;

public class paymentDemo {
    public static void main(String[] args) {
        payment payment;
        payment = new CardPayment();
        payment.pay(1500);
    }
}

class payment {
    void pay(double amount) {
        System.out.println("Generic Payment:" + amount);
    }
}

class CardPayment extends payment {
    @Override
    void pay(double amount) {
        System.out.println("Paid by UPI" + amount);
    }
}

class UpiPayment extends payment {
    @Override
    void pay(double amount) {
        System.out.println("Paid by UPI:" + amount);
    }
}
