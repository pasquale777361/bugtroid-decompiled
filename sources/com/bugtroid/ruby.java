package com.bugtroid;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.AlertDialog;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.AssetManager;
import android.os.AsyncTask;
import android.os.Bundle;
import android.os.Environment;
import android.util.Log;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.SimpleAdapter;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
@SuppressLint({"SdCardPath"})
/* loaded from: classes.dex */
public class ruby extends Activity {
    private Context context;
    String[] countries = {"Ruby Binary"};
    int[] flags = {R.drawable.ruby};
    String[] estado = {""};
    AsyncTask<Void, Void, Void> ruby_binary = new AsyncTask<Void, Void, Void>() { // from class: com.bugtroid.ruby.1
        private ProgressDialog pd;

        @Override // android.os.AsyncTask
        protected void onPreExecute() {
            this.pd = new ProgressDialog(ruby.this.context);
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
                Process move_file = Runtime.getRuntime().exec(new String[]{"su", "-c", "cp /sdcard/Download/ruby2 /data/data/com.bugtroid/ && chmod 777 /data/data/com.bugtroid/ruby2"});
                move_file.waitFor();
                Process tftpbrute_install = Runtime.getRuntime().exec(new String[]{"su", "-c", "sh /data/data/com.bugtroid/ruby2"});
                tftpbrute_install.waitFor();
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
    AsyncTask<Void, Void, Void> ruby_unins = new AsyncTask<Void, Void, Void>() { // from class: com.bugtroid.ruby.2
        private ProgressDialog pd;

        @Override // android.os.AsyncTask
        protected void onPreExecute() {
            this.pd = new ProgressDialog(ruby.this.context);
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
                Process move_file = Runtime.getRuntime().exec(new String[]{"su", "-c", "pm uninstall org.splhack.android.irbapp"});
                move_file.waitFor();
                Process tftpbrute_install = Runtime.getRuntime().exec(new String[]{"su", "-c", "rm -r /sdcard/ruby"});
                tftpbrute_install.waitFor();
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
        String[] tools = {"/sdcard/ruby/arm-linux/syslog.so"};
        for (int num = 0; num < tools.length; num++) {
            File file = new File(tools[num]);
            if (file.exists()) {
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
        AdapterView.OnItemClickListener itemClickListener = new AdapterView.OnItemClickListener() { // from class: com.bugtroid.ruby.3
            @Override // android.widget.AdapterView.OnItemClickListener
            public void onItemClick(AdapterView<?> parent, View container, int position, long id) {
                switch (position) {
                    case 0:
                        AlertDialog.Builder alertDialog1 = new AlertDialog.Builder(ruby.this);
                        alertDialog1.setTitle("Ruby Binary Actions...");
                        alertDialog1.setMessage("What do you want?");
                        alertDialog1.setIcon(R.drawable.ruby);
                        alertDialog1.setNeutralButton("Install", new DialogInterface.OnClickListener() { // from class: com.bugtroid.ruby.3.1
                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(DialogInterface dialog, int which) {
                                try {
                                    ruby.this.file_install_ruby();
                                    ruby.this.ruby_binary.execute((Void[]) null);
                                } catch (Exception ex) {
                                    Log.i(null, "Error", ex);
                                }
                            }
                        });
                        alertDialog1.setPositiveButton("Uninstall", new DialogInterface.OnClickListener() { // from class: com.bugtroid.ruby.3.2
                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(DialogInterface dialog, int which) {
                                ruby.this.ruby_unins.execute((Void[]) null);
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
    public void file_install_ruby() {
        InputStream in;
        OutputStream out;
        AssetManager assetManager = getAssets();
        String[] files = null;
        try {
            files = assetManager.list("ruby2");
        } catch (IOException e) {
            Log.e("tag", e.getMessage());
        }
        for (String filename : files) {
            try {
                in = assetManager.open("ruby2/" + filename);
                out = new FileOutputStream(String.valueOf(Environment.getExternalStorageDirectory().toString()) + "/Download/" + filename);
            } catch (Exception e2) {
                e = e2;
            }
            try {
                copyFile_ruby(in, out);
                in.close();
                out.flush();
                out.close();
            } catch (Exception e3) {
                e = e3;
                Log.e("tag", e.getMessage());
            }
        }
    }

    private void copyFile_ruby(InputStream in, OutputStream out) throws IOException {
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
}
