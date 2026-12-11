package aula04_comparable.entities;

/**
 * Para que Collections.sort consiga ordenar Employee, a classe
 * precisa implementar Comparable<Employee> e definir compareTo.
 *
 * compareTo retorna:
 *   negativo -> this vem antes de other
 *   zero     -> iguais
 *   positivo -> this vem depois de other
 */
public class Employee implements Comparable<Employee> {

    private String name;
    private Double salary;

    public Employee(String name, Double salary) {
        this.name = name;
        this.salary = salary;
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public Double getSalary() { return salary; }
    public void setSalary(Double salary) { this.salary = salary; }

    @Override
    public int compareTo(Employee other) {
        return name.compareTo(other.getName());
        // Para ordenar por salário: return salary.compareTo(other.getSalary());
        // Ordem decrescente: return -salary.compareTo(other.getSalary());
    }
}
