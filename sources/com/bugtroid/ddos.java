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
public class ddos extends Activity {
    ProgressDialog dlDialog1;
    ProgressDialog dlDialog2;
    ProgressDialog dlDialog3;
    ProgressDialog dlDialog4;
    ProgressDialog dlDialog5;
    ProgressDialog dlDialog6;
    ProgressDialog dlDialog7;
    String path1 = Environment.getExternalStorageDirectory() + "/";
    String inet1 = "http://www.bugtraq-team.com:6013/android/tools/ddos/com.scott.herbert.AnDOSid-1.apk";
    String cachedir1 = "";
    String filename1 = "com.scott.herbert.AnDOSid-1.apk";
    String path2 = Environment.getExternalStorageDirectory() + "/";
    String inet2 = "http://www.bugtraq-team.com:6013/android/tools/ddos/com.soong.droidswarm-1.apk";
    String cachedir2 = "";
    String filename2 = "com.soong.droidswarm-1.apk";
    String path3 = Environment.getExternalStorageDirectory() + "/";
    String inet3 = "http://www.bugtraq-team.com:6013/android/tools/ddos/genius.mohammad.loic-1.apk";
    String cachedir3 = "";
    String filename3 = "genius.mohammad.loic-1.apk";
    String path4 = Environment.getExternalStorageDirectory() + "/";
    String inet4 = "http://www.bugtraq-team.com:6013/android/tools/ddos/l.o.i.c-1.apk";
    String cachedir4 = "";
    String filename4 = "l.o.i.c-1.apk";
    String path5 = Environment.getExternalStorageDirectory() + "/";
    String inet5 = "http://www.bugtraq-team.com:6013/android/tools/ddos/text.androidadbl-1.apk";
    String cachedir5 = "";
    String filename5 = "text.androidadbl-1.apk";
    String path6 = Environment.getExternalStorageDirectory() + "/";
    String inet6 = "http://www.bugtraq-team.com:6013/android/tools/ddos/com.openwave.smsretaliator-1.apk";
    String cachedir6 = "";
    String filename6 = "com.openwave.smsretaliator-1.apk";
    String path7 = Environment.getExternalStorageDirectory() + "/";
    String inet7 = "http://www.bugtraq-team.com:6013/android/tools/ddos/net.openfiresecurity.ofsdoser-1.apk";
    String cachedir7 = "";
    String filename7 = "net.openfiresecurity.ofsdoser-1.apk";
    String[] countries = {"AnD0sid", "Droidswarm", "Loic 1", "Loic 2", "SMS Bomber", "SMS retaliator", "OFS Doser"};
    int[] flags = {R.drawable.andosid, R.drawable.droidswarm, R.drawable.loic1, R.drawable.loic1, R.drawable.smsbomber, R.drawable.sms, R.drawable.ofs};
    String[] estado = {"", "", "", "", "", "", ""};

    @Override // android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.anonimato);
        String[] tools = {"com.scott.herbert.AnDOSid", "com.soong.droidswarm", "genius.mohammad.loic", "l.o.i.c", "text.androidadbl", "com.openwave.smsretaliator", "net.openfiresecurity.ofsdoser"};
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

