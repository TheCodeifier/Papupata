class PaymentGateway {
    public boolean processPayment(String cardNumber) {
        return cardNumber.startsWith("4");
    }
}

class PaymentGatewayStub extends PaymentGateway {
    private boolean shouldSucceed;

    public PaymentGatewayStub(boolean shouldSucceed) {
        this.shouldSucceed = shouldSucceed;
    }

    @Override
    public boolean processPayment(String cardNumber) {
        return shouldSucceed;
    }
}

class PaymentService {
    private PaymentGateway gateway;

    public PaymentService(PaymentGateway gateway) {
        this.gateway = gateway;
    }

    public boolean pay(String cardNumber) {
        if (gateway.processPayment(cardNumber)) {
            System.out.println("Payment succeeded");
            return true;
        } else {
            System.out.println("Payment failed");
            return false;
        }
    }
}

public class Main {
    public static void main(String[] args) {
        PaymentGateway successStub = new PaymentGatewayStub(true);
        PaymentService service1 = new PaymentService(successStub);
        service1.pay("1234");

        PaymentGateway failStub = new PaymentGatewayStub(false);
        PaymentService service2 = new PaymentService(failStub);
        service2.pay("1234");
    }
}

