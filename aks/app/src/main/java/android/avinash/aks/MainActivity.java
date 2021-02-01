package android.avinash.aks;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;

import android.Manifest;
import android.app.Activity;
import android.app.DownloadManager;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.media.Image;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.os.Handler;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.webkit.CookieManager;
import android.webkit.DownloadListener;
import android.webkit.URLUtil;
import android.webkit.WebChromeClient;
import android.webkit.WebStorage;
import android.webkit.WebView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;


public class MainActivity extends AppCompatActivity {

    private EditText search_btn;
    private Boolean doubleBackToExitPressedOnce = false;
    private WebView webView;
    private ProgressBar progressBar;
    private ImageButton back_arrow, forward_arrow, list, home, refresh1;
    boolean loadingFinished = false;
    boolean redirect = false;
    private LinearLayout ll, listview;
    private Button gobtn, addlist;
    private ListView listviewscreen;
    String search_url = "";
    //private Activity mActivity;
    private static final int MY_PERMISSION_REQUEST_CODE = 123;
    
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        search_btn = (EditText) findViewById(R.id.serach_btn);
        back_arrow = (ImageButton) findViewById(R.id.back_arrow);
        forward_arrow =  (ImageButton) findViewById(R.id.forward_arrow);
        list = (ImageButton) findViewById(R.id.list);
        home = (ImageButton) findViewById(R.id.home);
        refresh1 = (ImageButton) findViewById(R.id.refresh_cancel);
        ll = (LinearLayout) findViewById(R.id.ll);
        progressBar = (ProgressBar) findViewById(R.id.progress_bar);
        progressBar.setMax(100);
        progressBar.setVisibility(View.INVISIBLE);
        webView = (WebView) findViewById(R.id.web_view);
        listview = (LinearLayout) findViewById(R.id.multiplescreen);
        gobtn =  (Button) findViewById(R.id.gobutton);
        listviewscreen = (ListView) findViewById(R.id.listviewscreen);
        addlist = (Button) findViewById(R.id.addlist);

        checkPermission();

        if(savedInstanceState != null)
            webView.restoreState(savedInstanceState);
        else {
            webView.getSettings().setJavaScriptEnabled(true);
            webView.getSettings().setLoadWithOverviewMode(true);
            webView.getSettings().setUseWideViewPort(true);
            webView.getSettings().setSupportZoom(true);
            webView.getSettings().setDomStorageEnabled(true);
            webView.getSettings().setSupportMultipleWindows(true);
            webView.setScrollBarStyle(View.SCROLLBARS_INSIDE_OVERLAY);
            webView.setBackgroundColor(Color.WHITE);

        }
        webView.setWebViewClient(new MyWebViewClient(){
            @Override
            public boolean shouldOverrideUrlLoading(WebView view, String urlNewString) {
                if (!loadingFinished) {
                    redirect = true;
                }

                loadingFinished = false;
                view.loadUrl(urlNewString);
                return true;
            }

            @Override
            public void onPageStarted(WebView view, String url, Bitmap facIcon) {
                loadingFinished = false;
                //SHOW LOADING IF IT ISNT ALREADY VISIBLE
            }

            @Override
            public void onPageFinished(WebView view, String url) {
                if(!redirect){
                    loadingFinished = true;
                }

                if(loadingFinished && !redirect){
                    //HIDE LOADING IT HAS FINISHED
                } else{
                    redirect = false;
                }

            }
        });

