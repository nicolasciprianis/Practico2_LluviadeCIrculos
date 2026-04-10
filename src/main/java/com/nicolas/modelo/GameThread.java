package com.nicolas.modelo;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class GameThread extends Thread {

    private static final Logger logger = LogManager.getLogger(GameThread.class);

    private Espacio espacio;
    private int total;

    public GameThread(Espacio espacio, int total) {
        this.espacio = espacio;
        this.total   = total;
    }

    @Override
    public void run() {
        logger.info("Juego iniciado - se crearan {} circulos", total);
        for (int i = 0; i < total; i++) {
            Circulo c = new Circulo();
            espacio.agregarCirculo(c);

            Thread t = new Thread(c);
            t.start();
            logger.debug("Thread iniciado para circulo {}/{}", i + 1, total);

            try {
                Thread.sleep(900);
            } catch (InterruptedException e) {
                return;
            }
        }
        logger.info("GameThread finalizo - todos los circulos fueron lanzados");
    }
}
