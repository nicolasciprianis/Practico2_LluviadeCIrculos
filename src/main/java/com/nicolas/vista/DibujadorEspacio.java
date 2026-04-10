package com.nicolas.vista;


import com.nicolas.modelo.Circulo;
import com.nicolas.modelo.Espacio;
import java.awt.*;

public class DibujadorEspacio {

    private Espacio modelo;

    public DibujadorEspacio(Espacio modelo) {
        this.modelo = modelo;
    }

    public void dibujar(Graphics g) {
        for (Circulo c : modelo.getCirculos()) {
            dibujarCirculo(g, c);
        }
    }

    private void dibujarCirculo(Graphics g, Circulo c) {
        int x     = c.getX();
        int y     = c.getY();
        int radio = c.getRadio();
        Color color = c.getColor();

        g.setColor(color);
        g.fillOval(x - radio, y - radio, radio * 2, radio * 2);

        g.setColor(color.darker());
        g.drawOval(x - radio, y - radio, radio * 2, radio * 2);

        if (c.getCategoria() == Circulo.Categoria.PEQUENO) {
            g.setColor(Color.YELLOW);
            g.drawOval(x - radio, y - radio, radio * 2, radio * 2);
        }
    }
}