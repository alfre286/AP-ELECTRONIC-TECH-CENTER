
package com.apelectronic.techcenter;

import android.app.*;
import android.os.Bundle;
import android.content.*;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.net.Uri;
import android.view.*;
import android.widget.*;
import java.util.*;

public class MainActivity extends Activity {

    private LinearLayout panel;
    private EditText search;
    private DB db;
    private String libraryUri = "";

    private final String[][] equipment = {
        {"EcoFlow", "DELTA 2"},
        {"EcoFlow", "DELTA 2 Max"},
        {"EcoFlow", "DELTA Pro"},
        {"EcoFlow", "DELTA 3"},
        {"BLUETTI", "AC200"},
        {"BLUETTI", "AC300"},
        {"Anker SOLIX", "F2000"},
        {"Jackery", "Explorer"},
        {"Growatt", "Inverter Hybrid"},
        {"Deye", "Inverter Hybrid"},
        {"Victron", "MPPT"},
        {"EPEVER", "Tracer MPPT"},
        {"SRNE", "Solar Controller"},
        {"Pylontech", "Battery"},
        {"JBD", "BMS"}
    };

    @Override
    public void onCreate(Bundle state) {
        super.onCreate(state);
        db = new DB(this);
        libraryUri = getPreferences(0).getString("library", "");
        createScreen();
    }

