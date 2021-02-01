package com.example.giet;

import android.app.ProgressDialog;
import android.content.Intent;
import android.os.AsyncTask;
import android.support.v7.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;

public class MainActivity extends AppCompatActivity {
    int k=0;
    private Button loini;
    ProgressDialog pd;
    private EditText uid,pass,as;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        loini=findViewById(R.id.loin);
        uid=findViewById(R.id.uid);
        pass=findViewById(R.id.pass);
       loini.setOnClickListener(new View.OnClickListener() {
           @Override
           public void onClick(View v) {
               String us1 =uid.getText().toString();
               String pas1=pass.getText().toString();
               //String url="https://api.myjson.com/bins/cf99d";
               String url = "http://giet-atten.herokuapp.com/test/"+us1+"&&"+pas1;
               Toast.makeText(MainActivity.this, ""+url, Toast.LENGTH_LONG).show();
               new JsonTask().execute(url);
           }
       });
    }

    private class JsonTask extends AsyncTask<String, String, String> {
        protected void onPreExecute() {
            super.onPreExecute();
            pd = new ProgressDialog(MainActivity.this);
            pd.setMessage("Please wait");
            pd.setCancelable(false);
            pd.show();
        }
        protected String doInBackground(String... params) {
            HttpURLConnection connection = null;
            BufferedReader reader = null;
            try {
                URL url = new URL(params[0]);
                connection = (HttpURLConnection) url.openConnection();
                connection.connect();
                InputStream stream = connection.getInputStream();
                reader = new BufferedReader(new InputStreamReader(stream));

                StringBuffer buffer = new StringBuffer();
                String line = "";

                while ((line = reader.readLine()) != null) {
                    buffer.append(line);
                    k=1;
                }
                return buffer.toString();
            } catch (MalformedURLException e) {
                e.printStackTrace();
            } catch (IOException e) {
                e.printStackTrace();
            } finally {
                if (connection != null) {
                    connection.disconnect();
                }
                try {
                    if (reader != null) {
                        reader.close();
                    }
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
            return null;
        }
        @Override
        protected void onPostExecute(String result) {
            super.onPostExecute(result);
            if (pd.isShowing()) {
                pd.dismiss();
            }
            //Toast.makeText(MainActivity.this, "  "+result+"------------"+uid.getText().toString()+"======"+pass.getText().toString(), Toast.LENGTH_LONG).show();
                Bundle basket = new Bundle();
                basket.putString("abc", result);
                Intent a = new Intent(MainActivity.this, Jsoncallapi.class);
                a.putExtras(basket);
                startActivity(a);
               finish();

        }
    }

}
