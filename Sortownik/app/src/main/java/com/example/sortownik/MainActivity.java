package com.example.sortownik;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.LinkedList;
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
        RadioButton babelkoweButton = findViewById(R.id.babelkoweButton);
        RadioButton wyborButton = findViewById(R.id.wyborButton);
        Button losujButton = findViewById(R.id.losujButton);
        Button sortujButton = findViewById(R.id.sortujButton);


        LinkedList listaLiczb = new LinkedList();
        Random generator = new Random();
        for(int odEdit; i<36; i++) {
            listaLiczb.add(generator);
        }

        losujButton.setOnClickListener(v -> {

        });

        sortujButton.setOnClickListener(v -> {

        });
    }
}