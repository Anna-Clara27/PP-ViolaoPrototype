/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package prototype;

/**
 *
 * @author Anna
 */
public abstract class Violao implements ViolaoPrototype {
    
    protected String tipo;
    protected String cordas;
    protected String descricao;
    
   @Override
   public abstract Violao clone();
   
    @Override
    public void exibirInfo() {
        System.out.println("Tipo: " + tipo);
        System.out.println("Cordas: " + cordas);
        System.out.println("Descricao: " + descricao);
        System.out.println("---------------------------");
    }
}