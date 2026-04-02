package com.example.firstassignment;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {
    EditText searchBox;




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

        ArrayList<Monitors> monitorList = new ArrayList<>();

        monitorList.add(new Monitors("1", "Dell UltraSharp U2419H", "24-inch IPS monitor", 200.0, "4.5/5"));
        monitorList.add(new Monitors("2", "LG 27GL850", "27-inch gaming monitor", 350.0, "4.7/5"));
        monitorList.add(new Monitors("3", "Samsung Odyssey G7", "32-inch curved monitor", 700.0, "4.8/5"));
        monitorList.add(new Monitors("4", "AOC 24G2", "24-inch 144Hz gaming monitor", 180.0, "4.6/5"));
        monitorList.add(new Monitors("5", "Gigabyte G32QC", "32-inch QHD curved monitor", 400.0, "4.4/5"));
        monitorList.add(new Monitors("6", "ASUS VG279Q", "27-inch IPS gaming monitor", 300.0, "4.5/5"));
        monitorList.add(new Monitors("7", "BenQ EX3501R", "35-inch ultrawide monitor", 600.0, "4.3/5"));
        monitorList.add(new Monitors("8", "HP Omen 27i", "27-inch QHD gaming monitor", 380.0, "4.6/5"));
        monitorList.add(new Monitors("9", "MSI Optix MAG272CQR", "27-inch curved monitor", 320.0, "4.4/5"));
        monitorList.add(new Monitors("10", "ViewSonic VX2758-2KP-MHD", "27-inch 2K monitor", 250.0, "4.2/5"));
        monitorList.add(new Monitors("11", "Samsung S27R750Q", "27-inch QHD curved monitor", 330.0, "4.3/5"));
        monitorList.add(new Monitors("12", "LG 32UN650-W", "32-inch 4K UHD monitor", 420.0, "4.5/5"));
        monitorList.add(new Monitors("13", "Dell S2721DGF", "27-inch gaming monitor", 370.0, "4.6/5"));
        monitorList.add(new Monitors("14", "ASUS TUF VG289Q", "28-inch 4K gaming monitor", 400.0, "4.4/5"));
        monitorList.add(new Monitors("15", "Acer Predator XB273K", "27-inch 4K gaming monitor", 650.0, "4.7/5"));
        monitorList.add(new Monitors("16", "BenQ EX3203R", "32-inch curved ultrawide monitor", 500.0, "4.3/5"));
        monitorList.add(new Monitors("17", "Gigabyte M32QC", "32-inch curved QHD gaming monitor", 410.0, "4.4/5"));
        monitorList.add(new Monitors("18", "MSI Optix MAG322CQR", "32-inch curved 165Hz gaming monitor", 460.0, "4.5/5"));
        monitorList.add(new Monitors("19", "HP Pavilion 27xw", "27-inch IPS monitor", 220.0, "4.1/5"));
        monitorList.add(new Monitors("20", "ViewSonic VX3276-MHD", "32-inch IPS monitor", 280.0, "4.2/5"));

        ArrayList<String> monitorNames = new ArrayList<>();
        for(Monitors m : monitorList){
            monitorNames.add(m.getName());
        }
        searchBox = findViewById(R.id.searchBox);
        searchBox.setOnClickListener(e->{
            String searchText = searchBox.getText().toString();

            if(searchText.isEmpty()){
                ArrayList<String> orgMonitorNames = new ArrayList<>();
                for(Monitors m : monitorList){
                    orgMonitorNames.add(m.getName());
             }
                ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, orgMonitorNames);
                ListView listView = findViewById(R.id.items);
                listView.setAdapter(adapter);
            }
            else {
                ArrayList<String> filteredMonitorNames = new ArrayList<>();
                for (Monitors m : monitorList) {
                    if (m.getName().toLowerCase().startsWith(searchText.toLowerCase())) {
                        filteredMonitorNames.add(m.getName());
                    }
                }
                ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, filteredMonitorNames);
                ListView listView = findViewById(R.id.items);
                listView.setAdapter(adapter);
            }

        });

        ListView listView = findViewById(R.id.items);
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, monitorNames);
        listView.setAdapter(adapter);
        listView.setOnItemClickListener((parent, view, position, id) -> {
            Monitors selectedMonitor = monitorList.get(position);

            Intent intent = new Intent(MainActivity.this, InformationActivity.class);
            intent.putExtra("id", selectedMonitor.getId());
            intent.putExtra("name", selectedMonitor.getName());
            intent.putExtra("description", selectedMonitor.getDescription());
            intent.putExtra("price", selectedMonitor.getPrice());
            intent.putExtra("rating", selectedMonitor.getRating());
            startActivity(intent);
        });
    }
}