    private void createScreen() {
        ScrollView scroll = new ScrollView(this);
        panel = new LinearLayout(this);
        panel.setOrientation(LinearLayout.VERTICAL);
        panel.setPadding(28, 28, 28, 28);
        panel.setBackgroundColor(0xFF101923);
        scroll.addView(panel);
        setContentView(scroll);

        TextView logo = new TextView(this);
        logo.setText("AP-ELECTRONIC\nTECH CENTER");
        logo.setTextSize(27);
        logo.setTextColor(0xFF38A9F5);
        logo.setGravity(Gravity.CENTER);
        logo.setPadding(8, 20, 8, 8);
        panel.addView(logo);

        TextView subtitle = new TextView(this);
        subtitle.setText("CENTRO PROFESIONAL DE DOCUMENTACIÓN Y REPARACIÓN");
        subtitle.setTextColor(0xFFCFD8E3);
        subtitle.setGravity(Gravity.CENTER);
        subtitle.setTextSize(11);
        panel.addView(subtitle);

        addButton("CATÁLOGO TÉCNICO", v -> 
private void showCatalog() {
    panel.removeAllViews();
    addTitle("FABRICANTES");

    Set<String> brands = new LinkedHashSet<>();

    for (String[] item : equipment) {
        brands.add(item[0]);
    }

    for (String brand : brands) {
        addButton("▸ " + brand, v -> showBrandModels(brand));
    }

    addButton("VOLVER AL INICIO", v -> createScreen());
}
;
        addButton("BUSCAR EQUIPOS", v -> searchCatalog());
        addButton("REGISTRAR REPARACIÓN", v -> addRepair());
        addButton("HISTORIAL DE REPARACIONES", v -> showRepairs());
        addButton("SELECCIONAR BIBLIOTECA", v -> chooseLibrary());
        addButton("INFORMACIÓN DE LA APLICACIÓN", v -> about());

        TextView status = new TextView(this);
        status.setText("\nBase de datos local: ACTIVADA\n" +
                "Biblioteca: " +
                (libraryUri.isEmpty() ? "Pendiente de seleccionar" : "Configurada") +
                "\nFuncionamiento sin conexión.");
        status.setTextColor(0xFF80D5A0);
        status.setTextSize(13);
        status.setPadding(8, 20, 8, 20);
        panel.addView(status);
    }

    private void addButton(String text,
                           android.view.View.OnClickListener action) {
        Button b = new Button(this);
        b.setText(text);
        b.setTextColor(0xFFFFFFFF);
        b.setBackgroundTintList(
                android.content.res.ColorStateList.valueOf(0xFF176CA5));
        LinearLayout.LayoutParams p = new LinearLayout.LayoutParams(
                -1, -2);
        p.setMargins(0, 12, 0, 4);
        panel.addView(b, p);
        b.setOnClickListener(action);
    }

    private void showCatalog() {
        panel.removeAllViews();
        addTitle("CATÁLOGO TÉCNICO");

        for (String[] item : equipment) {
            TextView t = new TextView(this);
            t.setText("▸ " + item[0] + " — " + item[1]);
            t.setTextColor(0xFFFFFFFF);
            t.setTextSize(15);
            t.setPadding(10, 13, 10, 13);
            panel.addView(t);
            View line = new View(this);
            line.setBackgroundColor(0xFF34495E);
            panel.addView(line, new LinearLayout.LayoutParams(-1, 1));
        }

        addButton("VOLVER AL INICIO", v -> createScreen());
    }

private void showBrandModels(String brand) {
    panel.removeAllViews();
    addTitle(brand.toUpperCase());

    for (String[] item : equipment) {
        if (item[0].equals(brand)) {
            String model = item[1];

            addButton("▸ " + model,
                    v -> showEquipmentDetail(brand, model));
        }
    }

    addButton("VOLVER A FABRICANTES", v -> showCatalog());
}

private void showEquipmentDetail(String brand, String model) {
    panel.removeAllViews();

    addTitle(brand + " — " + model);

    addText("FICHA TÉCNICA DEL EQUIPO");

    addButton("ESQUEMAS ELECTRÓNICOS", v ->
            showDocumentSection(brand, model, "Esquemas electrónicos"));

    addButton("MANUALES TÉCNICOS", v ->
            showDocumentSection(brand, model, "Manuales técnicos"));

    addButton("COMPONENTES Y DATASHEETS", v ->
            showDocumentSection(brand, model, "Componentes y datasheets"));

    addButton("PROCEDIMIENTOS DE REPARACIÓN", v ->
            showDocumentSection(brand, model, "Procedimientos de reparación"));

    addButton("AVERÍAS Y DIAGNÓSTICOS", v ->
            showDocumentSection(brand, model, "Averías y diagnósticos"));

    addButton("VOLVER A MODELOS",
            v -> showBrandModels(brand));
}

private void showDocumentSection(String brand,
                                 String model,
                                 String section) {
    panel.removeAllViews();

    addTitle(section.toUpperCase());

    addText("FABRICANTE: " + brand);
    addText("MODELO: " + model);

    addText("Todavía no hay documentos registrados " +
            "en esta sección.");

    addButton("VOLVER A LA FICHA",
            v -> showEquipmentDetail(brand, model));
}


    private void searchCatalog() {
        panel.removeAllViews();
        addTitle("BUSCADOR TÉCNICO");

        search = new EditText(this);
        search.setSingleLine(true);
        search.setHint("Marca, modelo o componente");
        search.setTextColor(0xFFFFFFFF);
        search.setHintTextColor(0xFFB0BEC5);
        panel.addView(search);

        addButton("BUSCAR", v -> {
            String q = search.getText().toString().toLowerCase();
            panel.removeViews(2, panel.getChildCount() - 2);
            boolean found = false;

            for (String[] item : equipment) {
                if ((item[0] + " " + item[1])
                        .toLowerCase().contains(q)) {
                    addText(item[0] + " — " + item[1]);
                    found = true;
                }
            }
            if (!found) addText("No se encontraron coincidencias.");
        });

        addButton("VOLVER", v -> createScreen());
    }

    private void addRepair() {
        LinearLayout form = new LinearLayout(this);
        form.setOrientation(LinearLayout.VERTICAL);

        EditText model = field("Equipo y modelo");
        EditText symptom = field("Síntoma o avería");
        EditText measurements = field("Mediciones y observaciones");
        EditText solution = field("Reparación realizada");

        form.addView(model);
        form.addView(symptom);
        form.addView(measurements);
        form.addView(solution);

        new AlertDialog.Builder(this)
                .setTitle("Registrar reparación")
                .setView(form)
                .setPositiveButton("GUARDAR", (d, w) -> {
                    db.addRepair(
                            model.getText().toString(),
                            symptom.getText().toString(),
                            measurements.getText().toString(),
                            solution.getText().toString());
                    Toast.makeText(this,
                            "Reparación guardada correctamente",
                            Toast.LENGTH_LONG).show();
                })
                .setNegativeButton("CANCELAR", null)
                .show();
    }

    private EditText field(String hint) {
        EditText e = new EditText(this);
        e.setHint(hint);
        return e;
    }

    private void showRepairs() {
        panel.removeAllViews();
        addTitle("HISTORIAL DE REPARACIONES");

        Cursor c = db.getReadableDatabase().rawQuery(
                "SELECT model,symptom,measurements,solution,date " +
                "FROM repairs ORDER BY id DESC", null);

        if (c.getCount() == 0) {
            addText("Todavía no hay reparaciones registradas.");
        }

        while (c.moveToNext()) {
            addText("EQUIPO: " + c.getString(0) +
                    "\nAVERÍA: " + c.getString(1) +
                    "\nMEDICIONES: " + c.getString(2) +
                    "\nSOLUCIÓN: " + c.getString(3) +
                    "\nFECHA: " + c.getString(4));
        }
        c.close();
        addButton("VOLVER", v -> createScreen());
    }

    private void chooseLibrary() {
        Intent i = new Intent(Intent.ACTION_OPEN_DOCUMENT_TREE);
        startActivityForResult(i, 100);
    }

    @Override
    protected void onActivityResult(int request, int result, Intent data) {
        super.onActivityResult(request, result, data);

        if (request == 100 && result == RESULT_OK && data != null) {
            Uri uri = data.getData();
            int flags = data.getFlags() &
                    (Intent.FLAG_GRANT_READ_URI_PERMISSION |
                     Intent.FLAG_GRANT_WRITE_URI_PERMISSION);

            getContentResolver().takePersistableUriPermission(uri, flags);
            libraryUri = uri.toString();

            getPreferences(0).edit()
                    .putString("library", libraryUri).apply();

            Toast.makeText(this,
                    "Biblioteca configurada correctamente",
                    Toast.LENGTH_LONG).show();
            createScreen();
        }
    }

    private void about() {
        new AlertDialog.Builder(this)
                .setTitle("AP-ELECTRONIC TECH CENTER")
                .setMessage("Versión 1.0\n" +
                        "Biblioteca técnica y registro de reparaciones.\n" +
                        "Base de datos local SQLite.\n" +
                        "Desarrollado para AP-Electronic.")
                .setPositiveButton("ACEPTAR", null)
                .show();
    }

    private void addTitle(String text) {
        TextView t = new TextView(this);
        t.setText(text);
        t.setTextColor(0xFF38A9F5);
        t.setTextSize(22);
        t.setPadding(4, 18, 4, 18);
        panel.addView(t);
    }

    private void addText(String text) {
        TextView t = new TextView(this);
        t.setText(text);
        t.setTextColor(0xFFFFFFFF);
        t.setTextSize(14);
        t.setPadding(10, 12, 10, 12);
        panel.addView(t);
    }

    private class DB extends SQLiteOpenHelper {
        DB(Context c) {
            super(c, "ap_electronic.db", null, 1);
        }

        public void onCreate(SQLiteDatabase d) {
            d.execSQL("CREATE TABLE repairs (" +
                    "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                    "model TEXT,symptom TEXT,measurements TEXT," +
                    "solution TEXT,date TEXT)");

            d.execSQL("CREATE TABLE documents (" +
                    "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                    "brand TEXT,model TEXT,type TEXT,path TEXT)");
        }

        public void onUpgrade(SQLiteDatabase d, int oldV, int newV) {}
        void addRepair(String model, String symptom,
                       String measurements, String solution) {
            android.content.ContentValues v =
                    new android.content.ContentValues();
            v.put("model", model);
            v.put("symptom", symptom);
            v.put("measurements", measurements);
            v.put("solution", solution);
            v.put("date", new java.text.SimpleDateFormat(
                    "yyyy-MM-dd HH:mm", Locale.getDefault())
                    .format(new Date()));
            getWritableDatabase().insert("repairs", null, v);
        }
    }
}
