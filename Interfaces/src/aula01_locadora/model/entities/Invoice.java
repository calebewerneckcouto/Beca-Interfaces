package aula01_locadora.model.entities;

/**
 * Fatura. totalPayment é um atributo derivado (/ no diagrama):
 * não é armazenado, é calculado.
 */
public class Invoice {

    private Double basicPayment;
    private Double tax;

    public Invoice(Double basicPayment, Double tax) {
        this.basicPayment = basicPayment;
        this.tax = tax;
    }

    public Double getBasicPayment() { return basicPayment; }
    public void setBasicPayment(Double basicPayment) { this.basicPayment = basicPayment; }
    public Double getTax() { return tax; }
    public void setTax(Double tax) { this.tax = tax; }

    public Double getTotalPayment() {
        return basicPayment + tax;
    }
}
