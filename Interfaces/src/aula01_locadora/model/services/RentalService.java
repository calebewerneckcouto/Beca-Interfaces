package aula01_locadora.model.services;

import aula01_locadora.model.entities.CarRental;
import aula01_locadora.model.entities.Invoice;

import java.time.Duration;

/**
 * Serviço de aluguel.
 *
 * Repare que o atributo é do tipo TaxService (interface), e não
 * BrazilTaxService. A dependência concreta é INJETADA pelo construtor
 * (injeção de dependência / inversão de controle).
 */
public class RentalService {

    private Double pricePerHour;
    private Double pricePerDay;

    private TaxService taxService;

    public RentalService(Double pricePerHour, Double pricePerDay, TaxService taxService) {
        this.pricePerHour = pricePerHour;
        this.pricePerDay = pricePerDay;
        this.taxService = taxService;
    }

    public void processInvoice(CarRental carRental) {

        double minutes = Duration.between(carRental.getStart(), carRental.getFinish()).toMinutes();
        double hours = minutes / 60.0;

        double basicPayment;
        if (hours <= 12.0) {
            basicPayment = pricePerHour * Math.ceil(hours);
        }
        else {
            basicPayment = pricePerDay * Math.ceil(hours / 24.0);
        }

        double tax = taxService.tax(basicPayment);

        carRental.setInvoice(new Invoice(basicPayment, tax));
    }
}
