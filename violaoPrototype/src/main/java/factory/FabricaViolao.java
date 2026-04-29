/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package factory;

import deep.ViolaoDeep;
import shallow.ViolaoShallow;
import prototype.Violao;
/**
 *
 * @author Anna
 */
public class FabricaViolao {
    
    public static Violao criarViolao(String tipo, boolean deep) {

        switch (tipo.toLowerCase()) {

            case "classico":
                return deep ?
                        new ViolaoDeep("Classico", "6 cordas de nylon",
                                "Ideal para iniciantes, leve e macio")
                        :
                        new ViolaoShallow("Classico", "6 cordas de nylon",
                                "Ideal para iniciantes, leve e macio");

            case "folk":
                return deep ?
                        new ViolaoDeep("Folk", "Cordas de aco",
                                "Som encorpado, ideal para pop e rock")
                        :
                        new ViolaoShallow("Folk", "Cordas de aco",
                                "Som encorpado, ideal para pop e rock");

            case "flet":
                return deep ?
                        new ViolaoDeep("Flet", "Nylon",
                                "Caixa fina, som suave, necessita amplificacao")
                        :
                        new ViolaoShallow("Flet", "Nylon",
                                "Caixa fina, som suave, necessita amplificacao");

            case "jumbo":
                return deep ?
                        new ViolaoDeep("Jumbo", "Aco",
                                "Som grave e encorpado")
                        :
                        new ViolaoShallow("Jumbo", "Aco",
                                "Som grave e encorpado");

            case "7cordas":
                return deep ?
                        new ViolaoDeep("7 Cordas", "7 cordas",
                                "Violao brasileiro, muito usado no samba e choro")
                        :
                        new ViolaoShallow("7 Cordas", "7 cordas",
                                "Violao brasileiro, muito usado no samba e choro");

            case "12cordas":
                return deep ?
                        new ViolaoDeep("12 Cordas", "12 cordas",
                                "Ressonancia plena, exige tecnica")
                        :
                        new ViolaoShallow("12 Cordas", "12 cordas",
                                "Ressonancia plena, exige tecnica");

            case "zero":
                return deep ?
                        new ViolaoDeep("Zero (Parlor)", "Nylon ou Aco",
                                "Estrutura pequena, uso casual")
                        :
                        new ViolaoShallow("Zero (Parlor)", "Nylon ou Aco",
                                "Estrutura pequena, uso casual");

                case "duplozero":
                return deep ?
                        new ViolaoDeep("Duplo Zero (Parlor)", "Nylon ou Aco",
                                "Boa sonoridade, indicado para fingerstyle")
                        :
                        new ViolaoShallow("Duplo Zero (Parlor)", "Nylon ou Aco",
                                "Boa sonoridade, indicado para fingerstyle");
                
                case "triplozero":
                return deep ?
                        new ViolaoDeep("Triplo Zero (Parlor)", "Nylon ou Aco",
                                "Tamanho intermediario, timbre peculiar")
                        :
                        new ViolaoShallow("Triplo Zero (Parlor)", "Nylon ou Aco",
                                "Tamanho intermediario, timbre peculiar");
                
            default:
                return null;
        }
    }
}