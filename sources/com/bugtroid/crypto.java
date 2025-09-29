package com.bugtroid;

import android.app.Activity;
import android.app.AlertDialog;
import android.app.ProgressDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Bundle;
import android.os.Environment;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.SimpleAdapter;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.URL;
import java.net.URLConnection;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
/* loaded from: classes.dex */
public class crypto extends Activity {
    ProgressDialog dlDialog1;
    ProgressDialog dlDialog2;
    ProgressDialog dlDialog3;
    ProgressDialog dlDialog4;
    ProgressDialog dlDialog5;
    ProgressDialog dlDialog6;
    ProgressDialog dlDialog7;
    String path1 = Environment.getExternalStorageDirectory() + "/";
    String inet1 = "http://www.bugtraq-team.com:6013/android/tools/crypt/com.hobbyone.HashDroid-1.apk";
    String cachedir1 = "";
    String filename1 = "com.hobbyone.HashDroid-1.apk";
    String path2 = Environment.getExternalStorageDirectory() + "/";
    String inet2 = "http://www.bugtraq-team.com:6013/android/tools/crypt/com.ores.hash-1.apk";
    String cachedir2 = "";
    String filename2 = "com.ores.hash-1.apk";
    String path3 = Environment.getExternalStorageDirectory() + "/";
    String inet3 = "http://www.bugtraq-team.com:6013/android/tools/crypt/csh.cryptonite-1.apk";
    String cachedir3 = "";
    String filename3 = "csh.cryptonite-1.apk";
    String path4 = Environment.getExternalStorageDirectory() + "/";
    String inet4 = "http://www.bugtraq-team.com:6013/android/tools/crypt/org.thialfihar.android.apg-1.apk";
    String cachedir4 = "";
    String filename4 = "org.thialfihar.android.apg-1.apk";
    String path5 = Environment.getExternalStorageDirectory() + "/";
    String inet5 = "http://www.bugtraq-team.com:6013/android/tools/crypt/sites.mjwhitta.crypticsms-1.apk";
    String cachedir5 = "";
    String filename5 = "sites.mjwhitta.crypticsms-1.apk";
    String path6 = Environment.getExternalStorageDirectory() + "/";
    String inet6 = "http://www.bugtraq-team.com:6013/android/tools/crypt/aca.db.tool-1.apk";
    String cachedir6 = "";
    String filename6 = "aca.db.tool-1.apk";
    String path7 = Environment.getExternalStorageDirectory() + "/";
    String inet7 = "http://www.bugtraq-team.com:6013/android/tools/crypt/byrne.utilities.hashpass-1.apk";
    String cachedir7 = "";
    String filename7 = "byrne.utilities.hashpass-1.apk";
    String[] countries = {"HashDroid", "Hash decrypt", "Cryptonite", "APG", "CrypticSMS", "SQLCipher Decrypt/Encrypt", "HashPass"};
    int[] flags = {R.drawable.hashdroid, R.drawable.hashdecrypt, R.drawable.cryptonite, R.drawable.apg, R.drawable.crypticsms, R.drawable.sqlcipher, R.drawable.hashpass};
    String[] estado = {"", "", "", "", "", "", ""};

    @Override // android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.anonimato);
        String[] tools = {"com.hobbyone.HashDroid", "com.ores.hash", "csh.cryptonite", "org.thialfihar.android.apg", "sites.mjwhitta.crypticsms", "aca.db.tool", "byrne.utilities.hashpass"};
        for (int num = 0; num < tools.length; num++) {
            boolean installed = appInstalledOrNot(tools[num]);
            if (installed) {
                this.estado[num] = "Status: Installed";
            } else {
                this.estado[num] = "Status: Not installed";
            }
        }
        List<HashMap<String, String>> aList = new ArrayList<>();
        for (int i = 0; i < 7; i++) {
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
        AdapterView.OnItemClickListener itemClickListener = new AnonymousClass1();
        listView.setOnItemClickListener(itemClickListener);
    }

