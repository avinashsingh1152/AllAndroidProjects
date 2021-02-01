package avin.avinashsingh.ourproductdeatils;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;

import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.util.Log;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.Space;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Wanttoknowmore extends AppCompatActivity implements AdapterView.OnItemSelectedListener {

    private FirebaseDatabase databasechina = FirebaseDatabase.getInstance();
    private DatabaseReference myRefchina = databasechina.getReference().child("Chines");
    private DatabaseReference myRefindia = databasechina.getReference().child("Indian");
    private DatabaseReference myRefother = databasechina.getReference().child("OtherCountry");
    private LinearLayout china,india,other;
    private TextView dis;
    private List<List<String>> valueschina = new ArrayList<List<String>>();
    private List<String> headerchina = new ArrayList<>();
    private List<List<String>> valuesindia = new ArrayList<List<String>>();
    private List<String> headerindia = new ArrayList<>();
    private List<List<String>> valuesother = new ArrayList<List<String>>();
    private List<String> headerother = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_wanttoknowmore);
        dis = (TextView) findViewById(R.id.disp);
        china = (LinearLayout) findViewById(R.id.china);
        india = (LinearLayout) findViewById(R.id.india);
        other = (LinearLayout) findViewById(R.id.other);
        dis.setVisibility(View.VISIBLE);
        final Spinner spinner = (Spinner) findViewById(R.id.spinner1);
        spinner.setOnItemSelectedListener(this);
        List<String> categories = new ArrayList<String>();
        categories.add("China");
        categories.add("India");
        categories.add("Others");
        ArrayAdapter<String> dataAdapter = new ArrayAdapter<String>(this, android.R.layout.simple_spinner_item, categories);
        spinner.setAdapter(dataAdapter);
        myRefchina.addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(DataSnapshot dataSnapshot) {
                int i = -1;
                for(DataSnapshot data: dataSnapshot.getChildren()){
                    String k = data.getKey();
                    headerchina.add(k);
                    List<String> val = new ArrayList<>();
                    for(DataSnapshot data1 : dataSnapshot.child(k).getChildren()){
                        try {
                            if (data1.getValue() != null) {
                                try {
                                    val.add(String.valueOf(data1.getValue()));
                                } catch (Exception e) {
                                    e.printStackTrace();
                                }
                            } else {
                                Log.e("TAG", " it's null.");
                            }
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                    }
                    valueschina.add(val);
                }
                displaychina();
            }
            @Override
            public void onCancelled(DatabaseError error) {
                // Failed to read value
                Toast.makeText(Wanttoknowmore.this, "Check Your Internet Connection or"+error.toException(), Toast.LENGTH_SHORT).show();
            }
        });

        myRefindia.addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(DataSnapshot dataSnapshot) {
                int i = -1;
                for(DataSnapshot data: dataSnapshot.getChildren()){
                    String k = data.getKey();
                    headerindia.add(k);
                    List<String> val = new ArrayList<>();
                    for(DataSnapshot data1 : dataSnapshot.child(k).getChildren()){
                        try {
                            if (data1.getValue() != null) {
                                try {
                                    val.add(String.valueOf(data1.getValue()));
                                } catch (Exception e) {
                                    e.printStackTrace();
                                }
                            } else {
                                Log.e("TAG", " it's null.");
                            }
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                    }
                    valuesindia.add(val);
                }
                displayindia();
            }
            @Override
            public void onCancelled(DatabaseError error) {
                // Failed to read value
                Toast.makeText(Wanttoknowmore.this, "Check Your Internet Connection or"+error.toException(), Toast.LENGTH_SHORT).show();
            }
        });

        myRefother.addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(DataSnapshot dataSnapshot) {
                int i = -1;
                for(DataSnapshot data: dataSnapshot.getChildren()){
                    String k = data.getKey();
                    headerother.add(k);
                    List<String> val = new ArrayList<>();
                    for(DataSnapshot data1 : dataSnapshot.child(k).getChildren()){
                        try {
                            if (data1.getValue() != null) {
                                try {
                                    val.add(String.valueOf(data1.getValue()));
                                } catch (Exception e) {
                                    e.printStackTrace();
                                }
                            } else {
                                Log.e("TAG", " it's null.");
                            }
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                    }
                    valuesother.add(val);
                }
                displayother();
            }
            @Override
            public void onCancelled(DatabaseError error) {
                // Failed to read value
                Toast.makeText(Wanttoknowmore.this, "Check Your Internet Connection or"+error.toException(), Toast.LENGTH_SHORT).show();
            }
        });

    }
    public void displaychina() {
        dis.setVisibility(View.GONE);
        int i = 0;
        String k = "";
        for (List<String> row : valueschina) {
            final Button valueTV = new Button(this);
            valueTV.setText(headerchina.get(i).toUpperCase());
            valueTV.setId(Integer.parseInt(String.valueOf(i)));
            valueTV.setTextSize(20);
//            valueTV.setBackgroundColor(Color.GRAY);
            final int sdk = android.os.Build.VERSION.SDK_INT;
            valueTV.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    int p = valueTV.getId();
                    p += 100;
                    TextView textView = (TextView) china.findViewById(p);
                    if(textView.getVisibility() == View.VISIBLE)
                        textView.setVisibility(View.GONE);
                    else textView.setVisibility(View.VISIBLE);
                }
            });
            if(sdk < android.os.Build.VERSION_CODES.JELLY_BEAN) {
                valueTV.setBackgroundDrawable(ContextCompat.getDrawable(this, R.drawable.backgroundalter) );
            } else {
                valueTV.setBackground(ContextCompat.getDrawable(this, R.drawable.backgroundalter));
            }
            valueTV.setTextColor(Color.parseColor("#FF9933"));
            valueTV.setLayoutParams(new LinearLayout.LayoutParams(LinearLayout.LayoutParams.FILL_PARENT,
                    LinearLayout.LayoutParams.WRAP_CONTENT));
            china.addView(valueTV);
            k += headerchina.get(i)+"\n";
            String col_val = "";
            for(String col : row) {
                k += " \t "+col+"\n";
                col_val += " \t "+col+"\n";
            }
            final TextView topic = new TextView(this);
            topic.setText(col_val);
            topic.setVisibility(View.VISIBLE);
            topic.setId(Integer.parseInt(String.valueOf(100+i)));
            topic.setTextSize(15);
            topic.setBackgroundColor(Color.WHITE);
            topic.setGravity(Gravity.LEFT);
            topic.setTextColor(Color.parseColor("#FF8781"));
            topic.setPadding(10,5,10,5);
            topic.setLayoutParams(new LinearLayout.LayoutParams(LinearLayout.LayoutParams.FILL_PARENT,
                    LinearLayout.LayoutParams.WRAP_CONTENT));
            china.addView(topic);
            final TextView sp = new TextView(this);
            sp.setHeight(10);
            sp.setLayoutParams(new LinearLayout.LayoutParams(LinearLayout.LayoutParams.FILL_PARENT,
                    LinearLayout.LayoutParams.WRAP_CONTENT));
            china.addView(sp);
            i += 1;
        }
        //dis.setText(k+"==");
    }

    public void displayindia() {
        dis.setVisibility(View.GONE);
        int i = 0;
        String k = "";
        for (List<String> row : valuesindia) {
            final Button valueTV = new Button(this);
            valueTV.setText(headerindia.get(i).toUpperCase());
            valueTV.setId(Integer.parseInt(String.valueOf(i)));
            valueTV.setTextSize(20);
//            valueTV.setBackgroundColor(Color.GRAY);
            final int sdk = android.os.Build.VERSION.SDK_INT;
            valueTV.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    int p = valueTV.getId();
                    p += 100;
                    TextView textView = (TextView) india.findViewById(p);
                    if(textView.getVisibility() == View.VISIBLE)
                        textView.setVisibility(View.GONE);
                    else textView.setVisibility(View.VISIBLE);
                }
            });
            if(sdk < android.os.Build.VERSION_CODES.JELLY_BEAN) {
                valueTV.setBackgroundDrawable(ContextCompat.getDrawable(this, R.drawable.backgroundalter) );
            } else {
                valueTV.setBackground(ContextCompat.getDrawable(this, R.drawable.backgroundalter));
            }
            valueTV.setTextColor(Color.parseColor("#FF9933"));
            valueTV.setLayoutParams(new LinearLayout.LayoutParams(LinearLayout.LayoutParams.FILL_PARENT,
                    LinearLayout.LayoutParams.WRAP_CONTENT));
            india.addView(valueTV);
            k += headerindia.get(i)+"\n";
            String col_val = "";
            for(String col : row) {
                k += " \t "+col+"\n";
                col_val += " \t "+col+"\n";
            }
            final TextView topic = new TextView(this);
            topic.setText(col_val);
            topic.setVisibility(View.VISIBLE);
            topic.setId(Integer.parseInt(String.valueOf(100+i)));
            topic.setTextSize(15);
            topic.setBackgroundColor(Color.WHITE);
            topic.setGravity(Gravity.LEFT);
            topic.setTextColor(Color.parseColor("#FF8781"));
            topic.setPadding(10,5,10,5);
            topic.setLayoutParams(new LinearLayout.LayoutParams(LinearLayout.LayoutParams.FILL_PARENT,
                    LinearLayout.LayoutParams.WRAP_CONTENT));
            india.addView(topic);
            final TextView sp = new TextView(this);
            sp.setHeight(10);
            sp.setLayoutParams(new LinearLayout.LayoutParams(LinearLayout.LayoutParams.FILL_PARENT,
                    LinearLayout.LayoutParams.WRAP_CONTENT));
            india.addView(sp);
            i += 1;
        }
        //dis.setText(k+"==");
    }

    public void displayother() {
        dis.setVisibility(View.GONE);
        int i = 0;
        String k = "";
        for (List<String> row : valuesother) {
            final Button valueTV = new Button(this);
            valueTV.setText(headerother.get(i).toUpperCase());
            valueTV.setId(Integer.parseInt(String.valueOf(i)));
            valueTV.setTextSize(20);
//            valueTV.setBackgroundColor(Color.GRAY);
            final int sdk = android.os.Build.VERSION.SDK_INT;
            valueTV.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    int p = valueTV.getId();
                    p += 100;
                    TextView textView = (TextView) other.findViewById(p);
                    if(textView.getVisibility() == View.VISIBLE)
                        textView.setVisibility(View.GONE);
                    else textView.setVisibility(View.VISIBLE);
                }
            });
            if(sdk < android.os.Build.VERSION_CODES.JELLY_BEAN) {
                valueTV.setBackgroundDrawable(ContextCompat.getDrawable(this, R.drawable.backgroundalter) );
            } else {
                valueTV.setBackground(ContextCompat.getDrawable(this, R.drawable.backgroundalter));
            }
            valueTV.setTextColor(Color.parseColor("#FF9933"));
            valueTV.setLayoutParams(new LinearLayout.LayoutParams(LinearLayout.LayoutParams.FILL_PARENT,
                    LinearLayout.LayoutParams.WRAP_CONTENT));
            other.addView(valueTV);
            k += headerother.get(i)+"\n";
            String col_val = "";
            for(String col : row) {
                k += " \t "+col+"\n";
                col_val += " \t "+col+"\n";
            }
            final TextView topic = new TextView(this);
            topic.setText(col_val);
            topic.setVisibility(View.VISIBLE);
            topic.setId(Integer.parseInt(String.valueOf(100+i)));
            topic.setTextSize(15);
            topic.setBackgroundColor(Color.WHITE);
            topic.setGravity(Gravity.LEFT);
            topic.setTextColor(Color.parseColor("#FF8781"));
            topic.setPadding(10,5,10,5);
            topic.setLayoutParams(new LinearLayout.LayoutParams(LinearLayout.LayoutParams.FILL_PARENT,
                    LinearLayout.LayoutParams.WRAP_CONTENT));
            other.addView(topic);
            final TextView sp = new TextView(this);
            sp.setHeight(10);
            sp.setLayoutParams(new LinearLayout.LayoutParams(LinearLayout.LayoutParams.FILL_PARENT,
                    LinearLayout.LayoutParams.WRAP_CONTENT));
            other.addView(sp);
            i += 1;
        }
    }

    @Override
    public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {

        String item = parent.getItemAtPosition(position).toString();
        if(item.equals("China")) {
            china.setVisibility(View.VISIBLE);
            india.setVisibility(View.GONE);
            other.setVisibility(View.GONE);
        }
        if(item.equals("India")) {
            china.setVisibility(View.GONE);
            india.setVisibility(View.VISIBLE);
            other.setVisibility(View.GONE);
        }
        if(item.equals("Others")) {
            china.setVisibility(View.GONE);
            india.setVisibility(View.GONE);
            other.setVisibility(View.VISIBLE);
        }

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
    }
}