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
public class av extends Activity {
    ProgressDialog dlDialog1;
    ProgressDialog dlDialog2;
    ProgressDialog dlDialog3;
    ProgressDialog dlDialog4;
    ProgressDialog dlDialog5;
    ProgressDialog dlDialog6;
    ProgressDialog dlDialog7;
    String path1 = Environment.getExternalStorageDirectory() + "/";
    String inet1 = "http://www.bugtraq-team.com:6013/android/tools/av/com.virustotal-1.apk";
    String cachedir1 = "";
    String filename1 = "com.virustotal-1.apk";
    String path2 = Environment.getExternalStorageDirectory() + "/";
    String inet2 = "http://www.bugtraq-team.com:6013/android/tools/av/com.zoner.android.antivirus-1.apk";
    String cachedir2 = "";
    String filename2 = "com.zoner.android.antivirus-1.apk";
    String path3 = Environment.getExternalStorageDirectory() + "/";
    String inet3 = "http://www.bugtraq-team.com:6013/android/tools/av/com.zrgiu.antivirus-1.apk";
    String cachedir3 = "";
    String filename3 = "com.zrgiu.antivirus-1.apk";
    String path4 = Environment.getExternalStorageDirectory() + "/";
    String inet4 = "http://www.bugtraq-team.com:6013/android/tools/av/com.drweb-2.apk";
    String cachedir4 = "";
    String filename4 = "com.drweb-2.apk";
    String path5 = Environment.getExternalStorageDirectory() + "/";
    String inet5 = "http://www.bugtraq-team.com:6013/android/tools/av/com.avast.android.mobilesecurity-1.apk";
    String cachedir5 = "";
    String filename5 = "com.avast.android.mobilesecurity-1.apk";
    String path6 = Environment.getExternalStorageDirectory() + "/";
    String inet6 = "http://www.bugtraq-team.com:6013/android/tools/av/com.avira.android-1.apk";
    String cachedir6 = "";
    String filename6 = "com.avira.android-1.apk";
    String path7 = Environment.getExternalStorageDirectory() + "/";
    String inet7 = "http://www.bugtraq-team.com:6013/android/tools/av/com.avira.android.telblocker-1.apk";
    String cachedir7 = "";
    String filename7 = "com.avira.android.telblocker-1.apk";
    String[] countries = {"VirusTotal", "Zoner Antivirus", "Antivirus", "Dr Web", "Avast", "Avira", "Avira USSD"};
    int[] flags = {R.drawable.virustotal, R.drawable.zonerantivirus, R.drawable.antivirus, R.drawable.drweb, R.drawable.avast, R.drawable.avira, R.drawable.avira};
    String[] estado = {"", "", "", "", "", "", ""};

    @Override // android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.anonimato);
        String[] tools = {"com.virustotal", "com.zoner.android.antivirus", "com.zrgiu.antivirus", "com.drweb", "com.avast.android.mobilesecurity", "com.avira.android", "com.avira.android.telblocker"};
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

