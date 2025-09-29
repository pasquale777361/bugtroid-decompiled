package com.bugtroid;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.ActivityManager;
import android.app.AlertDialog;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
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
public class linux_remote extends Activity {
    private Context context;
    String[] countries = {"Backnoya", "Bugback", "Flu"};
    int[] flags = {R.drawable.terminal, R.drawable.terminal, R.drawable.flu};
    String[] estado = {"", "", "", "", ""};
    String[] estado_apache = {""};
    AsyncTask<Void, Void, Void> backnoya = new AsyncTask<Void, Void, Void>() { // from class: com.bugtroid.linux_remote.1
        private ProgressDialog pd;

        @Override // android.os.AsyncTask
        protected void onPreExecute() {
            this.pd = new ProgressDialog(linux_remote.this.context);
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
                Process move_file = Runtime.getRuntime().exec(new String[]{"su", "-c", "cp /sdcard/Download/backnoya /data/data/com.bugtroid/ && chmod 777 /data/data/com.bugtroid/backnoya"});
                move_file.waitFor();
                Process udpflood_install = Runtime.getRuntime().exec(new String[]{"su", "-c", "sh /data/data/com.bugtroid/backnoya"});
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
    AsyncTask<Void, Void, Void> bugback = new AsyncTask<Void, Void, Void>() { // from class: com.bugtroid.linux_remote.2
        private ProgressDialog pd;

        @Override // android.os.AsyncTask
        protected void onPreExecute() {
            this.pd = new ProgressDialog(linux_remote.this.context);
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
                Process move_file = Runtime.getRuntime().exec(new String[]{"su", "-c", "cp /sdcard/Download/bugback /data/data/com.bugtroid/ && chmod 777 /data/data/com.bugtroid/bugback"});
                move_file.waitFor();
                Process udpflood_install = Runtime.getRuntime().exec(new String[]{"su", "-c", "sh /data/data/com.bugtroid/bugback"});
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
    AsyncTask<Void, Void, Void> flu = new AsyncTask<Void, Void, Void>() { // from class: com.bugtroid.linux_remote.3
        private ProgressDialog pd;

        @Override // android.os.AsyncTask
        protected void onPreExecute() {
            this.pd = new ProgressDialog(linux_remote.this.context);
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
                Process move_file = Runtime.getRuntime().exec(new String[]{"su", "-c", "cp /sdcard/Download/flu /data/data/com.bugtroid/ && chmod 777 /data/data/com.bugtroid/flu"});
                move_file.waitFor();
                Process udpflood_install = Runtime.getRuntime().exec(new String[]{"su", "-c", "sh /data/data/com.bugtroid/flu"});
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
        String[] tools = {"/data/data/com.bugtroid/.backnoya", "/data/data/com.bugtroid/.bugback", "/data/data/com.bugtroid/.flu", "/data/data/org.connectbot", "/data/data/com.ayansoft.androphp"};
        String[] process = {"com.ayansoft.androphp"};
        for (int num = 0; num < process.length; num++) {
            boolean installed = isNamedProcessRunning(process[num]);
            if (installed) {
                this.estado_apache[num] = "running";
            } else {
                this.estado_apache[num] = "not running";
            }
        }
        for (int num2 = 0; num2 < tools.length; num2++) {
            File file = new File(tools[num2]);
            if (file.exists()) {
                this.estado[num2] = "Status: Installed";
            } else {
                this.estado[num2] = "Status: Not installed";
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
        AdapterView.OnItemClickListener itemClickListener = new AdapterView.OnItemClickListener() { // from class: com.bugtroid.linux_remote.4
            @Override // android.widget.AdapterView.OnItemClickListener
            public void onItemClick(AdapterView<?> parent, View container, int position, long id) {
                switch (position) {
                    case 0:
                        if (linux_remote.this.estado[0].equals("Status: Not installed")) {
                            AlertDialog.Builder alertDialog1 = new AlertDialog.Builder(linux_remote.this);
                            alertDialog1.setTitle("Backnoya Actions...");
                            alertDialog1.setMessage("What do you want?");
                            alertDialog1.setIcon(R.drawable.terminal);
                            alertDialog1.setNeutralButton("Install", new DialogInterface.OnClickListener() { // from class: com.bugtroid.linux_remote.4.1
                                @Override // android.content.DialogInterface.OnClickListener
                                public void onClick(DialogInterface dialog, int which) {
                                    linux_remote.this.file_install_backnoya();
                                    linux_remote.this.backnoya.execute((Void[]) null);
                                    Toast.makeText(linux_remote.this.getBaseContext(), "Installed succesfully", 0).show();
                                }
                            });
                            alertDialog1.setNegativeButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.linux_remote.4.2
                                @Override // android.content.DialogInterface.OnClickListener
                                public void onClick(DialogInterface dialog, int which) {
                                    linux_remote.this.startActivity(new Intent("android.intent.action.INFO_BACKNOYA"));
                                }
                            });
                            alertDialog1.show();
                            return;
                        }
                        AlertDialog.Builder alertDialog12 = new AlertDialog.Builder(linux_remote.this);
                        alertDialog12.setTitle("Backnoya Actions...");
                        alertDialog12.setMessage("What do you want?");
                        alertDialog12.setIcon(R.drawable.terminal);
                        alertDialog12.setNeutralButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.linux_remote.4.3
                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(DialogInterface dialog, int which) {
                                linux_remote.this.startActivity(new Intent("android.intent.action.INFO_BACKNOYA"));
                            }
                        });
                        alertDialog12.setPositiveButton("Uninstall", new DialogInterface.OnClickListener() { // from class: com.bugtroid.linux_remote.4.4
                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(DialogInterface dialog, int which) {
                                try {
                                    Process move_file = Runtime.getRuntime().exec(new String[]{"su", "-c", "rm /data/data/com.bugtroid/.backnoya && rm /data/data/com.bugtroid/tools/remote/backdoors/backnoya.pl"});
                                    move_file.waitFor();
                                    Toast.makeText(linux_remote.this.getBaseContext(), "Uninstalled succesfully", 0).show();
                                } catch (Exception ex) {
                                    Log.i(null, "Error uninstalling", ex);
                                }
                            }
                        });
                        alertDialog12.setNegativeButton("Launch", new DialogInterface.OnClickListener() { // from class: com.bugtroid.linux_remote.4.5
                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(DialogInterface dialog, int which) {
                                if (linux_remote.this.estado[2].equals("Status: Not installed")) {
                                    Toast.makeText(linux_remote.this.getApplicationContext(), "Please install requeriments, ConnectBot needs to be installed to work with this option! ", 1).show();
                                    return;
                                }
                                Intent LaunchIntent = linux_remote.this.getPackageManager().getLaunchIntentForPackage("org.connectbot");
                                linux_remote.this.startActivity(LaunchIntent);
                            }
                        });
                        alertDialog12.show();
                        return;
                    case 1:
                        if (linux_remote.this.estado[1].equals("Status: Not installed")) {
                            AlertDialog.Builder alertDialog2 = new AlertDialog.Builder(linux_remote.this);
                            alertDialog2.setTitle("Bugback Actions...");
                            alertDialog2.setMessage("What do you want?");
                            alertDialog2.setIcon(R.drawable.terminal);
                            alertDialog2.setNeutralButton("Install", new DialogInterface.OnClickListener() { // from class: com.bugtroid.linux_remote.4.6
                                @Override // android.content.DialogInterface.OnClickListener
                                public void onClick(DialogInterface dialog, int which) {
                                    linux_remote.this.file_install_bugback();
                                    linux_remote.this.bugback.execute((Void[]) null);
                                    Toast.makeText(linux_remote.this.getBaseContext(), "Installed succesfully", 0).show();
                                }
                            });
                            alertDialog2.setNegativeButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.linux_remote.4.7
                                @Override // android.content.DialogInterface.OnClickListener
                                public void onClick(DialogInterface dialog, int which) {
                                    linux_remote.this.startActivity(new Intent("android.intent.action.INFO_BUGBACK"));
                                }
                            });
                            alertDialog2.show();
                            return;
                        }
                        AlertDialog.Builder alertDialog22 = new AlertDialog.Builder(linux_remote.this);
                        alertDialog22.setTitle("Bugback Actions...");
                        alertDialog22.setMessage("What do you want?");
                        alertDialog22.setIcon(R.drawable.terminal);
                        alertDialog22.setNeutralButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.linux_remote.4.8
                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(DialogInterface dialog, int which) {
                                linux_remote.this.startActivity(new Intent("android.intent.action.INFO_BUGBACK"));
                            }
                        });
                        alertDialog22.setPositiveButton("Uninstall", new DialogInterface.OnClickListener() { // from class: com.bugtroid.linux_remote.4.9
                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(DialogInterface dialog, int which) {
                                try {
                                    Process move_file = Runtime.getRuntime().exec(new String[]{"su", "-c", "rm /data/data/com.bugtroid/.bugback && rm /data/data/com.bugtroid/tools/remote/backdoors/bugback.pl"});
                                    move_file.waitFor();
                                    Toast.makeText(linux_remote.this.getBaseContext(), "Uninstalled succesfully", 0).show();
                                } catch (Exception ex) {
                                    Log.i(null, "Error uninstalling", ex);
                                }
                            }
                        });
                        alertDialog22.setNegativeButton("Launch", new DialogInterface.OnClickListener() { // from class: com.bugtroid.linux_remote.4.10
                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(DialogInterface dialog, int which) {
                                if (linux_remote.this.estado[2].equals("Status: Not installed")) {
                                    Toast.makeText(linux_remote.this.getApplicationContext(), "Please install requeriments, ConnectBot needs to be installed to work with this option! ", 1).show();
                                    return;
                                }
                                Intent LaunchIntent = linux_remote.this.getPackageManager().getLaunchIntentForPackage("org.connectbot");
                                linux_remote.this.startActivity(LaunchIntent);
                            }
                        });
                        alertDialog22.show();
                        return;
                    case 2:
                        if (linux_remote.this.estado[2].equals("Status: Not installed")) {
                            AlertDialog.Builder alertDialog3 = new AlertDialog.Builder(linux_remote.this);
                            alertDialog3.setTitle("Flu Actions...");
                            alertDialog3.setMessage("What do you want?");
                            alertDialog3.setIcon(R.drawable.flu);
                            alertDialog3.setNeutralButton("Install", new DialogInterface.OnClickListener() { // from class: com.bugtroid.linux_remote.4.11
                                @Override // android.content.DialogInterface.OnClickListener
                                public void onClick(DialogInterface dialog, int which) {
                                    if (linux_remote.this.estado[4].equals("Status: Not installed")) {
                                        Toast.makeText(linux_remote.this.getApplicationContext(), "Please install PHP+Mysql interpreter, PHP+Mysql needs to be installed to work with this option! ", 1).show();
                                    } else if (linux_remote.this.estado_apache[0].equals("not running")) {
                                        Toast.makeText(linux_remote.this.getApplicationContext(), "AndroPHP needs to be running to install flu correctly, go to your menu and run it", 1).show();
                                    } else {
                                        linux_remote.this.file_install_flu();
                                        linux_remote.this.flu.execute((Void[]) null);
                                        Toast.makeText(linux_remote.this.getBaseContext(), "Installed succesfully", 0).show();
                                    }
                                }
                            });
                            alertDialog3.setNegativeButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.linux_remote.4.12
                                @Override // android.content.DialogInterface.OnClickListener
                                public void onClick(DialogInterface dialog, int which) {
                                    linux_remote.this.startActivity(new Intent("android.intent.action.INFO_FLU"));
                                }
                            });
                            alertDialog3.show();
                            return;
                        }
                        AlertDialog.Builder alertDialog32 = new AlertDialog.Builder(linux_remote.this);
                        alertDialog32.setTitle("Flu Actions...");
                        alertDialog32.setMessage("What do you want?");
                        alertDialog32.setIcon(R.drawable.flu);
                        alertDialog32.setNeutralButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.linux_remote.4.13
                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(DialogInterface dialog, int which) {
                                linux_remote.this.startActivity(new Intent("android.intent.action.INFO_FLU"));
                            }
                        });
                        alertDialog32.setPositiveButton("Uninstall", new DialogInterface.OnClickListener() { // from class: com.bugtroid.linux_remote.4.14
                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(DialogInterface dialog, int which) {
                                try {
                                    Process move_file = Runtime.getRuntime().exec(new String[]{"su", "-c", "rm /data/data/com.bugtroid/.flu && rm -r /sdcard/www/flu"});
                                    move_file.waitFor();
                                    Toast.makeText(linux_remote.this.getBaseContext(), "Uninstalled succesfully", 0).show();
                                } catch (Exception ex) {
                                    Log.i(null, "Error uninstalling", ex);
                                }
                            }
                        });
                        alertDialog32.setNegativeButton("Launch", new DialogInterface.OnClickListener() { // from class: com.bugtroid.linux_remote.4.15
                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(DialogInterface dialog, int which) {
                                Intent intent = new Intent("android.intent.action.VIEW", Uri.parse("http://127.0.0.1:8080/flu"));
                                linux_remote.this.startActivity(intent);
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

    boolean isNamedProcessRunning(String processName) {
        if (processName == null) {
            return false;
        }
        ActivityManager manager = (ActivityManager) getSystemService("activity");
        List<ActivityManager.RunningAppProcessInfo> processes = manager.getRunningAppProcesses();
        for (ActivityManager.RunningAppProcessInfo process : processes) {
            if (processName.equals(process.processName)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void file_install_backnoya() {
        InputStream in;
        OutputStream out;
        AssetManager assetManager = getAssets();
        String[] files = null;
        try {
            files = assetManager.list("backnoya");
        } catch (IOException e) {
            Log.e("tag", e.getMessage());
        }
        for (String filename : files) {
            try {
                in = assetManager.open("backnoya/" + filename);
                out = new FileOutputStream(String.valueOf(Environment.getExternalStorageDirectory().toString()) + "/Download/" + filename);
            } catch (Exception e2) {
                e = e2;
            }
            try {
                copyFile_backnoya(in, out);
                in.close();
                out.flush();
                out.close();
            } catch (Exception e3) {
                e = e3;
                Log.e("tag", e.getMessage());
            }
        }
    }

    private void copyFile_backnoya(InputStream in, OutputStream out) throws IOException {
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
    public void file_install_bugback() {
        InputStream in;
        OutputStream out;
        AssetManager assetManager = getAssets();
        String[] files = null;
        try {
            files = assetManager.list("bugback");
        } catch (IOException e) {
            Log.e("tag", e.getMessage());
        }
        for (String filename : files) {
            try {
                in = assetManager.open("bugback/" + filename);
                out = new FileOutputStream(String.valueOf(Environment.getExternalStorageDirectory().toString()) + "/Download/" + filename);
            } catch (Exception e2) {
                e = e2;
            }
            try {
                copyFile_bugback(in, out);
                in.close();
                out.flush();
                out.close();
            } catch (Exception e3) {
                e = e3;
                Log.e("tag", e.getMessage());
            }
        }
    }

    private void copyFile_bugback(InputStream in, OutputStream out) throws IOException {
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
    public void file_install_flu() {
        InputStream in;
        OutputStream out;
        AssetManager assetManager = getAssets();
        String[] files = null;
        try {
            files = assetManager.list("flu");
        } catch (IOException e) {
            Log.e("tag", e.getMessage());
        }
        for (String filename : files) {
            try {
                in = assetManager.open("flu/" + filename);
                out = new FileOutputStream(String.valueOf(Environment.getExternalStorageDirectory().toString()) + "/Download/" + filename);
            } catch (Exception e2) {
                e = e2;
            }
            try {
                copyFile_flu(in, out);
                in.close();
                out.flush();
                out.close();
            } catch (Exception e3) {
                e = e3;
                Log.e("tag", e.getMessage());
            }
        }
    }

    private void copyFile_flu(InputStream in, OutputStream out) throws IOException {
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
