package aula04_comparable.application;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Problema motivador: ler um arquivo de nomes (um por linha),
 * ordenar e mostrar na tela.
 *
 * Collections.sort funciona com String porque String implementa
 * a interface Comparable<String>.
 */
public class ProgramNomes {

    public static void main(String[] args) {

        // Demonstração do compareTo
        System.out.println("maria".compareTo("alex"));  // positivo: maria vem depois
        System.out.println("alex".compareTo("maria"));  // negativo: alex vem antes
        System.out.println("maria".compareTo("maria")); // zero: iguais
        System.out.println();

        List<String> list = new ArrayList<>();
        String path = "dados/nomes.txt"; // PDF: "C:\\temp\\in.txt"

        try (BufferedReader br = new BufferedReader(new FileReader(path))) {

            String name = br.readLine();
            while (name != null) {
                list.add(name);
                name = br.readLine();
            }

            Collections.sort(list);
            for (String s : list) {
                System.out.println(s);
            }
        }
        catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
