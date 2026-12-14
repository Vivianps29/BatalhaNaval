package batalhanaval.ui;

import batalhanaval.Jogador;
import batalhanaval.Main;

import javax.swing.*;
import java.awt.*;

/****************************
 TelaJogo.java
 Descriçao: Tela principal do jogo. Mostra os tabuleiros dos dois jogadores e
 recebe as jogadas do usuario por clique do mouse.
 @author Vivian Petrille
 @author Maria Luiza Dias
 @author Luiz Gabriel
 ****************************/
public class TelaJogo extends JFrame {
    private PainelTabuleiro pnlTabuleiroJogador;
    private PainelTabuleiro pnlTabuleiroComputador;
    private JLabel lblPlacar;
    private JLabel lblLegenda;

    public TelaJogo() {
        setTitle("Batalha Naval");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        pnlTabuleiroJogador = new PainelTabuleiro(Main.jogador1.getTabuleiro(), this, false);
        pnlTabuleiroJogador.setBorder(BorderFactory.createTitledBorder(Main.jogador1.getNickname()));

        pnlTabuleiroComputador = new PainelTabuleiro(Main.jogador2.getTabuleiro(), this, true);
        pnlTabuleiroComputador.setBorder(BorderFactory.createTitledBorder(Main.jogador2.getNickname()));

        JPanel pnlTabuleiros = new JPanel(new GridLayout(1, 2, 10, 0));
        pnlTabuleiros.add(pnlTabuleiroJogador);
        pnlTabuleiros.add(pnlTabuleiroComputador);

        lblPlacar = new JLabel("", SwingConstants.CENTER);
        lblPlacar.setBorder(BorderFactory.createEmptyBorder(5, 5, 5, 5));

        lblLegenda = new JLabel("<html><table border='1' cellspacing='0' cellpadding='3' width='250'>"
                + "<tr><th bgcolor='#DDDDDD' width='60'>Símbolo</th>"
                + "<th bgcolor='#DDDDDD'>Navio</th>"
                + "<th bgcolor='#DDDDDD' width='60'>Tamanho</th></tr>"
                + "<tr><td align='center'>A</td><td>Porta-aviões</td><td align='center'>5</td></tr>"
                + "<tr><td align='center'>T</td><td>Navio-tanque</td><td align='center'>4</td></tr>"
                + "<tr><td align='center'>C</td><td>Contratorpedeiro</td><td align='center'>3</td></tr>"
                + "<tr><td align='center'>S</td><td>Submarino</td><td align='center'>2</td></tr>"
                + "<tr><td align='center'>~</td><td>Água</td><td align='center'>-</td></tr>"
                + "</table></html>", SwingConstants.CENTER);

        lblLegenda.setBorder(BorderFactory.createEmptyBorder(5, 5, 5, 5));

        add(lblPlacar, BorderLayout.NORTH);
        add(pnlTabuleiros, BorderLayout.CENTER);
        add(lblLegenda, BorderLayout.SOUTH);

        atualizaPlacar();
        pack();
        setLocationRelativeTo(null);
        setVisible(true);
    }

    // Chamado pelo PainelTabuleiro quando o usuario clica em uma celula
    public void aoClicar(int linha, int coluna) {
        if (Main.fimDeJogo())
            return;
        if (Main.jogador2.getTabuleiro().jaFoiJogada(linha, coluna))
            return;  // posicao repetida: ignora, nao gasta jogada

        Main.jogadaHumano(linha, coluna);
        Main.jogadaComputador();

        pnlTabuleiroJogador.atualiza();
        pnlTabuleiroComputador.atualiza();
        atualizaPlacar();

        if (Main.fimDeJogo())
            mostraResultado();
    }

    private void atualizaPlacar() {
        lblPlacar.setText(Main.jogador1.getNickname() + ": " + Main.jogador1.getScore() + " acertos  |  "
                + Main.jogador2.getNickname() + ": " + Main.jogador2.getScore() + " acertos  |  "
                + "Jogadas: " + Main.jogador1.getJogadas() + "/" + Main.maxJogadas);
    }

    private void mostraResultado() {
        Jogador vencedor = Main.getVencedor();
        String mensagem;
        if (vencedor == null)
            mensagem = "Empate!";
        else
            mensagem = "Vencedor: " + vencedor.getNickname();

        String[] opcoes = {"Sim", "Não"};
        int opcao = JOptionPane.showOptionDialog(this, mensagem + "\nJogar novamente?",
                "Fim de jogo", JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE,
                null, opcoes, opcoes[0]);
        if (opcao == 0) {
            Main.inicializaJogo();
            dispose();
            new TelaJogo();
        }
    }
}