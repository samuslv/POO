import cartas.*; //! Habilita o Main a enxergar
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;
import modelo.Jogador; //!
import motor.MotorJogo; //!

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== JOGO DE CARTAS (ESTILO MAU-MAU / UNO) ===");

        int qtdJogadores = 0;
        while (qtdJogadores < 2) {// 1 V
            System.out.print("Informe a quantidade de jogadores (mínimo 2): ");
            if (scanner.hasNextInt()) { // 2 V +
                qtdJogadores = scanner.nextInt();
            } else {
                scanner.next(); //joga fora (a)
            }
        }
        scanner.nextLine(); //limpa buffer

        List<Jogador> jogadores = new ArrayList<>(); //cria list
        for (int i = 1; i <= qtdJogadores; i++) {
            System.out.print("Nome do Jogador " + i + ": "); 
            String nome = scanner.nextLine(); //nome
            jogadores.add(new Jogador(nome)); //add nome <1
        }

        List<Carta> baralho = criarBaralho(); //chama criar baralho
        Collections.shuffle(baralho);

        MotorJogo motor = new MotorJogo(jogadores, baralho); // <1
        motor.iniciar(); //>>
    }

    private static List<Carta> criarBaralho() {
        List<Carta> baralho = new ArrayList<>();
        String[] cores = {"VERDE", "VERMELHO", "AZUL", "AMARELO"};

        for (String cor : cores) {
            // 10 cartas de cada cor
            for (int num = 0; num <= 9; num++) {
                baralho.add(new CartaSimples(cor, num));//<1
            }

            // 1 carta especial de cada tipo 4 efeito
            baralho.add(new CartaPulo(cor)); //<1
            baralho.add(new CartaReversao(cor));
            baralho.add(new CartaAtaque(cor));
            baralho.add(new CartaAtaqueCruel(cor));
            baralho.add(new CartaAtaqueRetroativo(cor));
            baralho.add(new CartaAtaqueGeral(cor));
            baralho.add(new CartaRoubo(cor));          // X
            baralho.add(new CartaDescarteExtra(cor));  // Y
            baralho.add(new CartaPresenteGrego(cor));  // Z
        }

        return baralho;
    }
}