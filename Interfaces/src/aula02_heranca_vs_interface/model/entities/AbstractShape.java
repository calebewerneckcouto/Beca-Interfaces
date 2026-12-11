package aula02_heranca_vs_interface.model.entities;

import aula02_heranca_vs_interface.model.enums.Color;

/**
 * Classe abstrata que implementa Shape e oferece a estrutura comum
 * reutilizável (o atributo color) para todas as figuras.
 *
 * Interface  -> contrato
 * Herança    -> reuso
 */
public abstract class AbstractShape implements Shape {

    private Color color;

    public AbstractShape(Color color) {
        this.color = color;
    }

    public Color getColor() { return color; }
    public void setColor(Color color) { this.color = color; }
}
