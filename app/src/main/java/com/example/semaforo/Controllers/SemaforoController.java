package com.example.semaforo.Controllers;

import android.widget.ImageView;

import com.example.semaforo.R;

public class SemaforoController implements Runnable {
    private ImageView redLight;
    private ImageView yellowLight;
    private ImageView greenLight;
    private boolean isRunning;
    private Thread thread;

    public SemaforoController(ImageView red, ImageView yellow, ImageView green) {
        this.redLight = red;
        this.yellowLight = yellow;
        this.greenLight = green;
        this.isRunning = false;
    }

    public void start() {
        isRunning = true;
        thread = new Thread(this);
        thread.start();
    }

    public void stop() {
        isRunning = false;
        if (thread != null) {
            thread.interrupt();
        }
    }

    //FASE 2: IMPLEMENTA LA SECUENCIA TEMPORAL CADA 5 SEGUNDOS
    @Override
    public void run() {
        while (isRunning) {
            try {
                // Rojo - 5 segundos
                turnOnRed();
                Thread.sleep(5000);

                // Amarillo - 2 segundos
                turnOnYellow();
                Thread.sleep(2000);

                // Verde - 5 segundos
                turnOnGreen();
                Thread.sleep(5000);

                // Amarillo de nuevo - 2 segundos
                turnOnYellow();
                Thread.sleep(2000);

            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }

    //FASE 4: LOGICA DE ENCENDIDO PARA IMPLEMENTACION EN FASE 2
    private void turnOnRed() {
        // Apagar todos primero
        turnOffAll();
        // Encender rojo
        if (redLight != null) {
            redLight.post(() -> redLight.setImageResource(R.drawable.circle_red));
        }
    }

    private void turnOnYellow() {
        // Apagar todos primero
        turnOffAll();
        // Encender amarillo
        if (yellowLight != null) {
            yellowLight.post(() -> yellowLight.setImageResource(R.drawable.circle_yellow));
        }
    }

    private void turnOnGreen() {
        // Apagar todos primero
        turnOffAll();
        // Encender verde
        if (greenLight != null) {
            greenLight.post(() -> greenLight.setImageResource(R.drawable.circle_green));
        }
    }

    //FASE 1: MANEJA EL APAGADO
    private void turnOffAll() {
        if (redLight != null) {
            redLight.post(() -> redLight.setImageResource(R.drawable.circle_gray));
        }
        if (yellowLight != null) {
            yellowLight.post(() -> yellowLight.setImageResource(R.drawable.circle_gray));
        }
        if (greenLight != null) {
            greenLight.post(() -> greenLight.setImageResource(R.drawable.circle_gray));
        }
    }
}
