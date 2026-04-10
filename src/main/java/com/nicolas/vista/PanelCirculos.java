package com.nicolas.vista;


import com.nicolas.modelo.Circulo;
import com.nicolas.modelo.Espacio;

import javax.swing.*;
import java.awt.*;
import java.beans.PropertyChangeEvent;
import java.beans.PropertyChangeListener;

public class PanelCirculos extends JPanel implements PropertyChangeListener {

    private Espacio modelo;
    private int puntajeFinal;
    private boolean terminado;

    public PanelCirculos(Espacio modelo) {
        this.modelo       = modelo;
        this.puntajeFinal = 0;
        this.terminado    = false;
        setBackground(Color.BLACK);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        if (terminado) {
            dibujarPantallaFinal(g);
            return;
        }

        DibujadorEspacio dibujador = new DibujadorEspacio(modelo);
        dibujador.dibujar(g);

        dibujarPuntos(g);
    }

    @Override
    public Dimension getPreferredSize() {
        return new Dimension(Circulo.ANCHO_PANEL, Circulo.ALTO_PANEL);
    }

    @Override
    public void propertyChange(PropertyChangeEvent evt) {
        String propiedad = evt.getPropertyName();

        if (propiedad.equals("FIN")) {
            puntajeFinal = (int) evt.getNewValue();
            terminado    = true;
        }

        SwingUtilities.invokeLater(this::repaint);
    }

    private void dibujarPuntos(Graphics g) {
        g.setFont(new Font("SansSerif", Font.BOLD, 18));
        g.setColor(Color.WHITE);
        g.drawString("Puntos: " + modelo.getPuntos(), 10, 25);
    }

    private void dibujarPantallaFinal(Graphics g) {
        int w = getWidth();
        int h = getHeight();

        g.setFont(new Font("SansSerif", Font.BOLD, 38));
        g.setColor(Color.YELLOW);
        String titulo = "Juego Terminado";
        g.drawString(titulo, (w - g.getFontMetrics().stringWidth(titulo)) / 2, h / 2 - 20);

        g.setFont(new Font("SansSerif", Font.BOLD, 26));
        g.setColor(Color.WHITE);
        String score = "Puntuacion: " + puntajeFinal;
        g.drawString(score, (w - g.getFontMetrics().stringWidth(score)) / 2, h / 2 + 20);
    }
}