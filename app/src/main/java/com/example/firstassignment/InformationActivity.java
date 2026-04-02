package com.example.firstassignment;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class InformationActivity extends AppCompatActivity {
    private Button back;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_information);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        TextView idArea=findViewById(R.id.idArea);
        TextView nameArea=findViewById(R.id.nameArea);
        TextView descArea=findViewById(R.id.descArea);
        TextView priceArea=findViewById(R.id.priceArea);
        TextView ratingArea=findViewById(R.id.ratingArea);

        Intent intent=getIntent();
        String id=intent.getStringExtra("id");
        String name=intent.getStringExtra("name");
        String description=intent.getStringExtra("description");
        double price=intent.getDoubleExtra("price",0.0);
        String rating=intent.getStringExtra("rating");

        idArea.setText(id);
        nameArea.setText(name);
        descArea.setText(description);
        priceArea.setText(String.valueOf(price));
        ratingArea.setText(rating);



        }
}