/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package main;

/**
 *
 * @author Anna
 */
import factory.FabricaViolao;
import java.util.Scanner;
import prototype.Violao;

public class Main {

    public static void main(String[] args) {
        
       Scanner sc = new Scanner(System.in);

        System.out.println("=== FABRICA DE VIOLOES ===");
        System.out.println("Escolha o tipo:");
        System.out.println("classico | folk | flet | jumbo | 7cordas | 12cordas |zero | duplozero | triplozero" );

        String tipo = sc.nextLine();

        System.out.println("Tipo de clonagem:");
        System.out.println("1 - Superficial");
        System.out.println("2 - Profunda");

        int opcao = sc.nextInt();

        boolean deep = opcao == 2;

        Violao original = FabricaViolao.criarViolao(tipo, deep);

        if (original == null) {
            System.out.println("Tipo invalido!");
            return;
        }

        System.out.println("\nViolao Original:");
        original.exibirInfo();

        Violao clone = (Violao) original.clone();

        System.out.println("Violao Clonado:");
        clone.exibirInfo();

        System.out.println("Comparacao de referencia:");
        System.out.println(original == clone ? "Mesma referencia (Shallow)" : "Objetos diferentes (Deep)");
    }
}