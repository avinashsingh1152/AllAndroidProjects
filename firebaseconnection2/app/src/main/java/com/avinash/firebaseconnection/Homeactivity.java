package com.avinash.firebaseconnection;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

public class Homeactivity extends AppCompatActivity {

    Button insertval, displaying;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_homeactivity);

        insertval = findViewById(R.id.Insertval);
        insertval.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(Homeactivity.this, insertingdata.class));
                finish();
            }
        });
        displaying = findViewById(R.id.Displaying);
        displaying.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(Homeactivity.this,Displayingdata.class));
                finish();
            }
        });
    }
}
