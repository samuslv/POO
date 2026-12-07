package cartas;

import modelo.Jogador;
import motor.ContextoJogo;

public class CartaAtaque extends CartaBase {
    public CartaAtaque(String cor) {
        super(cor, "A");
    }

    @Override
    public String getDescricao() {
        return "Ataque: próximo jogador compra 2 cartas";
    }

    @Override
    public void executarEfeito(ContextoJogo contexto) {
        Jogador alvo = contexto.getProximoJogador(); // <1
        System.out.println("-> EFEITO: " + alvo.getNome() + " comprou 2 cartas (mas não perde a vez)!");
        contexto.comprarCartasPara(alvo, 2); // <1
    }
}