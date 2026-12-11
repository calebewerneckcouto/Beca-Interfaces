package aula06_exercicio.model.services;

/** Contrato de qualquer serviço de pagamento online. */
public interface OnlinePaymentService {

    double paymentFee(double amount);

    double interest(double amount, int months);
}
