package cartas;

import motor.ContextoJogo;

public class CartaPulo extends CartaBase {
    public CartaPulo(String cor) {
        super(cor, "P"); //<2
    }

    @Override
    public String getDescricao() {
        return "Pulo: pula o próximo jogador";
    }

    @Override
    public void executarEfeito(ContextoJogo contexto) {
        System.out.println("-> EFEITO: " + contexto.getProximoJogador().getNome() + " perdeu a vez!");
        contexto.pularProximoJogador();
    }
}