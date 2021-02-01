package avin.avinashsingh.ourproductdeatils;


import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.database.Cursor;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import org.w3c.dom.Text;

import java.sql.SQLOutput;

public class Addproductdetails extends AppCompatActivity {

    private Spinner dropdown;
    private TextView nodataindian, nodatachina, nodataother;
    private EditText ProductDetails, Price;
    private LinearLayout Indiandatabase, Otherdatabase, Chinadatabase;
    private Database_Connection databaseConnection;
    public static final String Product_Name = "productname";
    public static final String Col_Price = "price";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_addproductdetails);
        dropdown = findViewById(R.id.spinner1);
        nodatachina = (TextView) findViewById(R.id.nodatachina);
        nodataindian = (TextView) findViewById(R.id.nodataindian);
        nodataother = (TextView) findViewById(R.id.nodataothers);

        Indiandatabase = (LinearLayout) findViewById(R.id.Indiandatabase);
        Otherdatabase = (LinearLayout) findViewById(R.id.Otherdatabase);
        Chinadatabase = (LinearLayout) findViewById(R.id.Chinadatabase);

        Price = (EditText) findViewById(R.id.Price);
        ProductDetails = (EditText) findViewById(R.id.ProductDetails);
        String[] items = new String[]{"Select Option", "Chinese", "Indian", "Others"};
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, items);
        dropdown.setAdapter(adapter);
        PrintData();
        databaseConnection = new Database_Connection(this);
    }

    public static String trimEnd(String s)
    {
        if ( s == null || s.length() == 0 )
            return s;
        int i = s.length();
        while ( i > 0 &&  Character.isWhitespace(s.charAt(i - 1)) )
            i--;
        if ( i == s.length() )
            return s;
        else
            return s.substring(0, i);
    }

    public void AddDatatoDatabase(View view) {
        String text = dropdown.getSelectedItem().toString();
        try {
            int p = Integer.parseInt(trimEnd(Price.getText().toString()));
            String n = ProductDetails.getText().toString();
            if (p < 0 || n.length() < 0) {
                Toast.makeText(this, " Enter Above Details ", Toast.LENGTH_SHORT).show();
                return;
            }
            if (text.equals("Select Option"))
                Toast.makeText(this, "Select Correct Option", Toast.LENGTH_SHORT).show();
            if (text.equals("Chinese")) {
                boolean id = databaseConnection.insertchines(n, p);
                if (id) {
                    Toast.makeText(this, "Data Insertion Successful", Toast.LENGTH_SHORT).show();
                    PrintData();
                } else
                    Toast.makeText(this, "Data Insertion Unsuccessful", Toast.LENGTH_SHORT).show();
            }
            if (text.equals("Indian")) {
                boolean id = databaseConnection.insertIndia(n, p);
                if (id) {
                    Toast.makeText(this, "Data Insertion Successful", Toast.LENGTH_SHORT).show();
                    PrintData();
                } else
                    Toast.makeText(this, "Data Insertion Unsuccessful", Toast.LENGTH_SHORT).show();
            }
            if (text.equals("Others")) {
                boolean id = databaseConnection.insertOthers(n, p);
                if (id) {
                    Toast.makeText(this, "Data Insertion Successful", Toast.LENGTH_SHORT).show();
                    PrintData();
                } else
                    Toast.makeText(this, "Data Insertion Unsuccessful", Toast.LENGTH_SHORT).show();
            }
        } catch (Exception e){
            Toast.makeText(this, "Fill above Details", Toast.LENGTH_SHORT).show();
        }
    }

    public void PrintData() {
        try {
            final Database_Connection db = new Database_Connection(this);

            //===============China ===========================
            String chinesbuffer = db.getchinesData();
            String[] wordschina = chinesbuffer.split("\n");
            if (!chinesbuffer.equals("")) {
                if (((LinearLayout) Chinadatabase).getChildCount() > 0)
                    ((LinearLayout) Chinadatabase).removeAllViews();
                for (int i = 0; i < wordschina.length - 1; i++) {
                    System.out.println(wordschina);
                    String[] cha = wordschina[i].split("-");
                    final LinearLayout linearLayout = new LinearLayout(Addproductdetails.this);
                    linearLayout.setOrientation(LinearLayout.HORIZONTAL);
                    if (i % 2 == 0)
                        linearLayout.setBackgroundColor(Color.parseColor("#DF9670"));
                    else linearLayout.setBackgroundColor(Color.parseColor("#B37453"));

                    final TextView productedit = new TextView(Addproductdetails.this);
                    productedit.setText(cha[1]);
                    productedit.setPadding(10, 10, 10, 10);
                    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.JELLY_BEAN_MR1)
                        productedit.setTextAlignment(View.TEXT_ALIGNMENT_CENTER);
                    productedit.setLayoutParams(new LinearLayout.LayoutParams
                            (LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.WRAP_CONTENT, 1));

                    final Button btn = new Button(Addproductdetails.this);
                    int n = Integer.parseInt(String.valueOf(cha[2]));
                    int nn = n;
                    btn.setId(nn);
                    btn.setText("Delete");
                    btn.setLayoutParams(new LinearLayout.LayoutParams
                            (LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.WRAP_CONTENT, 1));
                    btn.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public void onClick(View v) {
                            int d = btn.getId();
                            boolean k = db.deletechina(d);
                            if (k)
                                PrintData();
                            else
                                Toast.makeText(Addproductdetails.this, "Error while Deleting Data", Toast.LENGTH_SHORT).show();
                        }
                    });

                    final TextView priceedit = new TextView(Addproductdetails.this);
                    priceedit.setText("₹ "+cha[0]);
                    priceedit.setPadding(10, 10, 10, 10);
                    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.JELLY_BEAN_MR1)
                        priceedit.setTextAlignment(View.TEXT_ALIGNMENT_CENTER);
                    priceedit.setLayoutParams(new LinearLayout.LayoutParams
                            (LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.WRAP_CONTENT, 1));



                    linearLayout.addView(productedit);
                    linearLayout.addView(priceedit);
                    linearLayout.addView(btn);
                    nodatachina.setVisibility(View.GONE);
                    Chinadatabase.addView(linearLayout);
                }
            } else nodatachina.setVisibility(View.VISIBLE);

            //==============india==================

            String indiabuffer = db.getIndiaData();
            String[] wordsindia = indiabuffer.split("\n");
            if (!indiabuffer.equals("")) {
                if (((LinearLayout) Indiandatabase).getChildCount() > 0)
                    ((LinearLayout) Indiandatabase).removeAllViews();
                for (int i = 0; i < wordsindia.length - 1; i++) {
                    System.out.println(wordsindia);
                    String[] cha = wordsindia[i].split("-");
                    final LinearLayout linearLayout = new LinearLayout(Addproductdetails.this);
                    linearLayout.setOrientation(LinearLayout.HORIZONTAL);
                    if (i % 2 == 0)
                        linearLayout.setBackgroundColor(Color.parseColor("#73C574"));
                    else linearLayout.setBackgroundColor(Color.parseColor("#78F17A"));

                    final TextView productedit = new TextView(Addproductdetails.this);
                    productedit.setText(cha[1]);
                    productedit.setPadding(10, 10, 10, 10);
                    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.JELLY_BEAN_MR1)
                        productedit.setTextAlignment(View.TEXT_ALIGNMENT_CENTER);
                    productedit.setLayoutParams(new LinearLayout.LayoutParams
                            (LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.WRAP_CONTENT, 1));

                    final Button btn = new Button(Addproductdetails.this);
                    int n = Integer.parseInt(String.valueOf(cha[2]));
                    int nn = n;
                    System.out.println(n+ " "+nn);
                    btn.setId(nn);
                    btn.setText("Delete");
                    btn.setLayoutParams(new LinearLayout.LayoutParams
                            (LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.WRAP_CONTENT, 1));
                    btn.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public void onClick(View v) {
                            int d = btn.getId();
                            boolean k = db.deleteIndiandata(d);
                            if (k)
                                PrintData();
                            else
                                Toast.makeText(Addproductdetails.this, "Error while Deleting Data", Toast.LENGTH_SHORT).show();
                        }
                    });

                    final TextView priceedit = new TextView(Addproductdetails.this);
                    priceedit.setText("₹ "+cha[0]);
                    priceedit.setPadding(10, 10, 10, 10);
                    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.JELLY_BEAN_MR1)
                        priceedit.setTextAlignment(View.TEXT_ALIGNMENT_CENTER);
                    priceedit.setLayoutParams(new LinearLayout.LayoutParams
                            (LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.WRAP_CONTENT, 1));

                    linearLayout.addView(productedit);
                    linearLayout.addView(priceedit);
                    linearLayout.addView(btn);
                    nodataindian.setVisibility(View.GONE);
                    Indiandatabase.addView(linearLayout);
                }
            } else nodataindian.setVisibility(View.VISIBLE);

            //===================Others============================

            String otherbuffer = db.getOthersData();
            String[] wordsother = otherbuffer.split("\n");
            System.out.println(otherbuffer+"===============================");
            if (!otherbuffer.equals("")) {
                if (((LinearLayout) Otherdatabase).getChildCount() > 0)
                    ((LinearLayout) Otherdatabase).removeAllViews();
                for (int i = 0; i < wordsother.length - 1; i++) {
                    System.out.println(wordsother);
                    String[] cha = wordsother[i].split("-");
                    final LinearLayout linearLayout = new LinearLayout(Addproductdetails.this);
                    linearLayout.setOrientation(LinearLayout.HORIZONTAL);
                    if (i % 2 == 0)
                        linearLayout.setBackgroundColor(Color.parseColor("#A1A05C"));
                    else linearLayout.setBackgroundColor(Color.parseColor("#EAE881"));

                    final TextView productedit = new TextView(Addproductdetails.this);
                    productedit.setText(cha[1]);
                    productedit.setPadding(10, 10, 10, 10);
                    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.JELLY_BEAN_MR1)
                        productedit.setTextAlignment(View.TEXT_ALIGNMENT_CENTER);
                    productedit.setLayoutParams(new LinearLayout.LayoutParams
                            (LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.WRAP_CONTENT, 1));

                    final Button btn = new Button(Addproductdetails.this);
                    int n = Integer.parseInt(String.valueOf(cha[2]));
                    int nn = n;
                    System.out.println(n+ " "+nn);
                    btn.setId(nn);
                    btn.setText("Delete");
                    btn.setLayoutParams(new LinearLayout.LayoutParams
                            (LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.WRAP_CONTENT, 1));
                    btn.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public void onClick(View v) {
                            int d = btn.getId();
                            boolean k = db.deleteothers(d);
                            if (k)
                                PrintData();
                            else
                                Toast.makeText(Addproductdetails.this, "Error while Deleting Data", Toast.LENGTH_SHORT).show();
                        }
                    });

                    final TextView priceedit = new TextView(Addproductdetails.this);
                    priceedit.setText("₹ "+cha[0]);
                    priceedit.setPadding(10, 10, 10, 10);
                    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.JELLY_BEAN_MR1)
                        priceedit.setTextAlignment(View.TEXT_ALIGNMENT_CENTER);
                    priceedit.setLayoutParams(new LinearLayout.LayoutParams
                            (LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.WRAP_CONTENT, 1));


                    linearLayout.addView(productedit);
                    linearLayout.addView(priceedit);
                    linearLayout.addView(btn);
                    nodataother.setVisibility(View.GONE);
                    Otherdatabase.addView(linearLayout);

                }
            } else nodataother.setVisibility(View.VISIBLE);


        } catch (Exception e) {
            System.out.println("=======Error===========" + e);
        }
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