package cartas;

import java.util.Random;
import modelo.Jogador;
import motor.ContextoJogo;

public class CartaPresenteGrego extends CartaBase {
    public CartaPresenteGrego(String cor) {
        super(cor, "Z");
    }

    @Override
    public String getDescricao() {
        return "Customizada Z (Presente Grego): envia 1 carta sua para o próximo jogador";
    }

    @Override
    public void executarEfeito(ContextoJogo contexto) {
        Jogador atual = contexto.getJogadorAtual();
        Jogador destino = contexto.getProximoJogador();

        if (!atual.semCartas()) {
            int idx = new Random().nextInt(atual.getMao().size());
            Carta presente = atual.removerCarta(idx);
            destino.receberCarta(presente);
            System.out.println("-> EFEITO Z: " + atual.getNome() + " enviou 1 carta da própria mão para " + destino.getNome() + "!");
        }
    }
}