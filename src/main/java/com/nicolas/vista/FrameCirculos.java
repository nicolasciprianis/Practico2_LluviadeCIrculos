package com.nicolas.vista;

import com.nicolas.modelo.Espacio;
import com.nicolas.modelo.GameThread;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class FrameCirculos extends JFrame {

    private static final Logger logger = LogManager.getLogger(FrameCirculos.class);
    private static final int TOTAL_CIRCULOS = 20;

    private Espacio modelo;
    private PanelCirculos panel;

    public FrameCirculos() {
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setTitle("Atrapa los Circulos");
        setResizable(false);

        logger.info("Inicializando ventana del juego");

        modelo = new Espacio(TOTAL_CIRCULOS);
        panel  = new PanelCirculos(modelo);
        modelo.addObserver(panel);

        panel.addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                logger.debug("Click del usuario en x={} y={}", e.getX(), e.getY());
                modelo.procesarClick(e.getX(), e.getY());
            }
        });

        getContentPane().setLayout(new BorderLayout());
        getContentPane().add(panel, BorderLayout.CENTER);

        setVisible(true);
        pack();

        logger.info("Ventana lista - lanzando GameThread");
        new GameThread(modelo, TOTAL_CIRCULOS).start();
    }
}