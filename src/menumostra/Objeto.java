package menumostra;

import java.awt.*;

public class Objeto {
    private int x, y, largura, altura;
    private Image imagem;
    private String mensagem;

    public Objeto(int x, int y, int largura, int altura, Image imagem, String mensagem) {
        this.x = x;
        this.y = y;
        this.largura = largura;
        this.altura = altura;
        this.imagem = imagem;
        this.mensagem = mensagem;
    }

    public void desenhar(Graphics g, int cameraX) {
        g.drawImage(imagem, x - cameraX, y, largura, altura, null);
    }

    public Rectangle getBounds() {
        return new Rectangle(x, y, largura, altura);
    }

    public String getMensagem() {
        return mensagem;
    }
}
