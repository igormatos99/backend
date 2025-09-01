package org.example;

import java.sql.SQLOutput;

public class Personagem {
    private String nome;
    private int vida;
    private int ataque;

    public Personagem(String nome, int vida, int ataque){
        this.vida = vida;
        this.nome = nome;
        this.ataque = ataque;
    }

    public int getVida() {
        return vida;
    }

    public void setVida(int vida) {
        this.vida = vida;
    }

    public int getAtaque() {
        return ataque;
    }

    public void setAtaque(int ataque) {
        this.ataque = ataque;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void receberDano(int dano) {
        this.vida =  this.vida - dano;
            if (this.vida <=0){
                System.out.println("O "+this.nome+" foi derrotado!");
            }
        }


    public void atacar( Personagem alvo) {
        alvo.receberDano(this.ataque);
        if (alvo.vida == 0) {
            System.out.println("ataque falhou! ");
        }
    }


}
