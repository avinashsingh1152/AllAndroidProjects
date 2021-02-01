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

public class Tenants extends AppCompatActivity {

    private TextView dd;

    private FirebaseAuth mAuth;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_tenants);
        SharedPreferences prefs = getSharedPreferences("GOVERNANCE", MODE_PRIVATE);
        String email = prefs.getString("RENT_email", "NOVAL");
        String details = prefs.getString("RENT", "NOVAL");
        dd = (TextView) findViewById(R.id.data);
        String data = email + " \n " + details;
        dd.setText(data);
        assert getSupportActionBar() != null;   // line 1   top back button
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);// line 2
//==================================================================================================
        assert getSupportActionBar() != null;   //null check
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        //======================

        mAuth = FirebaseAuth.getInstance();

    }



    @Override
    public void onBackPressed() {
        super.onBackPressed();
        Intent prev = new Intent(Tenants.this, MainActivity.class);
        startActivity(prev);
        finish();
    }

    @Override
    public boolean onSupportNavigateUp() {
        Intent prev = new Intent(Tenants.this, MainActivity.class);
        startActivity(prev);
        finish();
        return true;
    }

    // =========================  tool bar select function =============================================
    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        MenuInflater inflater = getMenuInflater();
        inflater.inflate(R.menu.menu_tene, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        int id = item.getItemId();
        switch (id) {
            case R.id.logout:
                SharedPreferences sharedPreferences = getSharedPreferences("GOVERNANCE", MODE_PRIVATE);
                SharedPreferences.Editor myEdit = sharedPreferences.edit();
                myEdit.putString("RENT", "NONEVAL");
                myEdit.putString("RENT_email", "NONEVAL");
                myEdit.commit();
                startActivity(new Intent(Tenants.this, MainActivity.class));
                finish();
                break;
            case R.id.setting:
                Toast.makeText(this, "Setting", Toast.LENGTH_SHORT).show();
                break;
        }
        return super.onOptionsItemSelected(item);
    }
}
