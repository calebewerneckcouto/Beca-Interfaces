package aula05_default_methods.services;

/**
 * Default methods (Java 8+): a interface pode ter métodos concretos.
 *
 * getInterestRate() é abstrato: cada país informa sua taxa.
 * payment() é default: a implementação é a mesma para todos,
 * então fica na interface e é reaproveitada (sem repetir código
 * e sem precisar de classe abstrata).
 */
public interface InterestService {

    double getInterestRate();

    default double payment(double amount, int months) {
        if (months < 1) {
            throw new InvalidParameterException("Months must be greater than zero");
        }
        return amount * Math.pow(1.0 + getInterestRate() / 100.0, months);
    }

    /** Exceção simples para parâmetro inválido. */
    class InvalidParameterException extends RuntimeException {
        private static final long serialVersionUID = 1L;

        public InvalidParameterException(String msg) {
            super(msg);
        }
    }
}
