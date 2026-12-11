package aula01_locadora.application;

import aula01_locadora.model.entities.CarRental;
import aula01_locadora.model.entities.Vehicle;
import aula01_locadora.model.services.BrazilTaxService;
import aula01_locadora.model.services.RentalService;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Locale;
import java.util.Scanner;

/**
 * Problema exemplo: locadora de carros.
 * - Até 12 horas: cobra por hora (horas arredondadas para cima)
 * - Acima de 12 horas: cobra por dia (dias arredondados para cima)
 * - Imposto Brasil: 20% até 100.00; 15% acima
 *
 * Exemplo 1: Civic, 25/06/2018 10:30 -> 25/06/2018 14:40, 10.00/h, 130.00/dia
 *   Pagamento basico: 50.00 | Imposto: 10.00 | Pagamento total: 60.00
 * Exemplo 2: Civic, 25/06/2018 10:30 -> 27/06/2018 11:40, 10.00/h, 130.00/dia
 *   Pagamento basico: 390.00 | Imposto: 58.50 | Pagamento total: 448.50
 */
public class Program {

    public static void main(String[] args) {

        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

        System.out.println("Entre com os dados do aluguel");
        System.out.print("Modelo do carro: ");
        String carModel = sc.nextLine();
        System.out.print("Retirada (dd/MM/yyyy hh:mm): ");
        LocalDateTime start = LocalDateTime.parse(sc.nextLine(), fmt);
        System.out.print("Retorno (dd/MM/yyyy hh:mm): ");
        LocalDateTime finish = LocalDateTime.parse(sc.nextLine(), fmt);

        CarRental cr = new CarRental(start, finish, new Vehicle(carModel));

        System.out.print("Entre com o preço por hora: ");
        double pricePerHour = sc.nextDouble();
        System.out.print("Entre com o preço por dia: ");
        double pricePerDay = sc.nextDouble();

        // Injeção de dependência: o Program decide qual TaxService usar (upcasting)
        RentalService rentalService = new RentalService(pricePerHour, pricePerDay, new BrazilTaxService());

        rentalService.processInvoice(cr);

        System.out.println("FATURA:");
        System.out.println("Pagamento basico: " + String.format("%.2f", cr.getInvoice().getBasicPayment()));
        System.out.println("Imposto: " + String.format("%.2f", cr.getInvoice().getTax()));
        System.out.println("Pagamento total: " + String.format("%.2f", cr.getInvoice().getTotalPayment()));

        sc.close();
    }
}
