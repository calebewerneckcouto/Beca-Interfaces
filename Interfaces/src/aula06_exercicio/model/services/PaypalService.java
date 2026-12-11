package aula06_exercicio.model.services;

/**
 * Paypal: juros simples de 1% ao mês por parcela + taxa de 2% por pagamento.
 *
 * interest(200, 1) = 2     paymentFee(202) = 4.04
 * interest(200, 2) = 4     paymentFee(204) = 4.08
 * interest(200, 3) = 6     paymentFee(206) = 4.12
 */
public class PaypalService implements OnlinePaymentService {

    @Override
    public double paymentFee(double amount) {
        return amount * 0.02;
    }

    @Override
    public double interest(double amount, int months) {
        return amount * 0.01 * months;
    }
}
