package com.avinash.governance;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import android.app.ProgressDialog;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.net.Uri;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.Log;
import android.view.View;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.view.animation.LinearInterpolator;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;

import com.google.android.gms.common.api.internal.RegisterListenerMethod;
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

import java.net.URI;

import javax.xml.validation.Validator;

public class Registration_Landowner extends AppCompatActivity {

    private static final int PICK_AADHAR_REQUEST = 121; // any value
    private static final int PICK_VOTER_REQUEST = 122;// any value
    private static final int PICK_PANCARD_REQUEST = 123;// any value

    private TextView Emaillog, Passwordlog, PhoneLog;
    private EditText Email, Password1, Password2, Phone;
    private RadioGroup Gender;
    private RadioButton Male, Female, Others;
    private TextView Voterpath, Aadharpath, Panpath;
    private Button Aadharid, Voterid, Panid, Register;
    private String Gender_val = "0";
    private boolean Emailvalue = false, phonevalue = false, passwordvalue = false, votervalue = false,
            checkgender = false, aadharvalue = false, panvalue = false, Registerval = false;

    //===================== Storage in firebase====================
    private StorageReference mStorageRef;
    //====================== Authentication ======================
    private FirebaseAuth mAuth;
    // ==================Uri======================================
    private Uri Panuri, Voteruri, Aadharuri;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_registration__landowner);


        mAuth = FirebaseAuth.getInstance(); //Authentication
        mStorageRef = FirebaseStorage.getInstance().getReference();// for storage


        Email = (EditText) findViewById(R.id.email);
        Password1 = (EditText) findViewById(R.id.password1);
        Password2 = (EditText) findViewById(R.id.password2);
        Phone = (EditText) findViewById(R.id.phone);
        Emaillog = (TextView) findViewById(R.id.emaillog);
        Passwordlog = (TextView) findViewById(R.id.passwordlog);
        PhoneLog = (TextView) findViewById(R.id.phonelog);
        Voterpath = (TextView) findViewById(R.id.voterpath);
        Aadharpath = (TextView) findViewById(R.id.aadharpath);
        Panpath = (TextView) findViewById(R.id.panpath);
        Gender = (RadioGroup) findViewById(R.id.gender);
        Male = (RadioButton) findViewById(R.id.male);
        Female = (RadioButton) findViewById(R.id.female);
        Others = (RadioButton) findViewById(R.id.others);
        Aadharid = (Button) findViewById(R.id.aadhar);
        Voterid = (Button) findViewById(R.id.voterid);
        Panid = (Button) findViewById(R.id.pancard);
        Register = (Button) findViewById(R.id.Register);

//======== Register Button Animation ===============================================================
        final Animation animation = new AlphaAnimation(1, 0); // Change alpha from fully visible to invisible
        animation.setDuration(1500); // duration - half a second
        animation.setInterpolator(new LinearInterpolator()); // do not alter animation rate
        animation.setRepeatCount(Animation.INFINITE); // Repeat animation infinitely
        animation.setRepeatMode(Animation.REVERSE); // Reverse animation at the end so the button will fade back in
        Register.startAnimation(animation);
//==================================================================================================
//========================= Document Upload Voter id, Pan Card, AAdhar Card ========================
        Aadharid.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                AadharUpload();
            }
        });
        Panid.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                PanUpload();
            }
        });
        Voterid.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                VoterUpload();
            }
        });
