/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package entidades;
import java.util.Random;

/**
 *
 * @author DELL
 */
public class Arqueiro extends Personagem {
    private int precisao;
    private float agilidade;

    public Arqueiro(String nome, float vida, float energia, int precisao, float agilidade) {
        super(nome, vida, energia);
        this.precisao = precisao;
        this.agilidade = agilidade;
    }

@Override
public float atacar(float custoEnergia) {
   
    return super.atacar(critico() ? 0 : custoEnergia * 0.9f);
}
    
  public boolean critico() {
    Random r = new Random();
        return r.nextInt(101) < this.precisao;
}

    // Getters
    public int getPrecisao() { return precisao; }
    public float getAgilidade() { return agilidade; }

    @Override
    public void habilidadeEspecial() {
        if (isAtivo() && getEnergia() >= 15) {
            setEnergia(getEnergia() - 15);
            System.out.println("Disparo Preciso!");
        }
    }
}
