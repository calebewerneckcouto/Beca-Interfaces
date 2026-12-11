package aula01_locadora.model.services;

/** Imposto do Brasil: 20% para valores até 100.00, 15% acima disso. */
public class BrazilTaxService implements TaxService {

    @Override
    public double tax(double amount) {
        if (amount <= 100.0) {
            return amount * 0.2;
        }
        else {
            return amount * 0.15;
        }
    }
}
