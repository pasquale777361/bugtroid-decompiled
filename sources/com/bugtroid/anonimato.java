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
import android.support.v4.view.MotionEventCompat;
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
public class anonimato extends Activity {
    ProgressDialog dlDialog10;
    ProgressDialog dlDialog11;
    ProgressDialog dlDialog12;
    ProgressDialog dlDialog13;
    ProgressDialog dlDialog2;
    ProgressDialog dlDialog3;
    ProgressDialog dlDialog4;
    ProgressDialog dlDialog5;
    ProgressDialog dlDialog6;
    ProgressDialog dlDialog7;
    ProgressDialog dlDialog8;
    ProgressDialog dlDialog9;
    String path13 = Environment.getExternalStorageDirectory() + "/";
    String inet13 = "http://www.bugtraq-team.com:6013/android/tools/anonimity/com.proxyBrowser-1.apk";
    String cachedir13 = "";
    String filename13 = "com.proxyBrowser-1.apk";
    String path2 = Environment.getExternalStorageDirectory() + "/";
    String inet2 = "http://www.bugtraq-team.com:6013/android/tools/anonimity/com.cleanmaster.mguard-2.apk";
    String cachedir2 = "";
    String filename2 = "com.cleanmaster.mguard-2.apk";
    String path3 = Environment.getExternalStorageDirectory() + "/";
    String inet3 = "http://www.bugtraq-team.com:6013/android/tools/anonimity/com.quicklab.cleaner-1.apk";
    String cachedir3 = "";
    String filename3 = "com.quicklab.cleaner-1.apk";
    String path4 = Environment.getExternalStorageDirectory() + "/";
    String inet4 = "http://www.bugtraq-team.com:6013/android/tools/anonimity/org.torproject.android-1.apk";
    String cachedir4 = "";
    String filename4 = "org.torproject.android-1.apk";
    String path5 = Environment.getExternalStorageDirectory() + "/";
    String inet5 = "http://www.bugtraq-team.com:6013/android/tools/anonimity/com.lexa.fakegps-1.apk";
    String cachedir5 = "";
    String filename5 = "com.lexa.fakegps-1.apk";
    String path6 = Environment.getExternalStorageDirectory() + "/";
    String inet6 = "http://www.bugtraq-team.com:6013/android/tools/anonimity/diewland.changemac-1.apk";
    String cachedir6 = "";
    String filename6 = "diewland.changemac-1.apk";
    String path7 = Environment.getExternalStorageDirectory() + "/";
    String inet7 = "http://www.bugtraq-team.com:6013/android/tools/anonimity/info.guardianproject.browser-1.apk";
    String cachedir7 = "";
    String filename7 = "info.guardianproject.browser-1.apk";
    String path8 = Environment.getExternalStorageDirectory() + "/";
    String inet8 = "http://www.bugtraq-team.com:6013/android/tools/anonimity/org.proxydroid-1.apk";
    String cachedir8 = "";
    String filename8 = "org.proxydroid-1.apk";
    String path9 = Environment.getExternalStorageDirectory() + "/";
    String inet9 = "http://www.bugtraq-team.com:6013/android/tools/anonimity/com.alexisabarca.android.ipchecker-1.apk";
    String cachedir9 = "";
    String filename9 = "com.alexisabarca.android.ipchecker-1.apk";
    String path10 = Environment.getExternalStorageDirectory() + "/";
    String inet10 = "http://www.bugtraq-team.com:6013/android/tools/anonimity/com.icecoldapps.proxyserver-1.apk";
    String cachedir10 = "";
    String filename10 = "com.icecoldapps.proxyserver-1.apk";
    String path11 = Environment.getExternalStorageDirectory() + "/";
    String inet11 = "http://www.bugtraq-team.com:6013/android/tools/anonimity/com.inuxmix.direccionip-1.apk";
    String cachedir11 = "";
    String filename11 = "com.inuxmix.direccionip-1.apk";
    String path12 = Environment.getExternalStorageDirectory() + "/";
    String inet12 = "http://www.bugtraq-team.com:6013/android/tools/anonimity/com.jsxtech.spykit.universalmailer-1.apk";
    String cachedir12 = "";
    String filename12 = "com.jsxtech.spykit.universalmailer-1.apk";
    String[] countries = {"Proxy Browser", "Clean Master", "Quicklab cleaner", "Orbot", "Fakegps", "ChangeMac", "Orweb", "Proxydroid", "IP Checker", "Proxy Server", "Direccion IP", "Spy Kit-Universal Mailer"};
    int[] flags = {R.drawable.proxybrowser, R.drawable.cleanmaster, R.drawable.quickcleaner, R.drawable.tor, R.drawable.fakegps, R.drawable.changemac, R.drawable.orweb, R.drawable.proxydroid, R.drawable.ipchecker, R.drawable.proxyserver, R.drawable.direccionip, R.drawable.spy};
    String[] estado = {"", "", "", "", "", "", "", "", "", "", "", ""};

