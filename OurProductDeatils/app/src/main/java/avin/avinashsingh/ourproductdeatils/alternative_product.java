package avin.avinashsingh.ourproductdeatils;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;

import android.content.Intent;
import android.graphics.Color;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import android.view.Gravity;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;
import android.widget.Toolbar;

import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

import java.util.ArrayList;
import java.util.List;

public class alternative_product extends AppCompatActivity implements AdapterView.OnItemSelectedListener {

    //Alternative Products
    private FirebaseDatabase databasealter = FirebaseDatabase.getInstance();
    private DatabaseReference myRefAlter = databasealter.getReference().child("Alternative Products");
    private LinearLayout alter;
    private TextView dis;
    private List<String> headeralter = new ArrayList<>();
    private List<String> Keyalter = new ArrayList<>();
    private List<String> Valuealter = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_alternative_product);
        //getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        dis = (TextView) findViewById(R.id.disp);
        alter = (LinearLayout) findViewById(R.id.alter);
        dis.setVisibility(View.VISIBLE);
        final Spinner spinner = (Spinner) findViewById(R.id.spinner1);
        spinner.setOnItemSelectedListener(this);

        myRefAlter.addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(DataSnapshot dataSnapshot) {
                for(DataSnapshot data: dataSnapshot.getChildren()){
                    String k = data.getKey();
                    headeralter.add(k);
                }
                displayalter();
            }
            @Override
            public void onCancelled(DatabaseError error) {
                // Failed to read value
                Toast.makeText(alternative_product.this, "Check Your Internet Connection or"+error.toException(), Toast.LENGTH_SHORT).show();
            }
        });
    }

    public void displayalter(){
        dis.setVisibility(View.GONE);
        final Spinner spinner = (Spinner) findViewById(R.id.spinner1);
        spinner.setOnItemSelectedListener(this);
        ArrayAdapter<String> dataAdapter = new ArrayAdapter<String>(this, android.R.layout.simple_spinner_item, headeralter);
        spinner.setAdapter(dataAdapter);
    }
    @Override
    public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
        int i = 0;
        String item = parent.getItemAtPosition(position).toString();
//        Toast.makeText(this, ""+item, Toast.LENGTH_SHORT).show();
        Displaydata(item);
    }

    public void Displaydata(String s){
        if(((LinearLayout) alter).getChildCount() > 0)
            ((LinearLayout) alter).removeAllViews();
        DatabaseReference myReftopic = FirebaseDatabase.getInstance().getReference().child("Alternative Products").child(s);
        myReftopic.addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(DataSnapshot dataSnapshot) {
                Keyalter.clear();
                Valuealter.clear();
                int i = 0;
                String ss = "";
                for(DataSnapshot data: dataSnapshot.getChildren()){
                    Keyalter.add(data.getKey());
                    Valuealter.add(String.valueOf(data.getValue()));
                    final Button valueTV = new Button(alternative_product.this);
                    valueTV.setText(Keyalter.get(i).toUpperCase());
                    valueTV.setId(Integer.parseInt(String.valueOf(i)));
                    valueTV.setTextSize(15);
                    final int sdk = Build.VERSION.SDK_INT;
                    valueTV.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public void onClick(View v) {
                            int p = valueTV.getId();
                            p += 100;
                            TextView textView = (TextView) alter.findViewById(p);
                            if(textView.getVisibility() == View.VISIBLE)
                                textView.setVisibility(View.GONE);
                            else textView.setVisibility(View.VISIBLE);
                        }
                    });
                    if(sdk < Build.VERSION_CODES.JELLY_BEAN) {
                        valueTV.setBackgroundDrawable(ContextCompat.getDrawable(alternative_product.this, R.drawable.backgroundalter) );
                    } else {
                        valueTV.setBackground(ContextCompat.getDrawable(alternative_product.this, R.drawable.backgroundalter));
                    }
                    valueTV.setTextColor(Color.parseColor("#FF9933"));
                    valueTV.setLayoutParams(new LinearLayout.LayoutParams(LinearLayout.LayoutParams.FILL_PARENT,
                            LinearLayout.LayoutParams.WRAP_CONTENT));
                    alter.addView(valueTV);
                    ss += data.getValue()+"\n";//==============================
                    final TextView topic = new TextView(alternative_product.this);
                    topic.setText(Valuealter.get(i));
                    topic.setVisibility(View.VISIBLE);
                    topic.setId(Integer.parseInt(String.valueOf(100+i)));
                    topic.setTextSize(20);
                    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.JELLY_BEAN_MR1) {
                        topic.setTextAlignment(View.TEXT_ALIGNMENT_CENTER);
                    }
                    topic.setBackgroundColor(Color.WHITE);
                    topic.setGravity(Gravity.LEFT);
                    topic.setTextColor(Color.parseColor("#138808"));
                    topic.setPadding(10,5,10,5);
                    topic.setLayoutParams(new LinearLayout.LayoutParams(LinearLayout.LayoutParams.FILL_PARENT,
                            LinearLayout.LayoutParams.WRAP_CONTENT));
                    alter.addView(topic);
                    final TextView sp = new TextView(alternative_product.this);
                    sp.setHeight(10);
                    sp.setLayoutParams(new LinearLayout.LayoutParams(LinearLayout.LayoutParams.FILL_PARENT,
                            LinearLayout.LayoutParams.WRAP_CONTENT));
                    alter.addView(sp);
                    i += 1;
                }
                //dis.setText(ss+"===");//========================================
                //dis.setVisibility(View.VISIBLE);//==============================
            }
            @Override
            public void onCancelled(DatabaseError error) {
                // Failed to read value
                Toast.makeText(alternative_product.this, "Check Your Internet Connection or"+error.toException(), Toast.LENGTH_SHORT).show();
            }
        });
    }

    public void onNothingSelected(AdapterView<?> arg0) {
        // TODO Auto-generated method stub
    }

    @Override
    public boolean onSupportNavigateUp() {
        onBackPressed();
        return true;
    }

    @Override
    public void onBackPressed() {
        startActivity(new Intent(this, MainActivity.class));
        finish();
    }
}