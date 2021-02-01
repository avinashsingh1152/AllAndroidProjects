package com.avinash.governance;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import android.app.ProgressDialog;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.net.Uri;
import android.os.Bundle;
import android.provider.MediaStore;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.Log;
import android.view.View;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.view.animation.LinearInterpolator;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.AuthResult;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.storage.FirebaseStorage;
import com.google.firebase.storage.OnProgressListener;
import com.google.firebase.storage.StorageReference;
import com.google.firebase.storage.UploadTask;

import java.io.IOException;
import java.net.URI;


public class Register extends AppCompatActivity {

    private static final int PICK_IMAGE_REQUEST = 12;// any value
    private TextView emaillog, phonelog, passwordlog, imagepath;
    private EditText password1, password2, Email, phone;
    private Button docummentupload, Register;
    private RadioButton male, female, others;
    private RadioGroup gender;
    private boolean checkgender;
    private String genderval;
    private Uri filepath;
    private boolean Registerbool = false, passwordbool = false;
    //===================== Storage in firebase====================
    private StorageReference mStorageRef;
    //====================== Authentication ======================
    private FirebaseAuth mAuth;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

        mAuth = FirebaseAuth.getInstance(); //Authentication
        mStorageRef = FirebaseStorage.getInstance().getReference();// for storage


        Email = (EditText) findViewById(R.id.email);
        emaillog = (TextView) findViewById(R.id.emaillog);
        phonelog = (TextView) findViewById(R.id.phonelog);
        passwordlog = (TextView) findViewById(R.id.passwordlog);
        password1 = (EditText) findViewById(R.id.password1);
        password2 = (EditText) findViewById(R.id.password2);
        phone = (EditText) findViewById(R.id.phone);
        gender = (RadioGroup) findViewById(R.id.gender);
        male = (RadioButton) findViewById(R.id.male);
        female = (RadioButton) findViewById(R.id.female);
        others = (RadioButton) findViewById(R.id.others);
        imagepath = (TextView) findViewById(R.id.imagepath);
        docummentupload = (Button) findViewById(R.id.documentupload);
        Register = (Button) findViewById(R.id.Register);

