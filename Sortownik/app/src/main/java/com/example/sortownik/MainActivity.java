package com.example.sortownik;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.Spinner;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;
import java.util.Random;

public class MainActivity extends AppCompatActivity {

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

        EditText odEdit = findViewById(R.id.odEdit);
        EditText doEdit = findViewById(R.id.doEdit);
        EditText ileEdit = findViewById(R.id.ileEdit);
        EditText liczbyEdit = findViewById(R.id.liczbyEdit);
       // RadioButton babelkoweButton = findViewById(R.id.babelkoweButton);
        //RadioButton wyborButton = findViewById(R.id.wyborButton);
        Spinner spinner = findViewById(R.id.spinner); //TRZEBA WPISAC DO STRINGS.XML
        Button losujButton = findViewById(R.id.losujButton);
        Button sortujButton = findViewById(R.id.sortujButton);


        Random generator = new Random();
        ArrayList<Integer> listaLiczb = new ArrayList<>();
        losujButton.setOnClickListener(v -> {
            int od = Integer.parseInt(odEdit.getText().toString());
            int doZakres = Integer.parseInt(doEdit.getText().toString());
            int ile = Integer.parseInt(ileEdit.getText().toString());
            for (int i = 0; i < ile; i++) {
                int los = generator.nextInt(doZakres - od + 1) + od;
                //int los = generator.nextInt(od, doZakres);
                listaLiczb.add(los);
            }
            liczbyEdit.setText(listaLiczb.toString());

        });

        sortujButton.setOnClickListener(v -> {
            ArrayList<Integer> posortowana = new ArrayList<>(listaLiczb);
            if(spinner.getSelectedItemPosition() == 0){
                babelkowe(posortowana);
            } else{
                przezWybor(posortowana);
            }
        });


    }

    //porownujemy sasiadujace elementy i zamieniamy je miejscami jesli sa w zlej kolejnosci
    private void babelkowe(ArrayList<Integer> lista) {
        for (int i = 0; i < lista.size(); i++) {
            for (int j = 0; j < lista.size() - 1; j++) {
                if (lista.get(j) > lista.get(j + 1)) {
                    int temp = lista.get(j + 1);
                    lista.set(j + 1, lista.get(j));
                    lista.set(j, temp);
                }
            }
        }


    }
    //przechodzi przez liste, znajduje namniejszy elem i przerzuca go na pierwsze miejsce, powtarza dopoki nie posortuje
    private void przezWybor(ArrayList<Integer> lista) {
        int n = lista.size();
        for (int i = 0; i < n - 1; i++) {
            int minIndex = i;
            for (int j = i + 1; j < n; j++) {
                if (lista.get(j) < lista.get(minIndex)) {
                    minIndex = j;
                }
            }
            int temp = lista.get(i);
            lista.set(i, lista.get(minIndex));
            lista.set(minIndex, temp);

        }

    }
}
