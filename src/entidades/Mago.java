/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package entidades;

/**
 *
 * @author DELL
 */
public class Mago extends Personagem {
    private int poderMagico;
    private float manaExtra;

    public Mago(String nome, float vida, float energia, int poderMagico, float manaExtra) {
       
        super(nome, vida*0.9f, energia);
        this.poderMagico = poderMagico;
        this.manaExtra = manaExtra;
    }
@Override
public float atacar(float custoEnergia) {
   
    return super.atacar(custoEnergia * 0.8f);
}

   @Override
public float recuperarEnergia(float valor) {
    
    return super.recuperarEnergia(valor + (manaExtra * 0.15f));
}


    public int getPoderMagico() { return poderMagico; }
    public float getManaExtra() { return manaExtra; }

   @Override
    public void habilidadeEspecial() {
        if (isAtivo() && getEnergia() >= 30) {
            setEnergia(getEnergia() - 30);
            System.out.println("Bola de Fogo!");
        }
    }
}
