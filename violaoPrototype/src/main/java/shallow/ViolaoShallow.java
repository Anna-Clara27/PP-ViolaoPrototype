/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package shallow;

/**
 *
 * @author Anna
 */
import prototype.Violao;

public class ViolaoShallow extends Violao{
    
     public ViolaoShallow(String tipo, String cordas, String descricao) {
        this.tipo = tipo;
        this.cordas = cordas;
        this.descricao = descricao;
    }

    @Override
    public Violao clone() {
        return this;
    }
}