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

public class PianoAnimalesActivity extends AppCompatActivity {

    private MediaPlayer mediaPlayer;
    private Toast currentToast;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_piano_animales);

        // 🎵 Conectar los botones
        ImageButton btnCabra = findViewById(R.id.btnCabra);
        ImageButton btnCotorra = findViewById(R.id.btnCotorra);
        ImageButton btnElefante = findViewById(R.id.btnElefante);
        ImageButton btnGato = findViewById(R.id.btnGato);
        ImageButton btnLeon = findViewById(R.id.btnLeon);
        ImageButton btnPavo = findViewById(R.id.btnPavo);
        ImageButton btnPerro = findViewById(R.id.btnPerro);

        // 🔊 Asignar sonidos (usa los nombres de tus archivos en /res/raw)
        btnCabra.setOnClickListener(v -> reproducirSonido(R.raw.cabra, "Cabra"));
        btnCotorra.setOnClickListener(v -> reproducirSonido(R.raw.cotorra, "Cotorra"));
        btnElefante.setOnClickListener(v -> reproducirSonido(R.raw.elefante, "Elefante"));
        btnGato.setOnClickListener(v -> reproducirSonido(R.raw.gato, "Gato"));
        btnLeon.setOnClickListener(v -> reproducirSonido(R.raw.leon, "León"));
        btnPavo.setOnClickListener(v -> reproducirSonido(R.raw.pavo, "Pavo"));
        btnPerro.setOnClickListener(v -> reproducirSonido(R.raw.perro, "Perro"));
    }

    // 🎶 Reproducir sonido del animal
    private void reproducirSonido(int sonidoResId, String nombreAnimal) {
        detenerSonido();

        if (currentToast != null) currentToast.cancel();
        currentToast = Toast.makeText(this, nombreAnimal, Toast.LENGTH_SHORT);
        currentToast.show();

        mediaPlayer = MediaPlayer.create(this, sonidoResId);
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

    // 📋 Menú de opciones (⋮)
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

    // 🎹 Cambiar tipo de piano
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