//==================================================================================================
        Register.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (Male.isChecked()) {
                    checkgender = true;
                    Gender_val = "male";
                } else if (Female.isChecked()) {
                    checkgender = true;
                    Gender_val = "female";
                } else if (Others.isChecked()) {
                    checkgender = true;
                    Gender_val = "others";
                }
                checkdata();
                if (Validator()) {
                    create(Email.getText().toString(), Password1.getText().toString());
                    if (Registerval) {
                        uploadfile();
                        startActivity(new Intent(Registration_Landowner.this, Landowner.class));
                        finish();
                    }
                }
            }
        });


        //=============password =====================================================

        Password2.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
                //Toast.makeText(Registration_Landowner.this, " Password Is Empty", Toast.LENGTH_SHORT).show();
            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                //Toast.makeText(Register.this, "On text change", Toast.LENGTH_SHORT).show();
            }

            @Override
            public void afterTextChanged(Editable s) {
                //Toast.makeText(Register.this, "After Text Change", Toast.LENGTH_SHORT).show();
                if (Password2.getText().toString().length() < 1 && Password1.getText().toString().length() < 1)
                    Toast.makeText(Registration_Landowner.this, " Empty Password ", Toast.LENGTH_SHORT).show();
                if (Password1.getText().toString().equals(Password2.getText().toString())) {
                    Passwordlog.setVisibility(View.INVISIBLE);
                    passwordvalue = true;
                } else {
                    Passwordlog.setVisibility(View.VISIBLE);
                    passwordvalue = false;
                }
            }
        });
        Password1.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
                //Toast.makeText(Registration_Landowner.this, " Password is Empty", Toast.LENGTH_SHORT).show();
            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                //Toast.makeText(Register.this, "On text change", Toast.LENGTH_SHORT).show();
            }

            @Override
            public void afterTextChanged(Editable s) {
                //Toast.makeText(Register.this, "After Text Change", Toast.LENGTH_SHORT).show();
                if (Password1.getText().toString().equals(Password2.getText().toString())) {
                    Passwordlog.setVisibility(View.INVISIBLE);
                    passwordvalue = true;
                } else {
                    Passwordlog.setVisibility(View.VISIBLE);
                    passwordvalue = false;
                }
            }
        });

        //============================================================================
    }

    private void AadharUpload() {
        Intent intent = new Intent();
        intent.setType("*/*");
        intent.setAction(Intent.ACTION_GET_CONTENT);
        startActivityForResult(Intent.createChooser(intent, " Select Aadhar Card"), PICK_AADHAR_REQUEST);
    }

    private void PanUpload() {
        Intent intent = new Intent();
        intent.setType("*/*");
        intent.setType("*/*");
        intent.setAction(Intent.ACTION_GET_CONTENT);
        startActivityForResult(Intent.createChooser(intent, "Select Pan Card"), PICK_PANCARD_REQUEST);
    }

    private void VoterUpload() {
        Intent intent = new Intent();
        intent.setType("*/*");
        intent.setType("*/*");
        intent.setAction(Intent.ACTION_GET_CONTENT);
        startActivityForResult(Intent.createChooser(intent, "Select Voter Card"), PICK_VOTER_REQUEST);
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == PICK_VOTER_REQUEST && resultCode == RESULT_OK && data != null && data.getData() != null) {
            Voteruri = data.getData();
            votervalue = true;
            Voterpath.setText(" Voter Id Selected ");
            Voterpath.setTextColor(Color.parseColor("#D5060D"));
        }
        if (requestCode == PICK_AADHAR_REQUEST && resultCode == RESULT_OK && data != null && data.getData() != null) {
            Aadharuri = data.getData();
            aadharvalue = true;
            Aadharpath.setText(" Aadhar Card Selected ");
            Aadharpath.setTextColor(Color.parseColor("#D5060D"));
        }
        if (requestCode == PICK_PANCARD_REQUEST && resultCode == RESULT_OK && data != null && data.getData() != null) {
            Panuri = data.getData();
            panvalue = true;
            Panpath.setText(" Pan Card Selected ");
            Panpath.setTextColor(Color.parseColor("#D5060D"));
        }
    }

    private void uploadfile() {
        if (Aadharuri != null) {
            final ProgressDialog progressDialog = new ProgressDialog(this);
            progressDialog.setTitle("Uploading...");
            progressDialog.show();
            StorageReference riversRef = mStorageRef.child("Landowner/" + Email.getText().toString() + "/Aadhar/" + Aadharuri);
            riversRef.putFile(Aadharuri) // URI object name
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
                            Toast.makeText(Registration_Landowner.this, exception.getMessage(), Toast.LENGTH_SHORT).show();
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
        }
        if (Panuri != null) {
            final ProgressDialog progressDialog = new ProgressDialog(this);
            progressDialog.setTitle("Uploading...");
            progressDialog.show();
            StorageReference riversRef = mStorageRef.child("Landowner/" + Email.getText().toString() + "/Pancard/" + Panuri);
            riversRef.putFile(Panuri) // URI object name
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
                            Toast.makeText(Registration_Landowner.this, exception.getMessage(), Toast.LENGTH_SHORT).show();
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
        }
        if (Voteruri != null) {
            final ProgressDialog progressDialog = new ProgressDialog(this);
            progressDialog.setTitle("Uploading...");
            progressDialog.show();
            StorageReference riversRef = mStorageRef.child("Landowner/" + Email.getText().toString() + "/Voterid/" + Voteruri);
            riversRef.putFile(Voteruri) // URI object name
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
                            Toast.makeText(Registration_Landowner.this, exception.getMessage(), Toast.LENGTH_SHORT).show();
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
        }
    }

    private void create(String E, String P) {

        mAuth.createUserWithEmailAndPassword(E, P)
                .addOnCompleteListener(this, new OnCompleteListener<AuthResult>() {
                    @Override
                    public void onComplete(@NonNull Task<AuthResult> task) {
                        if (task.isSuccessful()) {
                            // Sign in success, update UI with the signed-in user's information
                            FirebaseUser user = mAuth.getCurrentUser();
                            Registerval = true;
                            SharedPreferences sharedPreferences = getSharedPreferences("GOVERNANCE", MODE_PRIVATE);
                            SharedPreferences.Editor myEdit = sharedPreferences.edit();
                            myEdit.putString("LAND", "Landowner");
                            String s = user.getEmail();
                            myEdit.putString("LAND_email", s);
                            myEdit.commit();
                            //Toast.makeText(Register.this, "Registered", Toast.LENGTH_SHORT).show();
                        } else {
                            // If sign in fails, display a message to the user.
                            Emaillog.setText(task.getException().getMessage());
                            Emaillog.setVisibility(View.VISIBLE);
//                            Toast.makeText(Register.this, "Authentication failed. "+task.getException().getMessage(),
//                                    Toast.LENGTH_LONG).show();
                        }
                    }
                });
    }

    private void checkdata() {
        if ((Email.getText()).length() > 1)
            Emailvalue = true;
        if ((Password1.getText().toString()).equals(Password2.getText().toString()) && Password2.getText().toString().length() > 3)
            passwordvalue = true;
        if (Phone.getText().toString().length() > 1)
            phonevalue = true;
    }

    private boolean Validator() {
        if (Emailvalue && passwordvalue && phonevalue && votervalue && aadharvalue && panvalue)
            return true;
        else if (!Emailvalue) {
            Toast.makeText(this, " Enter Email ", Toast.LENGTH_SHORT).show();
            Emaillog.setText("Enter Email");
            return false;
        } else if (!passwordvalue) {
            Toast.makeText(this, " Enter Correct password ", Toast.LENGTH_SHORT).show();
            Passwordlog.setText("Enter Correct Password");
            return false;
        } else if (!phonevalue) {
            Toast.makeText(this, " Enter Phone Number ", Toast.LENGTH_SHORT).show();
            PhoneLog.setText("Enter Phone Number");
            return false;
        } else if (Phone.getText().toString().length() < 10) {
            Toast.makeText(this, " Enter valid   Phone Number ", Toast.LENGTH_SHORT).show();
            PhoneLog.setText("Enter Valid Phone No");
            return false;
        } else if (Gender_val.length() < 2) {
            Toast.makeText(this, " Select Your Gender ", Toast.LENGTH_SHORT).show();
            return false;
        } else if (!votervalue) {
            Toast.makeText(this, " Select Voter ID Card ", Toast.LENGTH_SHORT).show();
            return false;
        } else if (!aadharvalue) {
            Toast.makeText(this, " Select Aadhar Card ", Toast.LENGTH_SHORT).show();
            return false;
        } else if (!panvalue) {
            Toast.makeText(this, " SelectPan Card ", Toast.LENGTH_SHORT).show();
            return false;
        }
        return false;
    }

    @Override// we have to use mata data from manifest && above two line of oncreate method
    public boolean onSupportNavigateUp() {
        Intent prev = new Intent(Registration_Landowner.this, MainActivity.class);
        startActivity(prev);
        finish();
        return true;
    }

    @Override
    public void onBackPressed() {
        super.onBackPressed();
        Intent prev = new Intent(Registration_Landowner.this, MainActivity.class);
        startActivity(prev);
        finish();
    }

}
