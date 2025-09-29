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
import android.os.AsyncTask;
import android.os.Bundle;
import android.os.Environment;
import android.util.Log;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.SimpleAdapter;
import android.widget.Toast;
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
public class linux_security extends Activity {
    private Context context;
    String[] countries = {"Blacklist"};
    int[] flags = {R.drawable.terminal};
    String[] estado = {"", ""};
    AsyncTask<Void, Void, Void> blacklist = new AsyncTask<Void, Void, Void>() { // from class: com.bugtroid.linux_security.1
        private ProgressDialog pd;

        @Override // android.os.AsyncTask
        protected void onPreExecute() {
            this.pd = new ProgressDialog(linux_security.this.context);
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
                Process move_file = Runtime.getRuntime().exec(new String[]{"su", "-c", "cp /sdcard/Download/blacklist /data/data/com.bugtroid/ && chmod 777 /data/data/com.bugtroid/blacklist"});
                move_file.waitFor();
                Process udpflood_install = Runtime.getRuntime().exec(new String[]{"su", "-c", "sh /data/data/com.bugtroid/blacklist"});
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
        String[] tools = {"/data/data/com.bugtroid/.blacklist", "/data/data/org.connectbot"};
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
        AdapterView.OnItemClickListener itemClickListener = new AdapterView.OnItemClickListener() { // from class: com.bugtroid.linux_security.2
            @Override // android.widget.AdapterView.OnItemClickListener
            public void onItemClick(AdapterView<?> parent, View container, int position, long id) {
                switch (position) {
                    case 0:
                        if (linux_security.this.estado[0].equals("Status: Not installed")) {
                            AlertDialog.Builder alertDialog1 = new AlertDialog.Builder(linux_security.this);
                            alertDialog1.setTitle("Blacklist Actions...");
                            alertDialog1.setMessage("What do you want?");
                            alertDialog1.setIcon(R.drawable.terminal);
                            alertDialog1.setNeutralButton("Install", new DialogInterface.OnClickListener() { // from class: com.bugtroid.linux_security.2.1
                                @Override // android.content.DialogInterface.OnClickListener
                                public void onClick(DialogInterface dialog, int which) {
                                    linux_security.this.file_install_blacklist();
                                    linux_security.this.blacklist.execute((Void[]) null);
                                    Toast.makeText(linux_security.this.getBaseContext(), "Installed succesfully", 0).show();
                                }
                            });
                            alertDialog1.setNegativeButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.linux_security.2.2
                                @Override // android.content.DialogInterface.OnClickListener
                                public void onClick(DialogInterface dialog, int which) {
                                    linux_security.this.startActivity(new Intent("android.intent.action.INFO_BLACKLIST2"));
                                }
                            });
                            alertDialog1.show();
                            return;
                        }
                        AlertDialog.Builder alertDialog12 = new AlertDialog.Builder(linux_security.this);
                        alertDialog12.setTitle("Blacklist Actions...");
                        alertDialog12.setMessage("What do you want?");
                        alertDialog12.setIcon(R.drawable.terminal);
                        alertDialog12.setNeutralButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.linux_security.2.3
                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(DialogInterface dialog, int which) {
                                linux_security.this.startActivity(new Intent("android.intent.action.INFO_BLACKLIST2"));
                            }
                        });
                        alertDialog12.setPositiveButton("Uninstall", new DialogInterface.OnClickListener() { // from class: com.bugtroid.linux_security.2.4
                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(DialogInterface dialog, int which) {
                                try {
                                    Process move_file = Runtime.getRuntime().exec(new String[]{"su", "-c", "rm /data/data/com.bugtroid/.blacklist && rm -r /data/data/com.bugtroid/tools/security/blacklist"});
                                    move_file.waitFor();
                                    Toast.makeText(linux_security.this.getBaseContext(), "Uninstalled succesfully", 0).show();
                                } catch (Exception ex) {
                                    Log.i(null, "Error uninstalling", ex);
                                }
                            }
                        });
                        alertDialog12.setNegativeButton("Launch", new DialogInterface.OnClickListener() { // from class: com.bugtroid.linux_security.2.5
                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(DialogInterface dialog, int which) {
                                if (linux_security.this.estado[1].equals("Status: Not installed")) {
                                    Toast.makeText(linux_security.this.getApplicationContext(), "Please install requeriments, ConnectBot needs to be installed to work with this option! ", 1).show();
                                    return;
                                }
                                Intent LaunchIntent = linux_security.this.getPackageManager().getLaunchIntentForPackage("org.connectbot");
                                linux_security.this.startActivity(LaunchIntent);
                            }
                        });
                        alertDialog12.show();
                        return;
                    default:
                        return;
                }
            }
        };
        listView.setOnItemClickListener(itemClickListener);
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

    /* JADX INFO: Access modifiers changed from: private */
    public void file_install_blacklist() {
        InputStream in;
        OutputStream out;
        AssetManager assetManager = getAssets();
        String[] files = null;
        try {
            files = assetManager.list("blacklist");
        } catch (IOException e) {
            Log.e("tag", e.getMessage());
        }
        for (String filename : files) {
            try {
                in = assetManager.open("blacklist/" + filename);
                out = new FileOutputStream(String.valueOf(Environment.getExternalStorageDirectory().toString()) + "/Download/" + filename);
            } catch (Exception e2) {
                e = e2;
            }
            try {
                copyFile_blacklist(in, out);
                in.close();
                out.flush();
                out.close();
            } catch (Exception e3) {
                e = e3;
                Log.e("tag", e.getMessage());
            }
        }
    }

    private void copyFile_blacklist(InputStream in, OutputStream out) throws IOException {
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
