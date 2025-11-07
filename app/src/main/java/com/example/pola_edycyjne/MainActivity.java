package com.example.pola_edycyjne;

import androidx.appcompat.app.AppCompatActivity;

import android.graphics.Color;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.Button;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.Switch;
import android.widget.TextView;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        Switch switch2 = findViewById(R.id.switch1);
        TextView textView = findViewById(R.id.textView);
        Button button =findViewById(R.id.button);
        EditText editText = findViewById(R.id.editTextNumber);


    }
    //https://pastebin.com/jBbuHa4f
}