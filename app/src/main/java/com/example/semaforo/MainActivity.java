package com.example.semaforo;

import android.os.Bundle;
import android.widget.ImageView;
import androidx.appcompat.app.AppCompatActivity;

import com.example.semaforo.Controllers.SemaforoController;

//FASE 3: SE CREAN DOS RECURSOS SEMAFORO 1 Y SEMAFORO 2
public class MainActivity extends AppCompatActivity {
    private SemaforoController semaforo1;
    private SemaforoController semaforo2;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Inicializar semáforo 1
        ImageView red1 = findViewById(R.id.ivRed1);
        ImageView yellow1 = findViewById(R.id.ivYellow1);
        ImageView green1 = findViewById(R.id.ivGreen1);
        semaforo1 = new SemaforoController(red1, yellow1, green1);

        // Inicializar semáforo 2
        ImageView red2 = findViewById(R.id.ivRed2);
        ImageView yellow2 = findViewById(R.id.ivYellow2);
        ImageView green2 = findViewById(R.id.ivGreen2);
        semaforo2 = new SemaforoController(red2, yellow2, green2);

        //fASE 5: INCIO DE SEMAFOROS SIMULTANEAMENTE
        semaforo1.start();
        semaforo2.start();
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        // Detener los hilos cuando se destruye la actividad
        if (semaforo1 != null) {
            semaforo1.stop();
        }
        if (semaforo2 != null) {
            semaforo2.stop();
        }
    }
}