package com.bugtroid;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.AlertDialog;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.res.AssetManager;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Bundle;
import android.os.Environment;
import android.util.Log;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.SimpleAdapter;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
@SuppressLint({"SdCardPath"})
/* loaded from: classes.dex */
public class php_mysql extends Activity {
    private Context context;
    String[] countries = {"PHP+Mysql"};
    int[] flags = {R.drawable.phpmysql};
    String[] estado = {""};
    AsyncTask<Void, Void, Void> phpmysql = new AsyncTask<Void, Void, Void>() { // from class: com.bugtroid.php_mysql.1
        private ProgressDialog pd;

        @Override // android.os.AsyncTask
        protected void onPreExecute() {
            this.pd = new ProgressDialog(php_mysql.this.context);
            this.pd.setTitle("Processing...");
            this.pd.setMessage("Installing...");
            this.pd.setCancelable(false);
            this.pd.setIndeterminate(true);
            this.pd.show();
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        public Void doInBackground(Void... arg0) {
            try {
                Process phpmysql_install = Runtime.getRuntime().exec(new String[]{"su", "-c", "cp /sdcard/Download/phpmysql /data/data/com.bugtroid/ && chmod 777 /data/data/com.bugtroid/phpmysql"});
                phpmysql_install.waitFor();
                Process udpflood_install = Runtime.getRuntime().exec(new String[]{"su", "-c", "sh /data/data/com.bugtroid/phpmysql"});
                udpflood_install.waitFor();
                return null;
            } catch (Exception ex) {
                Log.i(null, "Error", ex);
                return null;
            }
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        public void onPostExecute(Void result) {
            this.pd.dismiss();
        }
    };

    @Override // android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.anonimato);
        this.context = this;
        String[] tools = {"com.ayansoft.androphp"};
        for (int num = 0; num < tools.length; num++) {
            boolean installed = appInstalledOrNot(tools[num]);
            if (installed) {
                this.estado[num] = "Status: Installed";
            } else {
                this.estado[num] = "Status: Not installed";
            }
        }
        List<HashMap<String, String>> aList = new ArrayList<>();
        for (int i = 0; i < 1; i++) {
            HashMap<String, String> hm = new HashMap<>();
            hm.put("txt", this.countries[i]);
            hm.put("cur", this.estado[i]);
            hm.put("flag", Integer.toString(this.flags[i]));
            aList.add(hm);
        }
        String[] from = {"flag", "txt", "cur"};
        int[] to = {R.id.flag, R.id.txt, R.id.cur};
        SimpleAdapter adapter = new SimpleAdapter(getBaseContext(), aList, R.layout.listview_layout, from, to);
        ListView listView = (ListView) findViewById(R.id.listview);
        listView.setAdapter((ListAdapter) adapter);
        AdapterView.OnItemClickListener itemClickListener = new AdapterView.OnItemClickListener() { // from class: com.bugtroid.php_mysql.2
            @Override // android.widget.AdapterView.OnItemClickListener
            public void onItemClick(AdapterView<?> parent, View container, int position, long id) {
                switch (position) {
                    case 0:
                        AlertDialog.Builder alertDialog1 = new AlertDialog.Builder(php_mysql.this);
                        alertDialog1.setTitle("php+mysql Actions...");
                        alertDialog1.setMessage("What do you want?");
                        alertDialog1.setIcon(R.drawable.phpmysql);
                        alertDialog1.setNeutralButton("Install", new DialogInterface.OnClickListener() { // from class: com.bugtroid.php_mysql.2.1
                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(DialogInterface dialog, int which) {
                                try {
                                    php_mysql.this.file_install_phpmysql();
                                    php_mysql.this.phpmysql.execute((Void[]) null);
                                } catch (Exception ex) {
                                    Log.i(null, "Error", ex);
                                }
                            }
                        });
                        alertDialog1.setPositiveButton("Uninstall", new DialogInterface.OnClickListener() { // from class: com.bugtroid.php_mysql.2.2
                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(DialogInterface dialog, int which) {
                                Uri packageURI = Uri.parse("package:com.ayansoft.androphp");
                                Intent uninstallIntent = new Intent("android.intent.action.DELETE", packageURI);
                                php_mysql.this.startActivity(uninstallIntent);
                            }
                        });
                        alertDialog1.show();
                        return;
                    default:
                        return;
                }
            }
        };
        listView.setOnItemClickListener(itemClickListener);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void file_install_phpmysql() {
        InputStream in;
        OutputStream out;
        AssetManager assetManager = getAssets();
        String[] files = null;
        try {
            files = assetManager.list("phpmysql");
        } catch (IOException e) {
            Log.e("tag", e.getMessage());
        }
        for (String filename : files) {
            try {
                in = assetManager.open("phpmysql/" + filename);
                out = new FileOutputStream(String.valueOf(Environment.getExternalStorageDirectory().toString()) + "/Download/" + filename);
            } catch (Exception e2) {
                e = e2;
            }
            try {
                copyFile_phpmysql(in, out);
                in.close();
                out.flush();
                out.close();
            } catch (Exception e3) {
                e = e3;
                Log.e("tag", e.getMessage());
            }
        }
    }

    private void copyFile_phpmysql(InputStream in, OutputStream out) throws IOException {
        byte[] buffer = new byte[1024];
        while (true) {
            int read = in.read(buffer);
            if (read != -1) {
                out.write(buffer, 0, read);
            } else {
                return;
            }
        }
    }

    private boolean appInstalledOrNot(String uri) {
        PackageManager pm = getPackageManager();
        try {
            pm.getPackageInfo(uri, 1);
            return true;
        } catch (PackageManager.NameNotFoundException e) {
            return false;
        }
    }
}
