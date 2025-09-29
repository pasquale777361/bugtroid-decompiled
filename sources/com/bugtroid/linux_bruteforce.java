package com.bugtroid;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.AlertDialog;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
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
public class linux_bruteforce extends Activity {
    private Context context;
    String[] countries = {"Tftpbrute", "John the Ripper", "Ncrack"};
    int[] flags = {R.drawable.terminal, R.drawable.terminal, R.drawable.terminal};
    String[] estado = {"", "", "", ""};
    AsyncTask<Void, Void, Void> tftpbrute = new AsyncTask<Void, Void, Void>() { // from class: com.bugtroid.linux_bruteforce.1
        private ProgressDialog pd;

        @Override // android.os.AsyncTask
        protected void onPreExecute() {
            this.pd = new ProgressDialog(linux_bruteforce.this.context);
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
                Process move_file = Runtime.getRuntime().exec(new String[]{"su", "-c", "cp /sdcard/Download/tftpbrute /data/data/com.bugtroid/ && chmod 777 /data/data/com.bugtroid/tftpbrute"});
                move_file.waitFor();
                Process tftpbrute_install = Runtime.getRuntime().exec(new String[]{"su", "-c", "sh /data/data/com.bugtroid/tftpbrute"});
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
    AsyncTask<Void, Void, Void> john = new AsyncTask<Void, Void, Void>() { // from class: com.bugtroid.linux_bruteforce.2
        private ProgressDialog pd;

        @Override // android.os.AsyncTask
        protected void onPreExecute() {
            this.pd = new ProgressDialog(linux_bruteforce.this.context);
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
                Process move_file = Runtime.getRuntime().exec(new String[]{"su", "-c", "cp /sdcard/Download/john /data/data/com.bugtroid/ && chmod 777 /data/data/com.bugtroid/john"});
                move_file.waitFor();
                Process tftpbrute_install = Runtime.getRuntime().exec(new String[]{"su", "-c", "sh /data/data/com.bugtroid/john"});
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
    AsyncTask<Void, Void, Void> ncrack = new AsyncTask<Void, Void, Void>() { // from class: com.bugtroid.linux_bruteforce.3
        private ProgressDialog pd;

        @Override // android.os.AsyncTask
        protected void onPreExecute() {
            this.pd = new ProgressDialog(linux_bruteforce.this.context);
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
                Process move_file = Runtime.getRuntime().exec(new String[]{"su", "-c", "cp /sdcard/Download/ncrack /data/data/com.bugtroid/ && chmod 777 /data/data/com.bugtroid/ncrack"});
                move_file.waitFor();
                Process tftpbrute_install = Runtime.getRuntime().exec(new String[]{"su", "-c", "sh /data/data/com.bugtroid/ncrack"});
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
        String[] tools = {"/data/data/com.bugtroid/.tftpbrute", "/data/data/com.bugtroid/.john", "/data/data/com.bugtroid/.ncrack", "/data/data/org.connectbot"};
        for (int num = 0; num < tools.length; num++) {
            File file = new File(tools[num]);
            if (file.exists()) {
                this.estado[num] = "Status: Installed";
            } else {
                this.estado[num] = "Status: Not installed";
            }
        }
        List<HashMap<String, String>> aList = new ArrayList<>();
        for (int i = 0; i < 3; i++) {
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
        AdapterView.OnItemClickListener itemClickListener = new AdapterView.OnItemClickListener() { // from class: com.bugtroid.linux_bruteforce.4
            @Override // android.widget.AdapterView.OnItemClickListener
            public void onItemClick(AdapterView<?> parent, View container, int position, long id) {
                switch (position) {
                    case 0:
                        if (linux_bruteforce.this.estado[0].equals("Status: Not installed")) {
                            AlertDialog.Builder alertDialog1 = new AlertDialog.Builder(linux_bruteforce.this);
                            alertDialog1.setTitle("Tftpbrute Actions...");
                            alertDialog1.setMessage("What do you want?");
                            alertDialog1.setIcon(R.drawable.terminal);
                            alertDialog1.setNeutralButton("Install", new DialogInterface.OnClickListener() { // from class: com.bugtroid.linux_bruteforce.4.1
                                @Override // android.content.DialogInterface.OnClickListener
                                public void onClick(DialogInterface dialog, int which) {
                                    linux_bruteforce.this.file_install_tftpbrute();
                                    linux_bruteforce.this.tftpbrute.execute((Void[]) null);
                                    Toast.makeText(linux_bruteforce.this.getBaseContext(), "Installed succesfully", 0).show();
                                }
                            });
                            alertDialog1.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.linux_bruteforce.4.2
                                @Override // android.content.DialogInterface.OnClickListener
                                public void onClick(DialogInterface dialog, int which) {
                                    linux_bruteforce.this.startActivity(new Intent("android.intent.action.INFO_TFTPBRUTE"));
                                }
                            });
                            alertDialog1.show();
                            return;
                        }
                        AlertDialog.Builder alertDialog12 = new AlertDialog.Builder(linux_bruteforce.this);
                        alertDialog12.setTitle("Tftpbrute Actions...");
                        alertDialog12.setMessage("What do you want?");
                        alertDialog12.setIcon(R.drawable.terminal);
                        alertDialog12.setNeutralButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.linux_bruteforce.4.3
                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(DialogInterface dialog, int which) {
                                linux_bruteforce.this.startActivity(new Intent("android.intent.action.INFO_TFTPBRUTE"));
                            }
                        });
                        alertDialog12.setPositiveButton("Uninstall", new DialogInterface.OnClickListener() { // from class: com.bugtroid.linux_bruteforce.4.4
                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(DialogInterface dialog, int which) {
                                try {
                                    Process move_file = Runtime.getRuntime().exec(new String[]{"su", "-c", "rm /data/data/com.bugtroid/.tftpbrute && rm -r /data/data/com.bugtroid/tools/brute/tftpbrute"});
                                    move_file.waitFor();
                                    Toast.makeText(linux_bruteforce.this.getBaseContext(), "Uninstalled succesfully", 0).show();
                                } catch (Exception ex) {
                                    Log.i(null, "Error uninstalling", ex);
                                }
                            }
                        });
                        alertDialog12.setNegativeButton("Launch", new DialogInterface.OnClickListener() { // from class: com.bugtroid.linux_bruteforce.4.5
                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(DialogInterface dialog, int which) {
                                if (linux_bruteforce.this.estado[3].equals("Status: Not installed")) {
                                    Toast.makeText(linux_bruteforce.this.getApplicationContext(), "Please install requeriments, ConnectBot needs to be installed to work with this option! ", 1).show();
                                    return;
                                }
                                Intent LaunchIntent = linux_bruteforce.this.getPackageManager().getLaunchIntentForPackage("org.connectbot");
                                linux_bruteforce.this.startActivity(LaunchIntent);
                            }
                        });
                        alertDialog12.show();
                        return;
                    case 1:
                        if (linux_bruteforce.this.estado[1].equals("Status: Not installed")) {
                            AlertDialog.Builder alertDialog2 = new AlertDialog.Builder(linux_bruteforce.this);
                            alertDialog2.setTitle("John Actions...");
                            alertDialog2.setMessage("What do you want?");
                            alertDialog2.setIcon(R.drawable.terminal);
                            alertDialog2.setNeutralButton("Install", new DialogInterface.OnClickListener() { // from class: com.bugtroid.linux_bruteforce.4.6
                                @Override // android.content.DialogInterface.OnClickListener
                                public void onClick(DialogInterface dialog, int which) {
                                    linux_bruteforce.this.file_install_john();
                                    linux_bruteforce.this.john.execute((Void[]) null);
                                    Toast.makeText(linux_bruteforce.this.getBaseContext(), "Installed succesfully", 0).show();
                                }
                            });
                            alertDialog2.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.linux_bruteforce.4.7
                                @Override // android.content.DialogInterface.OnClickListener
                                public void onClick(DialogInterface dialog, int which) {
                                    linux_bruteforce.this.startActivity(new Intent("android.intent.action.INFO_JOHN"));
                                }
                            });
                            alertDialog2.show();
                            return;
                        }
                        AlertDialog.Builder alertDialog22 = new AlertDialog.Builder(linux_bruteforce.this);
                        alertDialog22.setTitle("John Actions...");
                        alertDialog22.setMessage("What do you want?");
                        alertDialog22.setIcon(R.drawable.terminal);
                        alertDialog22.setNeutralButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.linux_bruteforce.4.8
                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(DialogInterface dialog, int which) {
                                linux_bruteforce.this.startActivity(new Intent("android.intent.action.INFO_JOHN"));
                            }
                        });
                        alertDialog22.setPositiveButton("Uninstall", new DialogInterface.OnClickListener() { // from class: com.bugtroid.linux_bruteforce.4.9
                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(DialogInterface dialog, int which) {
                                try {
                                    Process move_file = Runtime.getRuntime().exec(new String[]{"su", "-c", "rm /data/data/com.bugtroid/.john && rm -r /data/data/com.bugtroid/tools/brute/john"});
                                    move_file.waitFor();
                                    Toast.makeText(linux_bruteforce.this.getBaseContext(), "Uninstalled succesfully", 0).show();
                                } catch (Exception ex) {
                                    Log.i(null, "Error uninstalling", ex);
                                }
                            }
                        });
                        alertDialog22.setNegativeButton("Launch", new DialogInterface.OnClickListener() { // from class: com.bugtroid.linux_bruteforce.4.10
                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(DialogInterface dialog, int which) {
                                Intent LaunchIntent = linux_bruteforce.this.getPackageManager().getLaunchIntentForPackage("org.connectbot");
                                linux_bruteforce.this.startActivity(LaunchIntent);
                            }
                        });
                        alertDialog22.show();
                        return;
                    case 2:
                        if (linux_bruteforce.this.estado[2].equals("Status: Not installed")) {
                            AlertDialog.Builder alertDialog3 = new AlertDialog.Builder(linux_bruteforce.this);
                            alertDialog3.setTitle("Ncrack Actions...");
                            alertDialog3.setMessage("What do you want?");
                            alertDialog3.setIcon(R.drawable.terminal);
                            alertDialog3.setNeutralButton("Install", new DialogInterface.OnClickListener() { // from class: com.bugtroid.linux_bruteforce.4.11
                                @Override // android.content.DialogInterface.OnClickListener
                                public void onClick(DialogInterface dialog, int which) {
                                    linux_bruteforce.this.file_install_ncrack();
                                    linux_bruteforce.this.ncrack.execute((Void[]) null);
                                    Toast.makeText(linux_bruteforce.this.getBaseContext(), "Installed succesfully", 0).show();
                                }
                            });
                            alertDialog3.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.linux_bruteforce.4.12
                                @Override // android.content.DialogInterface.OnClickListener
                                public void onClick(DialogInterface dialog, int which) {
                                    linux_bruteforce.this.startActivity(new Intent("android.intent.action.INFO_NCRACK"));
                                }
                            });
                            alertDialog3.show();
                            return;
                        }
                        AlertDialog.Builder alertDialog32 = new AlertDialog.Builder(linux_bruteforce.this);
                        alertDialog32.setTitle("Ncrack Actions...");
                        alertDialog32.setMessage("What do you want?");
                        alertDialog32.setIcon(R.drawable.terminal);
                        alertDialog32.setNeutralButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.linux_bruteforce.4.13
                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(DialogInterface dialog, int which) {
                                linux_bruteforce.this.startActivity(new Intent("android.intent.action.INFO_NCRACK"));
                            }
                        });
                        alertDialog32.setPositiveButton("Uninstall", new DialogInterface.OnClickListener() { // from class: com.bugtroid.linux_bruteforce.4.14
                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(DialogInterface dialog, int which) {
                                try {
                                    Process move_file = Runtime.getRuntime().exec(new String[]{"su", "-c", "rm /data/data/com.bugtroid/.ncrack && rm /sdcard/ncrack && rm -r /data/data/com.bugtroid/tools/brute/ncrack"});
                                    move_file.waitFor();
                                    Toast.makeText(linux_bruteforce.this.getBaseContext(), "Uninstalled succesfully", 0).show();
                                } catch (Exception ex) {
                                    Log.i(null, "Error uninstalling", ex);
                                }
                            }
                        });
                        alertDialog32.setNegativeButton("Launch", new DialogInterface.OnClickListener() { // from class: com.bugtroid.linux_bruteforce.4.15
                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(DialogInterface dialog, int which) {
                                Intent LaunchIntent = linux_bruteforce.this.getPackageManager().getLaunchIntentForPackage("org.connectbot");
                                linux_bruteforce.this.startActivity(LaunchIntent);
                            }
                        });
                        alertDialog32.show();
                        return;
                    default:
                        return;
                }
            }
        };
        listView.setOnItemClickListener(itemClickListener);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void file_install_tftpbrute() {
        InputStream in;
        OutputStream out;
        AssetManager assetManager = getAssets();
        String[] files = null;
        try {
            files = assetManager.list("tftpbrute");
        } catch (IOException e) {
            Log.e("tag", e.getMessage());
        }
        for (String filename : files) {
            try {
                in = assetManager.open("tftpbrute/" + filename);
                out = new FileOutputStream(String.valueOf(Environment.getExternalStorageDirectory().toString()) + "/Download/" + filename);
            } catch (Exception e2) {
                e = e2;
            }
            try {
                copyFile_tftpbrute(in, out);
                in.close();
                out.flush();
                out.close();
            } catch (Exception e3) {
                e = e3;
                Log.e("tag", e.getMessage());
            }
        }
    }

    private void copyFile_tftpbrute(InputStream in, OutputStream out) throws IOException {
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

    /* JADX INFO: Access modifiers changed from: private */
    public void file_install_john() {
        InputStream in;
        OutputStream out;
        AssetManager assetManager = getAssets();
        String[] files = null;
        try {
            files = assetManager.list("john");
        } catch (IOException e) {
            Log.e("tag", e.getMessage());
        }
        for (String filename : files) {
            try {
                in = assetManager.open("john/" + filename);
                out = new FileOutputStream(String.valueOf(Environment.getExternalStorageDirectory().toString()) + "/Download/" + filename);
            } catch (Exception e2) {
                e = e2;
            }
            try {
                copyFile_john(in, out);
                in.close();
                out.flush();
                out.close();
            } catch (Exception e3) {
                e = e3;
                Log.e("tag", e.getMessage());
            }
        }
    }

    private void copyFile_john(InputStream in, OutputStream out) throws IOException {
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

    /* JADX INFO: Access modifiers changed from: private */
    public void file_install_ncrack() {
        InputStream in;
        OutputStream out;
        AssetManager assetManager = getAssets();
        String[] files = null;
        try {
            files = assetManager.list("ncrack");
        } catch (IOException e) {
            Log.e("tag", e.getMessage());
        }
        for (String filename : files) {
            try {
                in = assetManager.open("ncrack/" + filename);
                out = new FileOutputStream(String.valueOf(Environment.getExternalStorageDirectory().toString()) + "/Download/" + filename);
            } catch (Exception e2) {
                e = e2;
            }
            try {
                copyFile_ncrack(in, out);
                in.close();
                out.flush();
                out.close();
            } catch (Exception e3) {
                e = e3;
                Log.e("tag", e.getMessage());
            }
        }
    }

    private void copyFile_ncrack(InputStream in, OutputStream out) throws IOException {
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
