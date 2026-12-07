package cartas;

import modelo.Jogador;
import motor.ContextoJogo;

public class CartaAtaqueGeral extends CartaBase {
    public CartaAtaqueGeral(String cor) {
        super(cor, "G");
    }

    @Override
    public String getDescricao() {
        return "Ataque Geral: TODOS os jogadores compram 2 cartas";
    }

    @Override
    public void executarEfeito(ContextoJogo contexto) {
        System.out.println("-> EFEITO: Todos os jogadores compraram 2 cartas!");
        for (Jogador j : contexto.getJogadores()) {
            contexto.comprarCartasPara(j, 2);
        }
    }
}