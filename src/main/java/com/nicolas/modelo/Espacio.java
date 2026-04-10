package com.nicolas.modelo;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.beans.PropertyChangeEvent;
import java.beans.PropertyChangeListener;
import java.beans.PropertyChangeSupport;
import java.util.concurrent.CopyOnWriteArrayList;

public class Espacio implements PropertyChangeListener {

    private static final Logger logger = LogManager.getLogger(Espacio.class);

    private CopyOnWriteArrayList<Circulo> circulos;
    private int puntos;
    private int procesados;
    private int total;

    private PropertyChangeSupport observado;

    public Espacio(int total) {
        this.total      = total;
        this.puntos     = 0;
        this.procesados = 0;
        circulos  = new CopyOnWriteArrayList<>();
        observado = new PropertyChangeSupport(this);
        logger.info("Espacio creado - total de circulos={}", total);
    }

    public void addObserver(PropertyChangeListener listener) {
        observado.addPropertyChangeListener(listener);
    }

    public void agregarCirculo(Circulo c) {
        c.addObserver(this);
        circulos.add(c);
        logger.debug("Circulo agregado al espacio - activos={}", circulos.size());
    }

    public void procesarClick(int mx, int my) {
        for (Circulo c : circulos) {
            if (c.contiene(mx, my) && c.eliminar()) {
                puntos += c.getPuntos();
                logger.info("Click acertado - puntos ganados={} total puntos={}", c.getPuntos(), puntos);
                break;
            }
        }
    }

    @Override
    public void propertyChange(PropertyChangeEvent evt) {
        String propiedad = evt.getPropertyName();

        if (propiedad.equals("ELIMINADO") || propiedad.equals("SALIO")) {
            Circulo c = (Circulo) evt.getNewValue();
            circulos.remove(c);
            procesados++;
            logger.debug("Circulo procesado - procesados={}/{}", procesados, total);
            if (procesados >= total) {
                logger.info("Juego terminado - puntuacion final={}", puntos);
                observado.firePropertyChange("FIN", null, puntos);
            } else {
                observado.firePropertyChange("CAMBIO", null, this);
            }
        }

        if (propiedad.equals("MOVER")) {
            observado.firePropertyChange("CAMBIO", null, this);
        }
    }

    public CopyOnWriteArrayList<Circulo> getCirculos() { return circulos; }
    public int getPuntos()                             { return puntos; }
    public int getTotal()                              { return total; }
}