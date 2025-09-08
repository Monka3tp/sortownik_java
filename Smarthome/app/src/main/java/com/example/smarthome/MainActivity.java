package com.example.smarthome;

import android.os.Bundle;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.materialswitch.MaterialSwitch;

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

        MaterialSwitch oswietlenieSwitch = findViewById(R.id.oswietlenieSwitch);
        MaterialSwitch roletySwitch = findViewById(R.id.roletySwitch);
        MaterialSwitch bramaSwitch = findViewById(R.id.bramaSwitch);

        EditText oswietlenieEdit = findViewById(R.id.oswietlenieEdit);
        EditText roletyEdit = findViewById(R.id.roletyEdit);
        EditText bramaEdit = findViewById(R.id.bramaEdit);

        oswietlenieSwitch.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                if (isChecked) {
                    oswietlenieEdit.setText("Oświetlenie włączone");
                } else {
                    oswietlenieEdit.setText("Oświetlenie wyłączone");
                }
            }

        });
        roletySwitch.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                if (isChecked) {
                    roletyEdit.setText("Rolety włączone");
                } else {
                    roletyEdit.setText("Rolety wyłączone");
                }
            }
        });
        bramaSwitch.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                if (isChecked) {
                    bramaEdit.setText("Brama włączona");
                } else {
                    bramaEdit.setText("Brama wyłączona");
                }
            }
        });


    }

}