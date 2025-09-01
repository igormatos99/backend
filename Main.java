package org.example;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Main {
    public static void main(String[] args) {

        ArrayList<Personagem> inimigos = new ArrayList<Personagem>();
        inimigos.add(new Personagem("Orc", 120, 30));
        inimigos.add(new Personagem("Lobo", 90, 20));
        inimigos.add(new Personagem("Dragão", 180, 65));
        inimigos.add(new Personagem("Golem", 100, 30));
        inimigos.add(new Personagem("Cavaleiro", 170, 50));

        Personagem jogador = new Personagem("Steve",3000,70);

        Random rand = new Random();
        int indice = rand.nextInt(inimigos.size());


            while(jogador.getVida()>0 && inimigos.stream().anyMatch(e -> e.getVida()>0)) {
                List<Personagem> inimigosvivos = inimigos.stream().filter(e -> e.getVida() > 0).toList();
                if (!inimigosvivos.isEmpty()) {
                    Personagem alvo = inimigosvivos.get(rand.nextInt(inimigosvivos.size()));
                    jogador.atacar(alvo);
                }

                for (Personagem p : inimigos) {
                    if (p.getVida() > 0 && jogador.getVida() > 0) {
                        p.atacar(jogador);
                    }
                }
            }


            if (jogador.getVida()>0) {
                System.out.println("Todos os inimigos foram derrotados");
            }








    }
}