    @Override // android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.anonimato);
        String[] tools = {"com.proxyBrowser", "com.cleanmaster.mguard", "com.quicklab.cleaner", "org.torproject.android", "com.lexa.fakegps", "diewland.changemac", "info.guardianproject.browser", "org.proxydroid", "com.alexisabarca.android.ipchecker", "com.icecoldapps.proxyserver", "com.inuxmix.direccionip", "com.jsxtech.spykit.universalmailer"};
        for (int num = 0; num < tools.length; num++) {
            boolean installed = appInstalledOrNot(tools[num]);
            if (installed) {
                this.estado[num] = "Status: Installed";
            } else {
                this.estado[num] = "Status: Not installed";
            }
        }
        List<HashMap<String, String>> aList = new ArrayList<>();
        for (int i = 0; i < 12; i++) {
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

    /* renamed from: com.bugtroid.anonimato$1  reason: invalid class name */
    /* loaded from: classes.dex */
    class AnonymousClass1 implements AdapterView.OnItemClickListener {
        AnonymousClass1() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> parent, View container, int position, long id) {
            switch (position) {
                case 0:
                    if (anonimato.this.estado[0].equals("Status: Not installed")) {
                        AlertDialog.Builder alertDialog13 = new AlertDialog.Builder(anonimato.this);
                        alertDialog13.setTitle("Proxy Browser Actions...");
                        alertDialog13.setMessage("What do you want?");
                        alertDialog13.setIcon(R.drawable.proxybrowser);
                        alertDialog13.setNeutralButton("Install", new DialogInterface$OnClickListenerC01901());
                        alertDialog13.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.anonimato.1.2
                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(DialogInterface dialog, int which) {
                                anonimato.this.startActivity(new Intent("android.intent.action.INFO_PROXYBROWSER"));
                            }
                        });
                        alertDialog13.show();
                        return;
                    }
                    AlertDialog.Builder alertDialog132 = new AlertDialog.Builder(anonimato.this);
                    alertDialog132.setTitle("Proxy Browser Actions...");
                    alertDialog132.setMessage("What do you want?");
                    alertDialog132.setIcon(R.drawable.proxybrowser);
                    alertDialog132.setNeutralButton("Uninstall", new DialogInterface.OnClickListener() { // from class: com.bugtroid.anonimato.1.3
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Uri packageURI = Uri.parse("package:com.proxyBrowser");
                            Intent uninstallIntent = new Intent("android.intent.action.DELETE", packageURI);
                            anonimato.this.startActivity(uninstallIntent);
                        }
                    });
                    alertDialog132.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.anonimato.1.4
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            anonimato.this.startActivity(new Intent("android.intent.action.INFO_PROXYBROWSER"));
                        }
                    });
                    alertDialog132.setNegativeButton("Launch", new DialogInterface.OnClickListener() { // from class: com.bugtroid.anonimato.1.5
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Intent LaunchIntent = anonimato.this.getPackageManager().getLaunchIntentForPackage("com.proxyBrowser");
                            anonimato.this.startActivity(LaunchIntent);
                        }
                    });
                    alertDialog132.show();
                    return;
                case 1:
                    if (anonimato.this.estado[1].equals("Status: Not installed")) {
                        AlertDialog.Builder alertDialog2 = new AlertDialog.Builder(anonimato.this);
                        alertDialog2.setTitle("Clean master Actions...");
                        alertDialog2.setMessage("What do you want?");
                        alertDialog2.setIcon(R.drawable.cleanmaster);
                        alertDialog2.setNeutralButton("Install", new AnonymousClass6());
                        alertDialog2.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.anonimato.1.7
                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(DialogInterface dialog, int which) {
                                anonimato.this.startActivity(new Intent("android.intent.action.INFO_CLEAN_MASTER"));
                            }
                        });
                        alertDialog2.show();
                        return;
                    }
                    AlertDialog.Builder alertDialog22 = new AlertDialog.Builder(anonimato.this);
                    alertDialog22.setTitle("Clean master Actions...");
                    alertDialog22.setMessage("What do you want?");
                    alertDialog22.setIcon(R.drawable.cleanmaster);
                    alertDialog22.setNeutralButton("Uninstall", new DialogInterface.OnClickListener() { // from class: com.bugtroid.anonimato.1.8
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Uri packageURI = Uri.parse("package:com.cleanmaster.mguard");
                            Intent uninstallIntent = new Intent("android.intent.action.DELETE", packageURI);
                            anonimato.this.startActivity(uninstallIntent);
                        }
                    });
                    alertDialog22.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.anonimato.1.9
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            anonimato.this.startActivity(new Intent("android.intent.action.INFO_CLEAN_MASTER"));
                        }
                    });
                    alertDialog22.setNegativeButton("Launch", new DialogInterface.OnClickListener() { // from class: com.bugtroid.anonimato.1.10
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Intent LaunchIntent = anonimato.this.getPackageManager().getLaunchIntentForPackage("com.cleanmaster.mguard");
                            anonimato.this.startActivity(LaunchIntent);
                        }
                    });
                    alertDialog22.show();
                    return;
                case 2:
                    if (anonimato.this.estado[2].equals("Status: Not installed")) {
                        AlertDialog.Builder alertDialog3 = new AlertDialog.Builder(anonimato.this);
                        alertDialog3.setTitle("Quick Lab cleaner Actions...");
                        alertDialog3.setMessage("What do you want?");
                        alertDialog3.setIcon(R.drawable.quickcleaner);
                        alertDialog3.setNeutralButton("Install", new AnonymousClass11());
                        alertDialog3.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.anonimato.1.12
                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(DialogInterface dialog, int which) {
                                anonimato.this.startActivity(new Intent("android.intent.action.INFO_QUICKLAB"));
                            }
                        });
                        alertDialog3.show();
                        return;
                    }
                    AlertDialog.Builder alertDialog32 = new AlertDialog.Builder(anonimato.this);
                    alertDialog32.setTitle("Quick Lab cleaner Actions...");
                    alertDialog32.setMessage("What do you want?");
                    alertDialog32.setIcon(R.drawable.quickcleaner);
                    alertDialog32.setNeutralButton("Uninstall", new DialogInterface.OnClickListener() { // from class: com.bugtroid.anonimato.1.13
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Uri packageURI = Uri.parse("package:com.quicklab.cleaner");
                            Intent uninstallIntent = new Intent("android.intent.action.DELETE", packageURI);
                            anonimato.this.startActivity(uninstallIntent);
                        }
                    });
                    alertDialog32.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.anonimato.1.14
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            anonimato.this.startActivity(new Intent("android.intent.action.INFO_QUICKLAB"));
                        }
                    });
                    alertDialog32.setNegativeButton("Launch", new DialogInterface.OnClickListener() { // from class: com.bugtroid.anonimato.1.15
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Intent LaunchIntent = anonimato.this.getPackageManager().getLaunchIntentForPackage("com.quicklab.cleaner");
                            anonimato.this.startActivity(LaunchIntent);
                        }
                    });
                    alertDialog32.show();
                    return;
                case 3:
                    if (anonimato.this.estado[3].equals("Status: Not installed")) {
                        AlertDialog.Builder alertDialog4 = new AlertDialog.Builder(anonimato.this);
                        alertDialog4.setTitle("Orbot Actions...");
                        alertDialog4.setMessage("What do you want?");
                        alertDialog4.setIcon(R.drawable.tor);
                        alertDialog4.setNeutralButton("Install", new AnonymousClass16());
                        alertDialog4.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.anonimato.1.17
                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(DialogInterface dialog, int which) {
                                anonimato.this.startActivity(new Intent("android.intent.action.INFO_ORBOT"));
                            }
                        });
                        alertDialog4.show();
                        return;
                    }
                    AlertDialog.Builder alertDialog42 = new AlertDialog.Builder(anonimato.this);
                    alertDialog42.setTitle("Orbot Actions...");
                    alertDialog42.setMessage("What do you want?");
                    alertDialog42.setIcon(R.drawable.tor);
                    alertDialog42.setNeutralButton("Uninstall", new DialogInterface.OnClickListener() { // from class: com.bugtroid.anonimato.1.18
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Uri packageURI = Uri.parse("package:org.torproject.android");
                            Intent uninstallIntent = new Intent("android.intent.action.DELETE", packageURI);
                            anonimato.this.startActivity(uninstallIntent);
                        }
                    });
                    alertDialog42.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.anonimato.1.19
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            anonimato.this.startActivity(new Intent("android.intent.action.INFO_ORBOT"));
                        }
                    });
                    alertDialog42.setNegativeButton("Launch", new DialogInterface.OnClickListener() { // from class: com.bugtroid.anonimato.1.20
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Intent LaunchIntent = anonimato.this.getPackageManager().getLaunchIntentForPackage("org.torproject.android");
                            anonimato.this.startActivity(LaunchIntent);
                        }
                    });
                    alertDialog42.show();
                    return;
                case 4:
                    if (anonimato.this.estado[4].equals("Status: Not installed")) {
                        AlertDialog.Builder alertDialog5 = new AlertDialog.Builder(anonimato.this);
                        alertDialog5.setTitle("Fakegps Actions...");
                        alertDialog5.setMessage("What do you want?");
                        alertDialog5.setIcon(R.drawable.fakegps);
                        alertDialog5.setNeutralButton("Install", new AnonymousClass21());
                        alertDialog5.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.anonimato.1.22
                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(DialogInterface dialog, int which) {
                                anonimato.this.startActivity(new Intent("android.intent.action.INFO_FAKEGPS"));
                            }
                        });
                        alertDialog5.show();
                        return;
                    }
                    AlertDialog.Builder alertDialog52 = new AlertDialog.Builder(anonimato.this);
                    alertDialog52.setTitle("Fakegps Actions...");
                    alertDialog52.setMessage("What do you want?");
                    alertDialog52.setIcon(R.drawable.fakegps);
                    alertDialog52.setNeutralButton("Uninstall", new DialogInterface.OnClickListener() { // from class: com.bugtroid.anonimato.1.23
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Uri packageURI = Uri.parse("package:com.lexa.fakegps");
                            Intent uninstallIntent = new Intent("android.intent.action.DELETE", packageURI);
                            anonimato.this.startActivity(uninstallIntent);
                        }
                    });
                    alertDialog52.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.anonimato.1.24
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            anonimato.this.startActivity(new Intent("android.intent.action.INFO_FAKEGPS"));
                        }
                    });
                    alertDialog52.setNegativeButton("Launch", new DialogInterface.OnClickListener() { // from class: com.bugtroid.anonimato.1.25
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Intent LaunchIntent = anonimato.this.getPackageManager().getLaunchIntentForPackage("com.lexa.fakegps");
                            anonimato.this.startActivity(LaunchIntent);
                        }
                    });
                    alertDialog52.show();
                    return;
                case 5:
                    if (anonimato.this.estado[5].equals("Status: Not installed")) {
                        AlertDialog.Builder alertDialog6 = new AlertDialog.Builder(anonimato.this);
                        alertDialog6.setTitle("ChangeMac Actions...");
                        alertDialog6.setMessage("What do you want?");
                        alertDialog6.setIcon(R.drawable.changemac);
                        alertDialog6.setNeutralButton("Install", new AnonymousClass26());
                        alertDialog6.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.anonimato.1.27
                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(DialogInterface dialog, int which) {
                                anonimato.this.startActivity(new Intent("android.intent.action.INFO_CHANGEMAC"));
                            }
                        });
                        alertDialog6.show();
                        return;
                    }
                    AlertDialog.Builder alertDialog62 = new AlertDialog.Builder(anonimato.this);
                    alertDialog62.setTitle("ChangeMac Actions...");
                    alertDialog62.setMessage("What do you want?");
                    alertDialog62.setIcon(R.drawable.changemac);
                    alertDialog62.setNeutralButton("Uninstall", new DialogInterface.OnClickListener() { // from class: com.bugtroid.anonimato.1.28
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Uri packageURI = Uri.parse("package:diewland.changemac");
                            Intent uninstallIntent = new Intent("android.intent.action.DELETE", packageURI);
                            anonimato.this.startActivity(uninstallIntent);
                        }
                    });
                    alertDialog62.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.anonimato.1.29
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            anonimato.this.startActivity(new Intent("android.intent.action.INFO_CHANGEMAC"));
                        }
                    });
                    alertDialog62.setNegativeButton("Launch", new DialogInterface.OnClickListener() { // from class: com.bugtroid.anonimato.1.30
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Intent LaunchIntent = anonimato.this.getPackageManager().getLaunchIntentForPackage("diewland.changemac");
                            anonimato.this.startActivity(LaunchIntent);
                        }
                    });
                    alertDialog62.show();
                    return;
                case 6:
                    if (anonimato.this.estado[6].equals("Status: Not installed")) {
                        AlertDialog.Builder alertDialog7 = new AlertDialog.Builder(anonimato.this);
                        alertDialog7.setTitle("Orweb Actions...");
                        alertDialog7.setMessage("What do you want?");
                        alertDialog7.setIcon(R.drawable.orweb);
                        alertDialog7.setNeutralButton("Install", new AnonymousClass31());
                        alertDialog7.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.anonimato.1.32
                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(DialogInterface dialog, int which) {
                                anonimato.this.startActivity(new Intent("android.intent.action.INFO_ORWEB"));
                            }
                        });
                        alertDialog7.show();
                        return;
                    }
                    AlertDialog.Builder alertDialog72 = new AlertDialog.Builder(anonimato.this);
                    alertDialog72.setTitle("Orweb Actions...");
                    alertDialog72.setMessage("What do you want?");
                    alertDialog72.setIcon(R.drawable.orweb);
                    alertDialog72.setNeutralButton("Uninstall", new DialogInterface.OnClickListener() { // from class: com.bugtroid.anonimato.1.33
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Uri packageURI = Uri.parse("package:info.guardianproject.browser");
                            Intent uninstallIntent = new Intent("android.intent.action.DELETE", packageURI);
                            anonimato.this.startActivity(uninstallIntent);
                        }
                    });
                    alertDialog72.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.anonimato.1.34
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            anonimato.this.startActivity(new Intent("android.intent.action.INFO_ORWEB"));
                        }
                    });
                    alertDialog72.setNegativeButton("Launch", new DialogInterface.OnClickListener() { // from class: com.bugtroid.anonimato.1.35
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Intent LaunchIntent = anonimato.this.getPackageManager().getLaunchIntentForPackage("info.guardianproject.browser");
                            anonimato.this.startActivity(LaunchIntent);
                        }
                    });
                    alertDialog72.show();
                    return;
                case MotionEventCompat.ACTION_HOVER_MOVE /* 7 */:
                    if (anonimato.this.estado[7].equals("Status: Not installed")) {
                        AlertDialog.Builder alertDialog8 = new AlertDialog.Builder(anonimato.this);
                        alertDialog8.setTitle("Proxydroid Actions...");
                        alertDialog8.setMessage("What do you want?");
                        alertDialog8.setIcon(R.drawable.proxydroid);
                        alertDialog8.setNeutralButton("Install", new AnonymousClass36());
                        alertDialog8.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.anonimato.1.37
                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(DialogInterface dialog, int which) {
                                anonimato.this.startActivity(new Intent("android.intent.action.INFO_PROXYDROID"));
                            }
                        });
                        alertDialog8.show();
                        return;
                    }
                    AlertDialog.Builder alertDialog82 = new AlertDialog.Builder(anonimato.this);
                    alertDialog82.setTitle("Proxydroid Actions...");
                    alertDialog82.setMessage("What do you want?");
                    alertDialog82.setIcon(R.drawable.proxydroid);
                    alertDialog82.setNeutralButton("Uninstall", new DialogInterface.OnClickListener() { // from class: com.bugtroid.anonimato.1.38
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Uri packageURI = Uri.parse("package:org.proxydroid");
                            Intent uninstallIntent = new Intent("android.intent.action.DELETE", packageURI);
                            anonimato.this.startActivity(uninstallIntent);
                        }
                    });
                    alertDialog82.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.anonimato.1.39
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            anonimato.this.startActivity(new Intent("android.intent.action.INFO_PROXYDROID"));
                        }
                    });
                    alertDialog82.setNegativeButton("Launch", new DialogInterface.OnClickListener() { // from class: com.bugtroid.anonimato.1.40
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Intent LaunchIntent = anonimato.this.getPackageManager().getLaunchIntentForPackage("org.proxydroid");
                            anonimato.this.startActivity(LaunchIntent);
                        }
                    });
                    alertDialog82.show();
                    return;
                case 8:
                    if (anonimato.this.estado[8].equals("Status: Not installed")) {
                        AlertDialog.Builder alertDialog9 = new AlertDialog.Builder(anonimato.this);
                        alertDialog9.setTitle(" IP Checker Actions...");
                        alertDialog9.setMessage("What do you want?");
                        alertDialog9.setIcon(R.drawable.ipchecker);
                        alertDialog9.setNeutralButton("Install", new AnonymousClass41());
                        alertDialog9.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.anonimato.1.42
                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(DialogInterface dialog, int which) {
                                anonimato.this.startActivity(new Intent("android.intent.action.INFO_IPCHECKER"));
                            }
                        });
                        alertDialog9.show();
                        return;
                    }
                    AlertDialog.Builder alertDialog92 = new AlertDialog.Builder(anonimato.this);
                    alertDialog92.setTitle(" IP Checker Actions...");
                    alertDialog92.setMessage("What do you want?");
                    alertDialog92.setIcon(R.drawable.ipchecker);
                    alertDialog92.setNeutralButton("Uninstall", new DialogInterface.OnClickListener() { // from class: com.bugtroid.anonimato.1.43
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Uri packageURI = Uri.parse("package:com.alexisabarca.android.ipchecker");
                            Intent uninstallIntent = new Intent("android.intent.action.DELETE", packageURI);
                            anonimato.this.startActivity(uninstallIntent);
                        }
                    });
                    alertDialog92.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.anonimato.1.44
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            anonimato.this.startActivity(new Intent("android.intent.action.INFO_IPCHECKER"));
                        }
                    });
                    alertDialog92.setNegativeButton("Launch", new DialogInterface.OnClickListener() { // from class: com.bugtroid.anonimato.1.45
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Intent LaunchIntent = anonimato.this.getPackageManager().getLaunchIntentForPackage("com.alexisabarca.android.ipchecker");
                            anonimato.this.startActivity(LaunchIntent);
                        }
                    });
                    alertDialog92.show();
                    return;
                case MotionEventCompat.ACTION_HOVER_ENTER /* 9 */:
                    if (anonimato.this.estado[9].equals("Status: Not installed")) {
                        AlertDialog.Builder alertDialog10 = new AlertDialog.Builder(anonimato.this);
                        alertDialog10.setTitle("Proxy Server Actions...");
                        alertDialog10.setMessage("What do you want?");
                        alertDialog10.setIcon(R.drawable.proxyserver);
                        alertDialog10.setNeutralButton("Install", new AnonymousClass46());
                        alertDialog10.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.anonimato.1.47
                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(DialogInterface dialog, int which) {
                                anonimato.this.startActivity(new Intent("android.intent.action.INFO_PROXYSERVER"));
                            }
                        });
                        alertDialog10.show();
                        return;
                    }
                    AlertDialog.Builder alertDialog102 = new AlertDialog.Builder(anonimato.this);
                    alertDialog102.setTitle("Proxy Server Actions...");
                    alertDialog102.setMessage("What do you want?");
                    alertDialog102.setIcon(R.drawable.proxyserver);
                    alertDialog102.setNeutralButton("Uninstall", new DialogInterface.OnClickListener() { // from class: com.bugtroid.anonimato.1.48
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Uri packageURI = Uri.parse("package:com.icecoldapps.proxyserver");
                            Intent uninstallIntent = new Intent("android.intent.action.DELETE", packageURI);
                            anonimato.this.startActivity(uninstallIntent);
                        }
                    });
                    alertDialog102.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.anonimato.1.49
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            anonimato.this.startActivity(new Intent("android.intent.action.INFO_PROXYSERVER"));
                        }
                    });
                    alertDialog102.setNegativeButton("Launch", new DialogInterface.OnClickListener() { // from class: com.bugtroid.anonimato.1.50
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Intent LaunchIntent = anonimato.this.getPackageManager().getLaunchIntentForPackage("com.icecoldapps.proxyserver");
                            anonimato.this.startActivity(LaunchIntent);
                        }
                    });
                    alertDialog102.show();
                    return;
                case MotionEventCompat.ACTION_HOVER_EXIT /* 10 */:
                    if (anonimato.this.estado[10].equals("Status: Not installed")) {
                        AlertDialog.Builder alertDialog11 = new AlertDialog.Builder(anonimato.this);
                        alertDialog11.setTitle("Direccion IP Actions...");
                        alertDialog11.setMessage("What do you want?");
                        alertDialog11.setIcon(R.drawable.direccionip);
                        alertDialog11.setNeutralButton("Install", new AnonymousClass51());
                        alertDialog11.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.anonimato.1.52
                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(DialogInterface dialog, int which) {
                                anonimato.this.startActivity(new Intent("android.intent.action.INFO_DIRECCIONIP"));
                            }
                        });
                        alertDialog11.show();
                        return;
                    }
                    AlertDialog.Builder alertDialog112 = new AlertDialog.Builder(anonimato.this);
                    alertDialog112.setTitle("Direccion IP Actions...");
                    alertDialog112.setMessage("What do you want?");
                    alertDialog112.setIcon(R.drawable.direccionip);
                    alertDialog112.setNeutralButton("Uninstall", new DialogInterface.OnClickListener() { // from class: com.bugtroid.anonimato.1.53
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Uri packageURI = Uri.parse("package:com.inuxmix.direccionip");
                            Intent uninstallIntent = new Intent("android.intent.action.DELETE", packageURI);
                            anonimato.this.startActivity(uninstallIntent);
                        }
                    });
                    alertDialog112.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.anonimato.1.54
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            anonimato.this.startActivity(new Intent("android.intent.action.INFO_DIRECCIONIP"));
                        }
                    });
                    alertDialog112.setNegativeButton("Launch", new DialogInterface.OnClickListener() { // from class: com.bugtroid.anonimato.1.55
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Intent LaunchIntent = anonimato.this.getPackageManager().getLaunchIntentForPackage("com.inuxmix.direccionip");
                            anonimato.this.startActivity(LaunchIntent);
                        }
                    });
                    alertDialog112.show();
                    return;
                case 11:
                    if (anonimato.this.estado[11].equals("Status: Not installed")) {
                        AlertDialog.Builder alertDialog12 = new AlertDialog.Builder(anonimato.this);
                        alertDialog12.setTitle("Spy Kit-Universal Mailer Actions...");
                        alertDialog12.setMessage("What do you want?");
                        alertDialog12.setIcon(R.drawable.spy);
                        alertDialog12.setNeutralButton("Install", new AnonymousClass56());
                        alertDialog12.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.anonimato.1.57
                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(DialogInterface dialog, int which) {
                                anonimato.this.startActivity(new Intent("android.intent.action.INFO_SPYKIT"));
                            }
                        });
                        alertDialog12.show();
                        return;
                    }
                    AlertDialog.Builder alertDialog122 = new AlertDialog.Builder(anonimato.this);
                    alertDialog122.setTitle("Spy Kit-Universal Mailer Actions...");
                    alertDialog122.setMessage("What do you want?");
                    alertDialog122.setIcon(R.drawable.spy);
                    alertDialog122.setNeutralButton("Uninstall", new DialogInterface.OnClickListener() { // from class: com.bugtroid.anonimato.1.58
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Uri packageURI = Uri.parse("package:com.jsxtech.spykit.universalmailer");
                            Intent uninstallIntent = new Intent("android.intent.action.DELETE", packageURI);
                            anonimato.this.startActivity(uninstallIntent);
                        }
                    });
                    alertDialog122.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.anonimato.1.59
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            anonimato.this.startActivity(new Intent("android.intent.action.INFO_SPYKIT"));
                        }
                    });
                    alertDialog122.setNegativeButton("Launch", new DialogInterface.OnClickListener() { // from class: com.bugtroid.anonimato.1.60
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Intent LaunchIntent = anonimato.this.getPackageManager().getLaunchIntentForPackage("com.jsxtech.spykit.universalmailer");
                            anonimato.this.startActivity(LaunchIntent);
                        }
                    });
                    alertDialog122.show();
                    return;
                default:
                    return;
            }
        }

        /* renamed from: com.bugtroid.anonimato$1$1  reason: invalid class name and collision with other inner class name */
        /* loaded from: classes.dex */
        class DialogInterface$OnClickListenerC01901 implements DialogInterface.OnClickListener {
            DialogInterface$OnClickListenerC01901() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                File getcache = anonimato.this.getCacheDir();
                anonimato.this.cachedir13 = getcache.getAbsolutePath();
                anonimato.this.dlDialog13 = new ProgressDialog(anonimato.this);
                anonimato.this.dlDialog13.setProgressStyle(0);
                anonimato.this.dlDialog13.setTitle("Downloading Proxy Browser");
                anonimato.this.dlDialog13.setMessage("Connecting");
                anonimato.this.dlDialog13.show();
                new Thread(new Runnable() { // from class: com.bugtroid.anonimato.1.1.1
                    @Override // java.lang.Runnable
                    public void run() {
                        String filePath = anonimato.this.path13;
                        final int ByteWritten = 0;
                        try {
                            URL fileUrl = new URL(anonimato.this.inet13);
                            URLConnection URLConn = fileUrl.openConnection();
                            InputStream is = URLConn.getInputStream();
                            String fileName = anonimato.this.inet13.substring(anonimato.this.inet13.lastIndexOf("/") + 1);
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
                                        anonimato.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.anonimato.1.1.1.2
                                            @Override // java.lang.Runnable
                                            public void run() {
                                                anonimato.this.dlDialog13.setTitle("Starting...");
                                            }
                                        });
                                        is.close();
                                        os.flush();
                                        os.close();
                                        Thread.sleep(200L);
                                        anonimato.this.dlDialog13.dismiss();
                                        Intent intent = new Intent("android.intent.action.VIEW");
                                        intent.setDataAndType(Uri.fromFile(new File(abs)), "application/vnd.android.package-archive");
                                        anonimato.this.startActivity(intent);
                                        anonimato.this.finish();
                                        return;
                                    }
                                    os.write(buf, 0, ByteRead);
                                    ByteWritten += ByteRead;
                                    anonimato.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.anonimato.1.1.1.1
                                        @Override // java.lang.Runnable
                                        public void run() {
                                            anonimato.this.dlDialog13.setMessage(ByteWritten + " Bytes");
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

        /* renamed from: com.bugtroid.anonimato$1$6  reason: invalid class name */
        /* loaded from: classes.dex */
        class AnonymousClass6 implements DialogInterface.OnClickListener {
            AnonymousClass6() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                File getcache = anonimato.this.getCacheDir();
                anonimato.this.cachedir2 = getcache.getAbsolutePath();
                anonimato.this.dlDialog2 = new ProgressDialog(anonimato.this);
                anonimato.this.dlDialog2.setProgressStyle(0);
                anonimato.this.dlDialog2.setTitle("Downloading Clean Master");
                anonimato.this.dlDialog2.setMessage("Connecting");
                anonimato.this.dlDialog2.show();
                new Thread(new Runnable() { // from class: com.bugtroid.anonimato.1.6.1
                    @Override // java.lang.Runnable
                    public void run() {
                        String filePath = anonimato.this.path2;
                        final int ByteWritten = 0;
                        try {
                            URL fileUrl = new URL(anonimato.this.inet2);
                            URLConnection URLConn = fileUrl.openConnection();
                            InputStream is = URLConn.getInputStream();
                            String fileName = anonimato.this.inet2.substring(anonimato.this.inet2.lastIndexOf("/") + 1);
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
                                        anonimato.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.anonimato.1.6.1.2
                                            @Override // java.lang.Runnable
                                            public void run() {
                                                anonimato.this.dlDialog2.setTitle("Starting...");
                                            }
                                        });
                                        is.close();
                                        os.flush();
                                        os.close();
                                        Thread.sleep(200L);
                                        anonimato.this.dlDialog2.dismiss();
                                        Intent intent = new Intent("android.intent.action.VIEW");
                                        intent.setDataAndType(Uri.fromFile(new File(abs)), "application/vnd.android.package-archive");
                                        anonimato.this.startActivity(intent);
                                        anonimato.this.finish();
                                        return;
                                    }
                                    os.write(buf, 0, ByteRead);
                                    ByteWritten += ByteRead;
                                    anonimato.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.anonimato.1.6.1.1
                                        @Override // java.lang.Runnable
                                        public void run() {
                                            anonimato.this.dlDialog2.setMessage(ByteWritten + " Bytes");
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

        /* renamed from: com.bugtroid.anonimato$1$11  reason: invalid class name */
        /* loaded from: classes.dex */
        class AnonymousClass11 implements DialogInterface.OnClickListener {
            AnonymousClass11() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                File getcache = anonimato.this.getCacheDir();
                anonimato.this.cachedir3 = getcache.getAbsolutePath();
                anonimato.this.dlDialog3 = new ProgressDialog(anonimato.this);
                anonimato.this.dlDialog3.setProgressStyle(0);
                anonimato.this.dlDialog3.setTitle("Downloading Quicklab cleaner");
                anonimato.this.dlDialog3.setMessage("Connecting");
                anonimato.this.dlDialog3.show();
                new Thread(new Runnable() { // from class: com.bugtroid.anonimato.1.11.1
                    @Override // java.lang.Runnable
                    public void run() {
                        String filePath = anonimato.this.path3;
                        final int ByteWritten = 0;
                        try {
                            URL fileUrl = new URL(anonimato.this.inet3);
                            URLConnection URLConn = fileUrl.openConnection();
                            InputStream is = URLConn.getInputStream();
                            String fileName = anonimato.this.inet3.substring(anonimato.this.inet3.lastIndexOf("/") + 1);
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
                                        anonimato.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.anonimato.1.11.1.2
                                            @Override // java.lang.Runnable
                                            public void run() {
                                                anonimato.this.dlDialog3.setTitle("Starting");
                                            }
                                        });
                                        is.close();
                                        os.flush();
                                        os.close();
                                        Thread.sleep(200L);
                                        anonimato.this.dlDialog3.dismiss();
                                        Intent intent = new Intent("android.intent.action.VIEW");
                                        intent.setDataAndType(Uri.fromFile(new File(abs)), "application/vnd.android.package-archive");
                                        anonimato.this.startActivity(intent);
                                        anonimato.this.finish();
                                        return;
                                    }
                                    os.write(buf, 0, ByteRead);
                                    ByteWritten += ByteRead;
                                    anonimato.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.anonimato.1.11.1.1
                                        @Override // java.lang.Runnable
                                        public void run() {
                                            anonimato.this.dlDialog3.setMessage(ByteWritten + " Bytes");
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

        /* renamed from: com.bugtroid.anonimato$1$16  reason: invalid class name */
        /* loaded from: classes.dex */
        class AnonymousClass16 implements DialogInterface.OnClickListener {
            AnonymousClass16() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                File getcache = anonimato.this.getCacheDir();
                anonimato.this.cachedir4 = getcache.getAbsolutePath();
                anonimato.this.dlDialog4 = new ProgressDialog(anonimato.this);
                anonimato.this.dlDialog4.setProgressStyle(0);
                anonimato.this.dlDialog4.setTitle("Downloading Orbot");
                anonimato.this.dlDialog4.setMessage("Connecting");
                anonimato.this.dlDialog4.show();
                new Thread(new Runnable() { // from class: com.bugtroid.anonimato.1.16.1
                    @Override // java.lang.Runnable
                    public void run() {
                        String filePath = anonimato.this.path4;
                        final int ByteWritten = 0;
                        try {
                            URL fileUrl = new URL(anonimato.this.inet4);
                            URLConnection URLConn = fileUrl.openConnection();
                            InputStream is = URLConn.getInputStream();
                            String fileName = anonimato.this.inet4.substring(anonimato.this.inet4.lastIndexOf("/") + 1);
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
                                        anonimato.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.anonimato.1.16.1.2
                                            @Override // java.lang.Runnable
                                            public void run() {
                                                anonimato.this.dlDialog4.setTitle("Starting...");
                                            }
                                        });
                                        is.close();
                                        os.flush();
                                        os.close();
                                        Thread.sleep(200L);
                                        anonimato.this.dlDialog4.dismiss();
                                        Intent intent = new Intent("android.intent.action.VIEW");
                                        intent.setDataAndType(Uri.fromFile(new File(abs)), "application/vnd.android.package-archive");
                                        anonimato.this.startActivity(intent);
                                        anonimato.this.finish();
                                        return;
                                    }
                                    os.write(buf, 0, ByteRead);
                                    ByteWritten += ByteRead;
                                    anonimato.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.anonimato.1.16.1.1
                                        @Override // java.lang.Runnable
                                        public void run() {
                                            anonimato.this.dlDialog4.setMessage(ByteWritten + " Bytes");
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

        /* renamed from: com.bugtroid.anonimato$1$21  reason: invalid class name */
        /* loaded from: classes.dex */
        class AnonymousClass21 implements DialogInterface.OnClickListener {
            AnonymousClass21() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                File getcache = anonimato.this.getCacheDir();
                anonimato.this.cachedir5 = getcache.getAbsolutePath();
                anonimato.this.dlDialog5 = new ProgressDialog(anonimato.this);
                anonimato.this.dlDialog5.setProgressStyle(0);
                anonimato.this.dlDialog5.setTitle("Downloading Fakegps");
                anonimato.this.dlDialog5.setMessage("Connecting");
                anonimato.this.dlDialog5.show();
                new Thread(new Runnable() { // from class: com.bugtroid.anonimato.1.21.1
                    @Override // java.lang.Runnable
                    public void run() {
                        String filePath = anonimato.this.path5;
                        final int ByteWritten = 0;
                        try {
                            URL fileUrl = new URL(anonimato.this.inet5);
                            URLConnection URLConn = fileUrl.openConnection();
                            InputStream is = URLConn.getInputStream();
                            String fileName = anonimato.this.inet5.substring(anonimato.this.inet5.lastIndexOf("/") + 1);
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
                                        anonimato.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.anonimato.1.21.1.2
                                            @Override // java.lang.Runnable
                                            public void run() {
                                                anonimato.this.dlDialog5.setTitle("Starting...");
                                            }
                                        });
                                        is.close();
                                        os.flush();
                                        os.close();
                                        Thread.sleep(200L);
                                        anonimato.this.dlDialog5.dismiss();
                                        Intent intent = new Intent("android.intent.action.VIEW");
                                        intent.setDataAndType(Uri.fromFile(new File(abs)), "application/vnd.android.package-archive");
                                        anonimato.this.startActivity(intent);
                                        anonimato.this.finish();
                                        return;
                                    }
                                    os.write(buf, 0, ByteRead);
                                    ByteWritten += ByteRead;
                                    anonimato.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.anonimato.1.21.1.1
                                        @Override // java.lang.Runnable
                                        public void run() {
                                            anonimato.this.dlDialog5.setMessage(ByteWritten + " Bytes");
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

        /* renamed from: com.bugtroid.anonimato$1$26  reason: invalid class name */
        /* loaded from: classes.dex */
        class AnonymousClass26 implements DialogInterface.OnClickListener {
            AnonymousClass26() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                File getcache = anonimato.this.getCacheDir();
                anonimato.this.cachedir6 = getcache.getAbsolutePath();
                anonimato.this.dlDialog6 = new ProgressDialog(anonimato.this);
                anonimato.this.dlDialog6.setProgressStyle(0);
                anonimato.this.dlDialog6.setTitle("Downloading ChangeMac");
                anonimato.this.dlDialog6.setMessage("Connecting");
                anonimato.this.dlDialog6.show();
                new Thread(new Runnable() { // from class: com.bugtroid.anonimato.1.26.1
                    @Override // java.lang.Runnable
                    public void run() {
                        String filePath = anonimato.this.path6;
                        final int ByteWritten = 0;
                        try {
                            URL fileUrl = new URL(anonimato.this.inet6);
                            URLConnection URLConn = fileUrl.openConnection();
                            InputStream is = URLConn.getInputStream();
                            String fileName = anonimato.this.inet6.substring(anonimato.this.inet6.lastIndexOf("/") + 1);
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
                                        anonimato.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.anonimato.1.26.1.2
                                            @Override // java.lang.Runnable
                                            public void run() {
                                                anonimato.this.dlDialog6.setTitle("Starting...");
                                            }
                                        });
                                        is.close();
                                        os.flush();
                                        os.close();
                                        Thread.sleep(200L);
                                        anonimato.this.dlDialog6.dismiss();
                                        Intent intent = new Intent("android.intent.action.VIEW");
                                        intent.setDataAndType(Uri.fromFile(new File(abs)), "application/vnd.android.package-archive");
                                        anonimato.this.startActivity(intent);
                                        anonimato.this.finish();
                                        return;
                                    }
                                    os.write(buf, 0, ByteRead);
                                    ByteWritten += ByteRead;
                                    anonimato.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.anonimato.1.26.1.1
                                        @Override // java.lang.Runnable
                                        public void run() {
                                            anonimato.this.dlDialog6.setMessage(ByteWritten + " Bytes");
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

        /* renamed from: com.bugtroid.anonimato$1$31  reason: invalid class name */
        /* loaded from: classes.dex */
        class AnonymousClass31 implements DialogInterface.OnClickListener {
            AnonymousClass31() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                File getcache = anonimato.this.getCacheDir();
                anonimato.this.cachedir7 = getcache.getAbsolutePath();
                anonimato.this.dlDialog7 = new ProgressDialog(anonimato.this);
                anonimato.this.dlDialog7.setProgressStyle(0);
                anonimato.this.dlDialog7.setTitle("Downloading Orweb");
                anonimato.this.dlDialog7.setMessage("Connecting");
                anonimato.this.dlDialog7.show();
                new Thread(new Runnable() { // from class: com.bugtroid.anonimato.1.31.1
                    @Override // java.lang.Runnable
                    public void run() {
                        String filePath = anonimato.this.path7;
                        final int ByteWritten = 0;
                        try {
                            URL fileUrl = new URL(anonimato.this.inet7);
                            URLConnection URLConn = fileUrl.openConnection();
                            InputStream is = URLConn.getInputStream();
                            String fileName = anonimato.this.inet7.substring(anonimato.this.inet7.lastIndexOf("/") + 1);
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
                                        anonimato.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.anonimato.1.31.1.2
                                            @Override // java.lang.Runnable
                                            public void run() {
                                                anonimato.this.dlDialog7.setTitle("Starting...");
                                            }
                                        });
                                        is.close();
                                        os.flush();
                                        os.close();
                                        Thread.sleep(200L);
                                        anonimato.this.dlDialog7.dismiss();
                                        Intent intent = new Intent("android.intent.action.VIEW");
                                        intent.setDataAndType(Uri.fromFile(new File(abs)), "application/vnd.android.package-archive");
                                        anonimato.this.startActivity(intent);
                                        anonimato.this.finish();
                                        return;
                                    }
                                    os.write(buf, 0, ByteRead);
                                    ByteWritten += ByteRead;
                                    anonimato.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.anonimato.1.31.1.1
                                        @Override // java.lang.Runnable
                                        public void run() {
                                            anonimato.this.dlDialog7.setMessage(ByteWritten + " Bytes");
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

        /* renamed from: com.bugtroid.anonimato$1$36  reason: invalid class name */
        /* loaded from: classes.dex */
        class AnonymousClass36 implements DialogInterface.OnClickListener {
            AnonymousClass36() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                File getcache = anonimato.this.getCacheDir();
                anonimato.this.cachedir8 = getcache.getAbsolutePath();
                anonimato.this.dlDialog8 = new ProgressDialog(anonimato.this);
                anonimato.this.dlDialog8.setProgressStyle(0);
                anonimato.this.dlDialog8.setTitle("Downloading Proxydroid");
                anonimato.this.dlDialog8.setMessage("Connecting");
                anonimato.this.dlDialog8.show();
                new Thread(new Runnable() { // from class: com.bugtroid.anonimato.1.36.1
                    @Override // java.lang.Runnable
                    public void run() {
                        String filePath = anonimato.this.path8;
                        final int ByteWritten = 0;
                        try {
                            URL fileUrl = new URL(anonimato.this.inet8);
                            URLConnection URLConn = fileUrl.openConnection();
                            InputStream is = URLConn.getInputStream();
                            String fileName = anonimato.this.inet8.substring(anonimato.this.inet8.lastIndexOf("/") + 1);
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
                                        anonimato.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.anonimato.1.36.1.2
                                            @Override // java.lang.Runnable
                                            public void run() {
                                                anonimato.this.dlDialog8.setTitle("Starting...");
                                            }
                                        });
                                        is.close();
                                        os.flush();
                                        os.close();
                                        Thread.sleep(200L);
                                        anonimato.this.dlDialog8.dismiss();
                                        Intent intent = new Intent("android.intent.action.VIEW");
                                        intent.setDataAndType(Uri.fromFile(new File(abs)), "application/vnd.android.package-archive");
                                        anonimato.this.startActivity(intent);
                                        anonimato.this.finish();
                                        return;
                                    }
                                    os.write(buf, 0, ByteRead);
                                    ByteWritten += ByteRead;
                                    anonimato.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.anonimato.1.36.1.1
                                        @Override // java.lang.Runnable
                                        public void run() {
                                            anonimato.this.dlDialog8.setMessage(ByteWritten + " Bytes");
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

        /* renamed from: com.bugtroid.anonimato$1$41  reason: invalid class name */
        /* loaded from: classes.dex */
        class AnonymousClass41 implements DialogInterface.OnClickListener {
            AnonymousClass41() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                File getcache = anonimato.this.getCacheDir();
                anonimato.this.cachedir9 = getcache.getAbsolutePath();
                anonimato.this.dlDialog9 = new ProgressDialog(anonimato.this);
                anonimato.this.dlDialog9.setProgressStyle(0);
                anonimato.this.dlDialog9.setTitle("Downloading  IP Checker");
                anonimato.this.dlDialog9.setMessage("Connecting");
                anonimato.this.dlDialog9.show();
                new Thread(new Runnable() { // from class: com.bugtroid.anonimato.1.41.1
                    @Override // java.lang.Runnable
                    public void run() {
                        String filePath = anonimato.this.path8;
                        final int ByteWritten = 0;
                        try {
                            URL fileUrl = new URL(anonimato.this.inet9);
                            URLConnection URLConn = fileUrl.openConnection();
                            InputStream is = URLConn.getInputStream();
                            String fileName = anonimato.this.inet9.substring(anonimato.this.inet9.lastIndexOf("/") + 1);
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
                                        anonimato.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.anonimato.1.41.1.2
                                            @Override // java.lang.Runnable
                                            public void run() {
                                                anonimato.this.dlDialog9.setTitle("Starting...");
                                            }
                                        });
                                        is.close();
                                        os.flush();
                                        os.close();
                                        Thread.sleep(200L);
                                        anonimato.this.dlDialog9.dismiss();
                                        Intent intent = new Intent("android.intent.action.VIEW");
                                        intent.setDataAndType(Uri.fromFile(new File(abs)), "application/vnd.android.package-archive");
                                        anonimato.this.startActivity(intent);
                                        anonimato.this.finish();
                                        return;
                                    }
                                    os.write(buf, 0, ByteRead);
                                    ByteWritten += ByteRead;
                                    anonimato.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.anonimato.1.41.1.1
                                        @Override // java.lang.Runnable
                                        public void run() {
                                            anonimato.this.dlDialog9.setMessage(ByteWritten + " Bytes");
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

        /* renamed from: com.bugtroid.anonimato$1$46  reason: invalid class name */
        /* loaded from: classes.dex */
        class AnonymousClass46 implements DialogInterface.OnClickListener {
            AnonymousClass46() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                File getcache = anonimato.this.getCacheDir();
                anonimato.this.cachedir10 = getcache.getAbsolutePath();
                anonimato.this.dlDialog10 = new ProgressDialog(anonimato.this);
                anonimato.this.dlDialog10.setProgressStyle(0);
                anonimato.this.dlDialog10.setTitle("Downloading Proxy Server");
                anonimato.this.dlDialog10.setMessage("Connecting");
                anonimato.this.dlDialog10.show();
                new Thread(new Runnable() { // from class: com.bugtroid.anonimato.1.46.1
                    @Override // java.lang.Runnable
                    public void run() {
                        String filePath = anonimato.this.path8;
                        final int ByteWritten = 0;
                        try {
                            URL fileUrl = new URL(anonimato.this.inet10);
                            URLConnection URLConn = fileUrl.openConnection();
                            InputStream is = URLConn.getInputStream();
                            String fileName = anonimato.this.inet10.substring(anonimato.this.inet10.lastIndexOf("/") + 1);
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
                                        anonimato.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.anonimato.1.46.1.2
                                            @Override // java.lang.Runnable
                                            public void run() {
                                                anonimato.this.dlDialog10.setTitle("Starting...");
                                            }
                                        });
                                        is.close();
                                        os.flush();
                                        os.close();
                                        Thread.sleep(200L);
                                        anonimato.this.dlDialog10.dismiss();
                                        Intent intent = new Intent("android.intent.action.VIEW");
                                        intent.setDataAndType(Uri.fromFile(new File(abs)), "application/vnd.android.package-archive");
                                        anonimato.this.startActivity(intent);
                                        anonimato.this.finish();
                                        return;
                                    }
                                    os.write(buf, 0, ByteRead);
                                    ByteWritten += ByteRead;
                                    anonimato.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.anonimato.1.46.1.1
                                        @Override // java.lang.Runnable
                                        public void run() {
                                            anonimato.this.dlDialog10.setMessage(ByteWritten + " Bytes");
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

        /* renamed from: com.bugtroid.anonimato$1$51  reason: invalid class name */
        /* loaded from: classes.dex */
        class AnonymousClass51 implements DialogInterface.OnClickListener {
            AnonymousClass51() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                File getcache = anonimato.this.getCacheDir();
                anonimato.this.cachedir11 = getcache.getAbsolutePath();
                anonimato.this.dlDialog11 = new ProgressDialog(anonimato.this);
                anonimato.this.dlDialog11.setProgressStyle(0);
                anonimato.this.dlDialog11.setTitle("Downloading Direccion IP");
                anonimato.this.dlDialog11.setMessage("Connecting");
                anonimato.this.dlDialog11.show();
                new Thread(new Runnable() { // from class: com.bugtroid.anonimato.1.51.1
                    @Override // java.lang.Runnable
                    public void run() {
                        String filePath = anonimato.this.path11;
                        final int ByteWritten = 0;
                        try {
                            URL fileUrl = new URL(anonimato.this.inet11);
                            URLConnection URLConn = fileUrl.openConnection();
                            InputStream is = URLConn.getInputStream();
                            String fileName = anonimato.this.inet11.substring(anonimato.this.inet11.lastIndexOf("/") + 1);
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
                                        anonimato.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.anonimato.1.51.1.2
                                            @Override // java.lang.Runnable
                                            public void run() {
                                                anonimato.this.dlDialog11.setTitle("Starting...");
                                            }
                                        });
                                        is.close();
                                        os.flush();
                                        os.close();
                                        Thread.sleep(200L);
                                        anonimato.this.dlDialog11.dismiss();
                                        Intent intent = new Intent("android.intent.action.VIEW");
                                        intent.setDataAndType(Uri.fromFile(new File(abs)), "application/vnd.android.package-archive");
                                        anonimato.this.startActivity(intent);
                                        anonimato.this.finish();
                                        return;
                                    }
                                    os.write(buf, 0, ByteRead);
                                    ByteWritten += ByteRead;
                                    anonimato.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.anonimato.1.51.1.1
                                        @Override // java.lang.Runnable
                                        public void run() {
                                            anonimato.this.dlDialog11.setMessage(ByteWritten + " Bytes");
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

        /* renamed from: com.bugtroid.anonimato$1$56  reason: invalid class name */
        /* loaded from: classes.dex */
        class AnonymousClass56 implements DialogInterface.OnClickListener {
            AnonymousClass56() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                File getcache = anonimato.this.getCacheDir();
                anonimato.this.cachedir12 = getcache.getAbsolutePath();
                anonimato.this.dlDialog12 = new ProgressDialog(anonimato.this);
                anonimato.this.dlDialog12.setProgressStyle(0);
                anonimato.this.dlDialog12.setTitle("Downloading Spy Kit-Universal Mailer");
                anonimato.this.dlDialog12.setMessage("Connecting");
                anonimato.this.dlDialog12.show();
                new Thread(new Runnable() { // from class: com.bugtroid.anonimato.1.56.1
                    @Override // java.lang.Runnable
                    public void run() {
                        String filePath = anonimato.this.path12;
                        final int ByteWritten = 0;
                        try {
                            URL fileUrl = new URL(anonimato.this.inet12);
                            URLConnection URLConn = fileUrl.openConnection();
                            InputStream is = URLConn.getInputStream();
                            String fileName = anonimato.this.inet12.substring(anonimato.this.inet12.lastIndexOf("/") + 1);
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
                                        anonimato.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.anonimato.1.56.1.2
                                            @Override // java.lang.Runnable
                                            public void run() {
                                                anonimato.this.dlDialog12.setTitle("Starting...");
                                            }
                                        });
                                        is.close();
                                        os.flush();
                                        os.close();
                                        Thread.sleep(200L);
                                        anonimato.this.dlDialog12.dismiss();
                                        Intent intent = new Intent("android.intent.action.VIEW");
                                        intent.setDataAndType(Uri.fromFile(new File(abs)), "application/vnd.android.package-archive");
                                        anonimato.this.startActivity(intent);
                                        anonimato.this.finish();
                                        return;
                                    }
                                    os.write(buf, 0, ByteRead);
                                    ByteWritten += ByteRead;
                                    anonimato.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.anonimato.1.56.1.1
                                        @Override // java.lang.Runnable
                                        public void run() {
                                            anonimato.this.dlDialog12.setMessage(ByteWritten + " Bytes");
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