        webView.setDownloadListener(new DownloadListener() {
            public void onDownloadStart(String url, String userAgent,
                                        String contentDisposition, String mimetype,
                                        long contentLength) {
                DownloadManager.Request request = new DownloadManager.Request(Uri.parse(url));
                request.allowScanningByMediaScanner();
                request.setNotificationVisibility(
                        DownloadManager.Request.VISIBILITY_VISIBLE_NOTIFY_COMPLETED);
                String fileName = URLUtil.guessFileName(url,contentDisposition,mimetype);
                request.setDestinationInExternalPublicDir(Environment.DIRECTORY_DOWNLOADS,fileName);
                DownloadManager dManager = (DownloadManager) getSystemService(DOWNLOAD_SERVICE);
                dManager.enqueue(request);
                /*
                Intent i = new Intent(Intent.ACTION_VIEW);
                i.setData(Uri.parse(url));
                startActivity(i);
                listview.setVisibility(View.GONE);
                 */
            }
        });
        addlist.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(MainActivity.this, "Coming Soon", Toast.LENGTH_SHORT).show();
            }
        });
        search_btn.setOnEditorActionListener(new TextView.OnEditorActionListener() {
            @Override
            public boolean onEditorAction(TextView v, int actionId, KeyEvent event) {
                try {
                    listview.setVisibility(View.GONE);
                    if ((event.getAction() == KeyEvent.ACTION_DOWN) && (event.getKeyCode() == KeyEvent.KEYCODE_ENTER)) {
                        //Toast.makeText(MainActivity.this, search_btn.getText().toString() + i[0], Toast.LENGTH_SHORT).show();
                        String s = search_btn.getText().toString().toLowerCase();
                        String last="";
                        if (s != null || s.length() > 4) {
                            last = s.substring(s.length() - 4);
                            if(last.equals(".com")) {
                                ll.setVisibility(View.GONE);
                                //Toast.makeText(MainActivity.this, "="+last+"=", Toast.LENGTH_SHORT).show();
                                search_url = "https://" + s;
                                displaywebhttps(search_url);
                            }
                            else if(s.substring(s.length() - 5).equals(".info")) {
                                ll.setVisibility(View.GONE);
                                search_url = "https://www." + s;
                                displaywebhttps(search_url);
                            }
                            else if(last.equals(".edu")) {
                                ll.setVisibility(View.GONE);
                                search_url = "https://www." + s;
                                displaywebhttps(search_url);
                            }
                            else if(last.equals(".net")) {
                                ll.setVisibility(View.GONE);
                                search_url = "https://www." + s;
                                displaywebhttps(search_url);
                            }
                            else if(last.equals(".org")) {
                                ll.setVisibility(View.GONE);
                                search_url = "https://www." + s;
                                displaywebhttps(search_url);
                            }
                            else if(last.equals(".gov")) {
                                ll.setVisibility(View.GONE);
                                search_url = "https://www." + s;
                                displaywebhttps(search_url);
                            }
                            else if(last.equals(".dev")) {
                                ll.setVisibility(View.GONE);
                                search_url = "https://www." + s;
                                displaywebhttps(search_url);
                            }
                            else if(s.charAt(0) == 'w' && s.charAt(1) == 'w' && s.charAt(2) == 'w') {
                                ll.setVisibility(View.GONE);
                                search_url = "https://" + s;
                                displaywebhttps(search_url);
                            }
                            else if(s.charAt(0) == 'h' && s.charAt(1) == 't' && s.charAt(2) == 't' && s.charAt(3) == 'p' && s.charAt(4) == 's') {
                                search_url = s;
                                ll.setVisibility(View.GONE);
                                displaywebhttps(search_url);
                            }
                            else {
                                ll.setVisibility(View.GONE);
                                search_url = "https://www.google.com/search?q=" + search_btn.getText().toString();
                                displaywebhttps(search_url);
                            }
                        }
                        else {
                            ll.setVisibility(View.GONE);
                            search_url = "https://www.google.com/search?q=" + search_btn.getText().toString();
                            displaywebhttps(search_url);
                        }
                    }
                }catch (Exception E) {
                    Toast.makeText(MainActivity.this, E.getMessage().toString() , Toast.LENGTH_LONG).show();
                }
                return true;
            }
        });
        gobtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                try {
                    listview.setVisibility(View.GONE);
                    String s = search_btn.getText().toString().toLowerCase();
                    String last="";
                    if (s != null || s.length() > 4) {
                        last = s.substring(s.length() - 4);
                        if(last.equals(".com")) {
                            ll.setVisibility(View.GONE);
                            //Toast.makeText(MainActivity.this, "="+last+"=", Toast.LENGTH_SHORT).show();
                            search_url = "https://" + s;
                            displaywebhttps(search_url);
                        }
                        else if(s.substring(s.length() - 5).equals(".info")) {
                            ll.setVisibility(View.GONE);
                            search_url = "https://www." + s;
                            displaywebhttps(search_url);
                        }
                        else if(last.equals(".edu")) {
                            ll.setVisibility(View.GONE);
                            search_url = "https://www." + s;
                            displaywebhttps(search_url);
                        }
                        else if(last.equals(".net")) {
                            ll.setVisibility(View.GONE);
                            search_url = "https://www." + s;
                            displaywebhttps(search_url);
                        }
                        else if(last.equals(".org")) {
                            ll.setVisibility(View.GONE);
                            search_url = "https://www." + s;
                            displaywebhttps(search_url);
                        }
                        else if(last.equals(".gov")) {
                            ll.setVisibility(View.GONE);
                            search_url = "https://www." + s;
                            displaywebhttps(search_url);
                        }
                        else if(last.equals(".dev")) {
                            ll.setVisibility(View.GONE);
                            search_url = "https://www." + s;
                            displaywebhttps(search_url);
                        }
                        else if(s.charAt(0) == 'w' && s.charAt(1) == 'w' && s.charAt(2) == 'w') {
                            ll.setVisibility(View.GONE);
                            search_url = "https://" + s;
                            displaywebhttps(search_url);
                        }
                        else if(s.charAt(0) == 'h' && s.charAt(1) == 't' && s.charAt(2) == 't' && s.charAt(3) == 'p' && s.charAt(4) == 's') {
                            search_url = s;
                            ll.setVisibility(View.GONE);
                            displaywebhttps(search_url);
                        }
                        else {
                            ll.setVisibility(View.GONE);
                            search_url = "https://www.google.com/search?q=" + search_btn.getText().toString();
                            displaywebhttps(search_url);
                        }
                    }
                    else {
                        ll.setVisibility(View.GONE);
                        search_url = "https://www.google.com/search?q=" + search_btn.getText().toString();
                        displaywebhttps(search_url);
                    }
                }catch (Exception E) {
                    Toast.makeText(MainActivity.this, E.getMessage().toString() , Toast.LENGTH_LONG).show();
                }
            }
        });
        back_arrow.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                listview.setVisibility(View.GONE);
                if (webView.canGoBack()) {
                    if (webView.getVisibility() == View.VISIBLE) {
                        webView.setVisibility(View.VISIBLE);
                        ll.setVisibility(View.INVISIBLE);
                        webView.goBack();
                        search_btn.setText((webView.getUrl()));
                        
                    } else {
                        webView.setVisibility(View.VISIBLE);
                        ll.setVisibility(View.INVISIBLE);
                        
                    }
                }
                else {
                    webView.setVisibility(View.INVISIBLE);
                    ll.setVisibility(View.VISIBLE);
                    search_btn.setText("");
                }
            }

        });
        forward_arrow.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (webView.canGoForward()) {
                    webView.goForward();
                    webView.setVisibility(View.VISIBLE);
                    ll.setVisibility(View.INVISIBLE);
                    search_btn.setText((webView.getUrl()));
                    
                }
                listview.setVisibility(View.GONE);
            }
        });

        list.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(MainActivity.this, "Coming Soon", Toast.LENGTH_SHORT).show();
            }
        });

        refresh1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                try {
                    listview.setVisibility(View.GONE);
                    if (!loadingFinished && webView.getVisibility() == View.VISIBLE) {
                        webView.stopLoading();
                        if (webView.getUrl().toString().equals("about:blank"))
                            search_btn.setText("");
                        else
                            search_btn.setText((webView.getUrl()));
                        loadingFinished = false;
                    } else {
                        webView.reload();
                        search_btn.setText((webView.getUrl()));
                        loadingFinished = true;

                    }
                } catch (Exception E) {
                        Toast.makeText(MainActivity.this, E.getMessage(), Toast.LENGTH_SHORT).show();
                }
            }
        });
        home.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                webView.stopLoading();
                webView.goBack();
                webView.loadUrl("");
                listview.setVisibility(View.GONE);
                ll.setVisibility(View.VISIBLE);
                webView.setVisibility(View.INVISIBLE);
                search_btn.setText("");
                
            }
        });

        //=========Bottom Bar=================
        /*
        final BottomNavigationView navbar = (BottomNavigationView) findViewById(R.id.navbar);
        navbar.setOnNavigationItemSelectedListener(new BottomNavigationView.OnNavigationItemSelectedListener() {
            @Override
            public boolean onNavigationItemSelected(@NonNull MenuItem item) {
                switch (item.getItemId()) {
                    case R.id.Bookmarks:
                        navbar.setBackgroundColor(ContextCompat.getColor(MainActivity.this, R.color.Bookmarks));
                        Toast.makeText(MainActivity.this, "Bookmark", Toast.LENGTH_SHORT).show();
                        break;
                    case R.id.History:
                        navbar.setBackgroundColor(ContextCompat.getColor(MainActivity.this, R.color.History));
                        Toast.makeText(MainActivity.this, "History", Toast.LENGTH_SHORT).show();
                        break;
                    case R.id.Pages:
                        navbar.setBackgroundColor(ContextCompat.getColor(MainActivity.this, R.color.Pages));
                        Toast.makeText(MainActivity.this, "Pages", Toast.LENGTH_SHORT).show();
                        break;
                    case R.id.Downloads:
                        navbar.setBackgroundColor(ContextCompat.getColor(MainActivity.this, R.color.Downloads));
                        Toast.makeText(MainActivity.this, "Downloads", Toast.LENGTH_SHORT).show();
                        break;
                    case R.id.Setting:
                        navbar.setBackgroundColor(ContextCompat.getColor(MainActivity.this, R.color.Setting));
                        Toast.makeText(MainActivity.this, "dayNight", Toast.LENGTH_SHORT).show();
                        break;
                }
                return true;
            }
        });
        //====================================
        */
    }
    void displaywebhttps(String s) {
        listview.setVisibility(View.GONE);
        webView.setVisibility(View.VISIBLE);
        webView.setWebChromeClient(new WebChromeClient(){
            @Override
            public void onProgressChanged(WebView view, int newProgress) {
                super.onProgressChanged(view, newProgress);
                progressBar.setVisibility(View.VISIBLE);
                progressBar.setProgress(newProgress);
                loadingFinished = false;
                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.LOLLIPOP) {
                    refresh1.setImageDrawable(getResources().getDrawable(R.drawable.ic_refresh_black_24dp, getApplicationContext().getTheme()));
                } else {
                    refresh1.setImageDrawable(getResources().getDrawable(R.drawable.ic_refresh_black_24dp));
                }
                if (newProgress < 100 ){// && progressBar.getVisibility() == ProgressBar.GONE) {
                    progressBar.setVisibility(ProgressBar.VISIBLE);
                }
                if (newProgress == 100) {
                    loadingFinished = true;
                    progressBar.setVisibility(ProgressBar.GONE);
                    progressBar.setProgress(0);
                }else{
                    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.LOLLIPOP) {
                        refresh1.setImageDrawable(getResources().getDrawable(R.drawable.stop_icon, getApplicationContext().getTheme()));
                    } else {
                        refresh1.setImageDrawable(getResources().getDrawable(R.drawable.stop_icon));
                    }
                    progressBar.setVisibility(ProgressBar.VISIBLE);
                    search_btn.setText(webView.getUrl());
                }
            }
        });
        try {
            if(!NetworkState.connectionAvailable(MainActivity.this)){
                Toast.makeText(MainActivity.this, " Check Network Connection", Toast.LENGTH_SHORT).show();
            }else {
                InputMethodManager inputMethodManager = (InputMethodManager) getSystemService(Context.INPUT_METHOD_SERVICE);
                inputMethodManager.hideSoftInputFromWindow(search_btn.getWindowToken(), 0);
                //Toast.makeText(this, "="+s+"=", Toast.LENGTH_SHORT).show();
                webView.loadUrl(s);
                //webView.loadUrl("https://www.google.com/search?q=" + search_btn.getText().toString());
                search_btn.setText(s);
                //search_btn.setText("https://www.google.com/search?q=" + search_btn.getText().toString());
                
            }

        }catch (Exception e) {
            e.printStackTrace();
        }
    }
    void displaywebgoogle(String s) {
        try {
            if(!NetworkState.connectionAvailable(MainActivity.this)){
                Toast.makeText(MainActivity.this, " Check Network Connection", Toast.LENGTH_SHORT).show();
            }else {
                WebStorage.getInstance().deleteAllData();
                // Clear all the cookies
                CookieManager.getInstance().removeAllCookies(null);
                CookieManager.getInstance().flush();
                webView.clearCache(true);
                webView.clearFormData();
                webView.clearHistory();
                webView.clearSslPreferences();
                InputMethodManager inputMethodManager = (InputMethodManager) getSystemService(Context.INPUT_METHOD_SERVICE);
                inputMethodManager.hideSoftInputFromWindow(search_btn.getWindowToken(), 0);
                webView.loadUrl("https://www.google.com/search?q=" + s);
                search_btn.setText("https://www.google.com/search?q=" + s);
            }

        }catch (Exception e) {
            e.printStackTrace();
        }
    }
    @Override
    public void onBackPressed() {
        if (webView.canGoBack()) {
            if (webView.getVisibility() == View.VISIBLE) {
                webView.goBack();
                search_btn.setText((webView.getUrl()));
            } else {
                webView.setVisibility(View.VISIBLE);
                ll.setVisibility(View.INVISIBLE);
                search_btn.setText("");
            }
            return;
        }
        if(webView.getVisibility() == View.VISIBLE) {
            webView.setVisibility(View.INVISIBLE);
            search_btn.setText("");
            ll.setVisibility(View.VISIBLE);
            return ;
        }

        if (doubleBackToExitPressedOnce) {
            super.onBackPressed();
            finish();
            return;
        }
        this.doubleBackToExitPressedOnce = true;
        Toast.makeText(this, "Please click BACK again to exit", Toast.LENGTH_SHORT).show();
        search_btn.setText("");
        new Handler().postDelayed(new Runnable() {
            @Override
            public void run() {
                doubleBackToExitPressedOnce=false;
            }
        }, 2000);
    }

    public void bing(View view) {
        //webView.loadUrl("about:blank");
        ll.setVisibility(View.GONE);
        listview.setVisibility(View.GONE);
        displaywebhttps("https://www.bing.com/");
        search_btn.setText("https://www.bing.com/");
        webView.setVisibility(View.VISIBLE);
        
        
    }

    public void duckduck(View view) {
        //webView.loadUrl("about:blank");
        ll.setVisibility(View.GONE);
        listview.setVisibility(View.GONE);
        displaywebhttps("https://duckduckgo.com/");
        search_btn.setText("https://duckduckgo.com/");
        webView.setVisibility(View.VISIBLE);
        
        
    }

    public void encrypt(View view) {
        //webView.loadUrl("about:blank");
        ll.setVisibility(View.GONE);
        listview.setVisibility(View.GONE);
        displaywebhttps("https://www.searchencrypt.com/home");
        search_btn.setText("https://www.searchencrypt.com/home");
        webView.setVisibility(View.VISIBLE);
        
        
    }

    public void cc(View view) {
        //webView.loadUrl("about:blank");
        ll.setVisibility(View.GONE);
        listview.setVisibility(View.GONE);
        displaywebhttps("https://ccsearch.creativecommons.org/");
        search_btn.setText("https://ccsearch.creativecommons.org/");
        webView.setVisibility(View.VISIBLE);
        
        
    }

    public void google(View view) {
        //webView.loadUrl("about:blank");
        ll.setVisibility(View.GONE);
        listview.setVisibility(View.GONE);
        displaywebhttps("https://www.google.com/");
        search_btn.setText("https://www.google.com/");
        webView.setVisibility(View.VISIBLE);
        
        
    }

    public void swisscow(View view) {
        //webView.loadUrl("about:blank");
        ll.setVisibility(View.GONE);
        listview.setVisibility(View.GONE);
        displaywebhttps("https://swisscows.ch/");
        search_btn.setText("https://swisscows.ch/");
        webView.setVisibility(View.VISIBLE);
        
        
    }

    public void fb(View view) {
        ll.setVisibility(View.GONE);
        listview.setVisibility(View.GONE);
        displaywebhttps("https://mobile.facebook.com/login.php?");
        search_btn.setText("https://mobile.facebook.com/login.php?");
        webView.setVisibility(View.VISIBLE);
        
        
    }

    public void insta(View view) {
        ll.setVisibility(View.GONE);
        listview.setVisibility(View.GONE);
        displaywebhttps("https://www.instagram.com/accounts/login/?hl=en");
        search_btn.setText("https://www.instagram.com/accounts/login/?hl=en");
        webView.setVisibility(View.VISIBLE);
        
        
    }

    public void twitter(View view) {
        ll.setVisibility(View.GONE);
        listview.setVisibility(View.GONE);
        displaywebhttps("https://mobile.twitter.com/login");
        search_btn.setText("https://mobile.twitter.com/login");
        webView.setVisibility(View.VISIBLE);
        
        
    }

    public void wechat(View view) {
        ll.setVisibility(View.GONE);
        listview.setVisibility(View.GONE);
        displaywebhttps("https://www.wechat.com/en/");
        search_btn.setText("https://www.wechat.com/en/");
        webView.setVisibility(View.VISIBLE);
        
        
    }

    public void whatsapp(View view) {
        ll.setVisibility(View.GONE);
        listview.setVisibility(View.GONE);
        displaywebhttps("https://web.whatsapp.com/");
        search_btn.setText("https://web.whatsapp.com/");
        webView.setVisibility(View.VISIBLE);
        
        
    }

    public void youtube(View view) {
        ll.setVisibility(View.GONE);
        listview.setVisibility(View.GONE);
        displaywebhttps("https://www.youtube.com/");
        search_btn.setText("https://www.youtube.com/");
        webView.setVisibility(View.VISIBLE);
        
    }

    protected void checkPermission(){
        if(Build.VERSION.SDK_INT>=Build.VERSION_CODES.M){
            if(checkSelfPermission(Manifest.permission.WRITE_EXTERNAL_STORAGE)!= PackageManager.PERMISSION_GRANTED){
                if(shouldShowRequestPermissionRationale(Manifest.permission.WRITE_EXTERNAL_STORAGE)){
                    // show an alert dialog
                    AlertDialog.Builder builder = new AlertDialog.Builder(MainActivity.this);
                    builder.setMessage("Write external storage permission is required.");
                    builder.setTitle("Please grant permission");
                    builder.setPositiveButton("OK", new DialogInterface.OnClickListener() {
                        @Override
                        public void onClick(DialogInterface dialogInterface, int i) {
                            ActivityCompat.requestPermissions(MainActivity.this,
                                    new String[]{Manifest.permission.WRITE_EXTERNAL_STORAGE},
                                    MY_PERMISSION_REQUEST_CODE
                            );
                        }
                    });
                    builder.setNeutralButton("Cancel",null);
                    AlertDialog dialog = builder.create();
                    dialog.show();
                }else {
                    // Request permission
                    ActivityCompat.requestPermissions(
                            MainActivity.this,
                            new String[]{Manifest.permission.WRITE_EXTERNAL_STORAGE},
                            MY_PERMISSION_REQUEST_CODE
                    );
                }
            }else {
                // Permission already granted
            }
        }
    }
    @Override
    public void onRequestPermissionsResult(int requestCode, String[] permissions, int[] grantResults){
        switch(requestCode){
            case MY_PERMISSION_REQUEST_CODE:{
                if(grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED){
                    // Permission granted
                }else {
                    // Permission denied
                }
            }
        }
    }

    public void addlistrelative(View view) {
    }
}
