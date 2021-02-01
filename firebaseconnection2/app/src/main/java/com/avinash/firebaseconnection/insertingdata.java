package com.avinash.firebaseconnection;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Spinner;
import android.widget.Toast;

import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

import java.util.ArrayList;
import java.util.List;

public class insertingdata extends AppCompatActivity {

    EditText eid;
    Spinner spn;
    Button btn;

    DatabaseReference databaseArtist;
    ListView ListviewElements;
    List<Elements> elementslist;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_insertingdata);
        databaseArtist = FirebaseDatabase.getInstance().getReference("Elements");
        eid = (EditText) findViewById(R.id.txt);
        spn = (Spinner) findViewById(R.id.spin);
        btn = (Button) findViewById(R.id.btn);
        ListviewElements = (ListView) findViewById(R.id.listViewElements);
        btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Elemental();
            }
        });
        elementslist = new ArrayList<>();
    }

    @Override
    protected void onStart() {
        super.onStart();
        databaseArtist.addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot dataSnapshot) {
                elementslist.clear();
                for(DataSnapshot elementsnapshort: dataSnapshot.getChildren()){
                    Elements elements = elementsnapshort.getValue(Elements.class);
                    elementslist.add(elements);
                }
                Elementslist adapter = new Elementslist(insertingdata.this, elementslist);
                ListviewElements.setAdapter(adapter);
            }

            @Override
            public void onCancelled(@NonNull DatabaseError databaseError) {

            }
        });
    }

    private void Elemental() {
        String name = eid.getText().toString().trim();
        String spin = spn.getSelectedItem().toString();
        if(!TextUtils.isEmpty(name)){
            String id = databaseArtist.push().getKey();
            Elements elements= new Elements(id, name,spin);
            databaseArtist.child(id).setValue(elements);

            Toast.makeText(this, "Data Added To Firebase ", Toast.LENGTH_SHORT).show();
        } else {
            Toast.makeText(this, "Enter Text ", Toast.LENGTH_SHORT).show();
        }
    }

    @Override
    public void onBackPressed() {
        startActivity(new Intent(insertingdata.this,Homeactivity.class));
        super.onBackPressed();
    }
}