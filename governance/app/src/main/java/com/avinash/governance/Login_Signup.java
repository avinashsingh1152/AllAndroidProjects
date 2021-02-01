package com.avinash.governance;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.text.method.PasswordTransformationMethod;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
//firebase-----------------
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.firebase.auth.AuthResult;
import com.google.firebase.auth.FirebaseAuth;

public class Login_Signup extends AppCompatActivity {

    private ImageView img;
    private TextView pass, phone, addfalut;
    private CheckBox radio;
    private Button login, register, forgot;
    // firebase
    private FirebaseAuth mAuth;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login__signup);
        assert getSupportActionBar() != null;   // line 1
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);// line 2
        String S = getIntent().getStringExtra("value");
        img = (ImageView) findViewById(R.id.imagelogin);
        login = (Button) findViewById(R.id.Login);
        register = (Button) findViewById(R.id.Register);
        pass = (TextView) findViewById(R.id.password);
        phone = (TextView) findViewById(R.id.phone);
        forgot = (Button) findViewById(R.id.forgot);
        addfalut = (TextView) findViewById(R.id.addfalt);

        mAuth = FirebaseAuth.getInstance();

        forgot.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(Login_Signup.this, forgotpop.class));
            }
        });

        /*landowner

      ==============================================================================================
      ============================Land Owner =======================================================
      ============================ Land Lords ======================================================
      ==============================================================================================
         */
        if (S.equals("Landowner")) {
            register.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    startActivity(new Intent(Login_Signup.this, Registration_Landowner.class));
                    finish();
                }
            });
            //img.setImageResource(R.mipmap.landlords);
            SharedPreferences prefs = getSharedPreferences("GOVERNANCE", MODE_PRIVATE);
            String name = prefs.getString("LAND", "No name defined");//"No name defined" is the default value.
            if (name.equals("Landowner")) {
                if (mAuth.getCurrentUser() != null) {
                    String s = mAuth.getCurrentUser().getEmail();
                    Intent l = new Intent(Login_Signup.this, Landowner.class);
                    //l.putExtra("value", "Landowner " + s);
                    startActivity(l);
                    finish();
                }
            }
            login.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    if ((phone.getText().toString()).isEmpty() || (pass.getText().toString()).isEmpty())
                        Toast.makeText(Login_Signup.this, "Enter Value", Toast.LENGTH_SHORT).show();
                    else {
                        mAuth.signInWithEmailAndPassword(phone.getText().toString(), pass.getText().toString()).addOnSuccessListener(new OnSuccessListener<AuthResult>() {
                            @Override
                            public void onSuccess(AuthResult authResult) {
                                //============= shared preference =====================
                                SharedPreferences sharedPreferences = getSharedPreferences("GOVERNANCE", MODE_PRIVATE);
                                SharedPreferences.Editor myEdit = sharedPreferences.edit();
                                myEdit.putString("LAND", "Landowner");
                                String s = mAuth.getCurrentUser().getEmail();
                                myEdit.putString("LAND_email", s);
                                myEdit.commit();
                                //======================
                                Intent l = new Intent(Login_Signup.this, Landowner.class);
                                //l.putExtra("value", "Landowner " + s);
                                startActivity(l);
                                finish();

                            }
                        }).addOnFailureListener(new OnFailureListener() {
                            @Override
                            public void onFailure(@NonNull Exception e) {
                                addfalut.setText(e.getMessage());
                                Toast.makeText(Login_Signup.this, e.getMessage(), Toast.LENGTH_SHORT).show();
                                //Toast.makeText(Login_Signup.this, "IN Valid User Id or Password", Toast.LENGTH_SHORT).show();
                            }
                        });
                    }
                }
            });
//            login.setBackgroundColor(Color.parseColor("#676767"));

        }
        /*
        ============================================================================================

        ========================= Tenants ==========================================================

        ============================================================================================
         */
        // Tenant
        if (S.equals("Tenant")) {
            register.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    startActivity(new Intent(Login_Signup.this, Register.class));
                    finish();
                }
            });
            //img.setImageResource(R.mipmap.landlords);
            SharedPreferences prefs = getSharedPreferences("GOVERNANCE", MODE_PRIVATE);
            String name = prefs.getString("RENT", "No name defined");//"No name defined" is the default value.
            if (name.equals("Tenant")) {
                if (mAuth.getCurrentUser() != null) {
                    String s = mAuth.getCurrentUser().getEmail();
                    Intent l = new Intent(Login_Signup.this, Tenants.class);
                    //l.putExtra("value", "Landowner " + s);
                    startActivity(l);
                    finish();
                }
            }
            login.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    if ((phone.getText().toString()).isEmpty() || (pass.getText().toString()).isEmpty())
                        Toast.makeText(Login_Signup.this, "Enter Value", Toast.LENGTH_SHORT).show();
                    else {
                        mAuth.signInWithEmailAndPassword(phone.getText().toString(), pass.getText().toString()).addOnSuccessListener(new OnSuccessListener<AuthResult>() {
                            @Override
                            public void onSuccess(AuthResult authResult) {
                                //============= shared preference =====================
                                SharedPreferences sharedPreferences = getSharedPreferences("GOVERNANCE", MODE_PRIVATE);
                                SharedPreferences.Editor myEdit = sharedPreferences.edit();
                                myEdit.putString("RENT", "Tenant");
                                String s = mAuth.getCurrentUser().getEmail();
                                myEdit.putString("RENT_email", s);
                                myEdit.commit();
                                //======================
                                Intent l = new Intent(Login_Signup.this, Tenants.class);
                                //l.putExtra("value", "Landowner " + s);
                                startActivity(l);
                                finish();

                            }
                        }).addOnFailureListener(new OnFailureListener() {
                            @Override
                            public void onFailure(@NonNull Exception e) {
                                addfalut.setText(e.getMessage());
                                Toast.makeText(Login_Signup.this, e.getMessage(), Toast.LENGTH_SHORT).show();

                            }
                        });
                    }
                }
            });
//            login.setBackgroundColor(Color.parseColor("#676767"));
        }
    }

    //==================================  Display Password hide and display ================
    public void display_pass(View view) {
        pass = findViewById(R.id.password);
        radio = findViewById(R.id.rdo);
        if (!radio.isChecked())
            pass.setTransformationMethod(new PasswordTransformationMethod());
        else
            pass.setTransformationMethod(null);
    }

    //==============================================================================================
    //==============================================================================================
    @Override// we have to use mata data from manifest && above two line of oncreate method
    public boolean onSupportNavigateUp() {
        Intent prev = new Intent(Login_Signup.this, MainActivity.class);
        startActivity(prev);
        finish();
        return true;
    }

    @Override
    public void onBackPressed() {
        super.onBackPressed();
        Intent prev = new Intent(Login_Signup.this, MainActivity.class);
        startActivity(prev);
        finish();
    }

}
