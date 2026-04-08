/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package entidades;

/**
 *
 * @author DELL
 */
public class Guerreiro extends Personagem {

    private float armadura;
    private int forca;

    @Override
    public String mostrarStatus() {
        return super.mostrarStatus() + "\n" + "\nArmadura: " + armadura + "\nForca" + forca; 
    }

    public Guerreiro(String nome, float vida, float energia, float armadura, int forca) {
        super(nome, vida, energia);  // chama o construtor super classe
        this.armadura = armadura;
        this.forca = forca;
    }

    @Override
    public float recuperarEnergia(float valor) {
        return super.recuperarEnergia(valor);
    }

    public float getArmadura() {
        return armadura;
    }

    public int getForca() {
        return forca;
    }

    @Override
    public float atacar(float custoEnergia) {

        return super.atacar(custoEnergia - forca);//chamar metodo atacar do pai com o parametro alterado
    }

    @Override
    public float receberDano(float dano) {
        armadura -= dano;

        if (armadura < 0) {

            super.receberDano(-armadura);
            armadura = 0;
        }

        return getVida();
    }

    @Override
    public void habilidadeEspecial() {
        if (isAtivo() && getEnergia() >= 20) {
            setEnergia(getEnergia() - 20);
            System.out.println("Golpe Devastador!");
        }
    }

}
