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
public class bruteforce extends Activity {
    ProgressDialog dlDialog1;
    ProgressDialog dlDialog2;
    ProgressDialog dlDialog3;
    String path1 = Environment.getExternalStorageDirectory() + "/";
    String inet1 = "http://www.bugtraq-team.com:6013/android/tools/brute/evz.android.rbf_ads-1.apk";
    String cachedir1 = "";
    String filename1 = "evz.android.rbf_ads-1.apk";
    String path2 = Environment.getExternalStorageDirectory() + "/";
    String inet2 = "http://www.bugtraq-team.com:6013/android/tools/brute/websec.routerpwn-1.apk";
    String cachedir2 = "";
    String filename2 = "websec.routerpwn-1.apk";
    String path3 = Environment.getExternalStorageDirectory() + "/";
    String inet3 = "http://www.bugtraq-team.com:6013/android/tools/802.11/cz.auradesign.wibr-1.apk";
    String cachedir3 = "";
    String filename3 = "cz.auradesign.wibr-1.apk";
    String[] countries = {"Router Brute Force", "Routerpwn", "WIBR"};
    int[] flags = {R.drawable.routerbruteforce, R.drawable.routerpwn, R.drawable.wibr};
    String[] estado = {"", "", ""};

    @Override // android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.anonimato);
        String[] tools = {"evz.android.rbf_ads", "websec.routerpwn", "cz.auradesign.wibr"};
        for (int num = 0; num < tools.length; num++) {
            boolean installed = appInstalledOrNot(tools[num]);
            if (installed) {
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
        AdapterView.OnItemClickListener itemClickListener = new AnonymousClass1();
        listView.setOnItemClickListener(itemClickListener);
    }

    /* renamed from: com.bugtroid.bruteforce$1  reason: invalid class name */
    /* loaded from: classes.dex */
    class AnonymousClass1 implements AdapterView.OnItemClickListener {
        AnonymousClass1() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> parent, View container, int position, long id) {
            switch (position) {
                case 0:
                    if (bruteforce.this.estado[0].equals("Status: Not installed")) {
                        AlertDialog.Builder alertDialog1 = new AlertDialog.Builder(bruteforce.this);
                        alertDialog1.setTitle("Router Brute Force Actions...");
                        alertDialog1.setMessage("What do you want?");
                        alertDialog1.setIcon(R.drawable.routerbruteforce);
                        alertDialog1.setNeutralButton("Install", new DialogInterface$OnClickListenerC02301());
                        alertDialog1.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.bruteforce.1.2
                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(DialogInterface dialog, int which) {
                                bruteforce.this.startActivity(new Intent("android.intent.action.INFO_ROUTERBRUTEFORCE"));
                            }
                        });
                        alertDialog1.show();
                        return;
                    }
                    AlertDialog.Builder alertDialog12 = new AlertDialog.Builder(bruteforce.this);
                    alertDialog12.setTitle("Router Brute Force Actions...");
                    alertDialog12.setMessage("What do you want?");
                    alertDialog12.setIcon(R.drawable.routerbruteforce);
                    alertDialog12.setNeutralButton("Uninstall", new DialogInterface.OnClickListener() { // from class: com.bugtroid.bruteforce.1.3
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Uri packageURI = Uri.parse("package:evz.android.rbf_ads");
                            Intent uninstallIntent = new Intent("android.intent.action.DELETE", packageURI);
                            bruteforce.this.startActivity(uninstallIntent);
                        }
                    });
                    alertDialog12.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.bruteforce.1.4
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            bruteforce.this.startActivity(new Intent("android.intent.action.INFO_ROUTERBRUTEFORCE"));
                        }
                    });
                    alertDialog12.setNegativeButton("Launch", new DialogInterface.OnClickListener() { // from class: com.bugtroid.bruteforce.1.5
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Intent LaunchIntent = bruteforce.this.getPackageManager().getLaunchIntentForPackage("evz.android.rbf_ads");
                            bruteforce.this.startActivity(LaunchIntent);
                        }
                    });
                    alertDialog12.show();
                    return;
                case 1:
                    if (bruteforce.this.estado[1].equals("Status: Not installed")) {
                        AlertDialog.Builder alertDialog2 = new AlertDialog.Builder(bruteforce.this);
                        alertDialog2.setTitle("Routerpwn Actions...");
                        alertDialog2.setMessage("What do you want?");
                        alertDialog2.setIcon(R.drawable.routerpwn);
                        alertDialog2.setNeutralButton("Install", new AnonymousClass6());
                        alertDialog2.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.bruteforce.1.7
                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(DialogInterface dialog, int which) {
                                bruteforce.this.startActivity(new Intent("android.intent.action.INFO_ROUTERPWN"));
                            }
                        });
                        alertDialog2.show();
                        return;
                    }
                    AlertDialog.Builder alertDialog22 = new AlertDialog.Builder(bruteforce.this);
                    alertDialog22.setTitle("Routerpwn Actions...");
                    alertDialog22.setMessage("What do you want?");
                    alertDialog22.setIcon(R.drawable.routerpwn);
                    alertDialog22.setNeutralButton("Uninstall", new DialogInterface.OnClickListener() { // from class: com.bugtroid.bruteforce.1.8
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Uri packageURI = Uri.parse("package:websec.routerpwn");
                            Intent uninstallIntent = new Intent("android.intent.action.DELETE", packageURI);
                            bruteforce.this.startActivity(uninstallIntent);
                        }
                    });
                    alertDialog22.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.bruteforce.1.9
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            bruteforce.this.startActivity(new Intent("android.intent.action.INFO_ROUTERPWN"));
                        }
                    });
                    alertDialog22.setNegativeButton("Launch", new DialogInterface.OnClickListener() { // from class: com.bugtroid.bruteforce.1.10
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Intent LaunchIntent = bruteforce.this.getPackageManager().getLaunchIntentForPackage("websec.routerpwn");
                            bruteforce.this.startActivity(LaunchIntent);
                        }
                    });
                    alertDialog22.show();
                    return;
                case 2:
                    if (bruteforce.this.estado[2].equals("Status: Not installed")) {
                        AlertDialog.Builder alertDialog3 = new AlertDialog.Builder(bruteforce.this);
                        alertDialog3.setTitle("WIBR Actions...");
                        alertDialog3.setMessage("What do you want?");
                        alertDialog3.setIcon(R.drawable.wibr);
                        alertDialog3.setNeutralButton("Install", new AnonymousClass11());
                        alertDialog3.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.bruteforce.1.12
                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(DialogInterface dialog, int which) {
                                bruteforce.this.startActivity(new Intent("android.intent.action.INFO_WIBR"));
                            }
                        });
                        alertDialog3.show();
                        return;
                    }
                    AlertDialog.Builder alertDialog32 = new AlertDialog.Builder(bruteforce.this);
                    alertDialog32.setTitle("WIBR Actions...");
                    alertDialog32.setMessage("What do you want?");
                    alertDialog32.setIcon(R.drawable.wibr);
                    alertDialog32.setNeutralButton("Uninstall", new DialogInterface.OnClickListener() { // from class: com.bugtroid.bruteforce.1.13
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Uri packageURI = Uri.parse("package:cz.auradesign.wibr");
                            Intent uninstallIntent = new Intent("android.intent.action.DELETE", packageURI);
                            bruteforce.this.startActivity(uninstallIntent);
                        }
                    });
                    alertDialog32.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.bruteforce.1.14
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            bruteforce.this.startActivity(new Intent("android.intent.action.INFO_WIBR"));
                        }
                    });
                    alertDialog32.setNegativeButton("Launch", new DialogInterface.OnClickListener() { // from class: com.bugtroid.bruteforce.1.15
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Intent LaunchIntent = bruteforce.this.getPackageManager().getLaunchIntentForPackage("cz.auradesign.wibr");
                            bruteforce.this.startActivity(LaunchIntent);
                        }
                    });
                    alertDialog32.show();
                    return;
                default:
                    return;
            }
        }

        /* renamed from: com.bugtroid.bruteforce$1$1  reason: invalid class name and collision with other inner class name */
        /* loaded from: classes.dex */
        class DialogInterface$OnClickListenerC02301 implements DialogInterface.OnClickListener {
            DialogInterface$OnClickListenerC02301() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                File getcache = bruteforce.this.getCacheDir();
                bruteforce.this.cachedir1 = getcache.getAbsolutePath();
                bruteforce.this.dlDialog1 = new ProgressDialog(bruteforce.this);
                bruteforce.this.dlDialog1.setProgressStyle(0);
                bruteforce.this.dlDialog1.setTitle("Downloading Router Brute Force");
                bruteforce.this.dlDialog1.setMessage("Connecting");
                bruteforce.this.dlDialog1.show();
                new Thread(new Runnable() { // from class: com.bugtroid.bruteforce.1.1.1
                    @Override // java.lang.Runnable
                    public void run() {
                        String filePath = bruteforce.this.path1;
                        final int ByteWritten = 0;
                        try {
                            URL fileUrl = new URL(bruteforce.this.inet1);
                            URLConnection URLConn = fileUrl.openConnection();
                            InputStream is = URLConn.getInputStream();
                            String fileName = bruteforce.this.inet1.substring(bruteforce.this.inet1.lastIndexOf("/") + 1);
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
                                        bruteforce.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.bruteforce.1.1.1.2
                                            @Override // java.lang.Runnable
                                            public void run() {
                                                bruteforce.this.dlDialog1.setTitle("Starting...");
                                            }
                                        });
                                        is.close();
                                        os.flush();
                                        os.close();
                                        Thread.sleep(200L);
                                        bruteforce.this.dlDialog1.dismiss();
                                        Intent intent = new Intent("android.intent.action.VIEW");
                                        intent.setDataAndType(Uri.fromFile(new File(abs)), "application/vnd.android.package-archive");
                                        bruteforce.this.startActivity(intent);
                                        bruteforce.this.finish();
                                        return;
                                    }
                                    os.write(buf, 0, ByteRead);
                                    ByteWritten += ByteRead;
                                    bruteforce.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.bruteforce.1.1.1.1
                                        @Override // java.lang.Runnable
                                        public void run() {
                                            bruteforce.this.dlDialog1.setMessage(ByteWritten + " Bytes");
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

        /* renamed from: com.bugtroid.bruteforce$1$6  reason: invalid class name */
        /* loaded from: classes.dex */
        class AnonymousClass6 implements DialogInterface.OnClickListener {
            AnonymousClass6() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                File getcache = bruteforce.this.getCacheDir();
                bruteforce.this.cachedir2 = getcache.getAbsolutePath();
                bruteforce.this.dlDialog2 = new ProgressDialog(bruteforce.this);
                bruteforce.this.dlDialog2.setProgressStyle(0);
                bruteforce.this.dlDialog2.setTitle("Downloading Routerpwn");
                bruteforce.this.dlDialog2.setMessage("Connecting");
                bruteforce.this.dlDialog2.show();
                new Thread(new Runnable() { // from class: com.bugtroid.bruteforce.1.6.1
                    @Override // java.lang.Runnable
                    public void run() {
                        String filePath = bruteforce.this.path2;
                        final int ByteWritten = 0;
                        try {
                            URL fileUrl = new URL(bruteforce.this.inet2);
                            URLConnection URLConn = fileUrl.openConnection();
                            InputStream is = URLConn.getInputStream();
                            String fileName = bruteforce.this.inet2.substring(bruteforce.this.inet2.lastIndexOf("/") + 1);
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
                                        bruteforce.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.bruteforce.1.6.1.2
                                            @Override // java.lang.Runnable
                                            public void run() {
                                                bruteforce.this.dlDialog2.setTitle("Starting...");
                                            }
                                        });
                                        is.close();
                                        os.flush();
                                        os.close();
                                        Thread.sleep(200L);
                                        bruteforce.this.dlDialog2.dismiss();
                                        Intent intent = new Intent("android.intent.action.VIEW");
                                        intent.setDataAndType(Uri.fromFile(new File(abs)), "application/vnd.android.package-archive");
                                        bruteforce.this.startActivity(intent);
                                        bruteforce.this.finish();
                                        return;
                                    }
                                    os.write(buf, 0, ByteRead);
                                    ByteWritten += ByteRead;
                                    bruteforce.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.bruteforce.1.6.1.1
                                        @Override // java.lang.Runnable
                                        public void run() {
                                            bruteforce.this.dlDialog2.setMessage(ByteWritten + " Bytes");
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

        /* renamed from: com.bugtroid.bruteforce$1$11  reason: invalid class name */
        /* loaded from: classes.dex */
        class AnonymousClass11 implements DialogInterface.OnClickListener {
            AnonymousClass11() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                File getcache = bruteforce.this.getCacheDir();
                bruteforce.this.cachedir3 = getcache.getAbsolutePath();
                bruteforce.this.dlDialog3 = new ProgressDialog(bruteforce.this);
                bruteforce.this.dlDialog3.setProgressStyle(0);
                bruteforce.this.dlDialog3.setTitle("Downloading WIBR");
                bruteforce.this.dlDialog3.setMessage("Connecting");
                bruteforce.this.dlDialog3.show();
                new Thread(new Runnable() { // from class: com.bugtroid.bruteforce.1.11.1
                    @Override // java.lang.Runnable
                    public void run() {
                        String filePath = bruteforce.this.path3;
                        final int ByteWritten = 0;
                        try {
                            URL fileUrl = new URL(bruteforce.this.inet3);
                            URLConnection URLConn = fileUrl.openConnection();
                            InputStream is = URLConn.getInputStream();
                            String fileName = bruteforce.this.inet3.substring(bruteforce.this.inet3.lastIndexOf("/") + 1);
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
                                        bruteforce.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.bruteforce.1.11.1.2
                                            @Override // java.lang.Runnable
                                            public void run() {
                                                bruteforce.this.dlDialog3.setTitle("Starting...");
                                            }
                                        });
                                        is.close();
                                        os.flush();
                                        os.close();
                                        Thread.sleep(200L);
                                        bruteforce.this.dlDialog3.dismiss();
                                        Intent intent = new Intent("android.intent.action.VIEW");
                                        intent.setDataAndType(Uri.fromFile(new File(abs)), "application/vnd.android.package-archive");
                                        bruteforce.this.startActivity(intent);
                                        bruteforce.this.finish();
                                        return;
                                    }
                                    os.write(buf, 0, ByteRead);
                                    ByteWritten += ByteRead;
                                    bruteforce.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.bruteforce.1.11.1.1
                                        @Override // java.lang.Runnable
                                        public void run() {
                                            bruteforce.this.dlDialog3.setMessage(ByteWritten + " Bytes");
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
