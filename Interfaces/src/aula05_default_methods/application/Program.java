package aula05_default_methods.application;

import aula05_default_methods.services.BrazilInterestService;
import aula05_default_methods.services.InterestService;
import aula05_default_methods.services.UsaInterestService;

import java.util.Locale;
import java.util.Scanner;

/**
 * Problema exemplo: ler uma quantia e a duração em meses de um
 * empréstimo e informar o valor a ser pago.
 *
 * Payment = amount * (1 + interestRate / 100) ^ N
 *
 * Quantia 200.00, 3 meses:
 *   Brasil (2%): 212.24
 *   EUA    (1%): 206.06
 */
public class Program {

    public static void main(String[] args) {

        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        System.out.print("Quantia: ");
        double amount = sc.nextDouble();
        System.out.print("Meses: ");
        int months = sc.nextInt();

        InterestService is = new BrazilInterestService(2.0);
        double payment = is.payment(amount, months);

        System.out.println("Pagamento apos " + months + " meses:");
        System.out.println(String.format("%.2f", payment));

        // Trocar o país é só trocar a implementação:
        InterestService usa = new UsaInterestService(1.0);
        System.out.println("(EUA, 1% ao mes): " + String.format("%.2f", usa.payment(amount, months)));

        sc.close();
    }
}
