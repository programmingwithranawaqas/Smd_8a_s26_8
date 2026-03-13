package com.example.smd_8a_s26_8;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.android.material.textfield.TextInputEditText;

import java.util.ArrayList;


public class MainActivity extends AppCompatActivity {

    RecyclerView rvPassengers;
    FloatingActionButton fabAddPassenger;
    PassengersAdapter adapter;
    ArrayList<Passenger> passengers;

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
        init();

        fabAddPassenger.setOnClickListener((v)->{
            addNewPassenger();
        });
    }

    private void addNewPassenger() {
        //        passengers.add(new Passenger("Ali", "+923346782931", "bus"));
        View view = LayoutInflater.from(this)
                        .inflate(R.layout.add_update_passenger_dialog_design, null);
        TextInputEditText etName, etPhone, etPref;
        etName = view.findViewById(R.id.etName);
        etPhone = view.findViewById(R.id.etPhone);
        etPref = view.findViewById(R.id.etPref);

        AlertDialog.Builder builder = new AlertDialog.Builder(this)
                .setTitle("Add New Passenger")
                        .setView(view)
                .setPositiveButton("Add", (a, b)->{
                    passengers.add(new Passenger(etName.getText().toString().trim(), etPhone.getText().toString().trim(), etPref.getText().toString().trim()));
                    Toast.makeText(this, "Passenger added", Toast.LENGTH_SHORT).show();
                    adapter.notifyItemInserted(passengers.size()-1);
                })
                .setNegativeButton("Cancel", (a, b)->{});

        builder.create().show();


    }

    private void init()
    {
        rvPassengers = findViewById(R.id.rvPassengers);
        fabAddPassenger = findViewById(R.id.fabAddPassenger);
        passengers = new ArrayList<>();

        adapter = new PassengersAdapter(this, passengers);
        rvPassengers.setHasFixedSize(true);
        rvPassengers.setLayoutManager(new LinearLayoutManager(this, LinearLayoutManager.VERTICAL, true));
//        rvPassengers.setLayoutManager(new GridLayoutManager(this, 2));
        rvPassengers.setAdapter(adapter);

    }
}