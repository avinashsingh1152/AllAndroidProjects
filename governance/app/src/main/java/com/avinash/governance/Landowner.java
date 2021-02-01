package com.avinash.governance;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.widget.TextView;
import android.widget.Toast;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;

public class Landowner extends AppCompatActivity {

    private TextView dd;

    private FirebaseAuth mAuth;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_landowner);

        SharedPreferences prefs = getSharedPreferences("GOVERNANCE", MODE_PRIVATE);
        String email = prefs.getString("LAND_email", "NOVAL");
        String details = prefs.getString("LAND", "NOVAL");
        dd = (TextView) findViewById(R.id.data);
        String data = email + " \n " + details;
        dd.setText(data);
        assert getSupportActionBar() != null;   // line 1   top back button
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);// line 2
        mAuth = FirebaseAuth.getInstance();



    }


    @Override
    public void onBackPressed() {
        super.onBackPressed();
        Intent prev = new Intent(Landowner.this, MainActivity.class);
        startActivity(prev);
        finish();
    }

    @Override// we have to use mata data from manifest && above two line of oncreate method
    public boolean onSupportNavigateUp() {
        Intent prev = new Intent(Landowner.this, MainActivity.class);
        startActivity(prev);
        finish();
        return true;
    }

    //===================== tool bar
    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        MenuInflater inflater = getMenuInflater();
        inflater.inflate(R.menu.menu, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        int id = item.getItemId();
        switch (id) {
            case R.id.logout:
                SharedPreferences sharedPreferences = getSharedPreferences("GOVERNANCE", MODE_PRIVATE);
                SharedPreferences.Editor myEdit = sharedPreferences.edit();
                myEdit.putString("LAND", "NONEVAL");
                myEdit.putString("LAND_email", "NONEVAL");
                myEdit.commit();
                startActivity(new Intent(Landowner.this, MainActivity.class));
                finish();
                break;
            case R.id.setting:
                Toast.makeText(this, "Setting", Toast.LENGTH_SHORT).show();
                break;
        }
        return super.onOptionsItemSelected(item);
    }
}
