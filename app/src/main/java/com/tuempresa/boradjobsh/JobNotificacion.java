package com.tuempresa.boradjobsh;

import android.app.job.JobParameters;
import android.app.job.JobService;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.widget.TextView;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class JobNotificacion extends JobService {
    private ExecutorService executorService;

    @Override
    public boolean onStartJob(final JobParameters params) {
        // Creamos un ExecutorService con un solo hilo
        executorService = Executors.newSingleThreadExecutor();

        executorService.execute(new Runnable() {
            @Override
            public void run() {
                try {
                    Thread.sleep(3000);
                } catch (InterruptedException e) {
                    Log.e("JobNotificacion", "Hilo interrumpido, hubo error", e);
                }

                // Volvemos al hilo principal para actualizar UI
                Handler handler = new Handler(Looper.getMainLooper());
                handler.post(new Runnable() {
                    @Override
                    public void run() {
                        // Actualiza el TextView en lugar de Toast
                        TextView textView = MainActivity.textOutput;
                        if (textView != null) {
                            textView.append("\nJobNotificacion ejecutado !");
                        }
                    }
                });

                jobFinished(params, false);
            }
        });

        return true; // ahora sí porque es asíncrono
    }

    @Override
    public boolean onStopJob(JobParameters jobParameters) {
        if (executorService != null) {
            executorService.shutdownNow();
        }
        return false;
    }
}

