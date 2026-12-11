package aula02_heranca_vs_interface.application;

import aula02_heranca_vs_interface.model.entities.AbstractShape;
import aula02_heranca_vs_interface.model.entities.Circle;
import aula02_heranca_vs_interface.model.entities.Rectangle;
import aula02_heranca_vs_interface.model.enums.Color;

import java.util.Locale;

/**
 * Herdar vs. cumprir contrato.
 *
 * Em comum entre herança e interfaces: relação é-um,
 * generalização/especialização e polimorfismo.
 * Diferença fundamental: herança => reuso; interface => contrato.
 *
 * Shape (interface) <- AbstractShape (abstrata, com color) <- Rectangle / Circle
 */
public class Program {

    public static void main(String[] args) {

        Locale.setDefault(Locale.US);

        AbstractShape s1 = new Circle(Color.BLACK, 2.0);
        AbstractShape s2 = new Rectangle(Color.WHITE, 3.0, 4.0);

        System.out.println("Circle color: " + s1.getColor());
        System.out.println("Circle area: " + String.format("%.3f", s1.area()));
        System.out.println("Rectangle color: " + s2.getColor());
        System.out.println("Rectangle area: " + String.format("%.3f", s2.area()));
    }
}