    /* renamed from: com.bugtroid.crypto$1  reason: invalid class name */
    /* loaded from: classes.dex */
    class AnonymousClass1 implements AdapterView.OnItemClickListener {
        AnonymousClass1() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> parent, View container, int position, long id) {
            switch (position) {
                case 0:
                    if (crypto.this.estado[0].equals("Status: Not installed")) {
                        AlertDialog.Builder alertDialog1 = new AlertDialog.Builder(crypto.this);
                        alertDialog1.setTitle("HashDroid Actions...");
                        alertDialog1.setMessage("What do you want?");
                        alertDialog1.setIcon(R.drawable.hashdroid);
                        alertDialog1.setNeutralButton("Install", new DialogInterface$OnClickListenerC02371());
                        alertDialog1.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.crypto.1.2
                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(DialogInterface dialog, int which) {
                                crypto.this.startActivity(new Intent("android.intent.action.INFO_HASHDROID"));
                            }
                        });
                        alertDialog1.show();
                        return;
                    }
                    AlertDialog.Builder alertDialog12 = new AlertDialog.Builder(crypto.this);
                    alertDialog12.setTitle("HashDroid Actions...");
                    alertDialog12.setMessage("What do you want?");
                    alertDialog12.setIcon(R.drawable.hashdroid);
                    alertDialog12.setNeutralButton("Uninstall", new DialogInterface.OnClickListener() { // from class: com.bugtroid.crypto.1.3
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Uri packageURI = Uri.parse("package:com.hobbyone.HashDroid");
                            Intent uninstallIntent = new Intent("android.intent.action.DELETE", packageURI);
                            crypto.this.startActivity(uninstallIntent);
                        }
                    });
                    alertDialog12.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.crypto.1.4
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            crypto.this.startActivity(new Intent("android.intent.action.INFO_HASHDROID"));
                        }
                    });
                    alertDialog12.setNegativeButton("Launch", new DialogInterface.OnClickListener() { // from class: com.bugtroid.crypto.1.5
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Intent LaunchIntent = crypto.this.getPackageManager().getLaunchIntentForPackage("com.hobbyone.HashDroid");
                            crypto.this.startActivity(LaunchIntent);
                        }
                    });
                    alertDialog12.show();
                    return;
                case 1:
                    if (crypto.this.estado[1].equals("Status: Not installed")) {
                        AlertDialog.Builder alertDialog2 = new AlertDialog.Builder(crypto.this);
                        alertDialog2.setTitle("Hash decrypt Actions...");
                        alertDialog2.setMessage("What do you want?");
                        alertDialog2.setIcon(R.drawable.hashdecrypt);
                        alertDialog2.setNeutralButton("Install", new AnonymousClass6());
                        alertDialog2.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.crypto.1.7
                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(DialogInterface dialog, int which) {
                                crypto.this.startActivity(new Intent("android.intent.action.INFO_HASHDECRYPT"));
                            }
                        });
                        alertDialog2.show();
                        return;
                    }
                    AlertDialog.Builder alertDialog22 = new AlertDialog.Builder(crypto.this);
                    alertDialog22.setTitle("Hash decrypt Actions...");
                    alertDialog22.setMessage("What do you want?");
                    alertDialog22.setIcon(R.drawable.hashdecrypt);
                    alertDialog22.setNeutralButton("Uninstall", new DialogInterface.OnClickListener() { // from class: com.bugtroid.crypto.1.8
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Uri packageURI = Uri.parse("package:com.ores.hash");
                            Intent uninstallIntent = new Intent("android.intent.action.DELETE", packageURI);
                            crypto.this.startActivity(uninstallIntent);
                        }
                    });
                    alertDialog22.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.crypto.1.9
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            crypto.this.startActivity(new Intent("android.intent.action.INFO_HASHDECRYPT"));
                        }
                    });
                    alertDialog22.setNegativeButton("Launch", new DialogInterface.OnClickListener() { // from class: com.bugtroid.crypto.1.10
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Intent LaunchIntent = crypto.this.getPackageManager().getLaunchIntentForPackage("com.ores.hash");
                            crypto.this.startActivity(LaunchIntent);
                        }
                    });
                    alertDialog22.show();
                    return;
                case 2:
                    if (crypto.this.estado[2].equals("Status: Not installed")) {
                        AlertDialog.Builder alertDialog3 = new AlertDialog.Builder(crypto.this);
                        alertDialog3.setTitle("Cryptonite Actions...");
                        alertDialog3.setMessage("What do you want?");
                        alertDialog3.setIcon(R.drawable.cryptonite);
                        alertDialog3.setNeutralButton("Install", new AnonymousClass11());
                        alertDialog3.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.crypto.1.12
                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(DialogInterface dialog, int which) {
                                crypto.this.startActivity(new Intent("android.intent.action.INFO_CRYPTONITE"));
                            }
                        });
                        alertDialog3.show();
                        return;
                    }
                    AlertDialog.Builder alertDialog32 = new AlertDialog.Builder(crypto.this);
                    alertDialog32.setTitle("Cryptonite Actions...");
                    alertDialog32.setMessage("What do you want?");
                    alertDialog32.setIcon(R.drawable.cryptonite);
                    alertDialog32.setNeutralButton("Uninstall", new DialogInterface.OnClickListener() { // from class: com.bugtroid.crypto.1.13
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Uri packageURI = Uri.parse("package:csh.cryptonite");
                            Intent uninstallIntent = new Intent("android.intent.action.DELETE", packageURI);
                            crypto.this.startActivity(uninstallIntent);
                        }
                    });
                    alertDialog32.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.crypto.1.14
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            crypto.this.startActivity(new Intent("android.intent.action.INFO_CRYPTONITE"));
                        }
                    });
                    alertDialog32.setNegativeButton("Launch", new DialogInterface.OnClickListener() { // from class: com.bugtroid.crypto.1.15
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Intent LaunchIntent = crypto.this.getPackageManager().getLaunchIntentForPackage("csh.cryptonite");
                            crypto.this.startActivity(LaunchIntent);
                        }
                    });
                    alertDialog32.show();
                    return;
                case 3:
                    if (crypto.this.estado[3].equals("Status: Not installed")) {
                        AlertDialog.Builder alertDialog4 = new AlertDialog.Builder(crypto.this);
                        alertDialog4.setTitle("APG Actions...");
                        alertDialog4.setMessage("What do you want?");
                        alertDialog4.setIcon(R.drawable.apg);
                        alertDialog4.setNeutralButton("Install", new AnonymousClass16());
                        alertDialog4.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.crypto.1.17
                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(DialogInterface dialog, int which) {
                                crypto.this.startActivity(new Intent("android.intent.action.INFO_APG"));
                            }
                        });
                        alertDialog4.show();
                        return;
                    }
                    AlertDialog.Builder alertDialog42 = new AlertDialog.Builder(crypto.this);
                    alertDialog42.setTitle("APG Actions...");
                    alertDialog42.setMessage("What do you want?");
                    alertDialog42.setIcon(R.drawable.apg);
                    alertDialog42.setNeutralButton("Uninstall", new DialogInterface.OnClickListener() { // from class: com.bugtroid.crypto.1.18
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Uri packageURI = Uri.parse("package:org.thialfihar.android.apg");
                            Intent uninstallIntent = new Intent("android.intent.action.DELETE", packageURI);
                            crypto.this.startActivity(uninstallIntent);
                        }
                    });
                    alertDialog42.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.crypto.1.19
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            crypto.this.startActivity(new Intent("android.intent.action.INFO_APG"));
                        }
                    });
                    alertDialog42.setNegativeButton("Launch", new DialogInterface.OnClickListener() { // from class: com.bugtroid.crypto.1.20
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Intent LaunchIntent = crypto.this.getPackageManager().getLaunchIntentForPackage("org.thialfihar.android.apg");
                            crypto.this.startActivity(LaunchIntent);
                        }
                    });
                    alertDialog42.show();
                    return;
                case 4:
                    if (crypto.this.estado[4].equals("Status: Not installed")) {
                        AlertDialog.Builder alertDialog5 = new AlertDialog.Builder(crypto.this);
                        alertDialog5.setTitle("CrypticSMS Actions...");
                        alertDialog5.setMessage("What do you want?");
                        alertDialog5.setIcon(R.drawable.crypticsms);
                        alertDialog5.setNeutralButton("Install", new AnonymousClass21());
                        alertDialog5.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.crypto.1.22
                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(DialogInterface dialog, int which) {
                                crypto.this.startActivity(new Intent("android.intent.action.INFO_CRYPTICSMS"));
                            }
                        });
                        alertDialog5.show();
                        return;
                    }
                    AlertDialog.Builder alertDialog52 = new AlertDialog.Builder(crypto.this);
                    alertDialog52.setTitle("CrypticSMS Actions...");
                    alertDialog52.setMessage("What do you want?");
                    alertDialog52.setIcon(R.drawable.crypticsms);
                    alertDialog52.setNeutralButton("Uninstall", new DialogInterface.OnClickListener() { // from class: com.bugtroid.crypto.1.23
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Uri packageURI = Uri.parse("package:sites.mjwhitta.crypticsms");
                            Intent uninstallIntent = new Intent("android.intent.action.DELETE", packageURI);
                            crypto.this.startActivity(uninstallIntent);
                        }
                    });
                    alertDialog52.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.crypto.1.24
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            crypto.this.startActivity(new Intent("android.intent.action.INFO_CRYPTICSMS"));
                        }
                    });
                    alertDialog52.setNegativeButton("Launch", new DialogInterface.OnClickListener() { // from class: com.bugtroid.crypto.1.25
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Intent LaunchIntent = crypto.this.getPackageManager().getLaunchIntentForPackage("sites.mjwhitta.crypticsms");
                            crypto.this.startActivity(LaunchIntent);
                        }
                    });
                    alertDialog52.show();
                    return;
                case 5:
                    if (crypto.this.estado[5].equals("Status: Not installed")) {
                        AlertDialog.Builder alertDialog6 = new AlertDialog.Builder(crypto.this);
                        alertDialog6.setTitle("SQLCipher Decrypt/Encrypt Actions...");
                        alertDialog6.setMessage("What do you want?");
                        alertDialog6.setIcon(R.drawable.sqlcipher);
                        alertDialog6.setNeutralButton("Install", new AnonymousClass26());
                        alertDialog6.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.crypto.1.27
                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(DialogInterface dialog, int which) {
                                crypto.this.startActivity(new Intent("android.intent.action.INFO_SQLCIPHER"));
                            }
                        });
                        alertDialog6.show();
                        return;
                    }
                    AlertDialog.Builder alertDialog62 = new AlertDialog.Builder(crypto.this);
                    alertDialog62.setTitle("SQLCipher Decrypt/Encrypt Actions...");
                    alertDialog62.setMessage("What do you want?");
                    alertDialog62.setIcon(R.drawable.sqlcipher);
                    alertDialog62.setNeutralButton("Uninstall", new DialogInterface.OnClickListener() { // from class: com.bugtroid.crypto.1.28
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Uri packageURI = Uri.parse("package:aca.db.tool");
                            Intent uninstallIntent = new Intent("android.intent.action.DELETE", packageURI);
                            crypto.this.startActivity(uninstallIntent);
                        }
                    });
                    alertDialog62.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.crypto.1.29
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            crypto.this.startActivity(new Intent("android.intent.action.INFO_SQLCIPHER"));
                        }
                    });
                    alertDialog62.setNegativeButton("Launch", new DialogInterface.OnClickListener() { // from class: com.bugtroid.crypto.1.30
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Intent LaunchIntent = crypto.this.getPackageManager().getLaunchIntentForPackage("aca.db.tool");
                            crypto.this.startActivity(LaunchIntent);
                        }
                    });
                    alertDialog62.show();
                    return;
                case 6:
                    if (crypto.this.estado[6].equals("Status: Not installed")) {
                        AlertDialog.Builder alertDialog7 = new AlertDialog.Builder(crypto.this);
                        alertDialog7.setTitle("HashPass Actions...");
                        alertDialog7.setMessage("What do you want?");
                        alertDialog7.setIcon(R.drawable.hashpass);
                        alertDialog7.setNeutralButton("Install", new AnonymousClass31());
                        alertDialog7.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.crypto.1.32
                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(DialogInterface dialog, int which) {
                                crypto.this.startActivity(new Intent("android.intent.action.INFO_HASHPASS"));
                            }
                        });
                        alertDialog7.show();
                        return;
                    }
                    AlertDialog.Builder alertDialog72 = new AlertDialog.Builder(crypto.this);
                    alertDialog72.setTitle("HashPass Actions...");
                    alertDialog72.setMessage("What do you want?");
                    alertDialog72.setIcon(R.drawable.hashpass);
                    alertDialog72.setNeutralButton("Uninstall", new DialogInterface.OnClickListener() { // from class: com.bugtroid.crypto.1.33
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Uri packageURI = Uri.parse("package:byrne.utilities.hashpass");
                            Intent uninstallIntent = new Intent("android.intent.action.DELETE", packageURI);
                            crypto.this.startActivity(uninstallIntent);
                        }
                    });
                    alertDialog72.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.crypto.1.34
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            crypto.this.startActivity(new Intent("android.intent.action.INFO_HASHPASS"));
                        }
                    });
                    alertDialog72.setNegativeButton("Launch", new DialogInterface.OnClickListener() { // from class: com.bugtroid.crypto.1.35
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Intent LaunchIntent = crypto.this.getPackageManager().getLaunchIntentForPackage("byrne.utilities.hashpass");
                            crypto.this.startActivity(LaunchIntent);
                        }
                    });
                    alertDialog72.show();
                    return;
                default:
                    return;
            }
        }

        /* renamed from: com.bugtroid.crypto$1$1  reason: invalid class name and collision with other inner class name */
        /* loaded from: classes.dex */
        class DialogInterface$OnClickListenerC02371 implements DialogInterface.OnClickListener {
            DialogInterface$OnClickListenerC02371() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                File getcache = crypto.this.getCacheDir();
                crypto.this.cachedir1 = getcache.getAbsolutePath();
                crypto.this.dlDialog1 = new ProgressDialog(crypto.this);
                crypto.this.dlDialog1.setProgressStyle(0);
                crypto.this.dlDialog1.setTitle("Downloading HashDroid");
                crypto.this.dlDialog1.setMessage("Connecting");
                crypto.this.dlDialog1.show();
                new Thread(new Runnable() { // from class: com.bugtroid.crypto.1.1.1
                    @Override // java.lang.Runnable
                    public void run() {
                        String filePath = crypto.this.path1;
                        final int ByteWritten = 0;
                        try {
                            URL fileUrl = new URL(crypto.this.inet1);
                            URLConnection URLConn = fileUrl.openConnection();
                            InputStream is = URLConn.getInputStream();
                            String fileName = crypto.this.inet1.substring(crypto.this.inet1.lastIndexOf("/") + 1);
                            File f = new File(filePath);
                            f.mkdirs();
                            String abs = String.valueOf(filePath) + fileName;
                            new File(abs);
                            OutputStream os = new BufferedOutputStream(new FileOutputStream(abs));
                            try {
                                byte[] buf = new byte[1024];
                                while (true) {
                                    int ByteRead = is.read(buf);
                                    if (ByteRead == -1) {
                                        crypto.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.crypto.1.1.1.2
                                            @Override // java.lang.Runnable
                                            public void run() {
                                                crypto.this.dlDialog1.setTitle("Starting...");
                                            }
                                        });
                                        is.close();
                                        os.flush();
                                        os.close();
                                        Thread.sleep(200L);
                                        crypto.this.dlDialog1.dismiss();
                                        Intent intent = new Intent("android.intent.action.VIEW");
                                        intent.setDataAndType(Uri.fromFile(new File(abs)), "application/vnd.android.package-archive");
                                        crypto.this.startActivity(intent);
                                        crypto.this.finish();
                                        return;
                                    }
                                    os.write(buf, 0, ByteRead);
                                    ByteWritten += ByteRead;
                                    crypto.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.crypto.1.1.1.1
                                        @Override // java.lang.Runnable
                                        public void run() {
                                            crypto.this.dlDialog1.setMessage(ByteWritten + " Bytes");
                                        }
                                    });
                                }
                            } catch (Exception e) {
                                e = e;
                                e.printStackTrace();
                            }
                        } catch (Exception e2) {
                            e = e2;
                        }
                    }
                }).start();
            }
        }

        /* renamed from: com.bugtroid.crypto$1$6  reason: invalid class name */
        /* loaded from: classes.dex */
        class AnonymousClass6 implements DialogInterface.OnClickListener {
            AnonymousClass6() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                File getcache = crypto.this.getCacheDir();
                crypto.this.cachedir2 = getcache.getAbsolutePath();
                crypto.this.dlDialog2 = new ProgressDialog(crypto.this);
                crypto.this.dlDialog2.setProgressStyle(0);
                crypto.this.dlDialog2.setTitle("Downloading  Hash decrypt");
                crypto.this.dlDialog2.setMessage("Connecting");
                crypto.this.dlDialog2.show();
                new Thread(new Runnable() { // from class: com.bugtroid.crypto.1.6.1
                    @Override // java.lang.Runnable
                    public void run() {
                        String filePath = crypto.this.path2;
                        final int ByteWritten = 0;
                        try {
                            URL fileUrl = new URL(crypto.this.inet2);
                            URLConnection URLConn = fileUrl.openConnection();
                            InputStream is = URLConn.getInputStream();
                            String fileName = crypto.this.inet2.substring(crypto.this.inet2.lastIndexOf("/") + 1);
                            File f = new File(filePath);
                            f.mkdirs();
                            String abs = String.valueOf(filePath) + fileName;
                            new File(abs);
                            OutputStream os = new BufferedOutputStream(new FileOutputStream(abs));
                            try {
                                byte[] buf = new byte[1024];
                                while (true) {
                                    int ByteRead = is.read(buf);
                                    if (ByteRead == -1) {
                                        crypto.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.crypto.1.6.1.2
                                            @Override // java.lang.Runnable
                                            public void run() {
                                                crypto.this.dlDialog2.setTitle("Starting...");
                                            }
                                        });
                                        is.close();
                                        os.flush();
                                        os.close();
                                        Thread.sleep(200L);
                                        crypto.this.dlDialog2.dismiss();
                                        Intent intent = new Intent("android.intent.action.VIEW");
                                        intent.setDataAndType(Uri.fromFile(new File(abs)), "application/vnd.android.package-archive");
                                        crypto.this.startActivity(intent);
                                        crypto.this.finish();
                                        return;
                                    }
                                    os.write(buf, 0, ByteRead);
                                    ByteWritten += ByteRead;
                                    crypto.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.crypto.1.6.1.1
                                        @Override // java.lang.Runnable
                                        public void run() {
                                            crypto.this.dlDialog2.setMessage(ByteWritten + " Bytes");
                                        }
                                    });
                                }
                            } catch (Exception e) {
                                e = e;
                                e.printStackTrace();
                            }
                        } catch (Exception e2) {
                            e = e2;
                        }
                    }
                }).start();
            }
        }

        /* renamed from: com.bugtroid.crypto$1$11  reason: invalid class name */
        /* loaded from: classes.dex */
        class AnonymousClass11 implements DialogInterface.OnClickListener {
            AnonymousClass11() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                File getcache = crypto.this.getCacheDir();
                crypto.this.cachedir3 = getcache.getAbsolutePath();
                crypto.this.dlDialog3 = new ProgressDialog(crypto.this);
                crypto.this.dlDialog3.setProgressStyle(0);
                crypto.this.dlDialog3.setTitle("Downloading Cryptonite");
                crypto.this.dlDialog3.setMessage("Connecting");
                crypto.this.dlDialog3.show();
                new Thread(new Runnable() { // from class: com.bugtroid.crypto.1.11.1
                    @Override // java.lang.Runnable
                    public void run() {
                        String filePath = crypto.this.path3;
                        final int ByteWritten = 0;
                        try {
                            URL fileUrl = new URL(crypto.this.inet3);
                            URLConnection URLConn = fileUrl.openConnection();
                            InputStream is = URLConn.getInputStream();
                            String fileName = crypto.this.inet3.substring(crypto.this.inet3.lastIndexOf("/") + 1);
                            File f = new File(filePath);
                            f.mkdirs();
                            String abs = String.valueOf(filePath) + fileName;
                            new File(abs);
                            OutputStream os = new BufferedOutputStream(new FileOutputStream(abs));
                            try {
                                byte[] buf = new byte[1024];
                                while (true) {
                                    int ByteRead = is.read(buf);
                                    if (ByteRead == -1) {
                                        crypto.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.crypto.1.11.1.2
                                            @Override // java.lang.Runnable
                                            public void run() {
                                                crypto.this.dlDialog3.setTitle("Starting");
                                            }
                                        });
                                        is.close();
                                        os.flush();
                                        os.close();
                                        Thread.sleep(200L);
                                        crypto.this.dlDialog3.dismiss();
                                        Intent intent = new Intent("android.intent.action.VIEW");
                                        intent.setDataAndType(Uri.fromFile(new File(abs)), "application/vnd.android.package-archive");
                                        crypto.this.startActivity(intent);
                                        crypto.this.finish();
                                        return;
                                    }
                                    os.write(buf, 0, ByteRead);
                                    ByteWritten += ByteRead;
                                    crypto.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.crypto.1.11.1.1
                                        @Override // java.lang.Runnable
                                        public void run() {
                                            crypto.this.dlDialog3.setMessage(ByteWritten + " Bytes");
                                        }
                                    });
                                }
                            } catch (Exception e) {
                                e = e;
                                e.printStackTrace();
                            }
                        } catch (Exception e2) {
                            e = e2;
                        }
                    }
                }).start();
            }
        }

        /* renamed from: com.bugtroid.crypto$1$16  reason: invalid class name */
        /* loaded from: classes.dex */
        class AnonymousClass16 implements DialogInterface.OnClickListener {
            AnonymousClass16() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                File getcache = crypto.this.getCacheDir();
                crypto.this.cachedir4 = getcache.getAbsolutePath();
                crypto.this.dlDialog4 = new ProgressDialog(crypto.this);
                crypto.this.dlDialog4.setProgressStyle(0);
                crypto.this.dlDialog4.setTitle("Downloading APG");
                crypto.this.dlDialog4.setMessage("Connecting");
                crypto.this.dlDialog4.show();
                new Thread(new Runnable() { // from class: com.bugtroid.crypto.1.16.1
                    @Override // java.lang.Runnable
                    public void run() {
                        String filePath = crypto.this.path4;
                        final int ByteWritten = 0;
                        try {
                            URL fileUrl = new URL(crypto.this.inet4);
                            URLConnection URLConn = fileUrl.openConnection();
                            InputStream is = URLConn.getInputStream();
                            String fileName = crypto.this.inet4.substring(crypto.this.inet4.lastIndexOf("/") + 1);
                            File f = new File(filePath);
                            f.mkdirs();
                            String abs = String.valueOf(filePath) + fileName;
                            new File(abs);
                            OutputStream os = new BufferedOutputStream(new FileOutputStream(abs));
                            try {
                                byte[] buf = new byte[1024];
                                while (true) {
                                    int ByteRead = is.read(buf);
                                    if (ByteRead == -1) {
                                        crypto.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.crypto.1.16.1.2
                                            @Override // java.lang.Runnable
                                            public void run() {
                                                crypto.this.dlDialog4.setTitle("Starting...");
                                            }
                                        });
                                        is.close();
                                        os.flush();
                                        os.close();
                                        Thread.sleep(200L);
                                        crypto.this.dlDialog4.dismiss();
                                        Intent intent = new Intent("android.intent.action.VIEW");
                                        intent.setDataAndType(Uri.fromFile(new File(abs)), "application/vnd.android.package-archive");
                                        crypto.this.startActivity(intent);
                                        crypto.this.finish();
                                        return;
                                    }
                                    os.write(buf, 0, ByteRead);
                                    ByteWritten += ByteRead;
                                    crypto.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.crypto.1.16.1.1
                                        @Override // java.lang.Runnable
                                        public void run() {
                                            crypto.this.dlDialog4.setMessage(ByteWritten + " Bytes");
                                        }
                                    });
                                }
                            } catch (Exception e) {
                                e = e;
                                e.printStackTrace();
                            }
                        } catch (Exception e2) {
                            e = e2;
                        }
                    }
                }).start();
            }
        }

        /* renamed from: com.bugtroid.crypto$1$21  reason: invalid class name */
        /* loaded from: classes.dex */
        class AnonymousClass21 implements DialogInterface.OnClickListener {
            AnonymousClass21() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                File getcache = crypto.this.getCacheDir();
                crypto.this.cachedir5 = getcache.getAbsolutePath();
                crypto.this.dlDialog5 = new ProgressDialog(crypto.this);
                crypto.this.dlDialog5.setProgressStyle(0);
                crypto.this.dlDialog5.setTitle("Downloading CrypticSMS");
                crypto.this.dlDialog5.setMessage("Connecting");
                crypto.this.dlDialog5.show();
                new Thread(new Runnable() { // from class: com.bugtroid.crypto.1.21.1
                    @Override // java.lang.Runnable
                    public void run() {
                        String filePath = crypto.this.path5;
                        final int ByteWritten = 0;
                        try {
                            URL fileUrl = new URL(crypto.this.inet5);
                            URLConnection URLConn = fileUrl.openConnection();
                            InputStream is = URLConn.getInputStream();
                            String fileName = crypto.this.inet5.substring(crypto.this.inet5.lastIndexOf("/") + 1);
                            File f = new File(filePath);
                            f.mkdirs();
                            String abs = String.valueOf(filePath) + fileName;
                            new File(abs);
                            OutputStream os = new BufferedOutputStream(new FileOutputStream(abs));
                            try {
                                byte[] buf = new byte[1024];
                                while (true) {
                                    int ByteRead = is.read(buf);
                                    if (ByteRead == -1) {
                                        crypto.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.crypto.1.21.1.2
                                            @Override // java.lang.Runnable
                                            public void run() {
                                                crypto.this.dlDialog5.setTitle("Starting...");
                                            }
                                        });
                                        is.close();
                                        os.flush();
                                        os.close();
                                        Thread.sleep(200L);
                                        crypto.this.dlDialog5.dismiss();
                                        Intent intent = new Intent("android.intent.action.VIEW");
                                        intent.setDataAndType(Uri.fromFile(new File(abs)), "application/vnd.android.package-archive");
                                        crypto.this.startActivity(intent);
                                        crypto.this.finish();
                                        return;
                                    }
                                    os.write(buf, 0, ByteRead);
                                    ByteWritten += ByteRead;
                                    crypto.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.crypto.1.21.1.1
                                        @Override // java.lang.Runnable
                                        public void run() {
                                            crypto.this.dlDialog5.setMessage(ByteWritten + " Bytes");
                                        }
                                    });
                                }
                            } catch (Exception e) {
                                e = e;
                                e.printStackTrace();
                            }
                        } catch (Exception e2) {
                            e = e2;
                        }
                    }
                }).start();
            }
        }

        /* renamed from: com.bugtroid.crypto$1$26  reason: invalid class name */
        /* loaded from: classes.dex */
        class AnonymousClass26 implements DialogInterface.OnClickListener {
            AnonymousClass26() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                File getcache = crypto.this.getCacheDir();
                crypto.this.cachedir6 = getcache.getAbsolutePath();
                crypto.this.dlDialog6 = new ProgressDialog(crypto.this);
                crypto.this.dlDialog6.setProgressStyle(0);
                crypto.this.dlDialog6.setTitle("Downloading SQLCipher Decrypt/Encrypt");
                crypto.this.dlDialog6.setMessage("Connecting");
                crypto.this.dlDialog6.show();
                new Thread(new Runnable() { // from class: com.bugtroid.crypto.1.26.1
                    @Override // java.lang.Runnable
                    public void run() {
                        String filePath = crypto.this.path6;
                        final int ByteWritten = 0;
                        try {
                            URL fileUrl = new URL(crypto.this.inet6);
                            URLConnection URLConn = fileUrl.openConnection();
                            InputStream is = URLConn.getInputStream();
                            String fileName = crypto.this.inet6.substring(crypto.this.inet6.lastIndexOf("/") + 1);
                            File f = new File(filePath);
                            f.mkdirs();
                            String abs = String.valueOf(filePath) + fileName;
                            new File(abs);
                            OutputStream os = new BufferedOutputStream(new FileOutputStream(abs));
                            try {
                                byte[] buf = new byte[1024];
                                while (true) {
                                    int ByteRead = is.read(buf);
                                    if (ByteRead == -1) {
                                        crypto.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.crypto.1.26.1.2
                                            @Override // java.lang.Runnable
                                            public void run() {
                                                crypto.this.dlDialog6.setTitle("Starting...");
                                            }
                                        });
                                        is.close();
                                        os.flush();
                                        os.close();
                                        Thread.sleep(200L);
                                        crypto.this.dlDialog6.dismiss();
                                        Intent intent = new Intent("android.intent.action.VIEW");
                                        intent.setDataAndType(Uri.fromFile(new File(abs)), "application/vnd.android.package-archive");
                                        crypto.this.startActivity(intent);
                                        crypto.this.finish();
                                        return;
                                    }
                                    os.write(buf, 0, ByteRead);
                                    ByteWritten += ByteRead;
                                    crypto.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.crypto.1.26.1.1
                                        @Override // java.lang.Runnable
                                        public void run() {
                                            crypto.this.dlDialog6.setMessage(ByteWritten + " Bytes");
                                        }
                                    });
                                }
                            } catch (Exception e) {
                                e = e;
                                e.printStackTrace();
                            }
                        } catch (Exception e2) {
                            e = e2;
                        }
                    }
                }).start();
            }
        }

        /* renamed from: com.bugtroid.crypto$1$31  reason: invalid class name */
        /* loaded from: classes.dex */
        class AnonymousClass31 implements DialogInterface.OnClickListener {
            AnonymousClass31() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                File getcache = crypto.this.getCacheDir();
                crypto.this.cachedir7 = getcache.getAbsolutePath();
                crypto.this.dlDialog7 = new ProgressDialog(crypto.this);
                crypto.this.dlDialog7.setProgressStyle(0);
                crypto.this.dlDialog7.setTitle("Downloading HashPass");
                crypto.this.dlDialog7.setMessage("Connecting");
                crypto.this.dlDialog7.show();
                new Thread(new Runnable() { // from class: com.bugtroid.crypto.1.31.1
                    @Override // java.lang.Runnable
                    public void run() {
                        String filePath = crypto.this.path7;
                        final int ByteWritten = 0;
                        try {
                            URL fileUrl = new URL(crypto.this.inet7);
                            URLConnection URLConn = fileUrl.openConnection();
                            InputStream is = URLConn.getInputStream();
                            String fileName = crypto.this.inet7.substring(crypto.this.inet7.lastIndexOf("/") + 1);
                            File f = new File(filePath);
                            f.mkdirs();
                            String abs = String.valueOf(filePath) + fileName;
                            new File(abs);
                            OutputStream os = new BufferedOutputStream(new FileOutputStream(abs));
                            try {
                                byte[] buf = new byte[1024];
                                while (true) {
                                    int ByteRead = is.read(buf);
                                    if (ByteRead == -1) {
                                        crypto.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.crypto.1.31.1.2
                                            @Override // java.lang.Runnable
                                            public void run() {
                                                crypto.this.dlDialog7.setTitle("Starting...");
                                            }
                                        });
                                        is.close();
                                        os.flush();
                                        os.close();
                                        Thread.sleep(200L);
                                        crypto.this.dlDialog7.dismiss();
                                        Intent intent = new Intent("android.intent.action.VIEW");
                                        intent.setDataAndType(Uri.fromFile(new File(abs)), "application/vnd.android.package-archive");
                                        crypto.this.startActivity(intent);
                                        crypto.this.finish();
                                        return;
                                    }
                                    os.write(buf, 0, ByteRead);
                                    ByteWritten += ByteRead;
                                    crypto.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.crypto.1.31.1.1
                                        @Override // java.lang.Runnable
                                        public void run() {
                                            crypto.this.dlDialog7.setMessage(ByteWritten + " Bytes");
                                        }
                                    });
                                }
                            } catch (Exception e) {
                                e = e;
                                e.printStackTrace();
                            }
                        } catch (Exception e2) {
                            e = e2;
                        }
                    }
                }).start();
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
