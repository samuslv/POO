package cartas;

import modelo.Jogador;
import motor.ContextoJogo;

public class CartaAtaqueCruel extends CartaBase {
    public CartaAtaqueCruel(String cor) {
        super(cor, "C");
    }

    @Override
    public String getDescricao() {
        return "Ataque Cruel: próximo jogador compra 4 cartas e perde a vez";
    }

    @Override
    public void executarEfeito(ContextoJogo contexto) {
        Jogador alvo = contexto.getProximoJogador();
        System.out.println("-> EFEITO: " + alvo.getNome() + " comprou 4 cartas e perdeu a vez!");
        contexto.comprarCartasPara(alvo, 4);
        contexto.pularProximoJogador(); // <1
    }
}