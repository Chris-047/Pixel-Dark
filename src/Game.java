import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Game extends JPanel implements ActionListener, KeyListener {

    private Timer timer;
    private int x = 100, y = 400; // posição inicial do personagem
    private int velocidade = 5;
    private int altPerso = 80, largPerso = 80;

    private boolean esquerda, direita, pulando, costas;
    private int velocidadeY = 0;
    private final int GRAVIDADE = 1;
    private final int CHAO = 500; // altura do chão
    private final int LIMITE_ESQUERDO = 0;

    private int cameraX = 0; // deslocamento da câmera

    // --- SPRITES DO PERSONAGEM ---
    private Image paradoDireita;
    private Image paradoEsquerda;
    private Image[] andandoDireita;
    private Image[] andandoEsquerda;
    private Image deCostas;

    // --- SPRITES PORTA ---
    private Image[] portaFrames;

    private int frame = 0;           // quadro atual da animação do personagem
    private int contadorFrames = 0;  // controla tempo de troca do personagem
    private boolean olhandoDireita = true;

    private int portaFrame = 0;      // quadro atual da porta
    private boolean portaAberta = false;

    // --- TRANSIÇÃO DE CENÁRIO ---
    private boolean emTransicao = false;
    private int transicaoX = 0;
    private int proximoCenario = 0; // 0 = cenário atual, 1 = próximo
    private int velocidadeTransicao = 20;

    public Game() {
        setFocusable(true);
        addKeyListener(this);

        // Carregar sprites do personagem
        paradoDireita = new ImageIcon(getClass().getResource("/imagem_image/pixil-frame-0 (1).png")).getImage();
        paradoEsquerda = new ImageIcon(getClass().getResource("/imagem_image/pixil-frame-0e (1).png")).getImage();
        deCostas = new ImageIcon(getClass().getResource("/imagem_image/pixil-frame-0 costas.png")).getImage();

        andandoDireita = new Image[3];
        andandoDireita[0] = new ImageIcon(getClass().getResource("/imagem_image/pixil-frame-0 (1).png")).getImage();
        andandoDireita[1] = new ImageIcon(getClass().getResource("/imagem_image/pixil-frame-0 (2).png")).getImage();
        andandoDireita[2] = new ImageIcon(getClass().getResource("/imagem_image/pixil-frame-0 (3).png")).getImage();

        andandoEsquerda = new Image[3];
        andandoEsquerda[0] = new ImageIcon(getClass().getResource("/imagem_image/pixil-frame-0e (1).png")).getImage();
        andandoEsquerda[1] = new ImageIcon(getClass().getResource("/imagem_image/pixil-frame-0e (2).png")).getImage();
        andandoEsquerda[2] = new ImageIcon(getClass().getResource("/imagem_image/pixil-frame-0e (3).png")).getImage();

        // Carregar frames da porta
        portaFrames = new Image[3];
        portaFrames[0] = new ImageIcon(getClass().getResource("/imagem_image/porta.png")).getImage();
        portaFrames[1] = new ImageIcon(getClass().getResource("/imagem_image/porta2.png")).getImage();
        portaFrames[2] = new ImageIcon(getClass().getResource("/imagem_image/porta3.png")).getImage();

        startGame();
    }

    public void startGame() {
        timer = new Timer(16, this); // ~60 FPS
        timer.start();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        atualizar();
        repaint();
    }

    private void atualizar() {
        // movimento horizontal
        if (esquerda) { x -= velocidade; olhandoDireita = false; }
        if (direita) { x += velocidade; olhandoDireita = true; }

        if (x < LIMITE_ESQUERDO) x = LIMITE_ESQUERDO;

        // gravidade
        y += velocidadeY;
        if (y + altPerso >= CHAO) {
            y = CHAO - altPerso;
            velocidadeY = 0;
            pulando = false;
        } else {
            velocidadeY += GRAVIDADE;
        }

        // centralizar a câmera
        cameraX = x - getWidth()/2 + largPerso/2;
        if (cameraX < 0) cameraX = 0;

        // animação do personagem
        if (direita || esquerda) {
            contadorFrames++;
            if (contadorFrames >= 8) { 
                frame = (frame + 1) % andandoDireita.length;
                contadorFrames = 0;
            }
        } else frame = 0;

        // verificar portas
        portaAberta = false;
        if (costas) {
            if (x + largPerso > 300 && x < 350 && y + altPerso > CHAO - 100) portaAberta = true;
            else if (x + largPerso > 800 && x < 850 && y + altPerso > CHAO - 100) portaAberta = true;
            else if (x + largPerso > 1300 && x < 1350 && y + altPerso > CHAO - 100) portaAberta = true;
        }

        // animação da porta
        if (portaAberta) {
            portaFrame++;
            if (portaFrame >= portaFrames.length) portaFrame = portaFrames.length - 1;
        } else portaFrame = 0;

        // iniciar transição
        if (portaAberta && !emTransicao) {
            emTransicao = true;
            transicaoX = 0;
        }

        // atualizar transição
        if (emTransicao) {
            transicaoX += velocidadeTransicao; // da esquerda para direita
            if (transicaoX >= getWidth()) {
                emTransicao = false;
                proximoCenario = 1;
                x = 100;
                y = CHAO - altPerso;
                transicaoX = 0;
            }
        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        // fundo do cenário atual
        g.setColor(new Color(135,206,235));
        g.fillRect(0,0,getWidth(),getHeight());
        g.setColor(new Color(34,139,34));
        g.fillRect(-cameraX, CHAO, 3000, getHeight()-CHAO);

        // portas
        g.drawImage(portaFrames[portaFrame], 300 - cameraX, CHAO-100, 50,100,this);
        g.drawImage(portaFrames[portaFrame], 800 - cameraX, CHAO-100, 50,100,this);
        g.drawImage(portaFrames[portaFrame], 1300 - cameraX, CHAO-100, 50,100,this);

        // nuvens
        g.setColor(Color.WHITE);
        g.fillOval(500 - cameraX, 100, 100, 50);
        g.fillOval(900 - cameraX, 80, 120, 60);

        // personagem
        Image sprite;
        if (costas) { sprite = deCostas; velocidade = 0; direita = esquerda = false; }
        else if (direita) { sprite = andandoDireita[frame]; velocidade = 5; }
        else if (esquerda) { sprite = andandoEsquerda[frame]; velocidade = 5; }
        else { sprite = olhandoDireita ? paradoDireita : paradoEsquerda; velocidade = 5; }

        g.drawImage(sprite, x - cameraX, y, largPerso, altPerso, this);

        // desenhar próximo cenário apenas após transição
        if (proximoCenario == 1 && !emTransicao) {
            g.setColor(new Color(50,50,50));
            g.fillRect(0,0,getWidth(),getHeight());
            // elementos do próximo cenário aqui
        }

        // desenhar a tela preta em transição (da esquerda para direita)
        if (emTransicao) {
            g.setColor(Color.BLACK);
            g.fillRect(0, 0, transicaoX, getHeight());
        }
    }

    @Override
    public void keyPressed(KeyEvent e) {
        int tecla = e.getKeyCode();
        if (tecla == KeyEvent.VK_UP) costas = true;
        if (tecla == KeyEvent.VK_LEFT) esquerda = true;
        if (tecla == KeyEvent.VK_RIGHT) direita = true;
        if (tecla == KeyEvent.VK_SPACE && !pulando) {
            velocidadeY = -15;
            pulando = true;
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {
        int tecla = e.getKeyCode();
        if (tecla == KeyEvent.VK_LEFT) esquerda = false;
        if (tecla == KeyEvent.VK_RIGHT) direita = false;
        if (tecla == KeyEvent.VK_UP) costas = false;
    }

    @Override
    public void keyTyped(KeyEvent e) {}
}
