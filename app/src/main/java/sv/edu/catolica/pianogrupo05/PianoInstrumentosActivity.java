package sv.edu.catolica.pianogrupo05;


import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.ImageButton;
import android.widget.Toast;

public class PianoInstrumentosActivity extends AppCompatActivity {

    private MediaPlayer mediaPlayer;
    private Toast currentToast;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_piano_instrumentos);

        // 🎵 Conectar botones
        ImageButton btnPiano = findViewById(R.id.btnPiano);
        ImageButton btnGuitarra = findViewById(R.id.btnGuitarra);
        ImageButton btnTrompeta = findViewById(R.id.btnTrompeta);
        ImageButton btnSaxofon = findViewById(R.id.btnSaxofon);
        ImageButton btnTambor = findViewById(R.id.btnTambor);
        ImageButton btnViolin = findViewById(R.id.btnViolin);
        ImageButton btnFlauta = findViewById(R.id.btnFlauta);

        // 🎶 Asignar sonidos desde /res/raw
        btnPiano.setOnClickListener(v -> reproducirSonido(R.raw.piano, "Piano"));
        btnGuitarra.setOnClickListener(v -> reproducirSonido(R.raw.guitarra, "Guitarra"));
        btnTrompeta.setOnClickListener(v -> reproducirSonido(R.raw.trompeta, "Trompeta"));
        btnSaxofon.setOnClickListener(v -> reproducirSonido(R.raw.saxofon, "Saxofón"));
        btnTambor.setOnClickListener(v -> reproducirSonido(R.raw.tambor, "Tambor"));
        btnViolin.setOnClickListener(v -> reproducirSonido(R.raw.violin, "Violín"));
        btnFlauta.setOnClickListener(v -> reproducirSonido(R.raw.flauta, "Flauta"));
    }

    private void reproducirSonido(int sonido, String nombre) {
        detenerSonido();
        if (currentToast != null) currentToast.cancel();
        currentToast = Toast.makeText(this, nombre, Toast.LENGTH_SHORT);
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

    // 📋 Menú
    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.main_menu, menu);
        return true;
    }

    // ⚙️ Acciones del menú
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
        final String[] opciones = {
                "Piano Tradicional",
                "Piano Infantil de la Selva",
                "Piano de Instrumentos Musicales"
        };

        new AlertDialog.Builder(this)
                .setTitle("Cambiar tipo de piano")
                .setItems(opciones, (dialog, which) -> {
                    switch (which) {
                        case 0:
                            startActivity(new Intent(this, MainActivity.class));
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