# Batalha Naval

Projeto desenvolvido em Java para a disciplina de Programação Orientada a Objetos (POO I) - BSI, 4º período.

**Autores:** Vivian Petrille, Maria Luiza Dias e Luiz Gabriel

## Sobre o jogo
Jogo de Batalha Naval no qual o jogador enfrenta o computador. Cada um tem um tabuleiro 10x10 com 4 navios posicionados de forma aleatória (um porta-aviões, um navio-tanque, um contratorpedeiro e um submarino). Regras base: https://pt.wikipedia.org/wiki/Batalha_naval_(jogo)

Nesta versão, o jogo termina quando cada jogador atinge o **número máximo de jogadas**, e vence quem tiver acertado mais compartimentos do adversário. Se houver o mesmo número de acertos, o resultado é empate.

## Ambiente de desenvolvimento
- **IDE:** IntelliJ IDEA
- **Java:** JDK 27
- **Interface gráfica:** Java Swing

## Como executar
1. Abra a pasta do projeto no IntelliJ IDEA.
2. Abra o arquivo `src/batalhanaval/Main.java`.
3. Clique no ícone verde de execução (▶) ao lado do método `main`, ou clique com o botão direito no arquivo e escolha **Run 'Main.main()'**.

### Definindo o número máximo de jogadas
O número máximo de jogadas é passado como argumento na execução. Se nenhum valor for informado, o padrão é **10**.

Valores aceitos: números inteiros de **1 a 100**. Zero, números negativos, valores acima de 100 ou texto (como `abc`) são inválidos: o programa mostra uma mensagem de erro no console e o jogo não abre.

No IntelliJ:
1. Vá em **Run → Edit Configurations**.
2. Selecione a configuração **Main**.
3. No campo **Program arguments**, digite o número desejado (por exemplo, `5`).
   - Se o campo não aparecer, clique em **Modify options** e marque **Program arguments**.
4. Clique em **OK** e execute novamente.

## Como jogar
- A janela mostra dois tabuleiros: o seu (esquerda) e o do computador (direita).
- Todas as posições começam escondidas (azul).
- **Clique em uma posição do tabuleiro do computador** para atirar. Logo depois, o computador atira no seu tabuleiro.
- Posições já jogadas não podem ser repetidas.
- O placar no topo mostra os acertos de cada jogador e a quantidade de jogadas.
- Quando as jogadas acabam, uma mensagem mostra o vencedor (ou empate) e pergunta se quer jogar novamente ou encerrar o jogo.

### Navios (cada jogador tem um de cada)
| Navio | Símbolo | Tamanho (quadrados) |
|---|---|---|
| Porta-aviões | A | 5 |
| Navio-tanque | T | 4 |
| Contratorpedeiro | C | 3 |
| Submarino | S | 2 |

Os navios ficam em linha reta (horizontal ou vertical) e não se sobrepõem. Cada tabuleiro tem 14 compartimentos de navio no total.

### Legenda das cores
| Cor | Significado |
|---|---|
| Azul | Posição ainda não jogada |
| Vermelho com letra | Acerto (a letra é o símbolo do navio) |
| Branco com `~` | Água (errou) |

## Estrutura do projeto
- `batalhanaval`: modelos e regras do jogo (`Main`, `Jogador`, `Tabuleiro`, `Navio` e seus tipos, `Compartimento`).
- `batalhanaval.ui`: telas em Java Swing (`TelaJogo`, `PainelTabuleiro`), separadas das regras de negócio.