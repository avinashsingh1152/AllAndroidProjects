package com.avinash.classbunk;

import androidx.appcompat.app.AppCompatActivity;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity {
    public TextView pday,totalday,result,att,deper;
    private Button check;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        pday = findViewById(R.id.pday);
        totalday = findViewById(R.id.totalday);
        result = findViewById(R.id.result);
        att = findViewById(R.id.att);
        check = findViewById(R.id.check);
        deper = findViewById(R.id.deper);
        check.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                try {
                    int n = Integer.parseInt(totalday.getText().toString());
                    int n1 = Integer.parseInt(pday.getText().toString());
                    int per = Integer.parseInt(deper.getText().toString());
                    if(per > 99) {
                        throw new NullPointerException("ds");
                    }
                    float per_ne = (float)((double) per / 100.00);
                    int clas = 0;
                    int temp;
                    if (n < n1) {
                        temp = n1;
                        n1 = n;
                        n = temp;
                        pday.setText("" + Integer.toString(n1));
                        totalday.setText("" + Integer.toString(n));
                    }
                    float k = (float) (((double) n1 / (double) n));
                    att.setText("Attendance : " + (float) (((double) n1 / (double) n) * 100) + "%");
                    if (k < per_ne) {
                        while (k < per_ne) {
                            k = (float) (((double) n1 / (double) n));
                            if (k >= per_ne)
                                break;
                            else {
                                n1++;
                                clas++;
                                n++;
                            }
                        }
                        Toast.makeText(MainActivity.this, "" + Integer.toString(clas +1 ), Toast.LENGTH_SHORT).show();
                        result.setText("The Number of Classes you have to Attend " + Integer.toString(clas + 1));
                        att.setBackgroundColor(0xfff00000);
                        result.setBackgroundColor(0xfff00000);
                        return;
                    } else if (k >= per_ne) {
                        while (k >= per_ne) {
                            if (k >= per_ne && k <= per_ne+0.00005)
                                break;
                            else {
                                clas++;
                                n++;
                            }
                            k = (float) (((double) n1 / (double) n));
                        }
                        Toast.makeText(MainActivity.this, "" + Integer.toString(clas), Toast.LENGTH_SHORT).show();
                        result.setBackgroundColor(Color.GREEN);
                        att.setBackgroundColor(Color.GREEN);
                        result.setText("The Number of Classes you can bunk " + Integer.toString(clas));
                    }
                }catch (NullPointerException e){
                    result.setText(" Percentage must be below 100 ");
                    result.setBackgroundColor(Color.GRAY);
                    att.setText("");
                    att.setBackgroundColor(Color.WHITE);
                }catch (Exception e) {
                    result.setText("NO Data Available ");
                    result.setBackgroundColor(Color.GRAY);
                }
            }
        });
    }
}
