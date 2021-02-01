package avin.avinashsingh.ourproductdeatils;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;

import org.w3c.dom.Text;

public class MainActivity extends AppCompatActivity {
    private boolean backPressToExit = false;
    private TextView indianquantity, indianprice, otherquantity, otherprice, chinaquantity, chinaprice;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        indianquantity = (TextView) findViewById(R.id.indianquantity);
        indianprice = (TextView) findViewById(R.id.indianprice);
        otherquantity = (TextView) findViewById(R.id.otherquantity);
        otherprice = (TextView) findViewById(R.id.otherprice);
        chinaquantity = (TextView) findViewById(R.id.chinaquantity);
        chinaprice = (TextView) findViewById(R.id.chinaprice);
        displayall();
    }

    public void displayall() {
        final Database_Connection db = new Database_Connection(this);

        //===============China ===========================
        String chinesbuffer = db.getchinesHome();
        String[] wordschina = chinesbuffer.split("-");
        chinaprice.setText("₹ "+wordschina[1]);
        chinaquantity.setText(wordschina[0]);
        // ======================indian ===================
        String indianbuffer = db.getIndiaHome();
        String[] indian = indianbuffer.split("-");
        indianprice.setText("₹ "+indian[1]);
        indianquantity.setText(indian[0]);
        //===================Others ==================
        String othersbuffer = db.getOthersHome();
        String[] others = othersbuffer.split("-");
        otherprice.setText("₹ "+others[1]);
        otherquantity.setText(others[0]);
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_detail, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        int id = item.getItemId();
        if(id == R.id.dev){
            Intent intent = new Intent(this, developerdetails.class);
            startActivity(intent);
            intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
            finish();
        }
        if(id == R.id.add_details) {
            startActivity(new Intent(this, Addproductdetails.class));
            finish();
        }
        return super.onOptionsItemSelected(item);
    }

    @Override
    public void onBackPressed() {

        if (backPressToExit) {
            super.onBackPressed();
            return;
        }
        this.backPressToExit = true;
        Toast.makeText(this, "Press Back again to Exit ", Toast.LENGTH_SHORT).show();
        new Handler().postDelayed(new Runnable() {
            @Override
            public void run() {
                backPressToExit = false;
            }
        }, 2000);
    }

    public void alternative_product(View view) {
        startActivity(new Intent(this, alternative_product.class));
        finish();
    }

    public void wanttoknowmore(View view) {
        startActivity(new Intent(this, Wanttoknowmore.class));
        finish();
    }
}