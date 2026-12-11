package aula06_exercicio.model.services;

import aula06_exercicio.model.entities.Contract;
import aula06_exercicio.model.entities.Installment;

import java.time.LocalDate;

/**
 * Gera as parcelas de um contrato.
 * Depende da INTERFACE OnlinePaymentService, injetada pelo construtor.
 */
public class ContractService {

    private OnlinePaymentService onlinePaymentService;

    public ContractService(OnlinePaymentService onlinePaymentService) {
        this.onlinePaymentService = onlinePaymentService;
    }

    public void processContract(Contract contract, int months) {

        double basicQuota = contract.getTotalValue() / months;

        for (int i = 1; i <= months; i++) {
            LocalDate dueDate = contract.getDate().plusMonths(i);

            double interest = onlinePaymentService.interest(basicQuota, i);
            double fee = onlinePaymentService.paymentFee(basicQuota + interest);
            double quota = basicQuota + interest + fee;

            contract.getInstallments().add(new Installment(dueDate, quota));
        }
    }
}
