package sv.edu.catolica.pianogrupo05;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;

public class AcercaDeActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_acerca_de);
    }

    // Menú de opciones (⋮)
    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.main_menu, menu);
        return true;
    }

    // Acciones del menú
    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        int id = item.getItemId();

        if (id == R.id.menu_cambiar_piano) {
            mostrarSelectorPiano();
            return true;
        } else if (id == R.id.menu_salir) {
            salirDeAplicacion();
            return true;
        }

        return super.onOptionsItemSelected(item);
    }

    // tipos de piano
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

    //Salir
    private void salirDeAplicacion() {
        finishAffinity();
        System.exit(0);
    }
}
