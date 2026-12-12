package batalhanaval.ui;

import batalhanaval.Compartimento;
import batalhanaval.Main;
import batalhanaval.Tabuleiro;

import javax.swing.*;
import java.awt.*;

/****************************
 PainelTabuleiro.java
 Descriçao: Painel Swing que desenha o tabuleiro de um jogador como uma grade
 de botoes. Mostra apenas o que ja foi jogado; o resto continua escondido.
 @author Vivian Petrille
 @author Maria Luiza Dias
 @author Luiz Gabriel
 ****************************/
public class PainelTabuleiro extends JPanel {
    private static final Color COR_ESCONDIDO = new Color(0, 105, 148);
    private static final Color COR_AGUA = Color.WHITE;
    private static final Color COR_ACERTO = Color.RED;

    private Tabuleiro tabuleiro;
    private JButton[][] btnCelula;

    public PainelTabuleiro(Tabuleiro tabuleiro, TelaJogo tela, boolean clicavel) {
        this.tabuleiro = tabuleiro;
        this.btnCelula = new JButton[Main.NLINHAS_TABULEIRO][Main.NCOLUNAS_TABULEIRO];
        setLayout(new GridLayout(Main.NLINHAS_TABULEIRO, Main.NCOLUNAS_TABULEIRO));

        for (int i = 0; i < Main.NLINHAS_TABULEIRO; i++) {
            for (int j = 0; j < Main.NCOLUNAS_TABULEIRO; j++) {
                JButton btn = new JButton();
                btn.setPreferredSize(new Dimension(40, 40));
                btn.setMargin(new Insets(0, 0, 0, 0));
                btn.setOpaque(true);
                btn.setFocusPainted(false);
                btn.setBorder(BorderFactory.createLineBorder(Color.DARK_GRAY));

                if (clicavel) {
                    final int linha = i;
                    final int coluna = j;
                    btn.addActionListener(e -> tela.aoClicar(linha, coluna));
                }

                btnCelula[i][j] = btn;
                add(btn);
            }
        }
        atualiza();
    }

    // Redesenha todas as celulas de acordo com o estado atual do tabuleiro
    public void atualiza() {
        Compartimento[][] matriz = tabuleiro.getMatriz();
        for (int i = 0; i < Main.NLINHAS_TABULEIRO; i++) {
            for (int j = 0; j < Main.NCOLUNAS_TABULEIRO; j++) {
                JButton btn = btnCelula[i][j];
                if (!tabuleiro.jaFoiJogada(i, j)) {
                    btn.setText("");
                    btn.setBackground(COR_ESCONDIDO);
                } else if (matriz[i][j] != null) {
                    btn.setText(String.valueOf(matriz[i][j].getNavio().getSimbolo()));
                    btn.setBackground(COR_ACERTO);
                    btn.setForeground(Color.WHITE);
                } else {
                    btn.setText("~");
                    btn.setBackground(COR_AGUA);
                    btn.setForeground(Color.BLACK);
                }
            }
        }
    }
}