package com.example.app_presentar.Controller;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.app_presentar.Model.Datos;
import com.example.app_presentar.Model.Manager;
import com.example.app_presentar.R;

public class Register extends AppCompatActivity {
    Manager manager;
    EditText inputNombre, inputApellido, inputApodo;
    Spinner spColegio;
    RadioGroup rdGenero;
    Button btnRegistrar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

        inputNombre=findViewById(R.id.inputNombre);
        inputApellido=findViewById(R.id.inputApellido);
        inputApodo=findViewById(R.id.inputApodo);
        spColegio=findViewById(R.id.spcolegio);
        rdGenero=findViewById(R.id.rdGenero);
        btnRegistrar=findViewById(R.id.btnRegistrar);

        btnRegistrar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                manager = new Manager(Register.this);

                String nombre = inputNombre.getText().toString();
                String apellido = inputApellido.getText().toString();
                String apodo = inputApodo.getText().toString();
                String colegio = spColegio.getSelectedItem().toString();

                int id = rdGenero.getCheckedRadioButtonId();

                if (id == -1) {
                    Toast.makeText(Register.this,"Por favor seleccione un género", Toast.LENGTH_SHORT).show();
                    return;
                }

                RadioButton rb = findViewById(id);
                String genero = rb.getText().toString();


                Datos datos = new Datos(nombre, apellido, apodo, colegio, genero);

                long resultado = manager.insertarDatos(datos);

                if(resultado > 0){
                    Toast.makeText(Register.this, "Registro exitoso", Toast.LENGTH_SHORT).show();
                }else{
                     Toast.makeText(Register.this, "Error al guardar registro", Toast.LENGTH_SHORT).show();
                }
                irmenu(v);
            }
        });


    }

    public void irmenu (View view){
        Intent irmenu = new Intent(Register.this,Menu_app.class);
        startActivity(irmenu);
    }
}

