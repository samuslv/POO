package modelo;

import cartas.Carta;
import java.util.ArrayList;
import java.util.List;

public class Jogador {
    private String nome;
    private List<Carta> mao;

    public Jogador(String nome) { // >1
        this.nome = nome;
        this.mao = new ArrayList<>(); // completa o player
    }

    public String getNome() {
        return nome;
    }

    public List<Carta> getMao() {
        return mao;
    }

    public void receberCarta(Carta carta) {
        if (carta != null) {
            mao.add(carta);
        }
    }

    public Carta removerCarta(int indice) {
        return mao.remove(indice);
    }

    public boolean semCartas() {
        return mao.isEmpty();
    }
}