package menumostra;

import java.awt.Image;
import java.awt.Rectangle;
import java.awt.Graphics;

public class Item {
    private int x, y;
    private int largura, altura;
    private Image imagem;
    private boolean coletado = false;

    public Item(int x, int y, int largura, int altura, Image imagem) {
        this.x = x;
        this.y = y;
        this.largura = largura;
        this.altura = altura;
        this.imagem = imagem;
    }

    public void desenhar(Graphics g, int cameraX) {
        if (!coletado) {
            g.drawImage(imagem, x - cameraX, y, largura, altura, null);
        }
    }

    public Rectangle getBounds() {
        return new Rectangle(x, y, largura, altura);
    }

    public boolean isColetado() {
        return coletado;
    }

    public void setColetado(boolean coletado) {
        this.coletado = coletado;
    }
}
