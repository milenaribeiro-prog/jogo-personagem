/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package entidades;

/**
 *
 * @author DELL
 */
public class Tanque extends Personagem {
    private float defesa;
    private int resistencia;

    public Tanque(String nome, float vida, float energia, float defesa, int resistencia) {
     
        super(nome, vida*1.1f, energia);
        this.defesa = defesa;
        this.resistencia = resistencia;
    }

   @Override
    public float receberDano(float dano) {
       
        return super.receberDano(dano * 0.9f);
    }

    @Override
    public float atacar(float custoEnergia) {

        return super.atacar(custoEnergia * 1.1f);
    }

    // Getters
    public float getDefesa() { return defesa; }
    public int getResistencia() { return resistencia; }

    @Override
    public void habilidadeEspecial() {
        if (isAtivo() && getEnergia() >= 25) {
            setEnergia(getEnergia() - 25);
            System.out.println("Escudo Total!");
        }
    }
}
