/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package deep;

/**
 *
 * @author Anna
 */
import prototype.Violao;

public class ViolaoDeep extends Violao{
    
    public ViolaoDeep(String tipo, String cordas, String descricao) {
        this.tipo = tipo;
        this.cordas = cordas;
        this.descricao = descricao;
    }

    @Override
    public Violao clone() {
        return new ViolaoDeep(this.tipo, this.cordas, this.descricao);
    }
}