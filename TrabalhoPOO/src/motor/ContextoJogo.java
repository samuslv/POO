package motor;

import cartas.Carta;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import modelo.Jogador;

public class ContextoJogo {
    private List<Jogador> jogadores;
    private List<Carta> dequePrincipal;
    private List<Carta> monteMorto;
    private int indiceJogadorAtual;
    private int sentido; // 1 = horário, -1 = anti-horário
    private int pulosPendentes;

    public ContextoJogo(List<Jogador> jogadores, List<Carta> dequePrincipal) { //>2
        this.jogadores = jogadores;
        this.dequePrincipal = dequePrincipal;
        this.monteMorto = new ArrayList<>();
        this.indiceJogadorAtual = 0;
        this.sentido = 1;
        this.pulosPendentes = 0;
    }

    public List<Jogador> getJogadores() {
        return jogadores;
    }

    public Jogador getJogadorAtual() { //>2
        return jogadores.get(indiceJogadorAtual);
    }

    public void setIndiceJogadorAtual(int indice) { //>2
        this.indiceJogadorAtual = indice;
    }

    private int calcularIndiceRelativo(int passos) {//>2
        int total = jogadores.size();
        int proximo = (indiceJogadorAtual + (passos * sentido)) % total;

        if (proximo < 0) {
            proximo += total; // Se deu negativo da a volta
        }

        return proximo;
    }

    public Jogador getProximoJogador() {
        return jogadores.get(calcularIndiceRelativo(1));//<2
    }

    public Jogador getJogadorAnterior() {//>1
        return jogadores.get(calcularIndiceRelativo(-1));// JA FALEI
    }

    public void pularProximoJogador() {//>1
        this.pulosPendentes++; // Anuncia
    }

    public void inverterSentido() {//>1
        this.sentido *= -1; //VVVV
    }

    public void avancarTurno() { //>1
        int passos = 1 + pulosPendentes;
        indiceJogadorAtual = calcularIndiceRelativo(passos);//<2
        pulosPendentes = 0;
    }

    public Carta getCartaTopoMonteMorto() {
        return monteMorto.get(monteMorto.size() - 1);
    }

    public void adicionarAoMonteMorto(Carta carta) { //>>
        monteMorto.add(carta);
    }

    public Carta comprarCartaDoDeque() {
        if (dequePrincipal.isEmpty()) { //monte
            reabastecerDequeComMonteMorto();//<3 meio
        }
        if (dequePrincipal.isEmpty()) {
            return null; // Caso extremo (n vai ocupar um espaço e vai só pular a vez)
        }
        return dequePrincipal.remove(dequePrincipal.size() - 1); //>2 retona carta
    }

    public void comprarCartasPara(Jogador jogador, int quantidade) {//>1
        for (int i = 0; i < quantidade; i++) {
            Carta comprada = comprarCartaDoDeque(); // já falei
            if (comprada != null) { // null
                jogador.receberCarta(comprada); // já falei
            }
        }
    }

    private void reabastecerDequeComMonteMorto() {//>3
        if (monteMorto.size() <= 1) { //contrario (SEM OU)
            return; // plano B
        }
        System.out.println("\n[BARALHO] O deque principal acabou! Embaralhando o monte morto...");
        Carta cartaTopo = monteMorto.remove(monteMorto.size() - 1); // falar pri
        dequePrincipal.addAll(monteMorto); // falar pri
        monteMorto.clear(); // falar pri
        monteMorto.add(cartaTopo); // falar pri
        Collections.shuffle(dequePrincipal); //ult
    }
}