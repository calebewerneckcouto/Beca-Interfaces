package aula01_locadora.model.services;

/**
 * Interface: define o CONTRATO que todo serviço de imposto deve cumprir.
 * RentalService depende desta interface, e não de uma classe concreta
 * (acoplamento fraco).
 */
public interface TaxService {

    double tax(double amount);
}
