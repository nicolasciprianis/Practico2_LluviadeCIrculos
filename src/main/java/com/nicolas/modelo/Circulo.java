package com.nicolas.modelo;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.awt.*;
import java.beans.PropertyChangeListener;
import java.beans.PropertyChangeSupport;
import java.util.Random;

public class Circulo implements Runnable {

    private static final Logger logger = LogManager.getLogger(Circulo.class);

    public static final int ANCHO_PANEL = 800;
    public static final int ALTO_PANEL  = 600;

    public enum Categoria { PEQUENO, NORMAL }

    private int x;
    private int y;
    private int radio;
    private Color color;
    private int velocidad;
    private boolean activo;
    private Categoria categoria;

    private PropertyChangeSupport observado;

    public Circulo() {
        Random rand = new Random();
        categoria = rand.nextBoolean() ? Categoria.PEQUENO : Categoria.NORMAL;
        radio     = (categoria == Categoria.PEQUENO) ? rand.nextInt(8) + 8 : rand.nextInt(16) + 22;
        x         = rand.nextInt(ANCHO_PANEL - 2 * radio) + radio;
        y         = -radio;
        velocidad = rand.nextInt(4) + 2;
        color     = new Color(rand.nextInt(200) + 55, rand.nextInt(200) + 55, rand.nextInt(200) + 55);
        activo    = true;
        observado = new PropertyChangeSupport(this);
        logger.info("Circulo creado - categoria={} radio={} velocidad={} x={}", categoria, radio, velocidad, x);
    }

    public void addObserver(PropertyChangeListener listener) {
        observado.addPropertyChangeListener(listener);
    }

    @Override
    public void run() {
        logger.debug("Circulo iniciando movimiento en thread={}", Thread.currentThread().getName());
        while (activo && y <= ALTO_PANEL + radio) {
            y += velocidad;
            observado.firePropertyChange("MOVER", null, this);
            try {
                Thread.sleep(16);
            } catch (InterruptedException e) {
                return;
            }
        }
        if (activo) {
            activo = false;
            logger.info("Circulo salio de pantalla - categoria={} x={}", categoria, x);
            observado.firePropertyChange("SALIO", null, this);
        }
    }

    public synchronized boolean eliminar() {
        if (!activo) return false;
        activo = false;
        logger.info("Circulo eliminado por click - categoria={} puntos={}", categoria, getPuntos());
        observado.firePropertyChange("ELIMINADO", null, this);
        return true;
    }

    public boolean contiene(int px, int py) {
        int dx = px - x;
        int dy = py - y;
        return dx * dx + dy * dy <= radio * radio;
    }

    public int getPuntos() {
        return (categoria == Categoria.PEQUENO) ? 2 : 1;
    }

    public boolean isActivo(){
        return activo; }
    public int getX(){
        return x; }
    public int getY(){
        return y; }
    public int getRadio(){
        return radio; }
    public Color getColor(){
        return color; }
    public Categoria getCategoria(){
        return categoria; }
}

