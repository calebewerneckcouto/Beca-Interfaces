package aula03_diamante.devices;

/**
 * ComboDevice herda de Device (uma única superclasse) e IMPLEMENTA
 * duas interfaces: Scanner e Printer.
 *
 * Isso NÃO é herança múltipla: não há reuso na relação com as
 * interfaces, a classe apenas cumpre os contratos.
 */
public class ComboDevice extends Device implements Scanner, Printer {

    public ComboDevice(String serialNumber) {
        super(serialNumber);
    }

    @Override
    public void processDoc(String doc) {
        System.out.println("Combo device processing: " + doc);
    }

    @Override
    public String scan() {
        return "Combo device scan result";
    }

    @Override
    public void print(String doc) {
        System.out.println("Combo device printing: " + doc);
    }
}
