package aula03_diamante.application;

import aula03_diamante.devices.ComboDevice;
import aula03_diamante.devices.ConcretePrinter;
import aula03_diamante.devices.ConcreteScanner;

/**
 * Herança múltipla e o problema do diamante.
 *
 * Se Scanner e Printer fossem CLASSES herdando de Device, e ComboDevice
 * herdasse das duas, qual processDoc ele usaria? Essa ambiguidade é o
 * problema do diamante, e por isso Java não permite herança múltipla.
 *
 * Solução: Scanner e Printer viram INTERFACES. ComboDevice herda de
 * Device e implementa as duas interfaces.
 */
public class Program {

    public static void main(String[] args) {

        ConcretePrinter p = new ConcretePrinter("1080");
        p.processDoc("My Letter");
        p.print("My Letter");

        System.out.println();
        ConcreteScanner s = new ConcreteScanner("2003");
        s.processDoc("My Email");
        System.out.println("Scan result: " + s.scan());

        System.out.println();
        ComboDevice c = new ComboDevice("2081");
        c.processDoc("My dissertation");
        c.print("My dissertation");
        System.out.println("Scan result: " + c.scan());
    }
}
