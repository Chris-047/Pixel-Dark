package menumostra;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Game2 extends JPanel implements ActionListener, KeyListener {

    private Timer timer;
    // --- Itens no cenário ---
private java.util.List<Item> itens;

private boolean pedindoCodigo = false;

private int itemSelecionado = -1; // -1 = nenhum item selecionado
private JButton btnFeedback;
private boolean botaoFeedbackAdicionado = false;
// --- Monstro ---
private boolean monstroAtivo = false;
private boolean monstroSpawnado = false;
private boolean monstroAtacando = false;

private int monstroX = 1000; // posição inicial fora da tela
private int monstroY = 300;

private int monstroVelocidade = 2;

// Animações do monstro
private Image monstroSpawnAnim;
private Image monstroEsquerda;
private Image monstroDireita;

//////////////////////////////////////////////////////////////////////////////////////////////////////////////
// --- Ataque especial do boss ---
private boolean bossModoBola = false;
private Image bossBola;
private long bossTempoUltimoAtaque = 0;
private int bossTempoEsperaAtaque = 8000; // a cada 8 segundos
private long bossInicioBola = 0;
private int bossDuracaoBola = 4000; // modo bola dura 4 segundos

// --- Efeito de dano visual ---
private boolean playerVermelho = false;
private long tempoDano = 0;

private Image bossAtaqueEsquerda;
private Image bossAtaqueDireita;
private boolean bossAtacando = false;
private long tempoUltimoAtaque = 0;
private int intervaloAtaque = 1500; // 1.5 segundos entre ataques

//////////////////////////////////////////////////////////////////////////////////////////////////////////////

private long tempoInicial = 0;
private long endTime = 0;
private long elapsedTime = 0;

private long melhorTempo = Long.MAX_VALUE;
private String melhorTempoFormatado = "--:--";
private String tempoFormatado = "00:00";

// Timer para troca da animação de spawn para perseguição
private long tempoSpawn;

// --- Porta trancada da terceira sala do terceiro andar ---
private boolean sala3TerceiroAndarTrancada = true;
private final String codigoSala3 = "BBA"; // troque pelas letras que quiser

private Image[] iconesItens;

private boolean win;
    // --- Inventário ---
   // ícones possíveis
private boolean[] itensColetados; // controle dos itens obtidos
private int totalSlots = 5;       // número de slots de inventário


    // --- Timer do jogo ---

private int segundosTotais = 0;


    // player
    private int x = 100, y = 400;
    private int largPerso = 50, altPerso = 110;
    private int velocidade = 7;
    private boolean esquerda, direita, pulando, costas, setaBaixo, direitaEsquerda;
    private int velocidadeY = 0;
    private final int GRAVIDADE = 1;
    private final int CHAO = 500;
    
    private boolean atacando = false;
private int ataqueX, ataqueY;
private int larguraAtaque = 40, alturaAtaque = 20;
private int direcaoAtaque = 1; // 1 = direita, -1 = esquerda
private int velocidadeAtaque = 15;


    // câmera
    private int cameraX = 0;

    // sprites personagem
    private Image paradoDireita, paradoEsquerda, deCostas, agachado, textBox, duasTeclas;
    private Image[] andandoDireita, andandoEsquerda;
    
    //corredor imagens
    // fundos dos corredores
private Image fundoTerreo;
private Image fundoPrimeiro;
private Image fundoSegundo;
private Image fundoTerceiro;



   // Variáveis para o manual de teclas
private Font fonteManual = new Font("Arial", Font.BOLD, 18); // Fonte legível e estilosa

private Color corManual = Color.WHITE; // Cor do texto

// Método para desenhar o manual de teclas
// Método para desenhar o manual de teclas
private void desenharManualTeclas(Graphics g) {
    g.setFont(fonteManual);

    int x = 80; // distância da borda esquerda
    int y = 640; // ponto inicial no eixo Y
    int espacamento = 50; // espaço entre cada linha
    
    // Lista das frases que serão desenhadas
    String[] linhas = {
        "Manual de Teclas:",
        "← / A : Andar para a esquerda",
        "→ / D : Andar para a direita",
        "↑ / W : Interagir / Abrir",
        "SPACE : Pular",
        "F : Atacar (se estiver com arma equipada)",
        "E / ESC : Fechar menu / questões",
        "1 - 5 : Usar itens"
    };

    for (String linha : linhas) {
        // desenha sombra preta
        g.setColor(Color.BLACK);
        g.drawString(linha, x + 2, y + 2);

        // desenha texto principal (ex: amarelo)
        g.setColor(Color.YELLOW);
        g.drawString(linha, x, y);

        y += espacamento;
    }
}


// elevador
    private int elevadorX = 50; // canto esquerdo
    private int elevadorLarg = 110;
    private int elevadorAlt = 150;
    private int elevadorString = 160;
    private Image elevadorImg;

    // porta do elevador animada
    private Image[] portasElevadorAnim;
    private int framePortaElevador = 0;
    private boolean animandoPortaElevador = false;

    // NPC Breno
    private Image brenoEsquerda, brenoDireita;
    private int brenoX = 1050;
    private int brenoY = CHAO - 70;
    private int largBreno = 63, altBreno = 100;
    private boolean brenoOlhandoDireita = true;

    // animação personagem
    private int frame = 0, contadorFrames = 0;
    private boolean olhandoDireita = true;

    private boolean gameOver;
    // Questão de enfermagem visível
private boolean mostrarQuestaoEnf = false;
private boolean mostrarQuestaoClin = false;

    // andares / transição
    private boolean emTransicao = false;
    private int transicaoX = 0;
    private int cenarioAtual = 0; // 0 = térreo, 1 = primeiro, 2 = segundo, 3 = terceiro
    private int velocidadeTransicao = 20;
    private int destinoCenario = 0;
    private int origemCenario = 0;

    // diálogo
    private boolean emDialogo = false;
    private boolean animandoCaixa = false;
    private int alturaCaixa = 0;
    private final int ALTURA_CAIXA_MAX = 120;
    private String textoDialogo = "";
    private int letrasExibidas = 0;
    private int contadorDialogo = 0;
    private int velocidadeTexto = 3;
    private boolean mostrarTextBoxBreno = false;
    
    private Image ataqueImg;
    //Questões
    private Image questaoEnf;
    private Image questaoClin;
    private Image questaoInfo;

    // salas
    private int[][] salasTerreo = {}; // nenhuma sala no térreo
    private int[][] salasPrimeiro = { {600,0}, {1000,0}, {1400,1} };
    private int[][] salasSegundo = { {600,0}, {1000,0}, {1400,1} };
    private int[][] salasTerceiro = { {600,0}, {1000,0}, {1400,1} };
    private int salaAtual = -1; // -1 = nenhuma sala aberta
    
private Image chaoCorredor;


    // portas animadas das salas
    private Image[] portasAnim;
    private int framePorta = 0;
    private boolean animandoPorta = false;
    private int portaAtual = -1;
    private Image portaImg; // imagem estática da porta

    // cenários das salas (cores de fundo)
    private Color[][] fundoSalas = {
        { new Color(200, 230, 255), new Color(180, 180, 255), new Color(150, 150, 255) }, // 1º andar
        { new Color(255, 240, 230), new Color(255, 220, 180), new Color(255, 200, 150) }, // 2º andar
        { new Color(220, 255, 220), new Color(180, 255, 180), new Color(150, 255, 150) }  // 3º andar
    };
    
    // Interação mesa escrita
private boolean emDialogoMesa = false;
private int opcaoSelecionada = 0; // 0 = Sim, 1 = Não

private boolean luzLigada = false;
private boolean luzLigadaSala2 = false;
private boolean luzLigadaSala3 = false;


private int hp = 100;
private int hpMax = 100;
private Image life, life2, life3, life4;

private Image gameOverImage, winImg;
////////////////////////////////////////////////////////////////////
// --- Boss (1º andar, sala 3) ---
private boolean bossAtivo = false;
private int bossX = 1200;
private int bossY = CHAO - 150;
private int bossVelocidade = 3;
private boolean bossIndoDireita = true;
private Image bossEsquerda, bossDireita;
private int bossHP = 300;
private int bossLarguraNormal = 120;
private int bossAlturaNormal = 160;
private int bossLarguraBola = 80;  // tamanho reduzido
private int bossAlturaBola = 80;
private int bossLargura = bossLarguraNormal;
private int bossAltura = bossAlturaNormal;
private long tempoUltimoDanoBoss = 0;
private int tempoInvulneravelBoss = 500; // 500 ms = 0,5 s
///////////////////////////////////////////////////////////////////////
    // --- Sala Medicina (3º andar, sala 1) ---
private Image salaMedicinaFundo;
private int larguraSalaMedicina = 2000; // largura do cenário (pode ajustar)
private int chaoMedicina = 500; // mesma altura do chão
private int medicoX = 1400; // posição do NPC médico
private int medicoY = chaoMedicina - 80;
private Image medicoImg;
private Image salaInfoFundo;
private Image salaClinFundo;

private Image guiaImg;



// --- Objetos da Sala de Medicina ---
private Image camaEnf, mesaClin, mesaClin2, mesaClin3,estanteClin,estanteClin2,carrinhoClin,mesaInfo, projetor, armarioImg, mesaEnf, exitImg, janelaImg,interruptorImg, esqueletoImg, balancaImg,kitImg,quadroBodyImg, cadeirasCorredor, chaoAzul, respEnf1, respEnf2, respEnf3;
private int armarioX = 1070, armarioY = chaoMedicina - 310;
private int mesaX = 600, mesaY = chaoMedicina - 80;
private int exitX = 60, exitY = chaoMedicina - 159;
private int janelaX = 500, janelaY = chaoMedicina - 200;
private int interruptorX = 200, interruptorY = chaoMedicina - 75;
private int interruptorX2 = 200, interruptorY2 = chaoMedicina - 75; // sala 2
private int interruptorX3 = 200, interruptorY3 = chaoMedicina - 75; // sala 3
private int esqueletoX = 1600, esqueletoY = chaoMedicina - 200;
private int balancaX = 850, balancaY = chaoMedicina - 160;
private int kitX = 1000, kitY = chaoMedicina - 80;
private int quadroBodyX = 1170, quadroBodyY = chaoMedicina - 160;
private int cadeirasX = 750, cadeirasY = chaoMedicina - 68;
private int chaoAzulX = 0, chaoAzulY = chaoMedicina - 20;
private int respEnf1X = 1400, respEnf1Y = chaoMedicina - 160;
private int respEnf2X = 1400, respEnf2Y = chaoMedicina - 160;
private int respEnf3X = 1400, respEnf3Y = chaoMedicina - 160;
private int mesaInfoX = 600, mesaInfoY = chaoMedicina - 110;
private int mesaInfo2X = 800, mesaInfo2Y = chaoMedicina - 110;
private int mesaInfo3X = 1000, mesaInfo3Y = chaoMedicina - 110;
private int projetorX = 500, projetorY = chaoMedicina - 480;
private int mesaClinX = 500, mesaClinY = chaoMedicina - 200;
private int mesaClin2X = 1000, mesaClin2Y = chaoMedicina - 150;
private int mesaClin3X = 1550, mesaClin3Y = chaoMedicina - 150;
private int carrinhoClinX = 500, carrinhoClinY = chaoMedicina - 480;
private int camaEnfX = 1750, camaEnfY = chaoMedicina - 180;
private int estanteClinX = 1850, estanteClinY = chaoMedicina - 180;
private int estanteClin2X = 2000, estanteClin2Y = chaoMedicina - 180;






    public Game2() {
        setFocusable(true);
        addKeyListener(this);
        

        tempoInicial = System.currentTimeMillis();

        timer = new Timer(16, this);
        timer.start();
        
        // Carregar ícones dos itens
iconesItens = new Image[totalSlots];
itensColetados = new boolean[totalSlots];

iconesItens[0] = new ImageIcon(getClass().getResource("/imagem_image/armario.png")).getImage();
iconesItens[1] = new ImageIcon(getClass().getResource("/imagem_image/armario.png")).getImage();
iconesItens[2] = new ImageIcon(getClass().getResource("/imagem_image/armario.png")).getImage();
iconesItens[3] = new ImageIcon(getClass().getResource("/imagem_image/armario.png")).getImage();
iconesItens[4] = new ImageIcon(getClass().getResource("/imagem_image/armario.png")).getImage();

monstroSpawnAnim = new ImageIcon(getClass().getResource("/imagem_image/monstroChao.gif")).getImage();
monstroEsquerda = new ImageIcon(getClass().getResource("/imagem_image/monstroSocoEsquerda.gif")).getImage();
monstroDireita = new ImageIcon(getClass().getResource("/imagem_image/monstroSocoDireita.gif")).getImage();
  
bossBola = new ImageIcon(getClass().getResource("/imagem_image/bolaInfo.gif")).getImage();
bossAtaqueEsquerda = new ImageIcon(getClass().getResource("/imagem_image/bossInfoAtk.gif")).getImage();
bossAtaqueDireita  = new ImageIcon(getClass().getResource("/imagem_image/bossInfoAtk.gif")).getImage();

// Boss
bossEsquerda = new ImageIcon(getClass().getResource("/imagem_image/bossInfoTeleporte.gif")).getImage();
bossDireita = new ImageIcon(getClass().getResource("/imagem_image/bossInfoTeleporte.gif")).getImage();


gameOverImage = new ImageIcon(getClass().getResource("/imagem_image/game_over.gif")).getImage();
 winImg = new ImageIcon(getClass().getResource("/imagem_image/win.gif")).getImage();
 
guiaImg = new ImageIcon(getClass().getResource("/imagem_image/guia.png")).getImage();

monstroSpawnAnim = new ImageIcon(getClass().getResource("/imagem_image/monstroChao.gif")).getImage();
monstroEsquerda = new ImageIcon(getClass().getResource("/imagem_image/monstroSocoEsquerda.gif")).getImage();
monstroDireita = new ImageIcon(getClass().getResource("/imagem_image/monstroSocoDireita.gif")).getImage();
        
        // fundos dos corredores
fundoTerreo = new ImageIcon(getClass().getResource("/imagem_image/fundoPrimeiro.png")).getImage();
fundoPrimeiro = new ImageIcon(getClass().getResource("/imagem_image/fundoPrimeiro.png")).getImage();
fundoSegundo = new ImageIcon(getClass().getResource("/imagem_image/fundoPrimeiro.png")).getImage();
fundoTerceiro = new ImageIcon(getClass().getResource("/imagem_image/fundoPrimeiro.png")).getImage();

life = new ImageIcon(getClass().getResource("/imagem_image/life.png")).getImage();
life2 = new ImageIcon(getClass().getResource("/imagem_image/life2.gif")).getImage();
life3 = new ImageIcon(getClass().getResource("/imagem_image/life3.gif")).getImage();
life4 = new ImageIcon(getClass().getResource("/imagem_image/life4.gif")).getImage();

ataqueImg = new ImageIcon(getClass().getResource("/imagem_image/ataqueInfo.gif")).getImage();

cadeirasCorredor = new ImageIcon(getClass().getResource("/imagem_image/cadeiras.png")).getImage();
chaoCorredor = new ImageIcon(getClass().getResource("/imagem_image/fundoPrimeiroChao2.png")).getImage();
chaoAzul = new ImageIcon(getClass().getResource("/imagem_image/fundoPrimeiroChao.png")).getImage();



        // carrega sprites do personagem
        paradoDireita = new ImageIcon(getClass().getResource("/imagem_image/informaticaE.png")).getImage();
        paradoEsquerda = new ImageIcon(getClass().getResource("/imagem_image/informatica.png")).getImage();
        deCostas = new ImageIcon(getClass().getResource("/imagem_image/informatica.png")).getImage();
        agachado = new ImageIcon(getClass().getResource("/imagem_image/informatica.png")).getImage();
        duasTeclas = new ImageIcon(getClass().getResource("/imagem_image/informatica.png")).getImage();
        

        
        andandoDireita = new Image[3];
        andandoDireita[0] = new ImageIcon(getClass().getResource("/imagem_image/informaticaE.png")).getImage();
        andandoDireita[1] = new ImageIcon(getClass().getResource("/imagem_image/informatica1E.png")).getImage();
        andandoDireita[2] = new ImageIcon(getClass().getResource("/imagem_image/informatica2E.png")).getImage();

        andandoEsquerda = new Image[3];
        andandoEsquerda[0] = new ImageIcon(getClass().getResource("/imagem_image/informatica.png")).getImage();
        andandoEsquerda[1] = new ImageIcon(getClass().getResource("/imagem_image/informatica1.png")).getImage();
        andandoEsquerda[2] = new ImageIcon(getClass().getResource("/imagem_image/informatica2.png")).getImage();

        brenoEsquerda = new ImageIcon(getClass().getResource("/imagem_image/breno.png")).getImage();
        brenoDireita = new ImageIcon(getClass().getResource("/imagem_image/breno2.png")).getImage();

        textBox = new ImageIcon(getClass().getResource("/imagem_image/textBox.png")).getImage();
        elevadorImg = new ImageIcon(getClass().getResource("/imagem_image/elevador.png")).getImage();

        // portas animadas
        portasAnim = new Image[3];
        portasAnim[0] = new ImageIcon(getClass().getResource("/imagem_image/porta1.png")).getImage();
        portasAnim[1] = new ImageIcon(getClass().getResource("/imagem_image/porta2.png")).getImage();
        portasAnim[2] = new ImageIcon(getClass().getResource("/imagem_image/porta3.png")).getImage();

        portaImg = new ImageIcon(getClass().getResource("/imagem_image/porta.png")).getImage(); // estática

        // portas do elevador animadas
        portasElevadorAnim = new Image[3];
        portasElevadorAnim[0] = new ImageIcon(getClass().getResource("/imagem_image/elevador.png")).getImage();
        portasElevadorAnim[1] = new ImageIcon(getClass().getResource("/imagem_image/elevador1.png")).getImage();
        portasElevadorAnim[2] = new ImageIcon(getClass().getResource("/imagem_image/elevador2.png")).getImage();
        
        salaMedicinaFundo = new ImageIcon(getClass().getResource("/imagem_image/cenário medicina2.png")).getImage();
        medicoImg = new ImageIcon(getClass().getResource("/imagem_image/breno.png")).getImage(); // adicione uma imagem de médico
        salaInfoFundo = new ImageIcon(getClass().getResource("/imagem_image/cenário informatica.png")).getImage();
        salaClinFundo = new ImageIcon(getClass().getResource("/imagem_image/cenário clinicas.png")).getImage();

        
        
        armarioImg = new ImageIcon(getClass().getResource("/imagem_image/armario.png")).getImage();
        mesaEnf = new ImageIcon(getClass().getResource("/imagem_image/mesaEnf.png")).getImage();
        exitImg = new ImageIcon(getClass().getResource("/imagem_image/exit.png")).getImage();
        janelaImg = new ImageIcon(getClass().getResource("/imagem_image/janela.png")).getImage();
        interruptorImg = new ImageIcon(getClass().getResource("/imagem_image/interruptor.png")).getImage();
        esqueletoImg = new ImageIcon(getClass().getResource("/imagem_image/esqueleto.png")).getImage();
        balancaImg = new ImageIcon(getClass().getResource("/imagem_image/balancaEnf.png")).getImage();
        kitImg = new ImageIcon(getClass().getResource("/imagem_image/kitEnf.png")).getImage();
        quadroBodyImg = new ImageIcon(getClass().getResource("/imagem_image/quadroBodyEnf.png")).getImage();
        mesaInfo = new ImageIcon(getClass().getResource("/imagem_image/mesaInfo.png")).getImage();
        projetor = new ImageIcon(getClass().getResource("/imagem_image/projetor.png")).getImage();
        carrinhoClin = new ImageIcon(getClass().getResource("/imagem_image/carrinho_Clin.png")).getImage();
        camaEnf = new ImageIcon(getClass().getResource("/imagem_image/camaEnf.png")).getImage();       
        mesaClin = new ImageIcon(getClass().getResource("/imagem_image/mesa_Clin.png")).getImage();
        mesaClin2 = new ImageIcon(getClass().getResource("/imagem_image/mesa_Clin2.png")).getImage();
        mesaClin3 = new ImageIcon(getClass().getResource("/imagem_image/mesaClin3.png")).getImage();
        estanteClin = new ImageIcon(getClass().getResource("/imagem_image/estanteClin.png")).getImage();
        estanteClin2 = new ImageIcon(getClass().getResource("/imagem_image/estanteClin2.png")).getImage();
        
        
        
        
        questaoEnf = new ImageIcon(getClass().getResource("/imagem_image/questaoInf.png")).getImage();
        questaoClin = new ImageIcon(getClass().getResource("/imagem_image/questaoClin.png")).getImage();
        questaoInfo = new ImageIcon(getClass().getResource("/imagem_image/questaoInf.png")).getImage();
        
        respEnf1 = new ImageIcon(getClass().getResource("/imagem_image/respInf1.png")).getImage();
        respEnf2 = new ImageIcon(getClass().getResource("/imagem_image/respInf2.png")).getImage();
        respEnf3 = new ImageIcon(getClass().getResource("/imagem_image/respInf3.png")).getImage();
        
           // TESTE TEMPORÁRIO: simula itens coletados
    itensColetados[0] = false;  // chave
    itensColetados[1] = false;  // documento
    itensColetados[2] = false;  // chave
    itensColetados[3] = false; 
    itensColetados[4] = false;  // chave
    
    // --- Cria itens no cenário ---
itens = new java.util.ArrayList<>();

Image lanternaImg = new ImageIcon(getClass().getResource("/imagem_image/lanterna.png")).getImage();
Image ataqueImg = new ImageIcon(getClass().getResource("/imagem_image/ataqueInfo.gif")).getImage();
Image chaveImg = new ImageIcon(getClass().getResource("/imagem_image/chave.png")).getImage();
Image documentoImg = new ImageIcon(getClass().getResource("/imagem_image/armario.png")).getImage();
Image armaImg = new ImageIcon(getClass().getResource("/imagem_image/armario.png")).getImage();

// adiciona alguns itens em posições específicas do mapa
itens.add(new Item(1700, 390, 20,40, lanternaImg));      // exemplo: chave
itens.add(new Item(1700, 380, 40, 40, ataqueImg));  // exemplo: documento
itens.add(new Item(1800, 450,40,15, chaveImg));      // exemplo: chave
itens.add(new Item(1200, 380,40,40, documentoImg));  // exemplo: documento
itens.add(new Item(1500, chaoMedicina - 80,40,40, armaImg));     // exemplo: chave

iconesItens = new Image[] {
    lanternaImg, ataqueImg, chaveImg, documentoImg, armaImg
};


    }

    public void startGame() {
         if (timer == null) timer = new Timer(16, this);
         if (win && timer.isRunning()){
            timer.stop();
            return;
        }else
        if (!timer.isRunning()){ 
            timer.start();
        }
        tempoInicial = System.currentTimeMillis();

    }
    
    private boolean estaPertoMesa() {
    int centroPlayer = x + largPerso / 2;
    int centroMesa = mesaX + 80; // metade da largura da mesa (aprox.)
    return Math.abs(centroPlayer - centroMesa) < 60 && Math.abs((y + altPerso) - (mesaY + 80)) < 20;
}

    public void setCenarioInicial(int cenario) {
        this.cenarioAtual = cenario;
        this.destinoCenario = cenario;
        this.origemCenario = cenario;
        this.x = 100;
        this.y = CHAO - altPerso;
        this.cameraX = 0;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        atualizar();
        repaint();
    }

    private final int TEMPO_ESPERA_PORTA = 30; // número de frames antes da tela preta aparecer
private int contadorEsperaPorta = 0;

private void atualizar() {
    
    // Atualiza o tempo decorrido
long agora = System.currentTimeMillis();

if (!gameOver && !win) {
    long tempoDecorrido = agora - tempoInicial;
    int minutos = (int) (tempoDecorrido / 60000);
    int segundos = (int) ((tempoDecorrido % 60000) / 1000);
    tempoFormatado = String.format("%02d:%02d", minutos, segundos);
}

if (cenarioAtual == 2 && salaAtual == 2 && estaPertoPortaSaida()) {
    tentarAbrirSala3();
}

if (atacando) {
    ataqueX += velocidadeAtaque * direcaoAtaque;

    // Se sair da tela, o ataque some
    if (ataqueX < 0 || ataqueX > 2000) {
        atacando = false;
    }

    // Exemplo de colisão simples com monstro
    if (monstroSpawnado) {
        Rectangle atk = new Rectangle(ataqueX, ataqueY, larguraAtaque, alturaAtaque);
        Rectangle monstroBox = new Rectangle(monstroX, monstroY, 100, 150);

        if (atk.intersects(monstroBox)) {
            monstroSpawnado = false; // mata o monstro
            atacando = false; // ataque desaparece
            System.out.println("Monstro atingido!");
        }
    }
}

    
// --- Sala Medicina (3º andar, sala 1) ---
if (cenarioAtual == 2 && salaAtual != -1) {
    // movimento lateral igual ao andar normal
    if (esquerda) x -= velocidade;
    if (direita) x += velocidade;
    if (x < 0) x = 0;
    if (x + largPerso > larguraSalaMedicina) x = larguraSalaMedicina - largPerso;

    // gravidade
    y += velocidadeY;
    if (y + altPerso >= chaoMedicina) {
        y = chaoMedicina - altPerso;
        velocidadeY = 0;
        pulando = false;
    } else velocidadeY += GRAVIDADE;

    // câmera
    cameraX = x - getWidth()/2 + largPerso/2;
    if (cameraX < 0) cameraX = 0;
    if (cameraX + getWidth() > larguraSalaMedicina)
        cameraX = larguraSalaMedicina - getWidth();

    // 🧩 ANIMAÇÃO DENTRO DA SALA (adicionada)
    if (direita || esquerda) {
        contadorFrames++;
        if (contadorFrames >= 8) {
            frame = (frame + 1) % andandoDireita.length;
            contadorFrames = 0;
        }
    } else {
        frame = 0; // parado
    }

    // sair da sala
    if (estaPertoPortaSaida() && esquerda && salaAtual == 0) {
        salaAtual = -1;
        x = 600; // volta para o corredor
        luzLigada = false;
        luzLigadaSala2 = false;
        luzLigadaSala2 = false;
    }
    
    if (estaPertoPortaSaida() && esquerda && salaAtual == 1) {
        salaAtual = -1;
        x = 1000; // volta para o corredor
        luzLigada = false;
        luzLigadaSala2 = false;
        luzLigadaSala2 = false;
    }
    
    if (estaPertoPortaSaida() && esquerda && salaAtual == 2) {
        salaAtual = -1;
        x = 1400; // volta para o corredor
        luzLigada = false;
        luzLigadaSala2 = false;
        luzLigadaSala2 = false;
    }
      
    
    // --- Sair da primeira sala do segundo andar pelo limite esquerdo da tela ---
if (esquerda && salaAtual == 0 && x <= 50) { 
    // O jogador chegou no limite esquerdo da tela da sala
    salaAtual = -1;       // volta para o corredor
    x = 600;             // posição no corredor
    luzLigada = false;
    luzLigadaSala2 = false;
    luzLigadaSala3 = false;
}
 
 // --- Boss da sala 3 do primeiro andar ---
  //////////////////////////////////////////////////////////////////////////////////////////////////
  
if (cenarioAtual == 2 && salaAtual == 2) {  // use os valores que viu no console
System.out.println("Cenário: " + cenarioAtual + " | Sala: " + salaAtual);
if (!bossAtivo && !win) {
        bossAtivo = true;
        bossX = 1100;
        bossY = CHAO - bossAltura;
        bossHP = 300;
        System.out.println("Boss ativado!");
    }

   if (!bossAtivo) {
        bossAtivo = true;
        bossX = 1100;
        bossY = CHAO - bossAltura;
        bossHP = 300;
        System.out.println("Boss ativado!");
    }

    // Movimento de vai e volta
    if (bossIndoDireita) {
        bossX += bossVelocidade;
        if (bossX > 2000) bossIndoDireita = false;
    } else {
        bossX -= bossVelocidade;
        if (bossX < 600) bossIndoDireita = true;
    }
    // Verifica se está perto o suficiente para atacar (sem estar em modo bola)
int distancia = Math.abs(bossX - x);

if (!bossModoBola && distancia < 100) { // se estiver bem perto
     agora = System.currentTimeMillis();
    if (agora - tempoUltimoAtaque > intervaloAtaque) {
        bossAtacando = true;
        tempoUltimoAtaque = agora;

        // O player leva dano instantâneo
        if (agora - tempoUltimoDanoBoss > tempoInvulneravelBoss) {
            hp -= 5; // dano da mordida
            if (hp < 0) hp = 0; gameOver=true;
            playerVermelho = true;
            tempoDano = agora;
            tempoUltimoDanoBoss = agora;
        }
    }
} else {
    bossAtacando = false;
}


    // Dano ao player se colidir
   // --- Ataque especial do boss (bola giratória) ---
 agora = System.currentTimeMillis();

// Ativa o modo bola de tempos em tempos
if (!bossModoBola && agora - bossTempoUltimoAtaque > bossTempoEsperaAtaque) {
    bossModoBola = true;
    bossInicioBola = agora;
    bossVelocidade = 9;
    bossLargura = bossLarguraBola;
    bossAltura = bossAlturaBola;
    bossY = CHAO - bossAltura; // ajusta posição para o chão
    System.out.println("⚡ Boss entrou em modo BOLA!");
}


// Sai do modo bola depois de um tempo
if (bossModoBola && agora - bossInicioBola > bossDuracaoBola) {
    bossModoBola = false;
    bossTempoUltimoAtaque = agora;
    bossVelocidade = 3;
    bossLargura = bossLarguraNormal;
    bossAltura = bossAlturaNormal;
    bossY = CHAO - bossAltura; // volta à altura original
    System.out.println("Boss voltou ao normal.");
}


// Movimento (normal ou bola)
if (bossIndoDireita) {
    bossX += bossVelocidade;
    if (bossX > 2100) bossIndoDireita = false;
} else {
    bossX -= bossVelocidade;
    if (bossX < 600) bossIndoDireita = true;
}

// Dano se tocar o player
Rectangle playerBox = new Rectangle(x, y, largPerso, altPerso);
Rectangle bossBox = new Rectangle(bossX, bossY, bossLargura, bossAltura);

if (playerBox.intersects(bossBox)) {
    // Verifica se já passou o tempo de invulnerabilidade
    if (agora - tempoUltimoDanoBoss > tempoInvulneravelBoss) {
        int dano = bossModoBola ? 4 : 1; // dano reduzido
        hp -= dano;
        if (hp < 0) hp = 0;

        playerVermelho = true;
        tempoDano = agora;
        tempoUltimoDanoBoss = agora; // marca o momento do dano
    }
}



   // Desativa o vermelho após 200ms
if (playerVermelho && System.currentTimeMillis() - tempoDano > 200) {
    playerVermelho = false;
}


    // Dano ao boss se for atacado
    if (atacando) {
        Rectangle atk = new Rectangle(ataqueX, ataqueY, larguraAtaque, alturaAtaque);
        if (atk.intersects(bossBox)) {
            bossHP -= 15;
            atacando = false;
            System.out.println("Boss atingido! HP = " + bossHP);
            if (bossHP <= 0) {
                bossAtivo = false;
                System.out.println("Boss derrotado!");
            }
        }
    }
} else {
    bossAtivo = false; // fora da sala 3 ele desaparece
}
//////////////////////////////////////////////////////////////////////////////////////////////
if (bossHP <= 0) {                
                bossAtivo = false;
                win = true;
                System.out.println("Boss derrotado!");
                timer.stop();
            }
    
    checarItens();

    return; // mantém o retorno (mas agora já animou antes disso)
}


    // --- Transição de andar ---
    if (emTransicao) {
        // primeiro anima a porta do elevador
        if (animandoPortaElevador) {
            framePortaElevador++;
            if (framePortaElevador >= portasElevadorAnim.length * 8) {
                framePortaElevador = portasElevadorAnim.length * 8 - 1;
                animandoPortaElevador = false; // termina animação da porta
            }
        } else {
            // espera um pouco antes de começar a transição
            if (contadorEsperaPorta < TEMPO_ESPERA_PORTA) {
                contadorEsperaPorta++;
                return; // ainda não inicia a tela preta
            }

            // move a transição
            transicaoX += velocidadeTransicao;
            if (transicaoX >= getWidth()) {
                emTransicao = false;
                cenarioAtual = destinoCenario;
                y = CHAO - altPerso;
                transicaoX = 0;
                x = 100;
                contadorEsperaPorta = 0;
                framePortaElevador = 0;
            }
        }
        return;
    }

    // --- Diálogo ---
    if (emDialogo) {
        if (animandoCaixa) {
            if (alturaCaixa < ALTURA_CAIXA_MAX) alturaCaixa += 6;
            else animandoCaixa = false;
        } else {
            contadorDialogo++;
            if (contadorDialogo % velocidadeTexto == 0 && letrasExibidas < textoDialogo.length())
                letrasExibidas++;
        }
        if (cenarioAtual == 0) atualizarDirBreno();
        return;
    }

    // --- Porta da sala ---
    // --- Porta da sala ---
if (animandoPorta) {
    framePorta++;

    if (framePorta >= portasAnim.length * 8) {
    animandoPorta = false;
    framePorta = 0;

    // Porta 3 do terceiro andar, trancada
    if (cenarioAtual == 2 && portaAtual == 2 && sala3TerceiroAndarTrancada) {
        tentarAbrirSala3();

        pedindoCodigo = false; // ✅ Só ativa aqui
    }else{

    // Outras portas entram normal
    salaAtual = portaAtual;
    portaAtual = -1;
    x = 100;
    y = chaoMedicina - altPerso;
    cameraX = 0;

    }
    
    if (esquerda && salaAtual == 0 && x < 500) { 
    salaAtual = -1;       // volta para o corredor
    x = 1200;             // posição no corredor (ajuste conforme seu layout)
    luzLigada = false;    // desliga a luz da sala
    luzLigadaSala2 = false;
    luzLigadaSala3 = false;
    iniciarDialogo("Você saiu da sala."); // opcional, mostra mensagem ao sair
}
        // Reset animações/estado
        esquerda = false;
        direita = false;
        pulando = false;
        costas = false;
        velocidadeY = 0;
        frame = 0;
        olhandoDireita = true;
    }
}


    // --- Movimento ---
    if (esquerda) x -= velocidade;
    if (direita) x += velocidade;
    if (x < 0) x = 0;
    if (x + largPerso > 2000) x = 2000 - largPerso;

    // gravidade
    y += velocidadeY;
    if (y + altPerso >= CHAO) {
        y = CHAO - altPerso;
        velocidadeY = 0;
        pulando = false;
    } else velocidadeY += GRAVIDADE;

    // câmera
    cameraX = x - getWidth()/2 + largPerso/2;
    if (cameraX < 0) cameraX = 0;

    // animação personagem
    if (direita || esquerda) {
        contadorFrames++;
        if (contadorFrames >= 8) {
            frame = (frame + 1) % andandoDireita.length;
            contadorFrames = 0;
        }
    } else frame = 0;

    // --- Verifica colisão do jogador com os itens ---
checarItens();

    // Breno
    if (cenarioAtual == 0) atualizarDirBreno();

    // caixa de texto flutuante
    mostrarTextBoxBreno = (cenarioAtual == 0 && estaPertoBreno() && !emDialogo);
    
    // --- Atualização de tempo ---
 // --- GAME OVER ---
if (hp <= 0 && !gameOver) {
    gameOver = true;
    endTime = agora;

    long tempoDecorrido = endTime - tempoInicial;
     int minutos = (int) (tempoDecorrido / 60000);
    int segundos = (int) ((tempoDecorrido % 60000) / 1000);
    tempoFormatado = String.format("%02d:%02d", minutos, segundos);

    // Opcional: parar o timer do jogo
    if (timer != null && timer.isRunning()) timer.stop();

    //System.out.println("GAME OVER - Tempo: " + tempoFormatado);
}

if (bossHP <= 0 && !win) {
    win = true;
    endTime = System.currentTimeMillis();

    long tempoDecorrido = endTime - tempoInicial;
    int minutos = (int) (tempoDecorrido / 60000);
    int segundos = (int) ((tempoDecorrido % 60000) / 1000);
    tempoFormatado = String.format("%02d:%02d", minutos, segundos); // <-- congela o tempo

    if (timer != null && timer.isRunning()) timer.stop();

    System.out.println("WIN! tempo=" + tempoFormatado);
}


// --- VITÓRIA ---
///////////////////////////////////////////////////////////////////////////////////////////////////////////////

if (!botaoFeedbackAdicionado && win) {
    btnFeedback = new JButton("Aperte para comentar");
    btnFeedback.setFont(new Font("Arial", Font.BOLD, 18));
    btnFeedback.setBackground(new Color(50, 180, 80));
    btnFeedback.setForeground(Color.WHITE);
    btnFeedback.setFocusPainted(false);

    // posição e tamanho do botão
    btnFeedback.setBounds(650, 500, 300, 60);

    // ação do botão
    btnFeedback.addActionListener(e -> {
        // Fecha o jogo atual e abre a tela de feedback
        JFrame janela = (JFrame) SwingUtilities.getWindowAncestor(this);
        janela.dispose(); // fecha o JFrame atual (o jogo)

        // abre a tela de feedback
        TelaFedeebeck TelaFedeebeck = new TelaFedeebeck();
        TelaFedeebeck.setVisible(true);
    });

    // adiciona o botão ao painel
    this.setLayout(null); // garante posicionamento absoluto
    this.add(btnFeedback);
    this.repaint();

    botaoFeedbackAdicionado = true;
}

///////////////////////////////////////////////////////////////////////////////////////////////////////////////

}

private static String formatarTempo(long tempoMillis) {
    long totalSegundos = tempoMillis / 1000;
    long minutos = totalSegundos / 60;
    long segundos = totalSegundos % 60;
    return String.format("%02d:%02d", minutos, segundos);
}

private void checarItens() {
    Rectangle playerBounds = new Rectangle(x, y, largPerso, altPerso);

    for (int i = 0; i < itens.size(); i++) {
        Item item = itens.get(i);

        if ((cenarioAtual == 0 && i == 2) ||
            (cenarioAtual == 2 && i == 1 && salaAtual == 1 && luzLigadaSala2 == true) ||
            (cenarioAtual == 3 && salaAtual == 2 && i == 0)){

            if (!itensColetados[i] && playerBounds.intersects(item.getBounds())) {
                JOptionPane.showMessageDialog(null, "Você pegou um item!");
                itensColetados[i] = true;
                esquerda = false;
                direita = false;
                break;
            }
        }
    }
}

private void usarItem(int indice) {
    // verifica se o índice é válido e o item foi coletado
    if (indice < 0 || indice >= itensColetados.length || !itensColetados[indice]) {
        System.out.println("Esse item ainda não foi coletado!");
        return;
    }

    itemSelecionado = indice;

    switch (indice) {
        case 0: // lanterna
            luzLigada = !luzLigada;
            if (salaAtual == 1){
                luzLigadaSala2 = !luzLigadaSala2;
            }
            System.out.println("Lanterna " + (luzLigada ? "ligada" : "desligada"));
            break;

        case 1: // papel
            System.out.println("Você pega a arma...");
            // aqui você pode abrir uma janela, exibir texto, etc.
            break;

        case 2: // chave
            System.out.println("Você usa a chave em uma porta próxima!");
            // lógica pra destrancar portas
            break;

        case 3: // documento
            System.out.println("Você examina o documento...");
            // talvez abre um menu de leitura
            break;

        case 4: // arma
            System.out.println("Você equipa a arma!");
            // ativa modo de ataque, troca sprite, etc.
            break;
    }
}



    private boolean estaPertoPortaSaida() {
    return x < 50; // limite esquerdo da sala
}


    private void atualizarDirBreno() {
        int centroPlayer = x + largPerso / 2;
        int centroBreno = brenoX + largBreno / 2;
        brenoOlhandoDireita = centroPlayer > centroBreno + 5;
    }
    
  private boolean estaPertoInterruptor() {
    int centroPlayer = x + largPerso / 2;
    int larguraInterruptor = 13; // a largura real do interruptor
    int centroInterruptor = interruptorX + larguraInterruptor / 2; // agora é o centro
    int toleranciaX = 40; // ajuste horizontal para facilitar a interação
    int toleranciaY = 100; // ajuste vertical para facilitar a interação

    return Math.abs(centroPlayer - centroInterruptor) < toleranciaX &&
           Math.abs((y + altPerso) - (interruptorY + 10)) < toleranciaY;
}



    private boolean estaPertoElevador() {
        int playerCenter = x + largPerso / 2;
        return Math.abs(playerCenter - elevadorX) < 100 && Math.abs((y + altPerso) - CHAO) < 30;
    }

    private boolean estaPertoBreno() {
        int centroPlayer = x + largPerso / 2;
        int centroBreno = brenoX + largBreno / 2;
        return Math.abs(centroPlayer - centroBreno) < 80 && Math.abs((y + altPerso) - CHAO) < 20;
    }

    private void iniciarDialogo(String texto) {
        emDialogo = true;
        animandoCaixa = true;
        alturaCaixa = 0;
        textoDialogo = texto;
        letrasExibidas = 0;
        contadorDialogo = 0;
    }
    


    private void fecharDialogo() {
        emDialogo = false;
        animandoCaixa = false;
        alturaCaixa = 0;
        textoDialogo = "";
        letrasExibidas = 0;
        contadorDialogo = 0;
    }

    private void iniciarTransicao() {
        emTransicao = true;
        transicaoX = 0;
    }

    private void desenharSalas(Graphics g, int[][] salas) {
        for (int i = 0; i < salas.length; i++) {
            int xPorta = salas[i][0] - cameraX;
            int larguraPorta = 70;
            int alturaPorta = 130;
            
 // Se for a terceira sala do terceiro andar...





            if (animandoPorta && i == portaAtual) {
                int idxFrame = framePorta / 8;
                g.drawImage(portasAnim[Math.min(idxFrame, portasAnim.length-1)], xPorta, CHAO - alturaPorta, larguraPorta, alturaPorta, this);
            } else {
                // usa porta.png estática
                g.drawImage(portaImg, xPorta, CHAO - alturaPorta, larguraPorta, alturaPorta, this);
            }
            if(cenarioAtual != 2){
                animandoPorta = false;
            }
            
           

            g.setColor(Color.BLACK);
            g.drawRect(xPorta, CHAO - alturaPorta, larguraPorta, alturaPorta);
            g.drawString("Sala " + (i+1), xPorta + 5, CHAO - alturaPorta - 10);
        }
        
        
    }
    
    private void desenharBarraDeVida(Graphics g) {
    Graphics2D g2 = (Graphics2D) g;

    double porcentagem = (hp / (double) hpMax) * 100;
    Image iconeVida;

    // Escolhe a imagem com base na porcentagem de HP
    if (porcentagem > 75) {
        iconeVida = life;
    } else if (porcentagem > 50) {
        iconeVida = life2;
    } else if (porcentagem > 25) {
        iconeVida = life3;
    } else {
        iconeVida = life4;
    }

    // Desenha a imagem correspondente
    if (iconeVida != null) {
        g2.drawImage(iconeVida, 15, 10, 200, 60, this);
    }

    // (Opcional) Mostra o valor numérico da vida abaixo da imagem
    g2.setFont(new Font("Arial", Font.BOLD, 16));
    g2.setColor(Color.WHITE);
    g2.drawString("HP: " + hp + " / " + hpMax, 30, 120);
}
    
private void desenharGuia(Graphics g) {
    Graphics2D g2 = (Graphics2D) g;

        g2.drawImage(guiaImg, 1400, 580, 330, 430, this);

}


@Override
protected void paintComponent(Graphics g) {
    super.paintComponent(g);

    int[][] salasAtuais = switch (cenarioAtual) {
        case 1 -> salasPrimeiro;
        case 2 -> salasSegundo;
        case 3 -> salasTerceiro;
        default -> new int[0][0];
    };
    
    g.drawImage(mesaEnf, mesaX - cameraX, mesaY, 160, 80, this);
desenharIconeInteracao(g); // chama o ícone de interação
 

   if (salaAtual != -1) {
       
       // Desenha o boss na sala 3 do primeiro andar
       /////////////////////////////////////////////////////////////////////////////
if (cenarioAtual == 2 && salaAtual == 2 && bossAtivo) {
    Image bossImg = bossIndoDireita ? bossDireita : bossEsquerda;
    g.drawImage(bossImg, bossX - cameraX, bossY, bossLargura, bossAltura, this);

    // Barra de vida do boss
    g.setColor(Color.RED);
    g.fillRect(bossX - cameraX, bossY - 20, bossHP / 2, 10);
    g.setColor(Color.BLACK);
    g.drawRect(bossX - cameraX, bossY - 20, 150, 10);
}

if (salaAtual != 2 || cenarioAtual != 2) {
    bossAtivo = false;
}
/////////////////////////////////////////////////////////////////////////////////////////
       
       if (cenarioAtual == 1 && salaMedicinaFundo != null && salaAtual == 1) {
        g.drawImage(salaClinFundo, -cameraX, 0, 3000, 590, this);

        // Chão
        g.setColor(new Color(170, 170, 170, 0));     
        g.fillRect(-cameraX, chaoMedicina, larguraSalaMedicina,2000 - chaoMedicina);


        g.drawImage(estanteClin, 900 - cameraX, estanteClinY, 70, 180, this);
        g.drawImage(estanteClin, estanteClinX - cameraX, estanteClinY, 70, 180, this);
        g.drawImage(estanteClin2, estanteClin2X - cameraX, estanteClin2Y, 70, 180, this);
        g.drawImage(mesaClin, mesaClinX - cameraX, mesaClinY, 450, 250, this);
        g.drawImage(mesaClin2, mesaClin2X - cameraX, mesaClin2Y, 250, 150, this);
        g.drawImage(mesaClin2, 2100 - cameraX, mesaClin2Y, 250, 150, this);
        g.drawImage(mesaClin3, mesaClin3X - cameraX, mesaClin3Y, 250, 150, this);
        g.drawImage(armarioImg, armarioX - cameraX, armarioY, 470, 320, this);
        g.drawImage(armarioImg, 1200 - cameraX, armarioY, 470, 320, this);
        g.drawImage(exitImg, exitX - cameraX, exitY, 30, 20, this);
        g.drawImage(interruptorImg, interruptorX - cameraX, interruptorY, 13, 20, this);
        g.drawImage(carrinhoClin, 400 - cameraX, kitY, 100, 80, this);
        g.drawImage(respEnf1, respEnf1X - cameraX, respEnf1Y, 40, 40, this);
        
         
          // Agora desenha o ícone de interação **sobre a mesa**
   
    Graphics2D g2 = (Graphics2D) g;
RadialGradientPaint sombra = new RadialGradientPaint(
        new Point(getWidth()/2, getHeight()/2),
        getWidth(),
        new float[]{0f, 1f},
        new Color[]{new Color(0,0,0,0), new Color(0,0,0,160)}
);
g2.setPaint(sombra);
g2.fillRect(0, 0, getWidth(), getHeight());


        // Texto fixo na tela
        g.setColor(Color.WHITE);
        g.drawString("Sala de Medicina", 50, 50);
        g.drawString("Use a seta para Cima para Interagir", 50, 70);
        
        
    }
        if(cenarioAtual == 1 && salaAtual == 1 && esquerda && x <= 40){
            cenarioAtual = 1;
            salaAtual = -1;
            x = 1000;
        }
       /////////////////////////////////////
        if (cenarioAtual == 3 && salaMedicinaFundo != null && salaAtual == 0) {
            g.drawImage(salaMedicinaFundo, -cameraX, 0, 3000, 560, this);
            g.drawImage(salaMedicinaFundo, -cameraX, 0, larguraSalaMedicina, 560, this);

        // Chão
        g.setColor(new Color(170, 170, 170));
        g.fillRect(-cameraX, chaoMedicina, larguraSalaMedicina,2000 - chaoMedicina);

        g.drawImage(camaEnf, camaEnfX - cameraX, camaEnfY, 230, 180, this);
        g.drawImage(janelaImg, janelaX - cameraX, janelaY, 100, 100, this);
        g.drawImage(janelaImg, 1050 - cameraX, janelaY, 100, 100, this);
        g.drawImage(janelaImg, 1470 - cameraX, janelaY, 100, 100, this);
        g.drawImage(armarioImg, armarioX - cameraX, armarioY, 470, 320, this);
        g.drawImage(mesaEnf, mesaX - cameraX, mesaY, 160, 70, this);
        g.drawImage(exitImg, exitX - cameraX, exitY, 30, 20, this);
        g.drawImage(interruptorImg, interruptorX2 - cameraX, interruptorY2, 13, 20, this);
        g.drawImage(esqueletoImg, esqueletoX - cameraX, esqueletoY, 50, 195, this);
        g.drawImage(balancaImg, balancaX - cameraX, balancaY, 50, 150, this);
        g.drawImage(kitImg, kitX - cameraX, kitY, 50, 70, this);
        g.drawImage(quadroBodyImg, quadroBodyX - cameraX, quadroBodyY, 50, 50, this);
        g.drawImage(respEnf2, 2300 - cameraX, respEnf2Y, 40, 40, this);
        
         
          // Agora desenha o ícone de interação **sobre a mesa**
   
    Graphics2D g2 = (Graphics2D) g;
RadialGradientPaint sombra = new RadialGradientPaint(
        new Point(getWidth()/2, getHeight()/2),
        getWidth(),
        new float[]{0f, 1f},
        new Color[]{new Color(0,0,0,0), new Color(0,0,0,160)}
);
g2.setPaint(sombra);
g2.fillRect(0, 0, getWidth(), getHeight());


        // Texto fixo na tela
        g.setColor(Color.WHITE);
        g.drawString("Sala de Medicina", 50, 50);
        g.drawString("Use a seta para Cima para Interagir", 50, 70);
        
        
    }
        if(cenarioAtual == 3 && salaAtual == 0 && esquerda && x <= 100){
            cenarioAtual = 3;
            salaAtual = -1;
            x = 600;
        }
        
        /////////////////////////////////////
        if (cenarioAtual == 3 && salaMedicinaFundo != null && salaAtual == 2) {
            g.drawImage(salaMedicinaFundo, -cameraX, 0, 3000, 560, this);
         g.drawImage(salaMedicinaFundo, -cameraX, 0, larguraSalaMedicina, 560, this);

        // Chão
        g.setColor(new Color(170, 170, 170));
        g.fillRect(-cameraX, chaoMedicina, larguraSalaMedicina,2000 - chaoMedicina);

        g.drawImage(camaEnf, camaEnfX - cameraX, camaEnfY, 230, 180, this);
        g.drawImage(janelaImg, janelaX - cameraX, janelaY, 100, 100, this);
        g.drawImage(janelaImg, 1050 - cameraX, janelaY, 100, 100, this);
        g.drawImage(janelaImg, 1470 - cameraX, janelaY, 100, 100, this);
        g.drawImage(armarioImg, armarioX - cameraX, armarioY, 470, 320, this);
        g.drawImage(mesaEnf, mesaX - cameraX, mesaY, 160, 70, this);
        g.drawImage(exitImg, exitX - cameraX, exitY, 30, 20, this);
        g.drawImage(interruptorImg, interruptorX2 - cameraX, interruptorY2, 13, 20, this);
        g.drawImage(esqueletoImg, esqueletoX - cameraX, esqueletoY, 50, 195, this);
        g.drawImage(balancaImg, balancaX - cameraX, balancaY, 50, 150, this);
        g.drawImage(kitImg, kitX - cameraX, kitY, 50, 70, this);
        g.drawImage(quadroBodyImg, quadroBodyX - cameraX, quadroBodyY, 50, 50, this);
        g.drawImage(respEnf3, 2300 - cameraX, respEnf3Y, 40, 40, this);
        
         
          // Agora desenha o ícone de interação **sobre a mesa**
   
    Graphics2D g2 = (Graphics2D) g;
RadialGradientPaint sombra = new RadialGradientPaint(
        new Point(getWidth()/2, getHeight()/2),
        getWidth(),
        new float[]{0f, 1f},
        new Color[]{new Color(0,0,0,0), new Color(0,0,0,160)}
);
g2.setPaint(sombra);
g2.fillRect(0, 0, getWidth(), getHeight());


        // Texto fixo na tela
        g.setColor(Color.WHITE);
        g.drawString("Sala de Medicina", 50, 50);
        g.drawString("Use a seta para Cima para Interagir", 50, 70);
        
        
    }
        if(cenarioAtual == 3 && salaAtual == 2 && esquerda && x <= 100){
            cenarioAtual = 3;
            salaAtual = -1;
            x = 1400;
        }

    // Caso especial: 3º andar, sala 1 (Medicina)
    if (cenarioAtual == 2 && salaMedicinaFundo != null && salaAtual == 0) {
 
          g.setColor(new Color(160, 90, 40));
            g.fillRect(-cameraX, chaoMedicina, 3000,3000 - chaoMedicina);
            
        g.drawImage(salaInfoFundo, -cameraX, 0, 3000, 650, this);
        

        // Chão
        g.setColor(new Color(170, 170, 170, 0));
        g.fillRect(-cameraX, chaoMedicina, larguraSalaMedicina,3000 - chaoMedicina);

  
       g.drawImage(armarioImg, 1000 - cameraX, armarioY, 470, 320, this);
        g.drawImage(armarioImg, 890 - cameraX, armarioY, 470, 320, this);
        g.drawImage(mesaInfo, 350 - cameraX, mesaInfoY, 200, 100, this);
        g.drawImage(mesaInfo, 600 - cameraX, mesaInfoY, 200, 100, this);
        g.drawImage(mesaInfo, 850 - cameraX, mesaInfo2Y, 200, 100, this);
        g.drawImage(mesaInfo, 1350 - cameraX, mesaInfo3Y, 200, 100, this);
        g.drawImage(mesaInfo, 1600 - cameraX, mesaInfo3Y, 200, 100, this);
        g.drawImage(mesaInfo, 2100 - cameraX, mesaInfo3Y, 200, 100, this);
        g.drawImage(mesaInfo, 2350 - cameraX, mesaInfo3Y, 200, 100, this);
        g.drawImage(exitImg, exitX - cameraX, exitY, 30, 20, this);
        g.drawImage(interruptorImg, interruptorX - cameraX, interruptorY, 13, 20, this);        
        g.drawImage(projetor, 1730 - cameraX, projetorY, 450, 250, this);

        
        // Se a luz estiver apagada, desenha overlay preto
if (!luzLigada) {
    Graphics2D g2 = (Graphics2D) g.create();
    g2.setColor(new Color(0, 0, 0, 255)); // totalmente escuro
    g2.fillRect(0, 0, getWidth(), getHeight());
    g2.dispose();
}
         
          // Agora desenha o ícone de interação **sobre a mesa**
    desenharIconeInteracao(g);
    // ícones de interação
desenharIconeInteracao(g); // mesa
desenharIconeInterruptor(g); // interruptor

    Graphics2D g2 = (Graphics2D) g;
RadialGradientPaint sombra = new RadialGradientPaint(
        new Point(getWidth()/2, getHeight()/2),
        getWidth(),
        new float[]{0f, 1f},
        new Color[]{new Color(0,0,0,0), new Color(0,0,0,160)}
);
g2.setPaint(sombra);
g2.fillRect(0, 0, getWidth(), getHeight());


        // Texto fixo na tela
        g.setColor(Color.WHITE);
        g.drawString("Sala de Medicina", 50, 50);
        g.drawString("Use a seta para Cima para Interagir", 50, 70);
        
        
    } else if (cenarioAtual == 2 && salaMedicinaFundo != null && salaAtual == 1) {
       
          g.setColor(new Color(160, 90, 40));
            g.fillRect(-cameraX, chaoMedicina, 3000,3000 - chaoMedicina);
            
        g.drawImage(salaInfoFundo, -cameraX, 0, 3000, 650, this);
        

        // Chão
        g.setColor(new Color(170, 170, 170, 0));
        g.fillRect(-cameraX, chaoMedicina, larguraSalaMedicina,3000 - chaoMedicina);

  
       g.drawImage(armarioImg, 1000 - cameraX, armarioY, 470, 320, this);
        g.drawImage(armarioImg, 890 - cameraX, armarioY, 470, 320, this);
        g.drawImage(mesaInfo, 350 - cameraX, mesaInfoY, 200, 100, this);
        g.drawImage(mesaInfo, 600 - cameraX, mesaInfoY, 200, 100, this);
        g.drawImage(mesaInfo, 850 - cameraX, mesaInfo2Y, 200, 100, this);
        g.drawImage(mesaInfo, 1350 - cameraX, mesaInfo3Y, 200, 100, this);
        g.drawImage(mesaInfo, 1600 - cameraX, mesaInfo3Y, 200, 100, this);
        g.drawImage(mesaInfo, 2100 - cameraX, mesaInfo3Y, 200, 100, this);
        g.drawImage(mesaInfo, 2350 - cameraX, mesaInfo3Y, 200, 100, this);
        g.drawImage(exitImg, exitX - cameraX, exitY, 30, 20, this);
        g.drawImage(interruptorImg, interruptorX - cameraX, interruptorY, 13, 20, this);        
        g.drawImage(projetor, 1730 - cameraX, projetorY, 450, 250, this);
        
        
        // Se a luz estiver apagada, desenha overlay preto
if (!luzLigadaSala2) {
    Graphics2D g2 = (Graphics2D) g.create();
    g2.setColor(new Color(0, 0, 0, 255)); // totalmente escuro
    g2.fillRect(0, 0, getWidth(), getHeight());
    g2.dispose();
}
         
          // Agora desenha o ícone de interação **sobre a mesa**
    desenharIconeInteracao(g);
    // ícones de interação
desenharIconeInteracao(g); // mesa
//desenharIconeInterruptor(g); // interruptor

   Graphics2D g2 = (Graphics2D) g;
RadialGradientPaint sombra = new RadialGradientPaint(
        new Point(getWidth()/2, getHeight()/2),
        getWidth(),
        new float[]{0f, 1f},
        new Color[]{new Color(0,0,0,0), new Color(0,0,0,160)}
);
g2.setPaint(sombra);
g2.fillRect(0, 0, getWidth(), getHeight());

        // Texto fixo na tela
        g.setColor(Color.WHITE);
        g.drawString("Sala de Medicina - 2", 50, 50);
        g.drawString("Use a seta para Cima para Interagir", 50, 70);
        
        
    } else if (cenarioAtual == 2 && salaMedicinaFundo != null && salaAtual == 2) {
      
          g.setColor(new Color(160, 90, 40));
            g.fillRect(-cameraX, chaoMedicina, 3000,3000 - chaoMedicina);
            
        g.drawImage(salaInfoFundo, -cameraX, 0, 3000, 650, this);
        

        // Chão
        g.setColor(new Color(170, 170, 170, 0));
        g.fillRect(-cameraX, chaoMedicina, larguraSalaMedicina,3000 - chaoMedicina);

  
       g.drawImage(armarioImg, 1000 - cameraX, armarioY, 470, 320, this);
        g.drawImage(armarioImg, 890 - cameraX, armarioY, 470, 320, this);
        g.drawImage(mesaInfo, 350 - cameraX, mesaInfoY, 200, 100, this);
        g.drawImage(mesaInfo, 600 - cameraX, mesaInfoY, 200, 100, this);
        g.drawImage(mesaInfo, 850 - cameraX, mesaInfo2Y, 200, 100, this);
        g.drawImage(mesaInfo, 1350 - cameraX, mesaInfo3Y, 200, 100, this);
        g.drawImage(mesaInfo, 1600 - cameraX, mesaInfo3Y, 200, 100, this);
        g.drawImage(mesaInfo, 2100 - cameraX, mesaInfo3Y, 200, 100, this);
        g.drawImage(mesaInfo, 2350 - cameraX, mesaInfo3Y, 200, 100, this);
        g.drawImage(exitImg, exitX - cameraX, exitY, 30, 20, this);
        g.drawImage(interruptorImg, interruptorX - cameraX, interruptorY, 13, 20, this);
        g.drawImage(respEnf3, 2300 - cameraX, respEnf3Y, 40, 40, this);
        g.drawImage(projetor, 1730 - cameraX, projetorY, 450, 250, this);
        
     if (salaAtual == 2 && cenarioAtual == 2) { // sala 3 do 3º andar
    int intensidade = (int)(Math.random() * 120 + 100); // pisca aleatório
    g.setColor(new Color(0, 0, 0, intensidade)); 
    g.fillRect(0, 0, getWidth(), getHeight());
}
   
        // Se a luz estiver apagada, desenha overlay preto
if (!luzLigadaSala3) {
    Graphics2D g2 = (Graphics2D) g.create();
    g2.setColor(new Color(0, 0, 0, 255)); // totalmente escuro
    g2.fillRect(0, 0, getWidth(), getHeight());
    g2.dispose();
}


int monstroLargura = 100;
int monstroAltura = 150;

 if (monstroSpawnado) {
    int monstroDrawX = monstroX - cameraX; // aplica a câmera
    if (!monstroAtivo) {
    g.drawImage(monstroSpawnAnim, monstroX - cameraX, monstroY, monstroLargura, monstroAltura, this);
} else {
    if (monstroAtacando) {
        g.drawImage(monstroDireita, monstroX - cameraX, monstroY, monstroLargura, monstroAltura, this);
    } else {
        g.drawImage(monstroEsquerda, monstroX - cameraX, monstroY, monstroLargura, monstroAltura, this);
    }
}

 }
         
          // Agora desenha o ícone de interação **sobre a mesa**
    desenharIconeInteracao(g);
    // ícones de interação
desenharIconeInteracao(g); // mesa
desenharIconeInterruptor(g); // interruptor

   Graphics2D g2 = (Graphics2D) g;
RadialGradientPaint sombra = new RadialGradientPaint(
        new Point(getWidth()/2, getHeight()/2),
        getWidth(),
        new float[]{0f, 1f},
        new Color[]{new Color(0,0,0,0), new Color(0,0,0,160)}
);
g2.setPaint(sombra);
g2.fillRect(0, 0, getWidth(), getHeight());

        // Texto fixo na tela
        g.setColor(Color.WHITE);
        g.drawString("Sala de Medicina - 3", 50, 50);
        g.drawString("Use a seta para Cima para Interagir", 50, 70);
    }
   } else {
        // Desenha corredor
        switch (cenarioAtual) {
            case 0 -> desenharAndarTerreo(g);
            case 1 -> desenharAndarPrimeiro(g);
            case 2 -> desenharAndarSegundo(g);
            case 3 -> desenharAndarTerceiro(g);
        }
        desenharSalas(g, salasAtuais);
    }

   // --- desenha os itens do cenário ---
for (int i = 0; i < itens.size(); i++) {
    Item item = itens.get(i);

    // Exemplo simples: 1 item por andar
    if ((cenarioAtual == 0 && i == 2) ||  // térreo
        (cenarioAtual == 2 && i == 1 && salaAtual == 1 && luzLigadaSala2 == true) || 
        (cenarioAtual == 3 && salaAtual == 2 && i == 0)) {  

        if (!itensColetados[i]) {
            item.desenhar(g, cameraX);
        }
    }
}

int shakeX = 0;
int shakeY = 0;

if (salaAtual == 2 && cenarioAtual == 2) {
    shakeX = (int)(Math.random() * 6 - 3);
    shakeY = (int)(Math.random() * 6 - 3);
}

g.translate(shakeX, shakeY);

// Para parar o tremor
//g.translate(-shakeX, -shakeY);


    // personagem
    // personagem (só desenha se não estiver em transição de elevador)
if (!emTransicao) {
    Image sprite;

    if (direitaEsquerda) {
        sprite = duasTeclas;
    } else if (costas) {
        sprite = deCostas;
    } else if (setaBaixo) {
        sprite = agachado;
    } else if (direita) {
        sprite = andandoDireita[frame];
    } else if (esquerda) {
        sprite = andandoEsquerda[frame];
    } else {
        // 🔧 Garante que sempre mostre o sprite parado correto
        sprite = olhandoDireita ? paradoDireita : paradoEsquerda;
    }
    
    //////////////////////////////////////////////////////////////////////////////////////////////////////
   
    if (playerVermelho) {
    // desenha o personagem com filtro vermelho
    g.setColor(Color.RED);
    g.fillRect(x - cameraX, y, largPerso, altPerso);
}

    g.drawImage(sprite, x - cameraX, y, largPerso, altPerso, this);
    
}
//////////////////////////////////////////////////////////////////////////////////////////////////////



 desenharManualTeclas(g);

    // diálogo
    if (emDialogo && alturaCaixa > 0) desenharCaixaDialogo((Graphics2D) g);

    // porta do elevador animada (desenha antes da transição)
    if (animandoPortaElevador) {
        int idxFrame = framePortaElevador / 8;
        g.drawImage(portasElevadorAnim[Math.min(idxFrame, portasElevadorAnim.length-1)], elevadorX - cameraX, CHAO - elevadorAlt, elevadorLarg, elevadorAlt, this);
    }

    // --- tela de transição (na frente de tudo) ---
    if (emTransicao && !animandoPortaElevador && contadorEsperaPorta >= TEMPO_ESPERA_PORTA) {
        g.setColor(Color.BLACK);
        g.fillRect(0, 0, getWidth(), getHeight());
    }
    
    // Mostra a questão de enfermagem em cima de tudo
if (mostrarQuestaoEnf && questaoEnf != null) {
    Graphics2D g2 = (Graphics2D) g.create();

    // Fundo escuro semi-transparente
    g2.setColor(new Color(0, 0, 0, 180));
    g2.fillRect(0, 0, getWidth(), getHeight());

    // Centraliza a imagem da questão
    int larguraQuestao = 400;
    int alturaQuestao = 700;
    int xQuestao = (getWidth() - larguraQuestao) / 2;
    int yQuestao = (getHeight() - alturaQuestao) / 2;

    g2.drawImage(questaoEnf, xQuestao, yQuestao, larguraQuestao, alturaQuestao, this);

    
    // --- Texto adicional ao lado direito ---
    g2.setFont(new Font("Arial", Font.BOLD, 22));
    String aviso = "A Resposta de cada alternativa é importante!";
    
    int textoX = xQuestao + larguraQuestao + 30;  // à direita da imagem
    int textoY = yQuestao + 50;                   // um pouco abaixo do topo

    // sombra preta
    g2.setColor(Color.BLACK);
    g2.drawString(aviso, textoX + 2, textoY + 2);

    // texto branco
    g2.setColor(Color.WHITE);
    g2.drawString(aviso, textoX, textoY);
    
    g2.dispose();
}

desenharBarraDeVida(g);
desenharGuia(g);



// --- Relógio central superior ---
Font fonteRelogio = new Font("Arial", Font.BOLD, 26);
g.setFont(fonteRelogio);
g.setColor(Color.RED);

FontMetrics fm = g.getFontMetrics(fonteRelogio);
int larguraTexto = fm.stringWidth(tempoFormatado);
int posX = (getWidth() - larguraTexto) / 2; // centraliza horizontalmente
int posY = 40; // posição vertical no topo da tela

g.drawString(tempoFormatado, posX, posY);

// --- Inventário na tela ---
int slotLargura = 50;
int slotAltura = 50;
int espaco = 10;
int baseY = getHeight() - slotAltura - 20; // perto da parte inferior
int inicioX = (getWidth() - ((slotLargura + espaco) * totalSlots - espaco)) / 2; // centralizado

g.setFont(new Font("Arial", Font.BOLD, 16));

for (int i = 0; i < totalSlots; i++) {
    
      // --- número do slot (sem FontMetrics) ---
    // posição X do slot
    int slotX = inicioX + i * (slotLargura + espaco);

    // --- número do slot (sem FontMetrics) ---
    String numero = String.valueOf(i + 1);

    // posição aproximada centralizada (ajuste fino manual)
    int numX = slotX + slotLargura / 2 - 5;  // desloca 5px para a esquerda
    int numY = baseY - 8;                    // fica um pouco acima do slot

    g.setColor(Color.BLACK);
    g.drawString(numero, numX, numY);
    
    // desenha o fundo do slot
    g.setColor(new Color(0, 0, 0, 180));
    g.fillRoundRect(inicioX + i * (slotLargura + espaco), baseY, slotLargura, slotAltura, 10, 10);
    g.setColor(Color.WHITE);
    g.drawRoundRect(inicioX + i * (slotLargura + espaco), baseY, slotLargura, slotAltura, 10, 10);

    // desenha o ícone se o item foi coletado
    if (itensColetados[i]) {
        g.drawImage(iconesItens[i], inicioX + i * (slotLargura + espaco) + 5, baseY + 5, slotLargura - 10, slotAltura - 10, null);
        
    if (i == itemSelecionado) {
    g.setColor(Color.YELLOW);
    g.drawRoundRect(inicioX + i * (slotLargura + espaco) - 2,
                    baseY - 2, slotLargura + 4, slotAltura + 4, 12, 12);
}

    }
    
// Slot 2 → índice 1
if (itemSelecionado == 1) {
    g.setFont(new Font("Arial", Font.BOLD, 18));
    String msg = "Pressione F para atacar";

    int msgX = 40;               // 🔹 posição à esquerda da tela
    int msgY = getHeight() / 2;  // centralizado verticalmente

    // sombra preta para contraste
    g.setColor(Color.BLACK);
    g.drawString(msg, msgX + 2, msgY + 2);

    // texto amarelo
    g.setColor(Color.YELLOW);
    g.drawString(msg, msgX, msgY);
}
}

if (atacando) {
    System.out.println("Desenhando ataque na tela");
    g.drawImage(ataqueImg, ataqueX - cameraX, ataqueY, larguraAtaque, alturaAtaque, this);
}

// --- Desenhar boss na sala 3 do primeiro andar ---
//////////////////////////////////////////////////////////////////////////////////////////////////////

if (cenarioAtual == 2 && salaAtual == 2 && bossAtivo) {
    Image bossImg;

if (bossModoBola) {
    g.drawImage(bossBola, bossX - cameraX, bossY, bossLargura, bossAltura, this);
} else if (bossAtacando) {
    // Mostra a animação de mordida
    if (bossX < x)
        g.drawImage(bossAtaqueDireita, bossX - cameraX, bossY, bossLargura, bossAltura, this);
    else
        g.drawImage(bossAtaqueEsquerda, bossX - cameraX, bossY, bossLargura, bossAltura, this);
} else {
    // Normal
    if (bossX < x)
        g.drawImage(bossDireita, bossX - cameraX, bossY, bossLargura, bossAltura, this);
    else
        g.drawImage(bossEsquerda, bossX - cameraX, bossY, bossLargura, bossAltura, this);
}


//g.drawImage(bossImg, bossX - cameraX, bossY, bossLargura, bossAltura, this);


    // Barra de vida do boss
    g.setColor(Color.RED);
    g.fillRect(bossX - cameraX, bossY - 20, (int)(bossHP * 0.5), 10);
    g.setColor(Color.BLACK);
    g.drawRect(bossX - cameraX, bossY - 20, 150, 10);
}
//////////////////////////////////////////////////////////////////////////////////////////////////////

///////////////////////////////////////////////////////////////////////////////////////////////////////////////

if (win) {
    g.setColor(new Color(0, 0, 0, 200));
    g.fillRect(0, 0, getWidth(), getHeight());

    g.setColor(Color.GREEN);
    g.setFont(new Font("Arial", Font.BOLD, 70));
    g.drawString("VOCÊ VENCEU!", getWidth()/2 - 240, getHeight()/2);

    g.drawImage(winImg, 0, 0, getWidth(), getHeight(), this); // apenas UMA vez

   // Se quiser também mostrar o tempo final atual:
    Graphics2D g2 = (Graphics2D) g;
g2.setFont(new Font("Courier New", Font.BOLD, 28));

String texto = "Seu tempo foi de : " + tempoFormatado;

// sombra escura
g2.setColor(Color.BLACK);
g2.drawString(texto, 53, 203);

// texto principal em vermelho
g2.setColor(new Color(255, 64, 64));
g2.drawString(texto, 50, 200);

// brilho branco por cima
g2.setColor(new Color(255, 255, 255, 100));
g2.drawString(texto, 51, 199);

///////////////////////////////////////////////////////////////////////////////////////////////////////////////
}

   // --- Tela de Finalização ---
if (gameOver) {
    // fundo preto semi-transparente
 
    g.setColor(new Color(0, 0, 0, 220));
    g.fillRect(0, 0, getWidth(), getHeight());
    g.drawImage(gameOverImage, 0, 0, getWidth(), getHeight(), this);

    // imagem "game over" se existir
    if (gameOverImage != null) {
        g.drawImage(gameOverImage, 0, 0, getWidth(), getHeight(), this);
    } else {
        g.setColor(Color.RED);
        g.setFont(new Font("Arial", Font.BOLD, 80));
        g.drawString("GAME OVER", getWidth()/2 - 230, getHeight()/2);
    }
    
     //g.setFont(new Font("Arial", Font.BOLD, 30));
   // g.setColor(Color.WHITE);
   // g.drawString("Seu tempo recorde foi de " + tempoFormatado, 50, 300);

    // Se quiser também mostrar o tempo final atual:
    Graphics2D g2 = (Graphics2D) g;
g2.setFont(new Font("Courier New", Font.BOLD, 28));

String texto = "Seu tempo foi de : " + tempoFormatado;

// sombra escura
g2.setColor(Color.BLACK);
g2.drawString(texto, 53, 203);

// texto principal em vermelho
g2.setColor(new Color(255, 64, 64));
g2.drawString(texto, 50, 200);

// brilho branco por cima
g2.setColor(new Color(255, 255, 255, 100));
g2.drawString(texto, 51, 199);

    // texto auxiliar
    //g.setFont(new Font("Arial", Font.BOLD, 30));
    //g.setColor(Color.WHITE);
    //g.drawString("Pressione ENTER para reiniciar", getWidth()/2 - 220, getHeight()/2 + 100);

}

// Atualiza o tempo apenas enquanto o jogador está jogando (não venceu e não perdeu)



// Desenha o tempo (sempre mostra o valor atual ou final congelado)
g.setColor(Color.WHITE);
g.setFont(new Font("Arial", Font.BOLD, 24));
g.drawString("Tempo: " + tempoFormatado, 30, 40);



}



    private void desenharAndarTerreo(Graphics g) {
              g.drawImage(fundoTerceiro, -cameraX,400, this); 
      g.drawImage(fundoTerceiro, -cameraX, 0, 3000, getHeight(), this);
       g.setColor(new Color(180, 180, 180, 0));
       
       g.drawImage(chaoAzul, chaoAzulX - cameraX, chaoAzulY, this);
        g.fillRect(-cameraX,CHAO,2000,getHeight()-CHAO);
       g.drawImage(chaoCorredor, -cameraX, CHAO,3000, getHeight()-CHAO, this);
       
       

        if (!animandoPortaElevador) g.drawImage(elevadorImg, elevadorX - cameraX, CHAO - elevadorAlt, elevadorLarg, elevadorAlt, this);
        g.setColor(Color.BLACK);
        g.drawString("Térreo - pressione W/S para usar o elevador", elevadorX - cameraX - 40, CHAO - elevadorString);

        Image spriteBreno = brenoOlhandoDireita ? brenoDireita : brenoEsquerda;
        g.drawImage(spriteBreno, brenoX - cameraX, brenoY - 30, largBreno, altBreno, this);
        
            Graphics2D g2 = (Graphics2D) g;
RadialGradientPaint sombra = new RadialGradientPaint(
        new Point(getWidth()/2, getHeight()/2),
        getWidth(),
        new float[]{0f, 1f},
        new Color[]{new Color(0,0,0,0), new Color(0,0,0,160)}
);
g2.setPaint(sombra);
g2.fillRect(0, 0, getWidth(), getHeight());

    }
    
    

    private void desenharAndarPrimeiro(Graphics g) {
        g.drawImage(fundoTerceiro, -cameraX,400, this); 
        g.drawImage(fundoTerceiro, -cameraX, 0, 3000, getHeight(), this);
       g.setColor(new Color(180, 180, 180, 0));
       
       g.drawImage(chaoAzul, chaoAzulX - cameraX, chaoAzulY, this);
        g.fillRect(-cameraX,CHAO,2000,getHeight()-CHAO);
       g.drawImage(chaoCorredor, -cameraX, CHAO,3000, getHeight()-CHAO, this);
       
       
       

        if (!animandoPortaElevador) g.drawImage(elevadorImg, elevadorX - cameraX, CHAO - elevadorAlt, elevadorLarg, elevadorAlt, this);
        g.setColor(Color.BLACK);
        g.drawString("1º Andar - pressione W/S para usar o elevador", elevadorX - cameraX - 40, CHAO - elevadorString);
          g.drawImage(cadeirasCorredor, cadeirasX - cameraX, cadeirasY, 140, 70, this);
         g.drawImage(cadeirasCorredor, 1100 - cameraX, cadeirasY, 140, 70, this);
         g.drawImage(cadeirasCorredor, 1250 - cameraX, cadeirasY, 140, 70, this);
         g.drawImage(cadeirasCorredor, 1550 - cameraX, cadeirasY, 140, 70, this);
         g.drawImage(cadeirasCorredor, 1750 - cameraX, cadeirasY, 140, 70, this);
         g.drawImage(cadeirasCorredor, 1950 - cameraX, cadeirasY, 140, 70, this);
         g.drawImage(cadeirasCorredor, 2100 - cameraX, cadeirasY, 140, 70, this);
         g.drawImage(armarioImg, 2110 - cameraX, armarioY, 470, 320, this);
         g.drawImage(cadeirasCorredor, 2450 - cameraX, cadeirasY, 140, 70, this);
         g.drawImage(cadeirasCorredor, 2650 - cameraX, cadeirasY, 140, 70, this);
         
         
         
         
             Graphics2D g2 = (Graphics2D) g;
RadialGradientPaint sombra = new RadialGradientPaint(
        new Point(getWidth()/2, getHeight()/2),
        getWidth(),
        new float[]{0f, 1f},
        new Color[]{new Color(0,0,0,0), new Color(0,0,0,160)}
);
g2.setPaint(sombra);
g2.fillRect(0, 0, getWidth(), getHeight());


    }
    

    private void desenharAndarSegundo(Graphics g) {
              g.drawImage(fundoTerceiro, -cameraX,400, this); 
      g.drawImage(fundoTerceiro, -cameraX, 0, 3000, getHeight(), this);
       g.setColor(new Color(180, 180, 180, 0));
       
       g.drawImage(chaoAzul, chaoAzulX - cameraX, chaoAzulY, this);
        g.fillRect(-cameraX,CHAO,2000,getHeight()-CHAO);
       g.drawImage(chaoCorredor, -cameraX, CHAO,3000, getHeight()-CHAO, this);
       
       

        if (!animandoPortaElevador) g.drawImage(elevadorImg, elevadorX - cameraX, CHAO - elevadorAlt, elevadorLarg, elevadorAlt, this);
        g.setColor(Color.BLACK);
        g.drawString("2º Andar - pressione W/S para usar o elevador", elevadorX - cameraX - 40, CHAO - elevadorString);
        
         g.drawImage(cadeirasCorredor, cadeirasX - cameraX, cadeirasY, 140, 70, this);
         g.drawImage(cadeirasCorredor, 1100 - cameraX, cadeirasY, 140, 70, this);
         g.drawImage(cadeirasCorredor, 1250 - cameraX, cadeirasY, 140, 70, this);
         g.drawImage(cadeirasCorredor, 1550 - cameraX, cadeirasY, 140, 70, this);
         g.drawImage(cadeirasCorredor, 1750 - cameraX, cadeirasY, 140, 70, this);
         g.drawImage(cadeirasCorredor, 1950 - cameraX, cadeirasY, 140, 70, this);
         g.drawImage(cadeirasCorredor, 2100 - cameraX, cadeirasY, 140, 70, this);
         g.drawImage(armarioImg, 2110 - cameraX, armarioY, 470, 320, this);
         g.drawImage(cadeirasCorredor, 2450 - cameraX, cadeirasY, 140, 70, this);
         g.drawImage(cadeirasCorredor, 2650 - cameraX, cadeirasY, 140, 70, this);
         
         Graphics2D g2 = (Graphics2D) g;
RadialGradientPaint sombra = new RadialGradientPaint(
        new Point(getWidth()/2, getHeight()/2),
        getWidth(),
        new float[]{0f, 1f},
        new Color[]{new Color(0,0,0,0), new Color(0,0,0,160)}
);
g2.setPaint(sombra);
g2.fillRect(0, 0, getWidth(), getHeight());

    }

    private void desenharAndarTerceiro(Graphics g) {
  
      g.drawImage(fundoTerceiro, -cameraX,400, this); 
      g.drawImage(fundoTerceiro, -cameraX, 0, 3000, getHeight(), this);
       g.setColor(new Color(180, 180, 180, 0));
       
       g.drawImage(chaoAzul, chaoAzulX - cameraX, chaoAzulY, this);
        g.fillRect(-cameraX,CHAO,2000,getHeight()-CHAO);
       g.drawImage(chaoCorredor, -cameraX, CHAO,3000, getHeight()-CHAO, this);
       
       

        if (!animandoPortaElevador) g.drawImage(elevadorImg, elevadorX - cameraX, CHAO - elevadorAlt, elevadorLarg, elevadorAlt, this);
        g.setColor(Color.BLACK);
        g.drawString("3º Andar - pressione S para descer", elevadorX - cameraX - 40, CHAO - elevadorString);
        
        
      g.drawImage(cadeirasCorredor, cadeirasX - cameraX, cadeirasY, 140, 70, this);
         g.drawImage(cadeirasCorredor, 1100 - cameraX, cadeirasY, 140, 70, this);
         g.drawImage(cadeirasCorredor, 1250 - cameraX, cadeirasY, 140, 70, this);
         g.drawImage(cadeirasCorredor, 1550 - cameraX, cadeirasY, 140, 70, this);
         g.drawImage(cadeirasCorredor, 1750 - cameraX, cadeirasY, 140, 70, this);
         g.drawImage(cadeirasCorredor, 1950 - cameraX, cadeirasY, 140, 70, this);
         g.drawImage(cadeirasCorredor, 2100 - cameraX, cadeirasY, 140, 70, this);
         g.drawImage(armarioImg, 2110 - cameraX, armarioY, 470, 320, this);
         g.drawImage(cadeirasCorredor, 2450 - cameraX, cadeirasY, 140, 70, this);
         g.drawImage(cadeirasCorredor, 2650 - cameraX, cadeirasY, 140, 70, this);
         
             Graphics2D g2 = (Graphics2D) g;
RadialGradientPaint sombra = new RadialGradientPaint(
        new Point(getWidth()/2, getHeight()/2),
        getWidth(),
        new float[]{0f, 1f},
        new Color[]{new Color(0,0,0,0), new Color(0,0,0,160)}
);
g2.setPaint(sombra);
g2.fillRect(0, 0, getWidth(), getHeight());


    }

    private void desenharCaixaDialogo(Graphics2D g2) {
        int margem = 50;
        int largura = getWidth() - margem*2;
        int altura = alturaCaixa;
        int vx = margem;
        int vy = getHeight() - altura - 30;

        g2.setColor(new Color(0,0,0,200));
        g2.fillRoundRect(vx,vy,largura,altura,16,16);

        if (alturaCaixa >= ALTURA_CAIXA_MAX) {
            g2.setColor(Color.WHITE);
            g2.setFont(new Font("Arial", Font.PLAIN, 18));
            String textoVisivel = textoDialogo.substring(0, Math.min(letrasExibidas,textoDialogo.length()));
            g2.drawString("", vx + 20, vy + 30);
            g2.drawString(textoVisivel, vx + 100, vy + 30);
            g2.setColor(Color.LIGHT_GRAY);
            g2.drawString("Pressione ENTER para fechar", vx+20, vy+altura-12);
        }
        
        if (emDialogoMesa) {
    String opcao1 = (opcaoSelecionada == 0 ? "> Sim" : "  Sim");
    String opcao2 = (opcaoSelecionada == 1 ? "> Não" : "  Não");
    g2.drawString(opcao1, vx + 50, vy + 60);
    g2.drawString(opcao2, vx + 150, vy + 60);
}


    }
    
    private void desenharIconeInterruptor(Graphics g) {
    if (cenarioAtual == 2 && salaAtual == 0 && estaPertoInterruptor()) {
        int larguraIcone = 35;
        int alturaIcone = 30;
        int xIcone = interruptorX - cameraX - 5; // ajusta para centralizar
        int yIcone = interruptorY - alturaIcone - 10;

        g.drawImage(textBox, xIcone, yIcone, larguraIcone, alturaIcone, this);
    }
     if (cenarioAtual == 2 && salaAtual == 1 && estaPertoInterruptor()) {
        int larguraIcone = 35;
        int alturaIcone = 30;
        int xIcone = interruptorX2 - cameraX - 5; // ajusta para centralizar
        int yIcone = interruptorY - alturaIcone - 10;

        g.drawImage(textBox, xIcone, yIcone, larguraIcone, alturaIcone, this);
    }
      if (cenarioAtual == 2 && salaAtual == 2 && estaPertoInterruptor()) {
        int larguraIcone = 35;
        int alturaIcone = 30;
        int xIcone = interruptorX3 - cameraX - 5; // ajusta para centralizar
        int yIcone = interruptorY - alturaIcone - 10;

        g.drawImage(textBox, xIcone, yIcone, larguraIcone, alturaIcone, this);
    }
    
    
}
    private boolean estaPertoPortaSegundoAndar1() {
    // Exemplo: posição da primeira porta do segundo andar
    int xPorta = salasSegundo[0][0]; // usa a primeira porta do array
    return Math.abs((x + largPerso / 2) - (xPorta + 30)) < 40;
}


    
 private void desenharIconeInteracao(Graphics g) {
    if (cenarioAtual == 2 && salaAtual == 0 && estaPertoMesa()) {
        int larguraIcone = 35; 
        int alturaIcone = 30;
        int xIcone = mesaX - cameraX + 60; 
        int yIcone = mesaY - alturaIcone - 10;
        

        g.drawImage(textBox, xIcone, yIcone, larguraIcone, alturaIcone, this);
    }
}
 
 private void tentarAbrirSala3() {
    if (sala3TerceiroAndarTrancada && !pedindoCodigo) {
        pedindoCodigo = true;
        SwingUtilities.invokeLater(() -> {
            String tentativa = JOptionPane.showInputDialog(null, "Sala trancada!\nDigite o código (3 letras):");
            if (tentativa != null && tentativa.equalsIgnoreCase(codigoSala3)) {
                sala3TerceiroAndarTrancada = false;
                JOptionPane.showMessageDialog(null, "Código correto. A porta foi destrancada!");
            } else if (tentativa != null) {
                JOptionPane.showMessageDialog(null, "Código incorreto.");
            }
            pedindoCodigo = false;
        });
    }
}
private void reiniciarJogo() {
    hp = hpMax;
    x = 100;
    y = CHAO - altPerso;
    cenarioAtual = 0;
    salaAtual = -1;
    cameraX = 0;
    itensColetados[0] = false;  // chave
    itensColetados[1] = false;  // documento
    itensColetados[2] = false;  // chave
    itensColetados[3] = false; 
    itensColetados[4] = false;  // chave

    bossHP = 300;
    bossAtivo = false;
    gameOver = false;
    win = false;

    tempoInicial = System.currentTimeMillis();

    System.out.println("Jogo reiniciado!");
}
///////////////////////////////////////////////////////////////////////////////////////////////////////////////



    // --- CONTROLES ---
    @Override
public void keyPressed(KeyEvent e) {
    int tecla = e.getKeyCode();
 int code = e.getKeyCode();

    if (gameOver) {
        if (code == KeyEvent.VK_ENTER) {
            reiniciarJogo();
        }
        return;
    }
    
    switch (tecla) {
        case KeyEvent.VK_1:
            usarItem(0);
            break;
        case KeyEvent.VK_2:
            usarItem(1);
            break;
        case KeyEvent.VK_3:
            usarItem(2);
            break;
        case KeyEvent.VK_4:
            usarItem(3);
            break;
        case KeyEvent.VK_5:
            usarItem(4);
            break;
    }
    
     if (tecla == KeyEvent.VK_P) {
          bossHP = 0;
          win = true;// índice 1 = ataqueImg
      }  
    if (tecla == KeyEvent.VK_F && itensColetados[1]) { // índice 1 = ataqueImg
    atacando = true;
    System.out.println("Atacando! X=" + ataqueX + " Y=" + ataqueY);

    direcaoAtaque = olhandoDireita ? 1 : -1;
    ataqueX = x + (olhandoDireita ? largPerso : -larguraAtaque);
    ataqueY = y + altPerso / 2 - alturaAtaque / 2;
}

    
    if ((tecla == KeyEvent.VK_UP || tecla == KeyEvent.VK_W) && cenarioAtual == 2 && salaAtual == 0 && estaPertoInterruptor()) {
    costas = true;
    luzLigada = true; // jogador ligou a luz
    
    iniciarDialogo("Você ligou a luz da sala!");
}
    
    
     /* if (tecla == KeyEvent.VK_UP && cenarioAtual == 3 && salaAtual == 1 && estaPertoInterruptor()) {
    costas = true;
    // jogador ligou a luz
    luzLigadaSala2 = true;
    luzLigadaSala3 = true;
    iniciarDialogo("Você ligou a luz da sala!");
}*/
      if (e.getKeyCode() == KeyEvent.VK_H) {
    hp -= 10;
    if (hp < 0) hp = 0;
}
if (e.getKeyCode() == KeyEvent.VK_J) {
    hp += 10;
    if (hp > hpMax) hp = hpMax;
}

            if ((tecla == KeyEvent.VK_UP || tecla == KeyEvent.VK_W) && cenarioAtual == 2 && salaAtual == 2 && estaPertoInterruptor()) {
    costas = true;
    // jogador ligou a luz

    luzLigadaSala3 = true;
    iniciarDialogo("Você ligou a luz da sala!");
}

    // --- Interação com a mesa ---
    if (salaAtual == 0 && cenarioAtual == 2 && (tecla == KeyEvent.VK_UP || tecla == KeyEvent.VK_W) && estaPertoMesa()) {
        emDialogoMesa = true;
        emDialogo = true;
        opcaoSelecionada = 0; // começa em "Sim"
        textoDialogo = "Deseja iniciar a atividade escrita?";
        alturaCaixa = ALTURA_CAIXA_MAX; // mostra a caixa imediatamente
        animandoCaixa = false; // não precisa animar
        letrasExibidas = textoDialogo.length(); // já exibe todo o texto
        costas = true;
        return;
    }

    // --- Navegação nas opções do diálogo da mesa ---
    if (emDialogoMesa) {
        if (tecla == KeyEvent.VK_LEFT || tecla == KeyEvent.VK_RIGHT) {
            opcaoSelecionada = 1 - opcaoSelecionada; // alterna entre 0 e 1
        }
        if (tecla == KeyEvent.VK_ENTER) {
           if (opcaoSelecionada == 0) {
    textoDialogo = "Iniciando Teste Escrito...";
    mostrarQuestaoEnf = true; // ⬅ aqui ativamos a questão
} else {
    textoDialogo = "Volte assim que estiver pronto.";
}
letrasExibidas = textoDialogo.length();


            // Fecha o diálogo após 2 segundos
            new Timer(2000, ev -> {
                fecharDialogo();
                emDialogoMesa = false;
            }) {{
                setRepeats(false);
                start();
            }};
        }
        return; // não processa mais nada enquanto interage com a mesa
    }

    // --- Diálogo normal com ENTER ---
    if (emDialogo && tecla == KeyEvent.VK_ENTER) {
        fecharDialogo();
        return;
    } else
     if (emDialogo && (tecla == KeyEvent.VK_UP || tecla == KeyEvent.VK_W)) {
        fecharDialogo();
        return;
    }

    // --- Movimento normal ---
    if (emDialogo) return;

    if (tecla == KeyEvent.VK_LEFT ) {
        esquerda = true;
        olhandoDireita = false;
    }
    if (tecla == KeyEvent.VK_RIGHT) {
        direita = true;
        olhandoDireita = true;
    }
    
     if (tecla == KeyEvent.VK_A ) {
        esquerda = true;
        olhandoDireita = false;
    }
    if (tecla == KeyEvent.VK_D) {
        direita = true;
        olhandoDireita = true;
    }
    
    if ((tecla == KeyEvent.VK_UP || tecla == KeyEvent.VK_W)) {
        costas = true;
        velocidade = 0;
    } else {
        costas = false;
        velocidade = 7;
    }
    if (tecla == KeyEvent.VK_SPACE && !pulando) {
        velocidadeY = -15;
        pulando = true;
    }

    // --- Elevador ---
    if (((tecla == KeyEvent.VK_UP || tecla == KeyEvent.VK_W) && estaPertoElevador() && cenarioAtual < 3) ||
        ((tecla == KeyEvent.VK_S || tecla == KeyEvent.VK_DOWN) && estaPertoElevador() && cenarioAtual > 0 && salaAtual == -1)) {

        origemCenario = cenarioAtual;
        destinoCenario = (tecla == KeyEvent.VK_W || tecla == KeyEvent.VK_UP ) ? cenarioAtual + 1 : cenarioAtual - 1;
        iniciarTransicao();
        animandoPortaElevador = true;
        framePortaElevador = 0;
    }
    
   

    // --- Sair da sala ---
   

    // --- Verifica portas do andar ---
    int[][] salasAndar = switch(cenarioAtual) {
        case 1 -> salasPrimeiro;
        case 2 -> salasSegundo;
        case 3 -> salasTerceiro;
        default -> new int[0][0];
    };

    for (int i = 0; i < salasAndar.length; i++) {
        int xPorta = salasAndar[i][0];
        if (Math.abs((x + largPerso / 2) - (xPorta + 30)) < 40 && (tecla == KeyEvent.VK_UP || tecla == KeyEvent.VK_W) && salaAtual == -1) {
            animandoPorta = true;
            portaAtual = i;
            framePorta = 0;
        }
    }

    // --- Porta trancada do segundo andar (abrir com a chave) ---
if ((tecla == KeyEvent.VK_UP || tecla == KeyEvent.VK_W) && cenarioAtual == 3  && salaAtual == -1   && estaPertoPortaSegundoAndar1()) { // função que detecta proximidade da porta
       
    // Verifica se a chave está equipada
    if (itemSelecionado == 2 && itensColetados[2]) { // índice 2 = chave
        x = 500;
        iniciarDialogo("Você usou a chave para abrir a porta.");
       

        // Atualiza o estado da sala
        cenarioAtual = 3;
        salaAtual = 0; // entra na sala (ajuste se for outra posição)
    } else {
        iniciarDialogo("A porta está trancada. Você precisa equipar a chave.");
       
    }
}

////////////////////////////////////////////////////////

if ((tecla == KeyEvent.VK_UP || tecla == KeyEvent.VK_W) && cenarioAtual == 1  && salaAtual == -1 &&  x >950 && x < 1050) { // função que detecta proximidade da porta
       
    // Verifica se a chave está equipada
    if (itemSelecionado == 2 && itensColetados[2]) { // índice 2 = chave
        x = 500;
        iniciarDialogo("Você usou a chave para abrir a porta.");
       

        // Atualiza o estado da sala
        cenarioAtual = 1;
        salaAtual = 1; // entra na sala (ajuste se for outra posição)
    } else {
        iniciarDialogo("A porta está trancada. Você precisa equipar a chave.");
       
    }
}

////////////////////////////////////////////////////////

if ((tecla == KeyEvent.VK_UP || tecla == KeyEvent.VK_W) && cenarioAtual == 3  && salaAtual == -1 &&  x >1350 && x < 1450) { // função que detecta proximidade da porta
       
    // Verifica se a chave está equipada
    if (itemSelecionado == 2 && itensColetados[2]) { // índice 2 = chave
        iniciarDialogo("Você usou a chave para abrir a porta.");
       

        // Atualiza o estado da sala
        cenarioAtual = 3;
        salaAtual = 2; // entra na sala (ajuste se for outra posição)
    } else {
        iniciarDialogo("A porta está trancada. Você precisa equipar a chave.");
       
    }
}

    // --- Diálogo com Breno ---
    if ((tecla == KeyEvent.VK_UP || tecla == KeyEvent.VK_W) && cenarioAtual == 0 && estaPertoBreno()) {
        iniciarDialogo("Meu projeto virou um CAOS, preciso da sua ajuda! Utilize aquela chave para abrir as salas acima!");
    }
    
    // --- Fechar questão de enfermagem ---
if (mostrarQuestaoEnf && (tecla == KeyEvent.VK_E || tecla == KeyEvent.VK_ESCAPE)) {
    mostrarQuestaoEnf = false;
}

}


    @Override
    public void keyReleased(KeyEvent e) {
        int tecla = e.getKeyCode();
        if (tecla == KeyEvent.VK_LEFT) esquerda = false;
        if (tecla == KeyEvent.VK_RIGHT) direita = false;
        if (tecla == KeyEvent.VK_A) esquerda = false;
        if (tecla == KeyEvent.VK_D) direita = false;
    }

    @Override
    public void keyTyped(KeyEvent e) {}
}
