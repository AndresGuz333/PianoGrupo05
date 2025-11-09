package sv.edu.catolica.pianogrupo05;


import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.Button;
import android.widget.Toast;

public class PianoInfantilActivity extends AppCompatActivity {

    private MediaPlayer mediaPlayer;
    private Toast currentToast;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Button btnDo = findViewById(R.id.btnDo);
        Button btnRe = findViewById(R.id.btnRe);
        Button btnMi = findViewById(R.id.btnMi);
        Button btnFa = findViewById(R.id.btnFa);
        Button btnSol = findViewById(R.id.btnSol);
        Button btnLa = findViewById(R.id.btnLa);
        Button btnSi = findViewById(R.id.btnSi);

        btnDo.setOnClickListener(v -> reproducirSonido(R.raw.do_, "Do"));
        btnRe.setOnClickListener(v -> reproducirSonido(R.raw.re, "Re"));
        btnMi.setOnClickListener(v -> reproducirSonido(R.raw.mi, "Mi"));
        btnFa.setOnClickListener(v -> reproducirSonido(R.raw.fa, "Fa"));
        btnSol.setOnClickListener(v -> reproducirSonido(R.raw.sol, "Sol"));
        btnLa.setOnClickListener(v -> reproducirSonido(R.raw.la, "La"));
        btnSi.setOnClickListener(v -> reproducirSonido(R.raw.si, "Si"));
    }

    private void reproducirSonido(int sonido, String nombre) {
        detenerSonido();

        if (currentToast != null) currentToast.cancel();
        currentToast = Toast.makeText(this, "Nota: " + nombre, Toast.LENGTH_SHORT);
        currentToast.show();

        mediaPlayer = MediaPlayer.create(this, sonido);
        if (mediaPlayer != null) {
            mediaPlayer.start();
            mediaPlayer.setOnCompletionListener(mp -> detenerSonido());
        }
    }

    private void detenerSonido() {
        if (mediaPlayer != null) {
            try {
                if (mediaPlayer.isPlaying()) mediaPlayer.stop();
            } catch (IllegalStateException e) {
                e.printStackTrace();
            }
            mediaPlayer.release();
            mediaPlayer = null;
        }
    }

    @Override
    protected void onPause() {
        super.onPause();
        detenerSonido();
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        detenerSonido();
    }

    // 🔹 Menú superior (3 puntos)
    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.main_menu, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        int id = item.getItemId();

        if (id == R.id.menu_cambiar_piano) {
            mostrarSelectorPiano();
            return true;
        } else if (id == R.id.menu_acerca) {
            startActivity(new Intent(this, AcercaDeActivity.class));
            return true;
        } else if (id == R.id.menu_salir) {
            salirDeAplicacion();
            return true;
        }

        return super.onOptionsItemSelected(item);
    }

    private void mostrarSelectorPiano() {
        final String[] opciones = {"Piano Tradicional", "Piano Infantil de la Selva", "Piano de Instrumentos Musicales"};
        new AlertDialog.Builder(this)
                .setTitle("Cambiar tipo de piano")
                .setItems(opciones, (dialog, which) -> {
                    switch (which) {
                        case 0:
                            startActivity(new Intent(this, PianoInfantilActivity.class));
                            break;
                        case 1:
                            startActivity(new Intent(this, PianoAnimalesActivity.class));
                            break;
                        case 2:
                            startActivity(new Intent(this, PianoInstrumentosActivity.class));
                            break;
                    }
                })
                .setNegativeButton("Cancelar", null)
                .show();
    }

    private void salirDeAplicacion() {
        detenerSonido();
        finishAffinity();
        System.exit(0);
    }
}