    /* renamed from: com.bugtroid.av$1  reason: invalid class name */
    /* loaded from: classes.dex */
    class AnonymousClass1 implements AdapterView.OnItemClickListener {
        AnonymousClass1() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> parent, View container, int position, long id) {
            switch (position) {
                case 0:
                    if (av.this.estado[0].equals("Status: Not installed")) {
                        AlertDialog.Builder alertDialog1 = new AlertDialog.Builder(av.this);
                        alertDialog1.setTitle("Virustotal Actions...");
                        alertDialog1.setMessage("What do you want?");
                        alertDialog1.setIcon(R.drawable.virustotal);
                        alertDialog1.setNeutralButton("Install", new DialogInterface$OnClickListenerC02151());
                        alertDialog1.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.av.1.2
                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(DialogInterface dialog, int which) {
                                av.this.startActivity(new Intent("android.intent.action.INFO_VIRUSTOTAL"));
                            }
                        });
                        alertDialog1.show();
                        return;
                    }
                    AlertDialog.Builder alertDialog12 = new AlertDialog.Builder(av.this);
                    alertDialog12.setTitle("Virustotal Actions...");
                    alertDialog12.setMessage("What do you want?");
                    alertDialog12.setIcon(R.drawable.virustotal);
                    alertDialog12.setNeutralButton("Uninstall", new DialogInterface.OnClickListener() { // from class: com.bugtroid.av.1.3
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Uri packageURI = Uri.parse("package:com.virustotal");
                            Intent uninstallIntent = new Intent("android.intent.action.DELETE", packageURI);
                            av.this.startActivity(uninstallIntent);
                        }
                    });
                    alertDialog12.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.av.1.4
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            av.this.startActivity(new Intent("android.intent.action.INFO_VIRUSTOTAL"));
                        }
                    });
                    alertDialog12.setNegativeButton("Launch", new DialogInterface.OnClickListener() { // from class: com.bugtroid.av.1.5
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Intent LaunchIntent = av.this.getPackageManager().getLaunchIntentForPackage("com.virustotal");
                            av.this.startActivity(LaunchIntent);
                        }
                    });
                    alertDialog12.show();
                    return;
                case 1:
                    if (av.this.estado[1].equals("Status: Not installed")) {
                        AlertDialog.Builder alertDialog2 = new AlertDialog.Builder(av.this);
                        alertDialog2.setTitle("Zoner antivirus Actions...");
                        alertDialog2.setMessage("What do you want?");
                        alertDialog2.setIcon(R.drawable.zonerantivirus);
                        alertDialog2.setNeutralButton("Install", new AnonymousClass6());
                        alertDialog2.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.av.1.7
                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(DialogInterface dialog, int which) {
                                av.this.startActivity(new Intent("android.intent.action.INFO_ZONERANTIVIRUS"));
                            }
                        });
                        alertDialog2.show();
                        return;
                    }
                    AlertDialog.Builder alertDialog22 = new AlertDialog.Builder(av.this);
                    alertDialog22.setTitle("Zoner Antivirus Actions...");
                    alertDialog22.setMessage("What do you want?");
                    alertDialog22.setIcon(R.drawable.zonerantivirus);
                    alertDialog22.setNeutralButton("Uninstall", new DialogInterface.OnClickListener() { // from class: com.bugtroid.av.1.8
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Uri packageURI = Uri.parse("package:com.zoner.android.antivirus");
                            Intent uninstallIntent = new Intent("android.intent.action.DELETE", packageURI);
                            av.this.startActivity(uninstallIntent);
                        }
                    });
                    alertDialog22.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.av.1.9
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            av.this.startActivity(new Intent("android.intent.action.INFO_ZONERANTIVIRUS"));
                        }
                    });
                    alertDialog22.setNegativeButton("Launch", new DialogInterface.OnClickListener() { // from class: com.bugtroid.av.1.10
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Intent LaunchIntent = av.this.getPackageManager().getLaunchIntentForPackage("com.zoner.android.antivirus");
                            av.this.startActivity(LaunchIntent);
                        }
                    });
                    alertDialog22.show();
                    return;
                case 2:
                    if (av.this.estado[2].equals("Status: Not installed")) {
                        AlertDialog.Builder alertDialog3 = new AlertDialog.Builder(av.this);
                        alertDialog3.setTitle("Antivirus Actions...");
                        alertDialog3.setMessage("What do you want?");
                        alertDialog3.setIcon(R.drawable.antivirus);
                        alertDialog3.setNeutralButton("Install", new AnonymousClass11());
                        alertDialog3.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.av.1.12
                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(DialogInterface dialog, int which) {
                                av.this.startActivity(new Intent("android.intent.action.INFO_ANTIVIRUS"));
                            }
                        });
                        alertDialog3.show();
                        return;
                    }
                    AlertDialog.Builder alertDialog32 = new AlertDialog.Builder(av.this);
                    alertDialog32.setTitle("Antivirus Actions...");
                    alertDialog32.setMessage("What do you want?");
                    alertDialog32.setIcon(R.drawable.antivirus);
                    alertDialog32.setNeutralButton("Uninstall", new DialogInterface.OnClickListener() { // from class: com.bugtroid.av.1.13
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Uri packageURI = Uri.parse("package:com.zrgiu.antivirus");
                            Intent uninstallIntent = new Intent("android.intent.action.DELETE", packageURI);
                            av.this.startActivity(uninstallIntent);
                        }
                    });
                    alertDialog32.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.av.1.14
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            av.this.startActivity(new Intent("android.intent.action.INFO_ANTIVIRUS"));
                        }
                    });
                    alertDialog32.setNegativeButton("Launch", new DialogInterface.OnClickListener() { // from class: com.bugtroid.av.1.15
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Intent LaunchIntent = av.this.getPackageManager().getLaunchIntentForPackage("com.zrgiu.antivirus");
                            av.this.startActivity(LaunchIntent);
                        }
                    });
                    alertDialog32.show();
                    return;
                case 3:
                    if (av.this.estado[3].equals("Status: Not installed")) {
                        AlertDialog.Builder alertDialog4 = new AlertDialog.Builder(av.this);
                        alertDialog4.setTitle("Dr Web Actions...");
                        alertDialog4.setMessage("What do you want?");
                        alertDialog4.setIcon(R.drawable.antivirus);
                        alertDialog4.setNeutralButton("Install", new AnonymousClass16());
                        alertDialog4.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.av.1.17
                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(DialogInterface dialog, int which) {
                                av.this.startActivity(new Intent("android.intent.action.INFO_DRWEB"));
                            }
                        });
                        alertDialog4.show();
                        return;
                    }
                    AlertDialog.Builder alertDialog42 = new AlertDialog.Builder(av.this);
                    alertDialog42.setTitle("Dr Web Actions...");
                    alertDialog42.setMessage("What do you want?");
                    alertDialog42.setIcon(R.drawable.drweb);
                    alertDialog42.setNeutralButton("Uninstall", new DialogInterface.OnClickListener() { // from class: com.bugtroid.av.1.18
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Uri packageURI = Uri.parse("package:com.drweb");
                            Intent uninstallIntent = new Intent("android.intent.action.DELETE", packageURI);
                            av.this.startActivity(uninstallIntent);
                        }
                    });
                    alertDialog42.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.av.1.19
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            av.this.startActivity(new Intent("android.intent.action.INFO_DRWEB"));
                        }
                    });
                    alertDialog42.setNegativeButton("Launch", new DialogInterface.OnClickListener() { // from class: com.bugtroid.av.1.20
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Intent LaunchIntent = av.this.getPackageManager().getLaunchIntentForPackage("com.drweb");
                            av.this.startActivity(LaunchIntent);
                        }
                    });
                    alertDialog42.show();
                    return;
                case 4:
                    if (av.this.estado[4].equals("Status: Not installed")) {
                        AlertDialog.Builder alertDialog5 = new AlertDialog.Builder(av.this);
                        alertDialog5.setTitle("Avast Actions...");
                        alertDialog5.setMessage("What do you want?");
                        alertDialog5.setIcon(R.drawable.avast);
                        alertDialog5.setNeutralButton("Install", new AnonymousClass21());
                        alertDialog5.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.av.1.22
                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(DialogInterface dialog, int which) {
                                av.this.startActivity(new Intent("android.intent.action.INFO_AVAST"));
                            }
                        });
                        alertDialog5.show();
                        return;
                    }
                    AlertDialog.Builder alertDialog52 = new AlertDialog.Builder(av.this);
                    alertDialog52.setTitle("Avast Actions...");
                    alertDialog52.setMessage("What do you want?");
                    alertDialog52.setIcon(R.drawable.avast);
                    alertDialog52.setNeutralButton("Uninstall", new DialogInterface.OnClickListener() { // from class: com.bugtroid.av.1.23
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Uri packageURI = Uri.parse("package:com.avast.android.mobilesecurity");
                            Intent uninstallIntent = new Intent("android.intent.action.DELETE", packageURI);
                            av.this.startActivity(uninstallIntent);
                        }
                    });
                    alertDialog52.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.av.1.24
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            av.this.startActivity(new Intent("android.intent.action.INFO_AVAST"));
                        }
                    });
                    alertDialog52.setNegativeButton("Launch", new DialogInterface.OnClickListener() { // from class: com.bugtroid.av.1.25
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Intent LaunchIntent = av.this.getPackageManager().getLaunchIntentForPackage("com.avast.android.mobilesecurity");
                            av.this.startActivity(LaunchIntent);
                        }
                    });
                    alertDialog52.show();
                    return;
                case 5:
                    if (av.this.estado[5].equals("Status: Not installed")) {
                        AlertDialog.Builder alertDialog6 = new AlertDialog.Builder(av.this);
                        alertDialog6.setTitle("Avira Actions...");
                        alertDialog6.setMessage("What do you want?");
                        alertDialog6.setIcon(R.drawable.avira);
                        alertDialog6.setNeutralButton("Install", new AnonymousClass26());
                        alertDialog6.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.av.1.27
                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(DialogInterface dialog, int which) {
                                av.this.startActivity(new Intent("android.intent.action.INFO_AVIRA"));
                            }
                        });
                        alertDialog6.show();
                        return;
                    }
                    AlertDialog.Builder alertDialog62 = new AlertDialog.Builder(av.this);
                    alertDialog62.setTitle("Avira Actions...");
                    alertDialog62.setMessage("What do you want?");
                    alertDialog62.setIcon(R.drawable.avira);
                    alertDialog62.setNeutralButton("Uninstall", new DialogInterface.OnClickListener() { // from class: com.bugtroid.av.1.28
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Uri packageURI = Uri.parse("package:com.avira.android");
                            Intent uninstallIntent = new Intent("android.intent.action.DELETE", packageURI);
                            av.this.startActivity(uninstallIntent);
                        }
                    });
                    alertDialog62.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.av.1.29
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            av.this.startActivity(new Intent("android.intent.action.INFO_AVIRA"));
                        }
                    });
                    alertDialog62.setNegativeButton("Launch", new DialogInterface.OnClickListener() { // from class: com.bugtroid.av.1.30
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Intent LaunchIntent = av.this.getPackageManager().getLaunchIntentForPackage("com.avira.android");
                            av.this.startActivity(LaunchIntent);
                        }
                    });
                    alertDialog62.show();
                    return;
                case 6:
                    if (av.this.estado[6].equals("Status: Not installed")) {
                        AlertDialog.Builder alertDialog7 = new AlertDialog.Builder(av.this);
                        alertDialog7.setTitle("Avira USSD Actions...");
                        alertDialog7.setMessage("What do you want?");
                        alertDialog7.setIcon(R.drawable.avira);
                        alertDialog7.setNeutralButton("Install", new AnonymousClass31());
                        alertDialog7.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.av.1.32
                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(DialogInterface dialog, int which) {
                                av.this.startActivity(new Intent("android.intent.action.INFO_AVIRAUSSD"));
                            }
                        });
                        alertDialog7.show();
                        return;
                    }
                    AlertDialog.Builder alertDialog72 = new AlertDialog.Builder(av.this);
                    alertDialog72.setTitle("Avira USSD Actions...");
                    alertDialog72.setMessage("What do you want?");
                    alertDialog72.setIcon(R.drawable.avira);
                    alertDialog72.setNeutralButton("Uninstall", new DialogInterface.OnClickListener() { // from class: com.bugtroid.av.1.33
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Uri packageURI = Uri.parse("package:com.avira.android.telblocker");
                            Intent uninstallIntent = new Intent("android.intent.action.DELETE", packageURI);
                            av.this.startActivity(uninstallIntent);
                        }
                    });
                    alertDialog72.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.av.1.34
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            av.this.startActivity(new Intent("android.intent.action.INFO_AVIRAUSSD"));
                        }
                    });
                    alertDialog72.setNegativeButton("Launch", new DialogInterface.OnClickListener() { // from class: com.bugtroid.av.1.35
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Intent LaunchIntent = av.this.getPackageManager().getLaunchIntentForPackage("com.avira.android");
                            av.this.startActivity(LaunchIntent);
                        }
                    });
                    alertDialog72.show();
                    return;
                default:
                    return;
            }
        }

        /* renamed from: com.bugtroid.av$1$1  reason: invalid class name and collision with other inner class name */
        /* loaded from: classes.dex */
        class DialogInterface$OnClickListenerC02151 implements DialogInterface.OnClickListener {
            DialogInterface$OnClickListenerC02151() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                File getcache = av.this.getCacheDir();
                av.this.cachedir1 = getcache.getAbsolutePath();
                av.this.dlDialog1 = new ProgressDialog(av.this);
                av.this.dlDialog1.setProgressStyle(0);
                av.this.dlDialog1.setTitle("Downloading Virtustotal");
                av.this.dlDialog1.setMessage("Connecting");
                av.this.dlDialog1.show();
                new Thread(new Runnable() { // from class: com.bugtroid.av.1.1.1
                    @Override // java.lang.Runnable
                    public void run() {
                        String filePath = av.this.path1;
                        final int ByteWritten = 0;
                        try {
                            URL fileUrl = new URL(av.this.inet1);
                            URLConnection URLConn = fileUrl.openConnection();
                            InputStream is = URLConn.getInputStream();
                            String fileName = av.this.inet1.substring(av.this.inet1.lastIndexOf("/") + 1);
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
                                        av.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.av.1.1.1.2
                                            @Override // java.lang.Runnable
                                            public void run() {
                                                av.this.dlDialog1.setTitle("Starting...");
                                            }
                                        });
                                        is.close();
                                        os.flush();
                                        os.close();
                                        Thread.sleep(200L);
                                        av.this.dlDialog1.dismiss();
                                        Intent intent = new Intent("android.intent.action.VIEW");
                                        intent.setDataAndType(Uri.fromFile(new File(abs)), "application/vnd.android.package-archive");
                                        av.this.startActivity(intent);
                                        av.this.finish();
                                        return;
                                    }
                                    os.write(buf, 0, ByteRead);
                                    ByteWritten += ByteRead;
                                    av.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.av.1.1.1.1
                                        @Override // java.lang.Runnable
                                        public void run() {
                                            av.this.dlDialog1.setMessage(ByteWritten + " Bytes");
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

        /* renamed from: com.bugtroid.av$1$6  reason: invalid class name */
        /* loaded from: classes.dex */
        class AnonymousClass6 implements DialogInterface.OnClickListener {
            AnonymousClass6() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                File getcache = av.this.getCacheDir();
                av.this.cachedir2 = getcache.getAbsolutePath();
                av.this.dlDialog2 = new ProgressDialog(av.this);
                av.this.dlDialog2.setProgressStyle(0);
                av.this.dlDialog2.setTitle("Downloading Zoner antivirus");
                av.this.dlDialog2.setMessage("Connecting");
                av.this.dlDialog2.show();
                new Thread(new Runnable() { // from class: com.bugtroid.av.1.6.1
                    @Override // java.lang.Runnable
                    public void run() {
                        String filePath = av.this.path2;
                        final int ByteWritten = 0;
                        try {
                            URL fileUrl = new URL(av.this.inet2);
                            URLConnection URLConn = fileUrl.openConnection();
                            InputStream is = URLConn.getInputStream();
                            String fileName = av.this.inet2.substring(av.this.inet2.lastIndexOf("/") + 1);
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
                                        av.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.av.1.6.1.2
                                            @Override // java.lang.Runnable
                                            public void run() {
                                                av.this.dlDialog2.setTitle("Starting...");
                                            }
                                        });
                                        is.close();
                                        os.flush();
                                        os.close();
                                        Thread.sleep(200L);
                                        av.this.dlDialog2.dismiss();
                                        Intent intent = new Intent("android.intent.action.VIEW");
                                        intent.setDataAndType(Uri.fromFile(new File(abs)), "application/vnd.android.package-archive");
                                        av.this.startActivity(intent);
                                        av.this.finish();
                                        return;
                                    }
                                    os.write(buf, 0, ByteRead);
                                    ByteWritten += ByteRead;
                                    av.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.av.1.6.1.1
                                        @Override // java.lang.Runnable
                                        public void run() {
                                            av.this.dlDialog2.setMessage(ByteWritten + " Bytes");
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

        /* renamed from: com.bugtroid.av$1$11  reason: invalid class name */
        /* loaded from: classes.dex */
        class AnonymousClass11 implements DialogInterface.OnClickListener {
            AnonymousClass11() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                File getcache = av.this.getCacheDir();
                av.this.cachedir3 = getcache.getAbsolutePath();
                av.this.dlDialog3 = new ProgressDialog(av.this);
                av.this.dlDialog3.setProgressStyle(0);
                av.this.dlDialog3.setTitle("Downloading Antivirus");
                av.this.dlDialog3.setMessage("Connecting");
                av.this.dlDialog3.show();
                new Thread(new Runnable() { // from class: com.bugtroid.av.1.11.1
                    @Override // java.lang.Runnable
                    public void run() {
                        String filePath = av.this.path3;
                        final int ByteWritten = 0;
                        try {
                            URL fileUrl = new URL(av.this.inet3);
                            URLConnection URLConn = fileUrl.openConnection();
                            InputStream is = URLConn.getInputStream();
                            String fileName = av.this.inet3.substring(av.this.inet3.lastIndexOf("/") + 1);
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
                                        av.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.av.1.11.1.2
                                            @Override // java.lang.Runnable
                                            public void run() {
                                                av.this.dlDialog3.setTitle("Starting...");
                                            }
                                        });
                                        is.close();
                                        os.flush();
                                        os.close();
                                        Thread.sleep(200L);
                                        av.this.dlDialog3.dismiss();
                                        Intent intent = new Intent("android.intent.action.VIEW");
                                        intent.setDataAndType(Uri.fromFile(new File(abs)), "application/vnd.android.package-archive");
                                        av.this.startActivity(intent);
                                        av.this.finish();
                                        return;
                                    }
                                    os.write(buf, 0, ByteRead);
                                    ByteWritten += ByteRead;
                                    av.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.av.1.11.1.1
                                        @Override // java.lang.Runnable
                                        public void run() {
                                            av.this.dlDialog3.setMessage(ByteWritten + " Bytes");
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

        /* renamed from: com.bugtroid.av$1$16  reason: invalid class name */
        /* loaded from: classes.dex */
        class AnonymousClass16 implements DialogInterface.OnClickListener {
            AnonymousClass16() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                File getcache = av.this.getCacheDir();
                av.this.cachedir4 = getcache.getAbsolutePath();
                av.this.dlDialog4 = new ProgressDialog(av.this);
                av.this.dlDialog4.setProgressStyle(0);
                av.this.dlDialog4.setTitle("Downloading Dr Web");
                av.this.dlDialog4.setMessage("Connecting");
                av.this.dlDialog4.show();
                new Thread(new Runnable() { // from class: com.bugtroid.av.1.16.1
                    @Override // java.lang.Runnable
                    public void run() {
                        String filePath = av.this.path4;
                        final int ByteWritten = 0;
                        try {
                            URL fileUrl = new URL(av.this.inet4);
                            URLConnection URLConn = fileUrl.openConnection();
                            InputStream is = URLConn.getInputStream();
                            String fileName = av.this.inet4.substring(av.this.inet4.lastIndexOf("/") + 1);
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
                                        av.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.av.1.16.1.2
                                            @Override // java.lang.Runnable
                                            public void run() {
                                                av.this.dlDialog4.setTitle("Starting...");
                                            }
                                        });
                                        is.close();
                                        os.flush();
                                        os.close();
                                        Thread.sleep(200L);
                                        av.this.dlDialog4.dismiss();
                                        Intent intent = new Intent("android.intent.action.VIEW");
                                        intent.setDataAndType(Uri.fromFile(new File(abs)), "application/vnd.android.package-archive");
                                        av.this.startActivity(intent);
                                        av.this.finish();
                                        return;
                                    }
                                    os.write(buf, 0, ByteRead);
                                    ByteWritten += ByteRead;
                                    av.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.av.1.16.1.1
                                        @Override // java.lang.Runnable
                                        public void run() {
                                            av.this.dlDialog4.setMessage(ByteWritten + " Bytes");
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

        /* renamed from: com.bugtroid.av$1$21  reason: invalid class name */
        /* loaded from: classes.dex */
        class AnonymousClass21 implements DialogInterface.OnClickListener {
            AnonymousClass21() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                File getcache = av.this.getCacheDir();
                av.this.cachedir5 = getcache.getAbsolutePath();
                av.this.dlDialog5 = new ProgressDialog(av.this);
                av.this.dlDialog5.setProgressStyle(0);
                av.this.dlDialog5.setTitle("Downloading Avast");
                av.this.dlDialog5.setMessage("Connecting");
                av.this.dlDialog5.show();
                new Thread(new Runnable() { // from class: com.bugtroid.av.1.21.1
                    @Override // java.lang.Runnable
                    public void run() {
                        String filePath = av.this.path5;
                        final int ByteWritten = 0;
                        try {
                            URL fileUrl = new URL(av.this.inet5);
                            URLConnection URLConn = fileUrl.openConnection();
                            InputStream is = URLConn.getInputStream();
                            String fileName = av.this.inet5.substring(av.this.inet5.lastIndexOf("/") + 1);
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
                                        av.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.av.1.21.1.2
                                            @Override // java.lang.Runnable
                                            public void run() {
                                                av.this.dlDialog5.setTitle("Starting...");
                                            }
                                        });
                                        is.close();
                                        os.flush();
                                        os.close();
                                        Thread.sleep(200L);
                                        av.this.dlDialog5.dismiss();
                                        Intent intent = new Intent("android.intent.action.VIEW");
                                        intent.setDataAndType(Uri.fromFile(new File(abs)), "application/vnd.android.package-archive");
                                        av.this.startActivity(intent);
                                        av.this.finish();
                                        return;
                                    }
                                    os.write(buf, 0, ByteRead);
                                    ByteWritten += ByteRead;
                                    av.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.av.1.21.1.1
                                        @Override // java.lang.Runnable
                                        public void run() {
                                            av.this.dlDialog5.setMessage(ByteWritten + " Bytes");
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

        /* renamed from: com.bugtroid.av$1$26  reason: invalid class name */
        /* loaded from: classes.dex */
        class AnonymousClass26 implements DialogInterface.OnClickListener {
            AnonymousClass26() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                File getcache = av.this.getCacheDir();
                av.this.cachedir6 = getcache.getAbsolutePath();
                av.this.dlDialog6 = new ProgressDialog(av.this);
                av.this.dlDialog6.setProgressStyle(0);
                av.this.dlDialog6.setTitle("Downloading Avira");
                av.this.dlDialog6.setMessage("Connecting");
                av.this.dlDialog6.show();
                new Thread(new Runnable() { // from class: com.bugtroid.av.1.26.1
                    @Override // java.lang.Runnable
                    public void run() {
                        String filePath = av.this.path6;
                        final int ByteWritten = 0;
                        try {
                            URL fileUrl = new URL(av.this.inet6);
                            URLConnection URLConn = fileUrl.openConnection();
                            InputStream is = URLConn.getInputStream();
                            String fileName = av.this.inet6.substring(av.this.inet6.lastIndexOf("/") + 1);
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
                                        av.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.av.1.26.1.2
                                            @Override // java.lang.Runnable
                                            public void run() {
                                                av.this.dlDialog6.setTitle("Starting...");
                                            }
                                        });
                                        is.close();
                                        os.flush();
                                        os.close();
                                        Thread.sleep(200L);
                                        av.this.dlDialog6.dismiss();
                                        Intent intent = new Intent("android.intent.action.VIEW");
                                        intent.setDataAndType(Uri.fromFile(new File(abs)), "application/vnd.android.package-archive");
                                        av.this.startActivity(intent);
                                        av.this.finish();
                                        return;
                                    }
                                    os.write(buf, 0, ByteRead);
                                    ByteWritten += ByteRead;
                                    av.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.av.1.26.1.1
                                        @Override // java.lang.Runnable
                                        public void run() {
                                            av.this.dlDialog6.setMessage(ByteWritten + " Bytes");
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

        /* renamed from: com.bugtroid.av$1$31  reason: invalid class name */
        /* loaded from: classes.dex */
        class AnonymousClass31 implements DialogInterface.OnClickListener {
            AnonymousClass31() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                File getcache = av.this.getCacheDir();
                av.this.cachedir7 = getcache.getAbsolutePath();
                av.this.dlDialog7 = new ProgressDialog(av.this);
                av.this.dlDialog7.setProgressStyle(0);
                av.this.dlDialog7.setTitle("Downloading Avira USSD");
                av.this.dlDialog7.setMessage("Connecting");
                av.this.dlDialog7.show();
                new Thread(new Runnable() { // from class: com.bugtroid.av.1.31.1
                    @Override // java.lang.Runnable
                    public void run() {
                        String filePath = av.this.path6;
                        final int ByteWritten = 0;
                        try {
                            URL fileUrl = new URL(av.this.inet7);
                            URLConnection URLConn = fileUrl.openConnection();
                            InputStream is = URLConn.getInputStream();
                            String fileName = av.this.inet7.substring(av.this.inet7.lastIndexOf("/") + 1);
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
                                        av.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.av.1.31.1.2
                                            @Override // java.lang.Runnable
                                            public void run() {
                                                av.this.dlDialog7.setTitle("Starting...");
                                            }
                                        });
                                        is.close();
                                        os.flush();
                                        os.close();
                                        Thread.sleep(200L);
                                        av.this.dlDialog7.dismiss();
                                        Intent intent = new Intent("android.intent.action.VIEW");
                                        intent.setDataAndType(Uri.fromFile(new File(abs)), "application/vnd.android.package-archive");
                                        av.this.startActivity(intent);
                                        av.this.finish();
                                        return;
                                    }
                                    os.write(buf, 0, ByteRead);
                                    ByteWritten += ByteRead;
                                    av.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.av.1.31.1.1
                                        @Override // java.lang.Runnable
                                        public void run() {
                                            av.this.dlDialog7.setMessage(ByteWritten + " Bytes");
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
