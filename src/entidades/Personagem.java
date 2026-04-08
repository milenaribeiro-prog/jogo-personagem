/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package entidades;

/**
 *
 * @author DELL
 */
public abstract class Personagem { //super classe

    // Metodo construtor
    public Personagem(String nome, float vida, float energia) {
        this.nome = nome;
        nivel = 1;
        if (vida < 0) {
            this.vida = 1;
        } else {
            this.vida = vida;
        }
        if (energia < 0) {
            this.energia = 1;
        } else {
            this.energia = energia;
        }
        ativo = true;
    } //atributos da classe

    private String nome;
    private int nivel;
    private float vida;
    protected float energia;
    private boolean ativo;

    //  métodos Públicos
    public float atacar(float custoEnergia) {

        if (ativo && custoEnergia <= energia && custoEnergia > 0) {
            if (custoEnergia < energia) {
                energia -= custoEnergia;
                return energia;
            }
        }
        return energia;
    }

    public float receberDano(float dano) {
        if (dano >= vida) {
            ativo = false;
            vida = 0;
        } else {
            vida -= dano;
        }
        return vida;
    }

    public float recuperarEnergia(float valor) {
        if (valor > 0) {
            energia += valor;
            return energia;
        }
        return energia;
    }

    public String mostrarStatus() {
        return "Nome: " + nome
                + "\nNível: " + nivel
                + "\nVida: " + vida
                + "\nEnergia: " + energia
                + "\nAtivo: " + ativo;
    }
    

    public int subirNivel() {
        this.nivel++;
        return this.nivel;
    }

    public void setEnergia(float energia) {
        this.energia = energia;
    }

    public abstract void habilidadeEspecial(); // metodo abstrato, não tem implementação, subclasses obrigadas a implemnetar
    
    // gets e setts 
    public String getNome() {
        return nome;
    }

    public int getNivel() {
        return nivel;
    }

    public float getVida() {
        return vida;
    }

    public float getEnergia() {
        return energia;
    }

    public boolean isAtivo() {
        return ativo;
    }

}
