package com.example.listatareas.ui.theme.Main;


import android.annotation.SuppressLint;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

import com.example.listatareas.R;

import java.util.ArrayList;

    public class Activity extends AppCompatActivity {


        private EditText Txthora;
        private EditText TxtTarea;

        private ArrayList<String> listaTareas;
        private ArrayAdapter<String> adapterItem;

        @SuppressLint("MissingInflatedId")
        @Override
        protected void onCreate(Bundle savedInstanceState) {
            super.onCreate(savedInstanceState);
            EdgeToEdge.enable(this);
            setContentView(R.layout.activity_main);
            Txthora = findViewById(R.id.texthora);
            TxtTarea = findViewById(R.id.textTarea);
            Button btnAgregar = findViewById(R.id.btnAgregar);
            ListView listViewTareas = findViewById(R.id.listviewTarea);

            listaTareas = new ArrayList<>();
            adapterItem = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, listaTareas);
            listViewTareas.setAdapter(adapterItem);

            btnAgregar.setOnClickListener(this::onClick);
        }

        private void onClick(View v) {
            listaTareas.add("Nueva Tarea");

            String tarea = TxtTarea.getText().toString().trim();
            String hora = Txthora.getText().toString().trim();

            if (!tarea.isEmpty() && !hora.isEmpty()) {
                listaTareas.add(tarea + " - " + hora);
                adapterItem.notifyDataSetChanged();
            }

            TxtTarea.setText("");
            Txthora.setText("");
        }
    }