        docummentupload.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // upload voter id card
                document();
            }
        });

        password2.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
                //Toast.makeText(Register.this, "before text change", Toast.LENGTH_SHORT).show();
            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                //Toast.makeText(Register.this, "On text change", Toast.LENGTH_SHORT).show();
            }

            @Override
            public void afterTextChanged(Editable s) {
                //Toast.makeText(Register.this, "After Text Change", Toast.LENGTH_SHORT).show();
                if (password1.getText().toString().equals(password2.getText().toString())) {
                    passwordlog.setVisibility(View.INVISIBLE);
                    passwordbool = true;
                } else {
                    passwordlog.setVisibility(View.VISIBLE);
                    passwordbool = false;
                }
            }
        });
        password1.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
                //Toast.makeText(Register.this, " Password is Empty", Toast.LENGTH_SHORT).show();
            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                //Toast.makeText(Register.this, "On text change", Toast.LENGTH_SHORT).show();
            }

            @Override
            public void afterTextChanged(Editable s) {
                //Toast.makeText(Register.this, "After Text Change", Toast.LENGTH_SHORT).show();
                if (password1.getText().toString().equals(password2.getText().toString())) {
                    passwordlog.setVisibility(View.INVISIBLE);
                    passwordbool = true;
                } else {
                    passwordlog.setVisibility(View.VISIBLE);
                    passwordbool = false;
                }
            }
        });

        //=============== animation on click register ==============================================
        final Animation animation = new AlphaAnimation(1, 0); // Change alpha from fully visible to invisible
        animation.setDuration(1500); // duration - half a second
        animation.setInterpolator(new LinearInterpolator()); // do not alter animation rate
        animation.setRepeatCount(Animation.INFINITE); // Repeat animation infinitely
        animation.setRepeatMode(Animation.REVERSE); // Reverse animation at the end so the button will fade back in
        Register.startAnimation(animation);
        Register.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(final View view) {
                if (male.isChecked()) {
                    checkgender = true;
                    genderval = "male";
                } else if (female.isChecked()) {
                    checkgender = true;
                    genderval = "female";
                } else if (others.isChecked()) {
                    checkgender = true;
                    genderval = "others";
                }
                if (validvalue()) {
                    if (password1.length() > 2 && password2.length() > 2) {
                        create(Email.getText().toString(), password1.getText().toString());
                        if (Registerbool) {
                            uploadfile();
                            startActivity(new Intent(Register.this, Tenants.class));
                            finish();
                        }
                    } else
                        Toast.makeText(Register.this, "Password is too Sort", Toast.LENGTH_SHORT).show();
                } else {
                    Toast.makeText(Register.this, "Fill all The Details", Toast.LENGTH_SHORT).show();
                }
                //view.clearAnimation(); // Clearing animation of Button.
            }
        });
        //==========================================================================================
    }

    private boolean validvalue() {
        if (Email.getText().toString() != null && password2.getText().toString() != null && password1.getText().toString() != null &&
                phone.getText().toString() != null && filepath != null && checkgender)
            return true;
        else if (Email.getText().toString() == null)
            return false;
        else if (password1.getText().toString().length() < 1 || password2.getText().toString().length() < 1)
            return false;
        else if (!password2.getText().toString().equals(password1.getText().toString()))
            return false;
        else if (passwordbool && password2.getText().toString() == null)
            return false;
        else if (phone.getText().toString() == null)
            return false;
        else if (!checkgender)
            return false;
        return false;
    }

    private void create(String E, String P) {

        mAuth.createUserWithEmailAndPassword(E, P)
                .addOnCompleteListener(this, new OnCompleteListener<AuthResult>() {
                    @Override
                    public void onComplete(@NonNull Task<AuthResult> task) {
                        if (task.isSuccessful()) {
                            // Sign in success, update UI with the signed-in user's information
                            FirebaseUser user = mAuth.getCurrentUser();
                            Registerbool = true;
                            //============================= Shared Prefernce =================
                            SharedPreferences sharedPreferences = getSharedPreferences("GOVERNANCE", MODE_PRIVATE);
                            SharedPreferences.Editor myEdit = sharedPreferences.edit();
                            myEdit.putString("RENT", "Tenant");
                            String s = user.getEmail();
                            myEdit.putString("RENT_email", s);
                            myEdit.commit();
                            //=====================================================================
                            //updateUI(user);
                            //Toast.makeText(Register.this, "Registered", Toast.LENGTH_SHORT).show();
                        } else {
                            // If sign in fails, display a message to the user.
                            emaillog.setText(task.getException().getMessage());
                            emaillog.setVisibility(View.VISIBLE);
//                            Toast.makeText(Register.this, "Authentication failed. "+task.getException().getMessage(),
////                                    Toast.LENGTH_LONG).show();
                            //updateUI(null);
                        }

                        // ...
                    }
                });
    }

    private void document() {
        Intent intent = new Intent();
        intent.setType("*/*");
        intent.setAction(Intent.ACTION_GET_CONTENT);
        startActivityForResult(Intent.createChooser(intent, " Select Images "), PICK_IMAGE_REQUEST);
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == PICK_IMAGE_REQUEST && resultCode == RESULT_OK && data != null && data.getData() != null) {
            filepath = data.getData();
            imagepath.setText(" Document Selected ");
            imagepath.setTextColor(Color.parseColor("#D5060D"));
            /*
            ============================== display Image if necessary ===================================

            try {
                Bitmap bitmap = MediaStore.Images.Media.getBitmap(getContentResolver(), filepath);
                imageView.setImageBitmap(bitmap);
            } catch (IOException e) {
                e.printStackTrace();
            }

             */
        }
    }

    private void uploadfile() {
        if (filepath != null) {
            final ProgressDialog progressDialog = new ProgressDialog(this);
            progressDialog.setTitle("Uploading...");
            progressDialog.show();
            StorageReference riversRef = mStorageRef.child("tenent/" + Email.getText().toString() + filepath);

            riversRef.putFile(filepath) // URI object name
                    .addOnSuccessListener(new OnSuccessListener<UploadTask.TaskSnapshot>() {
                        @Override
                        public void onSuccess(UploadTask.TaskSnapshot taskSnapshot) {
                            // Get a URL to the uploaded content
                            progressDialog.dismiss();
                            //Toast.makeText(Register.this, "File Uploaded ", Toast.LENGTH_SHORT).show();
                        }
                    })
                    .addOnFailureListener(new OnFailureListener() {
                        @Override
                        public void onFailure(@NonNull Exception exception) {
                            // Handle unsuccessful uploads
                            progressDialog.dismiss();
                            Toast.makeText(Register.this, exception.getMessage(), Toast.LENGTH_SHORT).show();
                        }
                    })
                    .addOnProgressListener(new OnProgressListener<UploadTask.TaskSnapshot>() {
                        @Override
                        public void onProgress(@NonNull UploadTask.TaskSnapshot taskSnapshot) {
                            double progress = (100 * taskSnapshot.getBytesTransferred()) / taskSnapshot.getTotalByteCount();
                            progressDialog.setMessage(((int) progress) + "% Uploaded..  ");
                        }
                    })
            ;
        } else Toast.makeText(this, "Select a Id Proof to Up Load", Toast.LENGTH_SHORT).show();
    }

    @Override// we have to use mata data from manifest && above two line of oncreate method
    public boolean onSupportNavigateUp() {
        Intent prev = new Intent(Register.this, MainActivity.class);
        startActivity(prev);
        finish();
        return true;
    }

    @Override
    public void onBackPressed() {
        super.onBackPressed();
        Intent prev = new Intent(Register.this, MainActivity.class);
        startActivity(prev);
        finish();
    }
}
