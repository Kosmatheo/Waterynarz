package com.example.weterynarzformularze;

import android.os.Bundle;
import android.os.Message;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.SeekBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;
import java.util.random.RandomGenerator;

public class MainActivity extends AppCompatActivity {
    private ListView Listview;
    private EditText imieiNazw, celWizyty , czas;
    private TextView liczbaLat;
    private SeekBar seekBarLiczbaLat;
    private ArrayAdapter<String> adapter;
    private ArrayList<String> listaArray;
    private Button przycisk;
    public String gatunek;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        imieiNazw = findViewById(R.id.imie_nazwisko);
        celWizyty = findViewById(R.id.cel_wizyty);
        czas = findViewById(R.id.czas);
        liczbaLat = findViewById(R.id.Latatext);
        seekBarLiczbaLat = findViewById(R.id.seekBarLata);
        Listview = findViewById(R.id.Listview);
        przycisk = findViewById(R.id.ok);
        listaArray = new ArrayList<>();
        listaArray.add("Pies");
        listaArray.add("Kot");
        listaArray.add("Świnka Morska");
        adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1 , listaArray);
        Listview.setAdapter(adapter);
        adapter.notifyDataSetChanged();

        Listview.setOnItemClickListener(
                new AdapterView.OnItemClickListener() {
                    @Override
                    public void onItemClick(AdapterView<?> adapterView, View view, int i, long l) {
                        gatunek = listaArray.get(i);
                        if(listaArray.get(i) == "Pies"){
                            seekBarLiczbaLat.setMax(18);
                        }
                        else if(listaArray.get(i) == "Kot"){
                            seekBarLiczbaLat.setMax(20);
                        }
                        else if(listaArray.get(i) == "Świnka Morska"){
                            seekBarLiczbaLat.setMax(9);
                        }
                    }
                }
        );
        seekBarLiczbaLat.setOnSeekBarChangeListener(
                new SeekBar.OnSeekBarChangeListener() {
                    @Override
                    public void onProgressChanged(SeekBar seekBar, int i, boolean b) {
                        liczbaLat.setText(""+i);
                    }

                    @Override
                    public void onStartTrackingTouch(SeekBar seekBar) {

                    }

                    @Override
                    public void onStopTrackingTouch(SeekBar seekBar) {

                    }
                }
        );
        przycisk.setOnClickListener(
                new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        String imie = imieiNazw.getText().toString();
                        String cel = celWizyty.getText().toString();
                        int lata = Integer.parseInt( liczbaLat.getText().toString());
                        String data = czas.getText().toString();
                        Toast.makeText(MainActivity.this, imie+" , "+cel+" , "+lata+" , "+data+" , "+gatunek, Toast.LENGTH_SHORT).show();
                    }
                }
        );

    }
}