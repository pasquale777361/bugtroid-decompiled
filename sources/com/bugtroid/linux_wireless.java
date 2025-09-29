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
import android.support.v4.view.MotionEventCompat;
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
public class linux_wireless extends Activity {
    private Context context;
    String[] countries = {"Suite Aircrack-ng", "Airbase-ng", "Aireplay-ng", "Airserv-ng", "Besside-ng", "Ivstools", "Makeivs-ng", "Aircrack-ng", "Airdecloak-ng", "Airdecap-ng", "Airtun-ng", "Besside-ng-crawler", "Kstats", "Packetforge-ng"};
    int[] flags = {R.drawable.aircrack, R.drawable.aircrack, R.drawable.aircrack, R.drawable.aircrack, R.drawable.aircrack, R.drawable.aircrack, R.drawable.aircrack, R.drawable.aircrack, R.drawable.aircrack, R.drawable.aircrack, R.drawable.aircrack, R.drawable.aircrack, R.drawable.aircrack, R.drawable.aircrack, R.drawable.aircrack};
    String[] estado = {"", "", "", "", "", "", "", "", "", "", "", "", "", "", ""};
    AsyncTask<Void, Void, Void> suite = new AsyncTask<Void, Void, Void>() { // from class: com.bugtroid.linux_wireless.1
        private ProgressDialog pd;

        @Override // android.os.AsyncTask
        protected void onPreExecute() {
            this.pd = new ProgressDialog(linux_wireless.this.context);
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
                Process move_file = Runtime.getRuntime().exec(new String[]{"su", "-c", "cp /sdcard/Download/suite_aircrack /data/data/com.bugtroid/ && chmod 777 /data/data/com.bugtroid/suite_aircrack"});
                move_file.waitFor();
                Process udpflood_install = Runtime.getRuntime().exec(new String[]{"su", "-c", "sh /data/data/com.bugtroid/suite_aircrack"});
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
        String[] tools = {"/data/data/com.bugtroid/.suiteaircrack", "/data/data/com.bugtroid/.airbase-ng", "/data/data/com.bugtroid/.aireplay-ng", "/data/data/com.bugtroid/.airserv-ng", "/data/data/com.bugtroid/.besside-ng", "/data/data/com.bugtroid/.ivstools", "/data/data/com.bugtroid/.makeivs-ng", "/data/data/com.bugtroid/.aircrack-ng", "/data/data/com.bugtroid/.airdecloak-ng", "/data/data/com.bugtroid/.airdecap-ng", "/data/data/com.bugtroid/.airtun-ng", "/data/data/com.bugtroid/.besside-ng-crawler", "/data/data/com.bugtroid/.kstats", "/data/data/com.bugtroid/.packetforge-ng", "/data/data/org.connectbot"};
        for (int num = 0; num < tools.length; num++) {
            File file = new File(tools[num]);
            if (file.exists()) {
                this.estado[num] = "Status: Installed";
            } else {
                this.estado[num] = "Status: Not installed";
            }
        }
        List<HashMap<String, String>> aList = new ArrayList<>();
        for (int i = 0; i < 14; i++) {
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
        AdapterView.OnItemClickListener itemClickListener = new AdapterView.OnItemClickListener() { // from class: com.bugtroid.linux_wireless.2
            @Override // android.widget.AdapterView.OnItemClickListener
            public void onItemClick(AdapterView<?> parent, View container, int position, long id) {
                switch (position) {
                    case 0:
                        if (linux_wireless.this.estado[0].equals("Status: Not installed")) {
                            AlertDialog.Builder alertDialog1 = new AlertDialog.Builder(linux_wireless.this);
                            alertDialog1.setTitle("Suite Aircrack-ng Actions...");
                            alertDialog1.setMessage("What do you want?");
                            alertDialog1.setIcon(R.drawable.aircrack);
                            alertDialog1.setNeutralButton("Install", new DialogInterface.OnClickListener() { // from class: com.bugtroid.linux_wireless.2.1
                                @Override // android.content.DialogInterface.OnClickListener
                                public void onClick(DialogInterface dialog, int which) {
                                    linux_wireless.this.file_install_suite();
                                    linux_wireless.this.suite.execute((Void[]) null);
                                    Toast.makeText(linux_wireless.this.getBaseContext(), "Installed succesfully", 0).show();
                                }
                            });
                            alertDialog1.setNegativeButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.linux_wireless.2.2
                                @Override // android.content.DialogInterface.OnClickListener
                                public void onClick(DialogInterface dialog, int which) {
                                    linux_wireless.this.startActivity(new Intent("android.intent.action.INFO_SUITEAIRCRACK"));
                                }
                            });
                            alertDialog1.show();
                            return;
                        }
                        AlertDialog.Builder alertDialog12 = new AlertDialog.Builder(linux_wireless.this);
                        alertDialog12.setTitle("Suite Aircrack-ng Actions...");
                        alertDialog12.setMessage("What do you want?");
                        alertDialog12.setIcon(R.drawable.aircrack);
                        alertDialog12.setNeutralButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.linux_wireless.2.3
                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(DialogInterface dialog, int which) {
                                linux_wireless.this.startActivity(new Intent("android.intent.action.INFO_SUITEAIRCRACK"));
                            }
                        });
                        alertDialog12.setPositiveButton("Uninstall", new DialogInterface.OnClickListener() { // from class: com.bugtroid.linux_wireless.2.4
                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(DialogInterface dialog, int which) {
                                try {
                                    Process move_file = Runtime.getRuntime().exec(new String[]{"su", "-c", "rm /data/data/com.bugtroid/.suiteaircrack && rm -r /data/data/com.bugtroid/tools/802.11/wifi/aircrack-static"});
                                    move_file.waitFor();
                                    Process move_file1 = Runtime.getRuntime().exec(new String[]{"su", "-c", "rm /data/data/com.bugtroid/.air* && rm /data/data/com.bugtroid/.bess* && rm /data/data/com.bugtroid/.ivstools && rm /data/data/com.bugtroid/.kstats && rm /data/data/com.bugtroid/.makeivs-ng && rm /data/data/com.bugtroid/.packetforge-ng"});
                                    move_file1.waitFor();
                                    Toast.makeText(linux_wireless.this.getBaseContext(), "Uninstalled succesfully", 0).show();
                                } catch (Exception ex) {
                                    Log.i(null, "Error uninstalling", ex);
                                }
                            }
                        });
                        alertDialog12.show();
                        return;
                    case 1:
                        AlertDialog.Builder alertDialog2 = new AlertDialog.Builder(linux_wireless.this);
                        alertDialog2.setTitle("Airbase-ng Actions...");
                        alertDialog2.setMessage("What do you want?");
                        alertDialog2.setIcon(R.drawable.aircrack);
                        alertDialog2.setNeutralButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.linux_wireless.2.5
                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(DialogInterface dialog, int which) {
                                linux_wireless.this.startActivity(new Intent("android.intent.action.INFO_AIRBASE"));
                            }
                        });
                        alertDialog2.setNegativeButton("Launch", new DialogInterface.OnClickListener() { // from class: com.bugtroid.linux_wireless.2.6
                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(DialogInterface dialog, int which) {
                                if (linux_wireless.this.estado[14].equals("Status: Not installed")) {
                                    Toast.makeText(linux_wireless.this.getApplicationContext(), "ConnectBot needs to be installed to work with this tool.", 1).show();
                                    return;
                                }
                                Intent LaunchIntent = linux_wireless.this.getPackageManager().getLaunchIntentForPackage("org.connectbot");
                                linux_wireless.this.startActivity(LaunchIntent);
                            }
                        });
                        alertDialog2.show();
                        return;
                    case 2:
                        AlertDialog.Builder alertDialog3 = new AlertDialog.Builder(linux_wireless.this);
                        alertDialog3.setTitle("Aireplay-ng Actions...");
                        alertDialog3.setMessage("What do you want?");
                        alertDialog3.setIcon(R.drawable.aircrack);
                        alertDialog3.setNeutralButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.linux_wireless.2.7
                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(DialogInterface dialog, int which) {
                                linux_wireless.this.startActivity(new Intent("android.intent.action.INFO_AIREPLAY"));
                            }
                        });
                        alertDialog3.setNegativeButton("Launch", new DialogInterface.OnClickListener() { // from class: com.bugtroid.linux_wireless.2.8
                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(DialogInterface dialog, int which) {
                                if (linux_wireless.this.estado[14].equals("Status: Not installed")) {
                                    Toast.makeText(linux_wireless.this.getApplicationContext(), "ConnectBot needs to be installed to work with this tool.", 1).show();
                                    return;
                                }
                                Intent LaunchIntent = linux_wireless.this.getPackageManager().getLaunchIntentForPackage("org.connectbot");
                                linux_wireless.this.startActivity(LaunchIntent);
                            }
                        });
                        alertDialog3.show();
                        return;
                    case 3:
                        AlertDialog.Builder alertDialog4 = new AlertDialog.Builder(linux_wireless.this);
                        alertDialog4.setTitle("Airserv-ng Actions...");
                        alertDialog4.setMessage("What do you want?");
                        alertDialog4.setIcon(R.drawable.aircrack);
                        alertDialog4.setNeutralButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.linux_wireless.2.9
                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(DialogInterface dialog, int which) {
                                linux_wireless.this.startActivity(new Intent("android.intent.action.INFO_AIRSERV"));
                            }
                        });
                        alertDialog4.setNegativeButton("Launch", new DialogInterface.OnClickListener() { // from class: com.bugtroid.linux_wireless.2.10
                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(DialogInterface dialog, int which) {
                                if (linux_wireless.this.estado[14].equals("Status: Not installed")) {
                                    Toast.makeText(linux_wireless.this.getApplicationContext(), "ConnectBot needs to be installed to work with this tool.", 1).show();
                                    return;
                                }
                                Intent LaunchIntent = linux_wireless.this.getPackageManager().getLaunchIntentForPackage("org.connectbot");
                                linux_wireless.this.startActivity(LaunchIntent);
                            }
                        });
                        alertDialog4.show();
                        return;
                    case 4:
                        AlertDialog.Builder alertDialog5 = new AlertDialog.Builder(linux_wireless.this);
                        alertDialog5.setTitle("Besside-ng Actions...");
                        alertDialog5.setMessage("What do you want?");
                        alertDialog5.setIcon(R.drawable.aircrack);
                        alertDialog5.setNeutralButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.linux_wireless.2.11
                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(DialogInterface dialog, int which) {
                                linux_wireless.this.startActivity(new Intent("android.intent.action.INFO_BESSIDE"));
                            }
                        });
                        alertDialog5.setNegativeButton("Launch", new DialogInterface.OnClickListener() { // from class: com.bugtroid.linux_wireless.2.12
                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(DialogInterface dialog, int which) {
                                if (linux_wireless.this.estado[14].equals("Status: Not installed")) {
                                    Toast.makeText(linux_wireless.this.getApplicationContext(), "ConnectBot needs to be installed to work with this tool.", 1).show();
                                    return;
                                }
                                Intent LaunchIntent = linux_wireless.this.getPackageManager().getLaunchIntentForPackage("org.connectbot");
                                linux_wireless.this.startActivity(LaunchIntent);
                            }
                        });
                        alertDialog5.show();
                        return;
                    case 5:
                        AlertDialog.Builder alertDialog6 = new AlertDialog.Builder(linux_wireless.this);
                        alertDialog6.setTitle("Ivstools Actions...");
                        alertDialog6.setMessage("What do you want?");
                        alertDialog6.setIcon(R.drawable.aircrack);
                        alertDialog6.setNeutralButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.linux_wireless.2.13
                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(DialogInterface dialog, int which) {
                                linux_wireless.this.startActivity(new Intent("android.intent.action.INFO_IVSTOOLS"));
                            }
                        });
                        alertDialog6.setNegativeButton("Launch", new DialogInterface.OnClickListener() { // from class: com.bugtroid.linux_wireless.2.14
                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(DialogInterface dialog, int which) {
                                if (linux_wireless.this.estado[14].equals("Status: Not installed")) {
                                    Toast.makeText(linux_wireless.this.getApplicationContext(), "ConnectBot needs to be installed to work with this tool.", 1).show();
                                    return;
                                }
                                Intent LaunchIntent = linux_wireless.this.getPackageManager().getLaunchIntentForPackage("org.connectbot");
                                linux_wireless.this.startActivity(LaunchIntent);
                            }
                        });
                        alertDialog6.show();
                        return;
                    case 6:
                        AlertDialog.Builder alertDialog7 = new AlertDialog.Builder(linux_wireless.this);
                        alertDialog7.setTitle("Makeivs-ng Actions...");
                        alertDialog7.setMessage("What do you want?");
                        alertDialog7.setIcon(R.drawable.aircrack);
                        alertDialog7.setNeutralButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.linux_wireless.2.15
                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(DialogInterface dialog, int which) {
                                linux_wireless.this.startActivity(new Intent("android.intent.action.INFO_MAKEIVS"));
                            }
                        });
                        alertDialog7.setNegativeButton("Launch", new DialogInterface.OnClickListener() { // from class: com.bugtroid.linux_wireless.2.16
                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(DialogInterface dialog, int which) {
                                if (linux_wireless.this.estado[14].equals("Status: Not installed")) {
                                    Toast.makeText(linux_wireless.this.getApplicationContext(), "ConnectBot needs to be installed to work with this tool.", 1).show();
                                    return;
                                }
                                Intent LaunchIntent = linux_wireless.this.getPackageManager().getLaunchIntentForPackage("org.connectbot");
                                linux_wireless.this.startActivity(LaunchIntent);
                            }
                        });
                        alertDialog7.show();
                        return;
                    case MotionEventCompat.ACTION_HOVER_MOVE /* 7 */:
                        AlertDialog.Builder alertDialog8 = new AlertDialog.Builder(linux_wireless.this);
                        alertDialog8.setTitle("Aircrack-ng Actions...");
                        alertDialog8.setMessage("What do you want?");
                        alertDialog8.setIcon(R.drawable.aircrack);
                        alertDialog8.setNeutralButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.linux_wireless.2.17
                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(DialogInterface dialog, int which) {
                                linux_wireless.this.startActivity(new Intent("android.intent.action.INFO_AIRCRACK"));
                            }
                        });
                        alertDialog8.setNegativeButton("Launch", new DialogInterface.OnClickListener() { // from class: com.bugtroid.linux_wireless.2.18
                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(DialogInterface dialog, int which) {
                                if (linux_wireless.this.estado[14].equals("Status: Not installed")) {
                                    Toast.makeText(linux_wireless.this.getApplicationContext(), "ConnectBot needs to be installed to work with this tool.", 1).show();
                                    return;
                                }
                                Intent LaunchIntent = linux_wireless.this.getPackageManager().getLaunchIntentForPackage("org.connectbot");
                                linux_wireless.this.startActivity(LaunchIntent);
                            }
                        });
                        alertDialog8.show();
                        return;
                    case 8:
                        AlertDialog.Builder alertDialog9 = new AlertDialog.Builder(linux_wireless.this);
                        alertDialog9.setTitle("Airdecloak-ng Actions...");
                        alertDialog9.setMessage("What do you want?");
                        alertDialog9.setIcon(R.drawable.aircrack);
                        alertDialog9.setNeutralButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.linux_wireless.2.19
                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(DialogInterface dialog, int which) {
                                linux_wireless.this.startActivity(new Intent("android.intent.action.INFO_AIRDECLOAK"));
                            }
                        });
                        alertDialog9.setNegativeButton("Launch", new DialogInterface.OnClickListener() { // from class: com.bugtroid.linux_wireless.2.20
                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(DialogInterface dialog, int which) {
                                if (linux_wireless.this.estado[14].equals("Status: Not installed")) {
                                    Toast.makeText(linux_wireless.this.getApplicationContext(), "ConnectBot needs to be installed to work with this tool.", 1).show();
                                    return;
                                }
                                Intent LaunchIntent = linux_wireless.this.getPackageManager().getLaunchIntentForPackage("org.connectbot");
                                linux_wireless.this.startActivity(LaunchIntent);
                            }
                        });
                        alertDialog9.show();
                        return;
                    case MotionEventCompat.ACTION_HOVER_ENTER /* 9 */:
                        AlertDialog.Builder alertDialog15 = new AlertDialog.Builder(linux_wireless.this);
                        alertDialog15.setTitle("Airdecap-ng Actions...");
                        alertDialog15.setMessage("What do you want?");
                        alertDialog15.setIcon(R.drawable.aircrack);
                        alertDialog15.setNeutralButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.linux_wireless.2.21
                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(DialogInterface dialog, int which) {
                                linux_wireless.this.startActivity(new Intent("android.intent.action.INFO_AIRDECAP"));
                            }
                        });
                        alertDialog15.setNegativeButton("Launch", new DialogInterface.OnClickListener() { // from class: com.bugtroid.linux_wireless.2.22
                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(DialogInterface dialog, int which) {
                                if (linux_wireless.this.estado[14].equals("Status: Not installed")) {
                                    Toast.makeText(linux_wireless.this.getApplicationContext(), "ConnectBot needs to be installed to work with this tool.", 1).show();
                                    return;
                                }
                                Intent LaunchIntent = linux_wireless.this.getPackageManager().getLaunchIntentForPackage("org.connectbot");
                                linux_wireless.this.startActivity(LaunchIntent);
                            }
                        });
                        alertDialog15.show();
                        return;
                    case MotionEventCompat.ACTION_HOVER_EXIT /* 10 */:
                        AlertDialog.Builder alertDialog11 = new AlertDialog.Builder(linux_wireless.this);
                        alertDialog11.setTitle("Airtun-ng Actions...");
                        alertDialog11.setMessage("What do you want?");
                        alertDialog11.setIcon(R.drawable.aircrack);
                        alertDialog11.setNeutralButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.linux_wireless.2.23
                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(DialogInterface dialog, int which) {
                                linux_wireless.this.startActivity(new Intent("android.intent.action.INFO_AIRTUN"));
                            }
                        });
                        alertDialog11.setNegativeButton("Launch", new DialogInterface.OnClickListener() { // from class: com.bugtroid.linux_wireless.2.24
                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(DialogInterface dialog, int which) {
                                if (linux_wireless.this.estado[14].equals("Status: Not installed")) {
                                    Toast.makeText(linux_wireless.this.getApplicationContext(), "ConnectBot needs to be installed to work with this tool.", 1).show();
                                    return;
                                }
                                Intent LaunchIntent = linux_wireless.this.getPackageManager().getLaunchIntentForPackage("org.connectbot");
                                linux_wireless.this.startActivity(LaunchIntent);
                            }
                        });
                        alertDialog11.show();
                        return;
                    case 11:
                        AlertDialog.Builder alertDialog122 = new AlertDialog.Builder(linux_wireless.this);
                        alertDialog122.setTitle("Besside-ng-crawler Actions...");
                        alertDialog122.setMessage("What do you want?");
                        alertDialog122.setIcon(R.drawable.aircrack);
                        alertDialog122.setNeutralButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.linux_wireless.2.25
                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(DialogInterface dialog, int which) {
                                linux_wireless.this.startActivity(new Intent("android.intent.action.INFO_BESSIDECRAWLER"));
                            }
                        });
                        alertDialog122.setNegativeButton("Launch", new DialogInterface.OnClickListener() { // from class: com.bugtroid.linux_wireless.2.26
                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(DialogInterface dialog, int which) {
                                if (linux_wireless.this.estado[14].equals("Status: Not installed")) {
                                    Toast.makeText(linux_wireless.this.getApplicationContext(), "ConnectBot needs to be installed to work with this tool.", 1).show();
                                    return;
                                }
                                Intent LaunchIntent = linux_wireless.this.getPackageManager().getLaunchIntentForPackage("org.connectbot");
                                linux_wireless.this.startActivity(LaunchIntent);
                            }
                        });
                        alertDialog122.show();
                        return;
                    case 12:
                        AlertDialog.Builder alertDialog13 = new AlertDialog.Builder(linux_wireless.this);
                        alertDialog13.setTitle("Kstats Actions...");
                        alertDialog13.setMessage("What do you want?");
                        alertDialog13.setIcon(R.drawable.aircrack);
                        alertDialog13.setNeutralButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.linux_wireless.2.27
                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(DialogInterface dialog, int which) {
                                linux_wireless.this.startActivity(new Intent("android.intent.action.INFO_KSTATS"));
                            }
                        });
                        alertDialog13.setNegativeButton("Launch", new DialogInterface.OnClickListener() { // from class: com.bugtroid.linux_wireless.2.28
                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(DialogInterface dialog, int which) {
                                if (linux_wireless.this.estado[14].equals("Status: Not installed")) {
                                    Toast.makeText(linux_wireless.this.getApplicationContext(), "ConnectBot needs to be installed to work with this tool.", 1).show();
                                    return;
                                }
                                Intent LaunchIntent = linux_wireless.this.getPackageManager().getLaunchIntentForPackage("org.connectbot");
                                linux_wireless.this.startActivity(LaunchIntent);
                            }
                        });
                        alertDialog13.show();
                        return;
                    case 13:
                        AlertDialog.Builder alertDialog14 = new AlertDialog.Builder(linux_wireless.this);
                        alertDialog14.setTitle("Packetforge-ng Actions...");
                        alertDialog14.setMessage("What do you want?");
                        alertDialog14.setIcon(R.drawable.aircrack);
                        alertDialog14.setNeutralButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.linux_wireless.2.29
                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(DialogInterface dialog, int which) {
                                linux_wireless.this.startActivity(new Intent("android.intent.action.INFO_PACKETFORGE"));
                            }
                        });
                        alertDialog14.setNegativeButton("Launch", new DialogInterface.OnClickListener() { // from class: com.bugtroid.linux_wireless.2.30
                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(DialogInterface dialog, int which) {
                                if (linux_wireless.this.estado[14].equals("Status: Not installed")) {
                                    Toast.makeText(linux_wireless.this.getApplicationContext(), "ConnectBot needs to be installed to work with this tool.", 1).show();
                                    return;
                                }
                                Intent LaunchIntent = linux_wireless.this.getPackageManager().getLaunchIntentForPackage("org.connectbot");
                                linux_wireless.this.startActivity(LaunchIntent);
                            }
                        });
                        alertDialog14.show();
                        return;
                    default:
                        return;
                }
            }
        };
        listView.setOnItemClickListener(itemClickListener);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void file_install_suite() {
        InputStream in;
        OutputStream out;
        AssetManager assetManager = getAssets();
        String[] files = null;
        try {
            files = assetManager.list("suite_aircrack");
        } catch (IOException e) {
            Log.e("tag", e.getMessage());
        }
        for (String filename : files) {
            try {
                in = assetManager.open("suite_aircrack/" + filename);
                out = new FileOutputStream(String.valueOf(Environment.getExternalStorageDirectory().toString()) + "/Download/" + filename);
            } catch (Exception e2) {
                e = e2;
            }
            try {
                copyFile_suite(in, out);
                in.close();
                out.flush();
                out.close();
            } catch (Exception e3) {
                e = e3;
                Log.e("tag", e.getMessage());
            }
        }
    }

    private void copyFile_suite(InputStream in, OutputStream out) throws IOException {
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