    /* renamed from: com.bugtroid.ddos$1  reason: invalid class name */
    /* loaded from: classes.dex */
    class AnonymousClass1 implements AdapterView.OnItemClickListener {
        AnonymousClass1() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> parent, View container, int position, long id) {
            switch (position) {
                case 0:
                    if (ddos.this.estado[0].equals("Status: Not installed")) {
                        AlertDialog.Builder alertDialog1 = new AlertDialog.Builder(ddos.this);
                        alertDialog1.setTitle("AnD0sid Actions...");
                        alertDialog1.setMessage("What do you want?");
                        alertDialog1.setIcon(R.drawable.andosid);
                        alertDialog1.setNeutralButton("Install", new DialogInterface$OnClickListenerC02521());
                        alertDialog1.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.ddos.1.2
                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(DialogInterface dialog, int which) {
                                ddos.this.startActivity(new Intent("android.intent.action.INFO_ANDOSID"));
                            }
                        });
                        alertDialog1.show();
                        return;
                    }
                    AlertDialog.Builder alertDialog12 = new AlertDialog.Builder(ddos.this);
                    alertDialog12.setTitle("AnD0sid Actions...");
                    alertDialog12.setMessage("What do you want?");
                    alertDialog12.setIcon(R.drawable.andosid);
                    alertDialog12.setNeutralButton("Uninstall", new DialogInterface.OnClickListener() { // from class: com.bugtroid.ddos.1.3
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Uri packageURI = Uri.parse("package:com.scott.herbert.AnDOSid");
                            Intent uninstallIntent = new Intent("android.intent.action.DELETE", packageURI);
                            ddos.this.startActivity(uninstallIntent);
                        }
                    });
                    alertDialog12.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.ddos.1.4
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            ddos.this.startActivity(new Intent("android.intent.action.INFO_ANDOSID"));
                        }
                    });
                    alertDialog12.setNegativeButton("Launch", new DialogInterface.OnClickListener() { // from class: com.bugtroid.ddos.1.5
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Intent LaunchIntent = ddos.this.getPackageManager().getLaunchIntentForPackage("com.scott.herbert.AnDOSid");
                            ddos.this.startActivity(LaunchIntent);
                        }
                    });
                    alertDialog12.show();
                    return;
                case 1:
                    if (ddos.this.estado[1].equals("Status: Not installed")) {
                        AlertDialog.Builder alertDialog2 = new AlertDialog.Builder(ddos.this);
                        alertDialog2.setTitle("Droidswarm Actions...");
                        alertDialog2.setMessage("What do you want?");
                        alertDialog2.setIcon(R.drawable.droidswarm);
                        alertDialog2.setNeutralButton("Install", new AnonymousClass6());
                        alertDialog2.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.ddos.1.7
                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(DialogInterface dialog, int which) {
                                ddos.this.startActivity(new Intent("android.intent.action.INFO_DROIDSWARM"));
                            }
                        });
                        alertDialog2.show();
                        return;
                    }
                    AlertDialog.Builder alertDialog22 = new AlertDialog.Builder(ddos.this);
                    alertDialog22.setTitle("Droidswarm Actions...");
                    alertDialog22.setMessage("What do you want?");
                    alertDialog22.setIcon(R.drawable.droidswarm);
                    alertDialog22.setNeutralButton("Uninstall", new DialogInterface.OnClickListener() { // from class: com.bugtroid.ddos.1.8
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Uri packageURI = Uri.parse("package:com.soong.droidswarm");
                            Intent uninstallIntent = new Intent("android.intent.action.DELETE", packageURI);
                            ddos.this.startActivity(uninstallIntent);
                        }
                    });
                    alertDialog22.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.ddos.1.9
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            ddos.this.startActivity(new Intent("android.intent.action.INFO_DROIDSWARM"));
                        }
                    });
                    alertDialog22.setNegativeButton("Launch", new DialogInterface.OnClickListener() { // from class: com.bugtroid.ddos.1.10
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Intent LaunchIntent = ddos.this.getPackageManager().getLaunchIntentForPackage("com.soong.droidswarm");
                            ddos.this.startActivity(LaunchIntent);
                        }
                    });
                    alertDialog22.show();
                    return;
                case 2:
                    if (ddos.this.estado[2].equals("Status: Not installed")) {
                        AlertDialog.Builder alertDialog3 = new AlertDialog.Builder(ddos.this);
                        alertDialog3.setTitle("Loic 1 Actions...");
                        alertDialog3.setMessage("What do you want?");
                        alertDialog3.setIcon(R.drawable.loic1);
                        alertDialog3.setNeutralButton("Install", new AnonymousClass11());
                        alertDialog3.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.ddos.1.12
                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(DialogInterface dialog, int which) {
                                ddos.this.startActivity(new Intent("android.intent.action.INFO_LOIC1"));
                            }
                        });
                        alertDialog3.show();
                        return;
                    }
                    AlertDialog.Builder alertDialog32 = new AlertDialog.Builder(ddos.this);
                    alertDialog32.setTitle("Loic 1 Actions...");
                    alertDialog32.setMessage("What do you want?");
                    alertDialog32.setIcon(R.drawable.loic1);
                    alertDialog32.setNeutralButton("Uninstall", new DialogInterface.OnClickListener() { // from class: com.bugtroid.ddos.1.13
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Uri packageURI = Uri.parse("package:genius.mohammad.loic");
                            Intent uninstallIntent = new Intent("android.intent.action.DELETE", packageURI);
                            ddos.this.startActivity(uninstallIntent);
                        }
                    });
                    alertDialog32.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.ddos.1.14
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            ddos.this.startActivity(new Intent("android.intent.action.INFO_LOIC1"));
                        }
                    });
                    alertDialog32.setNegativeButton("Launch", new DialogInterface.OnClickListener() { // from class: com.bugtroid.ddos.1.15
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Intent LaunchIntent = ddos.this.getPackageManager().getLaunchIntentForPackage("genius.mohammad.loic");
                            ddos.this.startActivity(LaunchIntent);
                        }
                    });
                    alertDialog32.show();
                    return;
                case 3:
                    if (ddos.this.estado[3].equals("Status: Not installed")) {
                        AlertDialog.Builder alertDialog4 = new AlertDialog.Builder(ddos.this);
                        alertDialog4.setTitle("l.o.i.c 2 Actions...");
                        alertDialog4.setMessage("What do you want?");
                        alertDialog4.setIcon(R.drawable.loic1);
                        alertDialog4.setNeutralButton("Install", new AnonymousClass16());
                        alertDialog4.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.ddos.1.17
                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(DialogInterface dialog, int which) {
                                ddos.this.startActivity(new Intent("android.intent.action.INFO_LOIC2"));
                            }
                        });
                        alertDialog4.show();
                        return;
                    }
                    AlertDialog.Builder alertDialog42 = new AlertDialog.Builder(ddos.this);
                    alertDialog42.setTitle("l.o.i.c 2 Actions...");
                    alertDialog42.setMessage("What do you want?");
                    alertDialog42.setIcon(R.drawable.loic1);
                    alertDialog42.setNeutralButton("Uninstall", new DialogInterface.OnClickListener() { // from class: com.bugtroid.ddos.1.18
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Uri packageURI = Uri.parse("package:l.o.i.c");
                            Intent uninstallIntent = new Intent("android.intent.action.DELETE", packageURI);
                            ddos.this.startActivity(uninstallIntent);
                        }
                    });
                    alertDialog42.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.ddos.1.19
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            ddos.this.startActivity(new Intent("android.intent.action.INFO_LOIC2"));
                        }
                    });
                    alertDialog42.setNegativeButton("Launch", new DialogInterface.OnClickListener() { // from class: com.bugtroid.ddos.1.20
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Intent LaunchIntent = ddos.this.getPackageManager().getLaunchIntentForPackage("l.o.i.c");
                            ddos.this.startActivity(LaunchIntent);
                        }
                    });
                    alertDialog42.show();
                    return;
                case 4:
                    if (ddos.this.estado[4].equals("Status: Not installed")) {
                        AlertDialog.Builder alertDialog5 = new AlertDialog.Builder(ddos.this);
                        alertDialog5.setTitle("SMS Bomber Actions...");
                        alertDialog5.setMessage("What do you want?");
                        alertDialog5.setIcon(R.drawable.smsbomber);
                        alertDialog5.setNeutralButton("Install", new AnonymousClass21());
                        alertDialog5.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.ddos.1.22
                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(DialogInterface dialog, int which) {
                                ddos.this.startActivity(new Intent("android.intent.action.INFO_SMSBOMBER"));
                            }
                        });
                        alertDialog5.show();
                        return;
                    }
                    AlertDialog.Builder alertDialog52 = new AlertDialog.Builder(ddos.this);
                    alertDialog52.setTitle("SMS Bomber Actions...");
                    alertDialog52.setMessage("What do you want?");
                    alertDialog52.setIcon(R.drawable.smsbomber);
                    alertDialog52.setNeutralButton("Uninstall", new DialogInterface.OnClickListener() { // from class: com.bugtroid.ddos.1.23
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Uri packageURI = Uri.parse("package:text.androidadbl");
                            Intent uninstallIntent = new Intent("android.intent.action.DELETE", packageURI);
                            ddos.this.startActivity(uninstallIntent);
                        }
                    });
                    alertDialog52.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.ddos.1.24
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            ddos.this.startActivity(new Intent("android.intent.action.INFO_SMSBOMBER"));
                        }
                    });
                    alertDialog52.setNegativeButton("Launch", new DialogInterface.OnClickListener() { // from class: com.bugtroid.ddos.1.25
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Intent LaunchIntent = ddos.this.getPackageManager().getLaunchIntentForPackage("text.androidadbl");
                            ddos.this.startActivity(LaunchIntent);
                        }
                    });
                    alertDialog52.show();
                    return;
                case 5:
                    if (ddos.this.estado[5].equals("Status: Not installed")) {
                        AlertDialog.Builder alertDialog6 = new AlertDialog.Builder(ddos.this);
                        alertDialog6.setTitle("SMS retaliator Actions...");
                        alertDialog6.setMessage("What do you want?");
                        alertDialog6.setIcon(R.drawable.sms);
                        alertDialog6.setNeutralButton("Install", new AnonymousClass26());
                        alertDialog6.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.ddos.1.27
                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(DialogInterface dialog, int which) {
                                ddos.this.startActivity(new Intent("android.intent.action.INFO_SMSRETALIATOR"));
                            }
                        });
                        alertDialog6.show();
                        return;
                    }
                    AlertDialog.Builder alertDialog62 = new AlertDialog.Builder(ddos.this);
                    alertDialog62.setTitle("SMS retaliator Actions...");
                    alertDialog62.setMessage("What do you want?");
                    alertDialog62.setIcon(R.drawable.sms);
                    alertDialog62.setNeutralButton("Uninstall", new DialogInterface.OnClickListener() { // from class: com.bugtroid.ddos.1.28
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Uri packageURI = Uri.parse("package:com.openwave.smsretaliator");
                            Intent uninstallIntent = new Intent("android.intent.action.DELETE", packageURI);
                            ddos.this.startActivity(uninstallIntent);
                        }
                    });
                    alertDialog62.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.ddos.1.29
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            ddos.this.startActivity(new Intent("android.intent.action.INFO_SMSRETALIATOR"));
                        }
                    });
                    alertDialog62.setNegativeButton("Launch", new DialogInterface.OnClickListener() { // from class: com.bugtroid.ddos.1.30
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Intent LaunchIntent = ddos.this.getPackageManager().getLaunchIntentForPackage("com.openwave.smsretaliator");
                            ddos.this.startActivity(LaunchIntent);
                        }
                    });
                    alertDialog62.show();
                    return;
                case 6:
                    if (ddos.this.estado[6].equals("Status: Not installed")) {
                        AlertDialog.Builder alertDialog7 = new AlertDialog.Builder(ddos.this);
                        alertDialog7.setTitle("OFS Doser Actions...");
                        alertDialog7.setMessage("What do you want?");
                        alertDialog7.setIcon(R.drawable.ofs);
                        alertDialog7.setNeutralButton("Install", new AnonymousClass31());
                        alertDialog7.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.ddos.1.32
                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(DialogInterface dialog, int which) {
                                ddos.this.startActivity(new Intent("android.intent.action.INFO_OFS"));
                            }
                        });
                        alertDialog7.show();
                        return;
                    }
                    AlertDialog.Builder alertDialog72 = new AlertDialog.Builder(ddos.this);
                    alertDialog72.setTitle("OFS Doser Actions...");
                    alertDialog72.setMessage("What do you want?");
                    alertDialog72.setIcon(R.drawable.ofs);
                    alertDialog72.setNeutralButton("Uninstall", new DialogInterface.OnClickListener() { // from class: com.bugtroid.ddos.1.33
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Uri packageURI = Uri.parse("package:net.openfiresecurity.ofsdoser");
                            Intent uninstallIntent = new Intent("android.intent.action.DELETE", packageURI);
                            ddos.this.startActivity(uninstallIntent);
                        }
                    });
                    alertDialog72.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.ddos.1.34
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            ddos.this.startActivity(new Intent("android.intent.action.INFO_OFS"));
                        }
                    });
                    alertDialog72.setNegativeButton("Launch", new DialogInterface.OnClickListener() { // from class: com.bugtroid.ddos.1.35
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Intent LaunchIntent = ddos.this.getPackageManager().getLaunchIntentForPackage("net.openfiresecurity.ofsdoser");
                            ddos.this.startActivity(LaunchIntent);
                        }
                    });
                    alertDialog72.show();
                    return;
                default:
                    return;
            }
        }

        /* renamed from: com.bugtroid.ddos$1$1  reason: invalid class name and collision with other inner class name */
        /* loaded from: classes.dex */
        class DialogInterface$OnClickListenerC02521 implements DialogInterface.OnClickListener {
            DialogInterface$OnClickListenerC02521() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                File getcache = ddos.this.getCacheDir();
                ddos.this.cachedir1 = getcache.getAbsolutePath();
                ddos.this.dlDialog1 = new ProgressDialog(ddos.this);
                ddos.this.dlDialog1.setProgressStyle(0);
                ddos.this.dlDialog1.setTitle("Downloading AnD0sid");
                ddos.this.dlDialog1.setMessage("Connecting");
                ddos.this.dlDialog1.show();
                new Thread(new Runnable() { // from class: com.bugtroid.ddos.1.1.1
                    @Override // java.lang.Runnable
                    public void run() {
                        String filePath = ddos.this.path1;
                        final int ByteWritten = 0;
                        try {
                            URL fileUrl = new URL(ddos.this.inet1);
                            URLConnection URLConn = fileUrl.openConnection();
                            InputStream is = URLConn.getInputStream();
                            String fileName = ddos.this.inet1.substring(ddos.this.inet1.lastIndexOf("/") + 1);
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
                                        ddos.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.ddos.1.1.1.2
                                            @Override // java.lang.Runnable
                                            public void run() {
                                                ddos.this.dlDialog1.setTitle("Starting...");
                                            }
                                        });
                                        is.close();
                                        os.flush();
                                        os.close();
                                        Thread.sleep(200L);
                                        ddos.this.dlDialog1.dismiss();
                                        Intent intent = new Intent("android.intent.action.VIEW");
                                        intent.setDataAndType(Uri.fromFile(new File(abs)), "application/vnd.android.package-archive");
                                        ddos.this.startActivity(intent);
                                        ddos.this.finish();
                                        return;
                                    }
                                    os.write(buf, 0, ByteRead);
                                    ByteWritten += ByteRead;
                                    ddos.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.ddos.1.1.1.1
                                        @Override // java.lang.Runnable
                                        public void run() {
                                            ddos.this.dlDialog1.setMessage(ByteWritten + " Bytes");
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

        /* renamed from: com.bugtroid.ddos$1$6  reason: invalid class name */
        /* loaded from: classes.dex */
        class AnonymousClass6 implements DialogInterface.OnClickListener {
            AnonymousClass6() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                File getcache = ddos.this.getCacheDir();
                ddos.this.cachedir2 = getcache.getAbsolutePath();
                ddos.this.dlDialog2 = new ProgressDialog(ddos.this);
                ddos.this.dlDialog2.setProgressStyle(0);
                ddos.this.dlDialog2.setTitle("Downloading Droidswarm");
                ddos.this.dlDialog2.setMessage("Connecting");
                ddos.this.dlDialog2.show();
                new Thread(new Runnable() { // from class: com.bugtroid.ddos.1.6.1
                    @Override // java.lang.Runnable
                    public void run() {
                        String filePath = ddos.this.path2;
                        final int ByteWritten = 0;
                        try {
                            URL fileUrl = new URL(ddos.this.inet2);
                            URLConnection URLConn = fileUrl.openConnection();
                            InputStream is = URLConn.getInputStream();
                            String fileName = ddos.this.inet2.substring(ddos.this.inet2.lastIndexOf("/") + 1);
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
                                        ddos.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.ddos.1.6.1.2
                                            @Override // java.lang.Runnable
                                            public void run() {
                                                ddos.this.dlDialog2.setTitle("Starting...");
                                            }
                                        });
                                        is.close();
                                        os.flush();
                                        os.close();
                                        Thread.sleep(200L);
                                        ddos.this.dlDialog2.dismiss();
                                        Intent intent = new Intent("android.intent.action.VIEW");
                                        intent.setDataAndType(Uri.fromFile(new File(abs)), "application/vnd.android.package-archive");
                                        ddos.this.startActivity(intent);
                                        ddos.this.finish();
                                        return;
                                    }
                                    os.write(buf, 0, ByteRead);
                                    ByteWritten += ByteRead;
                                    ddos.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.ddos.1.6.1.1
                                        @Override // java.lang.Runnable
                                        public void run() {
                                            ddos.this.dlDialog2.setMessage(ByteWritten + " Bytes");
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

        /* renamed from: com.bugtroid.ddos$1$11  reason: invalid class name */
        /* loaded from: classes.dex */
        class AnonymousClass11 implements DialogInterface.OnClickListener {
            AnonymousClass11() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                File getcache = ddos.this.getCacheDir();
                ddos.this.cachedir3 = getcache.getAbsolutePath();
                ddos.this.dlDialog3 = new ProgressDialog(ddos.this);
                ddos.this.dlDialog3.setProgressStyle(0);
                ddos.this.dlDialog3.setTitle("Downloading Loic 1");
                ddos.this.dlDialog3.setMessage("Connecting");
                ddos.this.dlDialog3.show();
                new Thread(new Runnable() { // from class: com.bugtroid.ddos.1.11.1
                    @Override // java.lang.Runnable
                    public void run() {
                        String filePath = ddos.this.path3;
                        final int ByteWritten = 0;
                        try {
                            URL fileUrl = new URL(ddos.this.inet3);
                            URLConnection URLConn = fileUrl.openConnection();
                            InputStream is = URLConn.getInputStream();
                            String fileName = ddos.this.inet3.substring(ddos.this.inet3.lastIndexOf("/") + 1);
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
                                        ddos.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.ddos.1.11.1.2
                                            @Override // java.lang.Runnable
                                            public void run() {
                                                ddos.this.dlDialog3.setTitle("Starting");
                                            }
                                        });
                                        is.close();
                                        os.flush();
                                        os.close();
                                        Thread.sleep(200L);
                                        ddos.this.dlDialog3.dismiss();
                                        Intent intent = new Intent("android.intent.action.VIEW");
                                        intent.setDataAndType(Uri.fromFile(new File(abs)), "application/vnd.android.package-archive");
                                        ddos.this.startActivity(intent);
                                        ddos.this.finish();
                                        return;
                                    }
                                    os.write(buf, 0, ByteRead);
                                    ByteWritten += ByteRead;
                                    ddos.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.ddos.1.11.1.1
                                        @Override // java.lang.Runnable
                                        public void run() {
                                            ddos.this.dlDialog3.setMessage(ByteWritten + " Bytes");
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

        /* renamed from: com.bugtroid.ddos$1$16  reason: invalid class name */
        /* loaded from: classes.dex */
        class AnonymousClass16 implements DialogInterface.OnClickListener {
            AnonymousClass16() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                File getcache = ddos.this.getCacheDir();
                ddos.this.cachedir4 = getcache.getAbsolutePath();
                ddos.this.dlDialog4 = new ProgressDialog(ddos.this);
                ddos.this.dlDialog4.setProgressStyle(0);
                ddos.this.dlDialog4.setTitle("Downloading l.o.i.c 2");
                ddos.this.dlDialog4.setMessage("Connecting");
                ddos.this.dlDialog4.show();
                new Thread(new Runnable() { // from class: com.bugtroid.ddos.1.16.1
                    @Override // java.lang.Runnable
                    public void run() {
                        String filePath = ddos.this.path4;
                        final int ByteWritten = 0;
                        try {
                            URL fileUrl = new URL(ddos.this.inet4);
                            URLConnection URLConn = fileUrl.openConnection();
                            InputStream is = URLConn.getInputStream();
                            String fileName = ddos.this.inet4.substring(ddos.this.inet4.lastIndexOf("/") + 1);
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
                                        ddos.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.ddos.1.16.1.2
                                            @Override // java.lang.Runnable
                                            public void run() {
                                                ddos.this.dlDialog4.setTitle("Starting...");
                                            }
                                        });
                                        is.close();
                                        os.flush();
                                        os.close();
                                        Thread.sleep(200L);
                                        ddos.this.dlDialog4.dismiss();
                                        Intent intent = new Intent("android.intent.action.VIEW");
                                        intent.setDataAndType(Uri.fromFile(new File(abs)), "application/vnd.android.package-archive");
                                        ddos.this.startActivity(intent);
                                        ddos.this.finish();
                                        return;
                                    }
                                    os.write(buf, 0, ByteRead);
                                    ByteWritten += ByteRead;
                                    ddos.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.ddos.1.16.1.1
                                        @Override // java.lang.Runnable
                                        public void run() {
                                            ddos.this.dlDialog4.setMessage(ByteWritten + " Bytes");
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

        /* renamed from: com.bugtroid.ddos$1$21  reason: invalid class name */
        /* loaded from: classes.dex */
        class AnonymousClass21 implements DialogInterface.OnClickListener {
            AnonymousClass21() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                File getcache = ddos.this.getCacheDir();
                ddos.this.cachedir5 = getcache.getAbsolutePath();
                ddos.this.dlDialog5 = new ProgressDialog(ddos.this);
                ddos.this.dlDialog5.setProgressStyle(0);
                ddos.this.dlDialog5.setTitle("Downloading SMS Bomber");
                ddos.this.dlDialog5.setMessage("Connecting");
                ddos.this.dlDialog5.show();
                new Thread(new Runnable() { // from class: com.bugtroid.ddos.1.21.1
                    @Override // java.lang.Runnable
                    public void run() {
                        String filePath = ddos.this.path5;
                        final int ByteWritten = 0;
                        try {
                            URL fileUrl = new URL(ddos.this.inet5);
                            URLConnection URLConn = fileUrl.openConnection();
                            InputStream is = URLConn.getInputStream();
                            String fileName = ddos.this.inet5.substring(ddos.this.inet5.lastIndexOf("/") + 1);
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
                                        ddos.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.ddos.1.21.1.2
                                            @Override // java.lang.Runnable
                                            public void run() {
                                                ddos.this.dlDialog5.setTitle("Starting...");
                                            }
                                        });
                                        is.close();
                                        os.flush();
                                        os.close();
                                        Thread.sleep(200L);
                                        ddos.this.dlDialog5.dismiss();
                                        Intent intent = new Intent("android.intent.action.VIEW");
                                        intent.setDataAndType(Uri.fromFile(new File(abs)), "application/vnd.android.package-archive");
                                        ddos.this.startActivity(intent);
                                        ddos.this.finish();
                                        return;
                                    }
                                    os.write(buf, 0, ByteRead);
                                    ByteWritten += ByteRead;
                                    ddos.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.ddos.1.21.1.1
                                        @Override // java.lang.Runnable
                                        public void run() {
                                            ddos.this.dlDialog5.setMessage(ByteWritten + " Bytes");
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

        /* renamed from: com.bugtroid.ddos$1$26  reason: invalid class name */
        /* loaded from: classes.dex */
        class AnonymousClass26 implements DialogInterface.OnClickListener {
            AnonymousClass26() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                File getcache = ddos.this.getCacheDir();
                ddos.this.cachedir6 = getcache.getAbsolutePath();
                ddos.this.dlDialog6 = new ProgressDialog(ddos.this);
                ddos.this.dlDialog6.setProgressStyle(0);
                ddos.this.dlDialog6.setTitle("Downloading SMS retaliator");
                ddos.this.dlDialog6.setMessage("Connecting");
                ddos.this.dlDialog6.show();
                new Thread(new Runnable() { // from class: com.bugtroid.ddos.1.26.1
                    @Override // java.lang.Runnable
                    public void run() {
                        String filePath = ddos.this.path6;
                        final int ByteWritten = 0;
                        try {
                            URL fileUrl = new URL(ddos.this.inet6);
                            URLConnection URLConn = fileUrl.openConnection();
                            InputStream is = URLConn.getInputStream();
                            String fileName = ddos.this.inet6.substring(ddos.this.inet6.lastIndexOf("/") + 1);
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
                                        ddos.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.ddos.1.26.1.2
                                            @Override // java.lang.Runnable
                                            public void run() {
                                                ddos.this.dlDialog6.setTitle("Starting...");
                                            }
                                        });
                                        is.close();
                                        os.flush();
                                        os.close();
                                        Thread.sleep(200L);
                                        ddos.this.dlDialog6.dismiss();
                                        Intent intent = new Intent("android.intent.action.VIEW");
                                        intent.setDataAndType(Uri.fromFile(new File(abs)), "application/vnd.android.package-archive");
                                        ddos.this.startActivity(intent);
                                        ddos.this.finish();
                                        return;
                                    }
                                    os.write(buf, 0, ByteRead);
                                    ByteWritten += ByteRead;
                                    ddos.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.ddos.1.26.1.1
                                        @Override // java.lang.Runnable
                                        public void run() {
                                            ddos.this.dlDialog6.setMessage(ByteWritten + " Bytes");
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

        /* renamed from: com.bugtroid.ddos$1$31  reason: invalid class name */
        /* loaded from: classes.dex */
        class AnonymousClass31 implements DialogInterface.OnClickListener {
            AnonymousClass31() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                File getcache = ddos.this.getCacheDir();
                ddos.this.cachedir7 = getcache.getAbsolutePath();
                ddos.this.dlDialog7 = new ProgressDialog(ddos.this);
                ddos.this.dlDialog7.setProgressStyle(0);
                ddos.this.dlDialog7.setTitle("Downloading OFS Doser");
                ddos.this.dlDialog7.setMessage("Connecting");
                ddos.this.dlDialog7.show();
                new Thread(new Runnable() { // from class: com.bugtroid.ddos.1.31.1
                    @Override // java.lang.Runnable
                    public void run() {
                        String filePath = ddos.this.path7;
                        final int ByteWritten = 0;
                        try {
                            URL fileUrl = new URL(ddos.this.inet7);
                            URLConnection URLConn = fileUrl.openConnection();
                            InputStream is = URLConn.getInputStream();
                            String fileName = ddos.this.inet7.substring(ddos.this.inet7.lastIndexOf("/") + 1);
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
                                        ddos.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.ddos.1.31.1.2
                                            @Override // java.lang.Runnable
                                            public void run() {
                                                ddos.this.dlDialog7.setTitle("Starting...");
                                            }
                                        });
                                        is.close();
                                        os.flush();
                                        os.close();
                                        Thread.sleep(200L);
                                        ddos.this.dlDialog7.dismiss();
                                        Intent intent = new Intent("android.intent.action.VIEW");
                                        intent.setDataAndType(Uri.fromFile(new File(abs)), "application/vnd.android.package-archive");
                                        ddos.this.startActivity(intent);
                                        ddos.this.finish();
                                        return;
                                    }
                                    os.write(buf, 0, ByteRead);
                                    ByteWritten += ByteRead;
                                    ddos.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.ddos.1.31.1.1
                                        @Override // java.lang.Runnable
                                        public void run() {
                                            ddos.this.dlDialog7.setMessage(ByteWritten + " Bytes");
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
