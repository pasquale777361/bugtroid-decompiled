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
public class System extends Activity {
    ProgressDialog dlDialog1;
    ProgressDialog dlDialog10;
    ProgressDialog dlDialog11;
    ProgressDialog dlDialog12;
    ProgressDialog dlDialog13;
    ProgressDialog dlDialog14;
    ProgressDialog dlDialog2;
    ProgressDialog dlDialog3;
    ProgressDialog dlDialog4;
    ProgressDialog dlDialog5;
    ProgressDialog dlDialog6;
    ProgressDialog dlDialog7;
    ProgressDialog dlDialog8;
    ProgressDialog dlDialog9;
    String path1 = Environment.getExternalStorageDirectory() + "/";
    String inet1 = "http://www.bugtraq-team.com:6013/android/tools/system/com.jrummy.root.browserfree-2.apk";
    String cachedir1 = "";
    String filename1 = "com.jrummy.root.browserfree-2.apk";
    String path2 = Environment.getExternalStorageDirectory() + "/";
    String inet2 = "http://www.bugtraq-team.com:6013/android/tools/system/com.rs.autorun-1.apk";
    String cachedir2 = "";
    String filename2 = "com.rs.autorun-1.apk";
    String path3 = Environment.getExternalStorageDirectory() + "/";
    String inet3 = "http://www.bugtraq-team.com:6013/android/tools/system/ds.cpuoverlay-1.apk";
    String cachedir3 = "";
    String filename3 = "ds.cpuoverlay-1.apk";
    String path4 = Environment.getExternalStorageDirectory() + "/";
    String inet4 = "http://www.bugtraq-team.com:6013/android/tools/system/ru.zdevs.zarchiver-1.apk";
    String cachedir4 = "";
    String filename4 = "ru.zdevs.zarchiver-1.apk";
    String path5 = Environment.getExternalStorageDirectory() + "/";
    String inet5 = "http://www.bugtraq-team.com:6013/android/tools/system/com.eolwral.osmonitor-2.apk";
    String cachedir5 = "";
    String filename5 = "com.eolwral.osmonitor-2.apk";
    String path6 = Environment.getExternalStorageDirectory() + "/";
    String inet6 = "http://www.bugtraq-team.com:6013/android/tools/system/org.connectbot-1.apk";
    String cachedir6 = "";
    String filename6 = "org.connectbot-1.apk";
    String path7 = Environment.getExternalStorageDirectory() + "/";
    String inet7 = "http://www.bugtraq-team.com:6013/android/tools/system/com.jrummy.liberty.toolbox-2.apk";
    String cachedir7 = "";
    String filename7 = "com.jrummy.liberty.toolbox-2.apk";
    String path8 = Environment.getExternalStorageDirectory() + "/";
    String inet8 = "http://www.bugtraq-team.com:6013/android/tools/system/com.ayansoft.androphp-1.apk";
    String cachedir8 = "";
    String filename8 = "com.ayansoft.androphp-1.apk";
    String path9 = Environment.getExternalStorageDirectory() + "/";
    String inet9 = "http://www.bugtraq-team.com:6013/android/tools/system/com.ghostsq.commander-2.apk";
    String cachedir9 = "";
    String filename9 = "com.ghostsq.commander-2.apk";
    String path10 = Environment.getExternalStorageDirectory() + "/";
    String inet10 = "http://www.bugtraq-team.com:6013/android/tools/system/com.ghostsq.commander.samba-2.apk";
    String cachedir10 = "";
    String filename10 = "com.ghostsq.commander.samba-2.apk";
    String path11 = Environment.getExternalStorageDirectory() + "/";
    String inet11 = "http://www.bugtraq-team.com:6013/android/tools/system/com.ghostsq.commander.sftp-1.apk";
    String cachedir11 = "";
    String filename11 = "com.ghostsq.commander-1.sft.apk";
    String path12 = Environment.getExternalStorageDirectory() + "/";
    String inet12 = "http://www.bugtraq-team.com:6013/android/tools/system/com.tresksoft.toolbox-1.apk";
    String cachedir12 = "";
    String filename12 = "com.tresksoft.toolbox-1.apk";
    String path13 = Environment.getExternalStorageDirectory() + "/";
    String inet13 = "http://www.bugtraq-team.com:6013/android/tools/system/com.rootuninstaller.rambooster-1.apk";
    String cachedir13 = "";
    String filename13 = "com.rootuninstaller.rambooster-1.apk";
    String path14 = Environment.getExternalStorageDirectory() + "/";
    String inet14 = "http://www.bugtraq-team.com:6013/android/tools/system/org.mortbay.ijetty-1.apk";
    String cachedir14 = "";
    String filename14 = "org.mortbay.ijetty-1.apk";
    String[] countries = {"Root Browser", "Autorun", "Cpuoverlay", "Zarchiver", "Osmonitor", "ConnectBot", "ROM Toolbox Lite", "androPHP", "Ghost Comander", "Ghost Comander SMB", "Ghost Comander SFTP", "Android Assistant", "Ram Booster", "Jetty"};
    int[] flags = {R.drawable.rootbrowser, R.drawable.autorun, R.drawable.cpuoverla, R.drawable.zarchiver, R.drawable.os, R.drawable.connectbot, R.drawable.rom, R.drawable.androphp, R.drawable.ghost, R.drawable.ghost1, R.drawable.ghost2, R.drawable.androidassistant, R.drawable.rambooster, R.drawable.jetty};
    String[] estado = {"", "", "", "", "", "", "", "", "", "", "", "", "", ""};

    @Override // android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.anonimato);
        String[] tools = {"com.jrummy.root.browserfree", "com.rs.autorun", "ds.cpuoverlay", "ru.zdevs.zarchiver", "com.eolwral.osmonitor", "org.connectbot", "com.jrummy.liberty.toolbox", "com.ayansoft.androphp", "com.ghostsq.commander", "com.ghostsq.commander.samba", "com.ghostsq.commander.sftp", "com.tresksoft.toolbox", "com.rootuninstaller.rambooster", "org.mortbay.ijetty"};
        for (int num = 0; num < tools.length; num++) {
            boolean installed = appInstalledOrNot(tools[num]);
            if (installed) {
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
        AdapterView.OnItemClickListener itemClickListener = new AnonymousClass1();
        listView.setOnItemClickListener(itemClickListener);
    }

    /* renamed from: com.bugtroid.System$1  reason: invalid class name */
    /* loaded from: classes.dex */
    class AnonymousClass1 implements AdapterView.OnItemClickListener {
        AnonymousClass1() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> parent, View container, int position, long id) {
            switch (position) {
                case 0:
                    if (System.this.estado[0].equals("Status: Not installed")) {
                        AlertDialog.Builder alertDialog1 = new AlertDialog.Builder(System.this);
                        alertDialog1.setTitle("Root Browser Actions...");
                        alertDialog1.setMessage("What do you want?");
                        alertDialog1.setIcon(R.drawable.rootbrowser);
                        alertDialog1.setNeutralButton("Install", new DialogInterface$OnClickListenerC01611());
                        alertDialog1.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.System.1.2
                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(DialogInterface dialog, int which) {
                                System.this.startActivity(new Intent("android.intent.action.INFO_ROOTBROWSER"));
                            }
                        });
                        alertDialog1.show();
                        return;
                    }
                    AlertDialog.Builder alertDialog12 = new AlertDialog.Builder(System.this);
                    alertDialog12.setTitle("Root Browser Actions...");
                    alertDialog12.setMessage("What do you want?");
                    alertDialog12.setIcon(R.drawable.rootbrowser);
                    alertDialog12.setNeutralButton("Uninstall", new DialogInterface.OnClickListener() { // from class: com.bugtroid.System.1.3
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Uri packageURI = Uri.parse("package:com.jrummy.root.browserfree");
                            Intent uninstallIntent = new Intent("android.intent.action.DELETE", packageURI);
                            System.this.startActivity(uninstallIntent);
                        }
                    });
                    alertDialog12.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.System.1.4
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            System.this.startActivity(new Intent("android.intent.action.INFO_ROOTBROWSER"));
                        }
                    });
                    alertDialog12.setNegativeButton("Launch", new DialogInterface.OnClickListener() { // from class: com.bugtroid.System.1.5
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Intent LaunchIntent = System.this.getPackageManager().getLaunchIntentForPackage("com.jrummy.root.browserfree");
                            System.this.startActivity(LaunchIntent);
                        }
                    });
                    alertDialog12.show();
                    return;
                case 1:
                    if (System.this.estado[1].equals("Status: Not installed")) {
                        AlertDialog.Builder alertDialog2 = new AlertDialog.Builder(System.this);
                        alertDialog2.setTitle("Autorun Actions...");
                        alertDialog2.setMessage("What do you want?");
                        alertDialog2.setIcon(R.drawable.autorun);
                        alertDialog2.setNeutralButton("Install", new AnonymousClass6());
                        alertDialog2.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.System.1.7
                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(DialogInterface dialog, int which) {
                                System.this.startActivity(new Intent("android.intent.action.INFO_AUTORUN"));
                            }
                        });
                        alertDialog2.show();
                        return;
                    }
                    AlertDialog.Builder alertDialog22 = new AlertDialog.Builder(System.this);
                    alertDialog22.setTitle("Autorun Actions...");
                    alertDialog22.setMessage("What do you want?");
                    alertDialog22.setIcon(R.drawable.autorun);
                    alertDialog22.setNeutralButton("Uninstall", new DialogInterface.OnClickListener() { // from class: com.bugtroid.System.1.8
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Uri packageURI = Uri.parse("package:com.rs.autorun");
                            Intent uninstallIntent = new Intent("android.intent.action.DELETE", packageURI);
                            System.this.startActivity(uninstallIntent);
                        }
                    });
                    alertDialog22.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.System.1.9
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            System.this.startActivity(new Intent("android.intent.action.INFO_AUTORUN"));
                        }
                    });
                    alertDialog22.setNegativeButton("Launch", new DialogInterface.OnClickListener() { // from class: com.bugtroid.System.1.10
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Intent LaunchIntent = System.this.getPackageManager().getLaunchIntentForPackage("com.rs.autorun");
                            System.this.startActivity(LaunchIntent);
                        }
                    });
                    alertDialog22.show();
                    return;
                case 2:
                    if (System.this.estado[2].equals("Status: Not installed")) {
                        AlertDialog.Builder alertDialog3 = new AlertDialog.Builder(System.this);
                        alertDialog3.setTitle("Cpuoverlay Actions...");
                        alertDialog3.setMessage("What do you want?");
                        alertDialog3.setIcon(R.drawable.cpuoverla);
                        alertDialog3.setNeutralButton("Install", new AnonymousClass11());
                        alertDialog3.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.System.1.12
                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(DialogInterface dialog, int which) {
                                System.this.startActivity(new Intent("android.intent.action.INFO_CPUOVERLAY"));
                            }
                        });
                        alertDialog3.show();
                        return;
                    }
                    AlertDialog.Builder alertDialog32 = new AlertDialog.Builder(System.this);
                    alertDialog32.setTitle("Cpuoverlay Actions...");
                    alertDialog32.setMessage("What do you want?");
                    alertDialog32.setIcon(R.drawable.cpuoverla);
                    alertDialog32.setNeutralButton("Uninstall", new DialogInterface.OnClickListener() { // from class: com.bugtroid.System.1.13
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Uri packageURI = Uri.parse("package:ds.cpuoverlay");
                            Intent uninstallIntent = new Intent("android.intent.action.DELETE", packageURI);
                            System.this.startActivity(uninstallIntent);
                        }
                    });
                    alertDialog32.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.System.1.14
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            System.this.startActivity(new Intent("android.intent.action.INFO_CPUOVERLAY"));
                        }
                    });
                    alertDialog32.setNegativeButton("Launch", new DialogInterface.OnClickListener() { // from class: com.bugtroid.System.1.15
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Intent LaunchIntent = System.this.getPackageManager().getLaunchIntentForPackage("ds.cpuoverlay");
                            System.this.startActivity(LaunchIntent);
                        }
                    });
                    alertDialog32.show();
                    return;
                case 3:
                    if (System.this.estado[3].equals("Status: Not installed")) {
                        AlertDialog.Builder alertDialog4 = new AlertDialog.Builder(System.this);
                        alertDialog4.setTitle("Zarchiver Actions...");
                        alertDialog4.setMessage("What do you want?");
                        alertDialog4.setIcon(R.drawable.zarchiver);
                        alertDialog4.setNeutralButton("Install", new AnonymousClass16());
                        alertDialog4.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.System.1.17
                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(DialogInterface dialog, int which) {
                                System.this.startActivity(new Intent("android.intent.action.INFO_ZARCHIVER"));
                            }
                        });
                        alertDialog4.show();
                        return;
                    }
                    AlertDialog.Builder alertDialog42 = new AlertDialog.Builder(System.this);
                    alertDialog42.setTitle("zarchiver Actions...");
                    alertDialog42.setMessage("What do you want?");
                    alertDialog42.setIcon(R.drawable.zarchiver);
                    alertDialog42.setNeutralButton("Uninstall", new DialogInterface.OnClickListener() { // from class: com.bugtroid.System.1.18
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Uri packageURI = Uri.parse("package:ru.zdevs.zarchiver");
                            Intent uninstallIntent = new Intent("android.intent.action.DELETE", packageURI);
                            System.this.startActivity(uninstallIntent);
                        }
                    });
                    alertDialog42.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.System.1.19
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            System.this.startActivity(new Intent("android.intent.action.INFO_ZARCHIVER"));
                        }
                    });
                    alertDialog42.setNegativeButton("Launch", new DialogInterface.OnClickListener() { // from class: com.bugtroid.System.1.20
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Intent LaunchIntent = System.this.getPackageManager().getLaunchIntentForPackage("ru.zdevs.zarchiver");
                            System.this.startActivity(LaunchIntent);
                        }
                    });
                    alertDialog42.show();
                    return;
                case 4:
                    if (System.this.estado[4].equals("Status: Not installed")) {
                        AlertDialog.Builder alertDialog5 = new AlertDialog.Builder(System.this);
                        alertDialog5.setTitle("Osmonitor  Actions...");
                        alertDialog5.setMessage("What do you want?");
                        alertDialog5.setIcon(R.drawable.os);
                        alertDialog5.setNeutralButton("Install", new AnonymousClass21());
                        alertDialog5.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.System.1.22
                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(DialogInterface dialog, int which) {
                                System.this.startActivity(new Intent("android.intent.action.INFO_OS"));
                            }
                        });
                        alertDialog5.show();
                        return;
                    }
                    AlertDialog.Builder alertDialog52 = new AlertDialog.Builder(System.this);
                    alertDialog52.setTitle("Osmonitor  Actions...");
                    alertDialog52.setMessage("What do you want?");
                    alertDialog52.setIcon(R.drawable.os);
                    alertDialog52.setNeutralButton("Uninstall", new DialogInterface.OnClickListener() { // from class: com.bugtroid.System.1.23
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Uri packageURI = Uri.parse("package:com.eolwral.osmonitor");
                            Intent uninstallIntent = new Intent("android.intent.action.DELETE", packageURI);
                            System.this.startActivity(uninstallIntent);
                        }
                    });
                    alertDialog52.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.System.1.24
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            System.this.startActivity(new Intent("android.intent.action.INFO_OS"));
                        }
                    });
                    alertDialog52.setNegativeButton("Launch", new DialogInterface.OnClickListener() { // from class: com.bugtroid.System.1.25
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Intent LaunchIntent = System.this.getPackageManager().getLaunchIntentForPackage("com.eolwral.osmonitor");
                            System.this.startActivity(LaunchIntent);
                        }
                    });
                    alertDialog52.show();
                    return;
                case 5:
                    if (System.this.estado[5].equals("Status: Not installed")) {
                        AlertDialog.Builder alertDialog6 = new AlertDialog.Builder(System.this);
                        alertDialog6.setTitle("ConnectBot Actions...");
                        alertDialog6.setMessage("What do you want?");
                        alertDialog6.setIcon(R.drawable.connectbot);
                        alertDialog6.setNeutralButton("Install", new AnonymousClass26());
                        alertDialog6.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.System.1.27
                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(DialogInterface dialog, int which) {
                                System.this.startActivity(new Intent("android.intent.action.INFO_CONNECTBOT"));
                            }
                        });
                        alertDialog6.show();
                        return;
                    }
                    AlertDialog.Builder alertDialog62 = new AlertDialog.Builder(System.this);
                    alertDialog62.setTitle("ConnectBot Actions...");
                    alertDialog62.setMessage("What do you want?");
                    alertDialog62.setIcon(R.drawable.connectbot);
                    alertDialog62.setNeutralButton("Uninstall", new DialogInterface.OnClickListener() { // from class: com.bugtroid.System.1.28
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Uri packageURI = Uri.parse("package:org.connectbot");
                            Intent uninstallIntent = new Intent("android.intent.action.DELETE", packageURI);
                            System.this.startActivity(uninstallIntent);
                        }
                    });
                    alertDialog62.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.System.1.29
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            System.this.startActivity(new Intent("android.intent.action.INFO_CONNECTBOT"));
                        }
                    });
                    alertDialog62.setNegativeButton("Launch", new DialogInterface.OnClickListener() { // from class: com.bugtroid.System.1.30
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Intent LaunchIntent = System.this.getPackageManager().getLaunchIntentForPackage("org.connectbot");
                            System.this.startActivity(LaunchIntent);
                        }
                    });
                    alertDialog62.show();
                    return;
                case 6:
                    if (System.this.estado[6].equals("Status: Not installed")) {
                        AlertDialog.Builder alertDialog7 = new AlertDialog.Builder(System.this);
                        alertDialog7.setTitle("ROM Toolbox Litle Actions...");
                        alertDialog7.setMessage("What do you want?");
                        alertDialog7.setIcon(R.drawable.rom);
                        alertDialog7.setNeutralButton("Install", new AnonymousClass31());
                        alertDialog7.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.System.1.32
                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(DialogInterface dialog, int which) {
                                System.this.startActivity(new Intent("android.intent.action.INFO_ROM"));
                            }
                        });
                        alertDialog7.show();
                        return;
                    }
                    AlertDialog.Builder alertDialog72 = new AlertDialog.Builder(System.this);
                    alertDialog72.setTitle("Zipper Actions...");
                    alertDialog72.setMessage("What do you want?");
                    alertDialog72.setIcon(R.drawable.rom);
                    alertDialog72.setNeutralButton("Uninstall", new DialogInterface.OnClickListener() { // from class: com.bugtroid.System.1.33
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Uri packageURI = Uri.parse("package:com.jrummy.liberty.toolbox");
                            Intent uninstallIntent = new Intent("android.intent.action.DELETE", packageURI);
                            System.this.startActivity(uninstallIntent);
                        }
                    });
                    alertDialog72.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.System.1.34
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            System.this.startActivity(new Intent("android.intent.action.INFO_ROM"));
                        }
                    });
                    alertDialog72.setNegativeButton("Launch", new DialogInterface.OnClickListener() { // from class: com.bugtroid.System.1.35
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Intent LaunchIntent = System.this.getPackageManager().getLaunchIntentForPackage("com.jrummy.liberty.toolbox");
                            System.this.startActivity(LaunchIntent);
                        }
                    });
                    alertDialog72.show();
                    return;
                case MotionEventCompat.ACTION_HOVER_MOVE /* 7 */:
                    if (System.this.estado[7].equals("Status: Not installed")) {
                        AlertDialog.Builder alertDialog8 = new AlertDialog.Builder(System.this);
                        alertDialog8.setTitle("androPHP Actions...");
                        alertDialog8.setMessage("What do you want?");
                        alertDialog8.setIcon(R.drawable.androphp);
                        alertDialog8.setNeutralButton("Install", new AnonymousClass36());
                        alertDialog8.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.System.1.37
                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(DialogInterface dialog, int which) {
                                System.this.startActivity(new Intent("android.intent.action.INFO_ANDROPHP"));
                            }
                        });
                        alertDialog8.show();
                        return;
                    }
                    AlertDialog.Builder alertDialog82 = new AlertDialog.Builder(System.this);
                    alertDialog82.setTitle("androPHP Actions...");
                    alertDialog82.setMessage("What do you want?");
                    alertDialog82.setIcon(R.drawable.androphp);
                    alertDialog82.setNeutralButton("Uninstall", new DialogInterface.OnClickListener() { // from class: com.bugtroid.System.1.38
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Uri packageURI = Uri.parse("package:com.ayansoft.androphp");
                            Intent uninstallIntent = new Intent("android.intent.action.DELETE", packageURI);
                            System.this.startActivity(uninstallIntent);
                        }
                    });
                    alertDialog82.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.System.1.39
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            System.this.startActivity(new Intent("android.intent.action.INFO_ANDROPHP"));
                        }
                    });
                    alertDialog82.setNegativeButton("Launch", new DialogInterface.OnClickListener() { // from class: com.bugtroid.System.1.40
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Intent LaunchIntent = System.this.getPackageManager().getLaunchIntentForPackage("com.ayansoft.androphp");
                            System.this.startActivity(LaunchIntent);
                        }
                    });
                    alertDialog82.show();
                    return;
                case 8:
                    if (System.this.estado[8].equals("Status: Not installed")) {
                        AlertDialog.Builder alertDialog9 = new AlertDialog.Builder(System.this);
                        alertDialog9.setTitle("Ghost Commander Actions...");
                        alertDialog9.setMessage("What do you want?");
                        alertDialog9.setIcon(R.drawable.ghost);
                        alertDialog9.setNeutralButton("Install", new AnonymousClass41());
                        alertDialog9.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.System.1.42
                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(DialogInterface dialog, int which) {
                                System.this.startActivity(new Intent("android.intent.action.INFO_GHOST"));
                            }
                        });
                        alertDialog9.show();
                        return;
                    }
                    AlertDialog.Builder alertDialog92 = new AlertDialog.Builder(System.this);
                    alertDialog92.setTitle("Ghost Commander Actions...");
                    alertDialog92.setMessage("What do you want?");
                    alertDialog92.setIcon(R.drawable.ghost);
                    alertDialog92.setNeutralButton("Uninstall", new DialogInterface.OnClickListener() { // from class: com.bugtroid.System.1.43
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Uri packageURI = Uri.parse("package:com.ghostsq.commander");
                            Intent uninstallIntent = new Intent("android.intent.action.DELETE", packageURI);
                            System.this.startActivity(uninstallIntent);
                        }
                    });
                    alertDialog92.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.System.1.44
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            System.this.startActivity(new Intent("android.intent.action.INFO_GHOST"));
                        }
                    });
                    alertDialog92.setNegativeButton("Launch", new DialogInterface.OnClickListener() { // from class: com.bugtroid.System.1.45
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Intent LaunchIntent = System.this.getPackageManager().getLaunchIntentForPackage("com.ghostsq.commander");
                            System.this.startActivity(LaunchIntent);
                        }
                    });
                    alertDialog92.show();
                    return;
                case MotionEventCompat.ACTION_HOVER_ENTER /* 9 */:
                    if (System.this.estado[9].equals("Status: Not installed")) {
                        AlertDialog.Builder alertDialog10 = new AlertDialog.Builder(System.this);
                        alertDialog10.setTitle("Ghost Commander Samba Actions...");
                        alertDialog10.setMessage("What do you want?");
                        alertDialog10.setIcon(R.drawable.ghost1);
                        alertDialog10.setNeutralButton("Install", new AnonymousClass46());
                        alertDialog10.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.System.1.47
                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(DialogInterface dialog, int which) {
                                System.this.startActivity(new Intent("android.intent.action.INFO_GHOSTSAMBA"));
                            }
                        });
                        alertDialog10.show();
                        return;
                    }
                    AlertDialog.Builder alertDialog102 = new AlertDialog.Builder(System.this);
                    alertDialog102.setTitle("Ghost Commander Samba Actions...");
                    alertDialog102.setMessage("What do you want?");
                    alertDialog102.setIcon(R.drawable.ghost1);
                    alertDialog102.setNeutralButton("Uninstall", new DialogInterface.OnClickListener() { // from class: com.bugtroid.System.1.48
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Uri packageURI = Uri.parse("package:com.ghostsq.commander.samba");
                            Intent uninstallIntent = new Intent("android.intent.action.DELETE", packageURI);
                            System.this.startActivity(uninstallIntent);
                        }
                    });
                    alertDialog102.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.System.1.49
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            System.this.startActivity(new Intent("android.intent.action.INFO_GHOSTSAMBA"));
                        }
                    });
                    alertDialog102.setNegativeButton("Launch", new DialogInterface.OnClickListener() { // from class: com.bugtroid.System.1.50
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Intent LaunchIntent = System.this.getPackageManager().getLaunchIntentForPackage("com.ghostsq.commander");
                            System.this.startActivity(LaunchIntent);
                        }
                    });
                    alertDialog102.show();
                    return;
                case MotionEventCompat.ACTION_HOVER_EXIT /* 10 */:
                    if (System.this.estado[10].equals("Status: Not installed")) {
                        AlertDialog.Builder alertDialog11 = new AlertDialog.Builder(System.this);
                        alertDialog11.setTitle("Ghost Commander SFTP Actions...");
                        alertDialog11.setMessage("What do you want?");
                        alertDialog11.setIcon(R.drawable.ghost2);
                        alertDialog11.setNeutralButton("Install", new AnonymousClass51());
                        alertDialog11.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.System.1.52
                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(DialogInterface dialog, int which) {
                                System.this.startActivity(new Intent("android.intent.action.INFO_GHOSTSFTP"));
                            }
                        });
                        alertDialog11.show();
                        return;
                    }
                    AlertDialog.Builder alertDialog112 = new AlertDialog.Builder(System.this);
                    alertDialog112.setTitle("Ghost Commander SFTP Actions...");
                    alertDialog112.setMessage("What do you want?");
                    alertDialog112.setIcon(R.drawable.ghost2);
                    alertDialog112.setNeutralButton("Uninstall", new DialogInterface.OnClickListener() { // from class: com.bugtroid.System.1.53
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Uri packageURI = Uri.parse("package:com.ghostsq.commander.sftp");
                            Intent uninstallIntent = new Intent("android.intent.action.DELETE", packageURI);
                            System.this.startActivity(uninstallIntent);
                        }
                    });
                    alertDialog112.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.System.1.54
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            System.this.startActivity(new Intent("android.intent.action.INFO_GHOSTSFTP"));
                        }
                    });
                    alertDialog112.setNegativeButton("Launch", new DialogInterface.OnClickListener() { // from class: com.bugtroid.System.1.55
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Intent LaunchIntent = System.this.getPackageManager().getLaunchIntentForPackage("com.ghostsq.commander");
                            System.this.startActivity(LaunchIntent);
                        }
                    });
                    alertDialog112.show();
                    return;
                case 11:
                    if (System.this.estado[11].equals("Status: Not installed")) {
                        AlertDialog.Builder alertDialog122 = new AlertDialog.Builder(System.this);
                        alertDialog122.setTitle("Android Assistant Actions...");
                        alertDialog122.setMessage("What do you want?");
                        alertDialog122.setIcon(R.drawable.androidassistant);
                        alertDialog122.setNeutralButton("Install", new AnonymousClass56());
                        alertDialog122.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.System.1.57
                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(DialogInterface dialog, int which) {
                                System.this.startActivity(new Intent("android.intent.action.INFO_ANDROIDASSISTANT"));
                            }
                        });
                        alertDialog122.show();
                        return;
                    }
                    AlertDialog.Builder alertDialog123 = new AlertDialog.Builder(System.this);
                    alertDialog123.setTitle("Android Assistant Actions...");
                    alertDialog123.setMessage("What do you want?");
                    alertDialog123.setIcon(R.drawable.androidassistant);
                    alertDialog123.setNeutralButton("Uninstall", new DialogInterface.OnClickListener() { // from class: com.bugtroid.System.1.58
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Uri packageURI = Uri.parse("package:com.tresksoft.toolbox");
                            Intent uninstallIntent = new Intent("android.intent.action.DELETE", packageURI);
                            System.this.startActivity(uninstallIntent);
                        }
                    });
                    alertDialog123.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.System.1.59
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            System.this.startActivity(new Intent("android.intent.action.INFO_ANDROIDASSISTANT"));
                        }
                    });
                    alertDialog123.setNegativeButton("Launch", new DialogInterface.OnClickListener() { // from class: com.bugtroid.System.1.60
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Intent LaunchIntent = System.this.getPackageManager().getLaunchIntentForPackage("com.tresksoft.toolbox");
                            System.this.startActivity(LaunchIntent);
                        }
                    });
                    alertDialog123.show();
                    return;
                case 12:
                    if (System.this.estado[12].equals("Status: Not installed")) {
                        AlertDialog.Builder alertDialog13 = new AlertDialog.Builder(System.this);
                        alertDialog13.setTitle("Ram Booster Actions...");
                        alertDialog13.setMessage("What do you want?");
                        alertDialog13.setIcon(R.drawable.rambooster);
                        alertDialog13.setNeutralButton("Install", new AnonymousClass61());
                        alertDialog13.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.System.1.62
                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(DialogInterface dialog, int which) {
                                System.this.startActivity(new Intent("android.intent.action.INFO_RAMBOOSTER"));
                            }
                        });
                        alertDialog13.show();
                        return;
                    }
                    AlertDialog.Builder alertDialog132 = new AlertDialog.Builder(System.this);
                    alertDialog132.setTitle("Ram Booster Actions...");
                    alertDialog132.setMessage("What do you want?");
                    alertDialog132.setIcon(R.drawable.rambooster);
                    alertDialog132.setNeutralButton("Uninstall", new DialogInterface.OnClickListener() { // from class: com.bugtroid.System.1.63
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Uri packageURI = Uri.parse("package:com.rootuninstaller.rambooster");
                            Intent uninstallIntent = new Intent("android.intent.action.DELETE", packageURI);
                            System.this.startActivity(uninstallIntent);
                        }
                    });
                    alertDialog132.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.System.1.64
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            System.this.startActivity(new Intent("android.intent.action.INFO_RAMBOOSTER"));
                        }
                    });
                    alertDialog132.setNegativeButton("Launch", new DialogInterface.OnClickListener() { // from class: com.bugtroid.System.1.65
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Intent LaunchIntent = System.this.getPackageManager().getLaunchIntentForPackage("com.rootuninstaller.rambooster");
                            System.this.startActivity(LaunchIntent);
                        }
                    });
                    alertDialog132.show();
                    return;
                case 13:
                    if (System.this.estado[13].equals("Status: Not installed")) {
                        AlertDialog.Builder alertDialog14 = new AlertDialog.Builder(System.this);
                        alertDialog14.setTitle("Jetty Actions...");
                        alertDialog14.setMessage("What do you want?");
                        alertDialog14.setIcon(R.drawable.jetty);
                        alertDialog14.setNeutralButton("Install", new AnonymousClass66());
                        alertDialog14.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.System.1.67
                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(DialogInterface dialog, int which) {
                                System.this.startActivity(new Intent("android.intent.action.INFO_JETTY"));
                            }
                        });
                        alertDialog14.show();
                        return;
                    }
                    AlertDialog.Builder alertDialog142 = new AlertDialog.Builder(System.this);
                    alertDialog142.setTitle("Jetty Actions...");
                    alertDialog142.setMessage("What do you want?");
                    alertDialog142.setIcon(R.drawable.jetty);
                    alertDialog142.setNeutralButton("Uninstall", new DialogInterface.OnClickListener() { // from class: com.bugtroid.System.1.68
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Uri packageURI = Uri.parse("package:org.mortbay.ijetty");
                            Intent uninstallIntent = new Intent("android.intent.action.DELETE", packageURI);
                            System.this.startActivity(uninstallIntent);
                        }
                    });
                    alertDialog142.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.System.1.69
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            System.this.startActivity(new Intent("android.intent.action.INFO_JETTY"));
                        }
                    });
                    alertDialog142.setNegativeButton("Launch", new DialogInterface.OnClickListener() { // from class: com.bugtroid.System.1.70
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Intent LaunchIntent = System.this.getPackageManager().getLaunchIntentForPackage("org.mortbay.ijetty");
                            System.this.startActivity(LaunchIntent);
                        }
                    });
                    alertDialog142.show();
                    return;
                default:
                    return;
            }
        }

        /* renamed from: com.bugtroid.System$1$1  reason: invalid class name and collision with other inner class name */
        /* loaded from: classes.dex */
        class DialogInterface$OnClickListenerC01611 implements DialogInterface.OnClickListener {
            DialogInterface$OnClickListenerC01611() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                File getcache = System.this.getCacheDir();
                System.this.cachedir1 = getcache.getAbsolutePath();
                System.this.dlDialog1 = new ProgressDialog(System.this);
                System.this.dlDialog1.setProgressStyle(0);
                System.this.dlDialog1.setTitle("Downloading Root Browser");
                System.this.dlDialog1.setMessage("Connecting");
                System.this.dlDialog1.show();
                new Thread(new Runnable() { // from class: com.bugtroid.System.1.1.1
                    @Override // java.lang.Runnable
                    public void run() {
                        String filePath = System.this.path1;
                        final int ByteWritten = 0;
                        try {
                            URL fileUrl = new URL(System.this.inet1);
                            URLConnection URLConn = fileUrl.openConnection();
                            InputStream is = URLConn.getInputStream();
                            String fileName = System.this.inet1.substring(System.this.inet1.lastIndexOf("/") + 1);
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
                                        System.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.System.1.1.1.2
                                            @Override // java.lang.Runnable
                                            public void run() {
                                                System.this.dlDialog1.setTitle("Starting...");
                                            }
                                        });
                                        is.close();
                                        os.flush();
                                        os.close();
                                        Thread.sleep(200L);
                                        System.this.dlDialog1.dismiss();
                                        Intent intent = new Intent("android.intent.action.VIEW");
                                        intent.setDataAndType(Uri.fromFile(new File(abs)), "application/vnd.android.package-archive");
                                        System.this.startActivity(intent);
                                        System.this.finish();
                                        return;
                                    }
                                    os.write(buf, 0, ByteRead);
                                    ByteWritten += ByteRead;
                                    System.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.System.1.1.1.1
                                        @Override // java.lang.Runnable
                                        public void run() {
                                            System.this.dlDialog1.setMessage(ByteWritten + " Bytes");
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

        /* renamed from: com.bugtroid.System$1$6  reason: invalid class name */
        /* loaded from: classes.dex */
        class AnonymousClass6 implements DialogInterface.OnClickListener {
            AnonymousClass6() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                File getcache = System.this.getCacheDir();
                System.this.cachedir2 = getcache.getAbsolutePath();
                System.this.dlDialog2 = new ProgressDialog(System.this);
                System.this.dlDialog2.setProgressStyle(0);
                System.this.dlDialog2.setTitle("Downloading Autorun");
                System.this.dlDialog2.setMessage("Connecting");
                System.this.dlDialog2.show();
                new Thread(new Runnable() { // from class: com.bugtroid.System.1.6.1
                    @Override // java.lang.Runnable
                    public void run() {
                        String filePath = System.this.path2;
                        final int ByteWritten = 0;
                        try {
                            URL fileUrl = new URL(System.this.inet2);
                            URLConnection URLConn = fileUrl.openConnection();
                            InputStream is = URLConn.getInputStream();
                            String fileName = System.this.inet2.substring(System.this.inet2.lastIndexOf("/") + 1);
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
                                        System.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.System.1.6.1.2
                                            @Override // java.lang.Runnable
                                            public void run() {
                                                System.this.dlDialog2.setTitle("Starting...");
                                            }
                                        });
                                        is.close();
                                        os.flush();
                                        os.close();
                                        Thread.sleep(200L);
                                        System.this.dlDialog2.dismiss();
                                        Intent intent = new Intent("android.intent.action.VIEW");
                                        intent.setDataAndType(Uri.fromFile(new File(abs)), "application/vnd.android.package-archive");
                                        System.this.startActivity(intent);
                                        System.this.finish();
                                        return;
                                    }
                                    os.write(buf, 0, ByteRead);
                                    ByteWritten += ByteRead;
                                    System.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.System.1.6.1.1
                                        @Override // java.lang.Runnable
                                        public void run() {
                                            System.this.dlDialog2.setMessage(ByteWritten + " Bytes");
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

        /* renamed from: com.bugtroid.System$1$11  reason: invalid class name */
        /* loaded from: classes.dex */
        class AnonymousClass11 implements DialogInterface.OnClickListener {
            AnonymousClass11() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                File getcache = System.this.getCacheDir();
                System.this.cachedir3 = getcache.getAbsolutePath();
                System.this.dlDialog3 = new ProgressDialog(System.this);
                System.this.dlDialog3.setProgressStyle(0);
                System.this.dlDialog3.setTitle("Downloading Cpuoverlay");
                System.this.dlDialog3.setMessage("Connecting");
                System.this.dlDialog3.show();
                new Thread(new Runnable() { // from class: com.bugtroid.System.1.11.1
                    @Override // java.lang.Runnable
                    public void run() {
                        String filePath = System.this.path3;
                        final int ByteWritten = 0;
                        try {
                            URL fileUrl = new URL(System.this.inet3);
                            URLConnection URLConn = fileUrl.openConnection();
                            InputStream is = URLConn.getInputStream();
                            String fileName = System.this.inet3.substring(System.this.inet3.lastIndexOf("/") + 1);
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
                                        System.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.System.1.11.1.2
                                            @Override // java.lang.Runnable
                                            public void run() {
                                                System.this.dlDialog3.setTitle("Starting");
                                            }
                                        });
                                        is.close();
                                        os.flush();
                                        os.close();
                                        Thread.sleep(200L);
                                        System.this.dlDialog3.dismiss();
                                        Intent intent = new Intent("android.intent.action.VIEW");
                                        intent.setDataAndType(Uri.fromFile(new File(abs)), "application/vnd.android.package-archive");
                                        System.this.startActivity(intent);
                                        System.this.finish();
                                        return;
                                    }
                                    os.write(buf, 0, ByteRead);
                                    ByteWritten += ByteRead;
                                    System.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.System.1.11.1.1
                                        @Override // java.lang.Runnable
                                        public void run() {
                                            System.this.dlDialog3.setMessage(ByteWritten + " Bytes");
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

        /* renamed from: com.bugtroid.System$1$16  reason: invalid class name */
        /* loaded from: classes.dex */
        class AnonymousClass16 implements DialogInterface.OnClickListener {
            AnonymousClass16() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                File getcache = System.this.getCacheDir();
                System.this.cachedir4 = getcache.getAbsolutePath();
                System.this.dlDialog4 = new ProgressDialog(System.this);
                System.this.dlDialog4.setProgressStyle(0);
                System.this.dlDialog4.setTitle("Downloading Zarchiver");
                System.this.dlDialog4.setMessage("Connecting");
                System.this.dlDialog4.show();
                new Thread(new Runnable() { // from class: com.bugtroid.System.1.16.1
                    @Override // java.lang.Runnable
                    public void run() {
                        String filePath = System.this.path4;
                        final int ByteWritten = 0;
                        try {
                            URL fileUrl = new URL(System.this.inet4);
                            URLConnection URLConn = fileUrl.openConnection();
                            InputStream is = URLConn.getInputStream();
                            String fileName = System.this.inet4.substring(System.this.inet4.lastIndexOf("/") + 1);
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
                                        System.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.System.1.16.1.2
                                            @Override // java.lang.Runnable
                                            public void run() {
                                                System.this.dlDialog4.setTitle("Starting...");
                                            }
                                        });
                                        is.close();
                                        os.flush();
                                        os.close();
                                        Thread.sleep(200L);
                                        System.this.dlDialog4.dismiss();
                                        Intent intent = new Intent("android.intent.action.VIEW");
                                        intent.setDataAndType(Uri.fromFile(new File(abs)), "application/vnd.android.package-archive");
                                        System.this.startActivity(intent);
                                        System.this.finish();
                                        return;
                                    }
                                    os.write(buf, 0, ByteRead);
                                    ByteWritten += ByteRead;
                                    System.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.System.1.16.1.1
                                        @Override // java.lang.Runnable
                                        public void run() {
                                            System.this.dlDialog4.setMessage(ByteWritten + " Bytes");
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

        /* renamed from: com.bugtroid.System$1$21  reason: invalid class name */
        /* loaded from: classes.dex */
        class AnonymousClass21 implements DialogInterface.OnClickListener {
            AnonymousClass21() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                File getcache = System.this.getCacheDir();
                System.this.cachedir5 = getcache.getAbsolutePath();
                System.this.dlDialog5 = new ProgressDialog(System.this);
                System.this.dlDialog5.setProgressStyle(0);
                System.this.dlDialog5.setTitle("Downloading Osmonitor");
                System.this.dlDialog5.setMessage("Connecting");
                System.this.dlDialog5.show();
                new Thread(new Runnable() { // from class: com.bugtroid.System.1.21.1
                    @Override // java.lang.Runnable
                    public void run() {
                        String filePath = System.this.path5;
                        final int ByteWritten = 0;
                        try {
                            URL fileUrl = new URL(System.this.inet5);
                            URLConnection URLConn = fileUrl.openConnection();
                            InputStream is = URLConn.getInputStream();
                            String fileName = System.this.inet5.substring(System.this.inet5.lastIndexOf("/") + 1);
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
                                        System.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.System.1.21.1.2
                                            @Override // java.lang.Runnable
                                            public void run() {
                                                System.this.dlDialog5.setTitle("Starting...");
                                            }
                                        });
                                        is.close();
                                        os.flush();
                                        os.close();
                                        Thread.sleep(200L);
                                        System.this.dlDialog5.dismiss();
                                        Intent intent = new Intent("android.intent.action.VIEW");
                                        intent.setDataAndType(Uri.fromFile(new File(abs)), "application/vnd.android.package-archive");
                                        System.this.startActivity(intent);
                                        System.this.finish();
                                        return;
                                    }
                                    os.write(buf, 0, ByteRead);
                                    ByteWritten += ByteRead;
                                    System.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.System.1.21.1.1
                                        @Override // java.lang.Runnable
                                        public void run() {
                                            System.this.dlDialog5.setMessage(ByteWritten + " Bytes");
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

        /* renamed from: com.bugtroid.System$1$26  reason: invalid class name */
        /* loaded from: classes.dex */
        class AnonymousClass26 implements DialogInterface.OnClickListener {
            AnonymousClass26() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                File getcache = System.this.getCacheDir();
                System.this.cachedir6 = getcache.getAbsolutePath();
                System.this.dlDialog6 = new ProgressDialog(System.this);
                System.this.dlDialog6.setProgressStyle(0);
                System.this.dlDialog6.setTitle("Downloading ConnectBot");
                System.this.dlDialog6.setMessage("Connecting");
                System.this.dlDialog6.show();
                new Thread(new Runnable() { // from class: com.bugtroid.System.1.26.1
                    @Override // java.lang.Runnable
                    public void run() {
                        String filePath = System.this.path6;
                        final int ByteWritten = 0;
                        try {
                            URL fileUrl = new URL(System.this.inet6);
                            URLConnection URLConn = fileUrl.openConnection();
                            InputStream is = URLConn.getInputStream();
                            String fileName = System.this.inet6.substring(System.this.inet6.lastIndexOf("/") + 1);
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
                                        System.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.System.1.26.1.2
                                            @Override // java.lang.Runnable
                                            public void run() {
                                                System.this.dlDialog6.setTitle("Starting...");
                                            }
                                        });
                                        is.close();
                                        os.flush();
                                        os.close();
                                        Thread.sleep(200L);
                                        System.this.dlDialog6.dismiss();
                                        Intent intent = new Intent("android.intent.action.VIEW");
                                        intent.setDataAndType(Uri.fromFile(new File(abs)), "application/vnd.android.package-archive");
                                        System.this.startActivity(intent);
                                        System.this.finish();
                                        return;
                                    }
                                    os.write(buf, 0, ByteRead);
                                    ByteWritten += ByteRead;
                                    System.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.System.1.26.1.1
                                        @Override // java.lang.Runnable
                                        public void run() {
                                            System.this.dlDialog6.setMessage(ByteWritten + " Bytes");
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

        /* renamed from: com.bugtroid.System$1$31  reason: invalid class name */
        /* loaded from: classes.dex */
        class AnonymousClass31 implements DialogInterface.OnClickListener {
            AnonymousClass31() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                File getcache = System.this.getCacheDir();
                System.this.cachedir7 = getcache.getAbsolutePath();
                System.this.dlDialog7 = new ProgressDialog(System.this);
                System.this.dlDialog7.setProgressStyle(0);
                System.this.dlDialog7.setTitle("Downloading Rom Toolbox Litle");
                System.this.dlDialog7.setMessage("Connecting");
                System.this.dlDialog7.show();
                new Thread(new Runnable() { // from class: com.bugtroid.System.1.31.1
                    @Override // java.lang.Runnable
                    public void run() {
                        String filePath = System.this.path7;
                        final int ByteWritten = 0;
                        try {
                            URL fileUrl = new URL(System.this.inet7);
                            URLConnection URLConn = fileUrl.openConnection();
                            InputStream is = URLConn.getInputStream();
                            String fileName = System.this.inet7.substring(System.this.inet7.lastIndexOf("/") + 1);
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
                                        System.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.System.1.31.1.2
                                            @Override // java.lang.Runnable
                                            public void run() {
                                                System.this.dlDialog7.setTitle("Starting...");
                                            }
                                        });
                                        is.close();
                                        os.flush();
                                        os.close();
                                        Thread.sleep(200L);
                                        System.this.dlDialog7.dismiss();
                                        Intent intent = new Intent("android.intent.action.VIEW");
                                        intent.setDataAndType(Uri.fromFile(new File(abs)), "application/vnd.android.package-archive");
                                        System.this.startActivity(intent);
                                        System.this.finish();
                                        return;
                                    }
                                    os.write(buf, 0, ByteRead);
                                    ByteWritten += ByteRead;
                                    System.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.System.1.31.1.1
                                        @Override // java.lang.Runnable
                                        public void run() {
                                            System.this.dlDialog7.setMessage(ByteWritten + " Bytes");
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

        /* renamed from: com.bugtroid.System$1$36  reason: invalid class name */
        /* loaded from: classes.dex */
        class AnonymousClass36 implements DialogInterface.OnClickListener {
            AnonymousClass36() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                File getcache = System.this.getCacheDir();
                System.this.cachedir8 = getcache.getAbsolutePath();
                System.this.dlDialog8 = new ProgressDialog(System.this);
                System.this.dlDialog8.setProgressStyle(0);
                System.this.dlDialog8.setTitle("Downloading androPHP");
                System.this.dlDialog8.setMessage("Connecting");
                System.this.dlDialog8.show();
                new Thread(new Runnable() { // from class: com.bugtroid.System.1.36.1
                    @Override // java.lang.Runnable
                    public void run() {
                        String filePath = System.this.path8;
                        final int ByteWritten = 0;
                        try {
                            URL fileUrl = new URL(System.this.inet8);
                            URLConnection URLConn = fileUrl.openConnection();
                            InputStream is = URLConn.getInputStream();
                            String fileName = System.this.inet8.substring(System.this.inet8.lastIndexOf("/") + 1);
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
                                        System.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.System.1.36.1.2
                                            @Override // java.lang.Runnable
                                            public void run() {
                                                System.this.dlDialog8.setTitle("Starting...");
                                            }
                                        });
                                        is.close();
                                        os.flush();
                                        os.close();
                                        Thread.sleep(200L);
                                        System.this.dlDialog8.dismiss();
                                        Intent intent = new Intent("android.intent.action.VIEW");
                                        intent.setDataAndType(Uri.fromFile(new File(abs)), "application/vnd.android.package-archive");
                                        System.this.startActivity(intent);
                                        System.this.finish();
                                        return;
                                    }
                                    os.write(buf, 0, ByteRead);
                                    ByteWritten += ByteRead;
                                    System.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.System.1.36.1.1
                                        @Override // java.lang.Runnable
                                        public void run() {
                                            System.this.dlDialog8.setMessage(ByteWritten + " Bytes");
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

        /* renamed from: com.bugtroid.System$1$41  reason: invalid class name */
        /* loaded from: classes.dex */
        class AnonymousClass41 implements DialogInterface.OnClickListener {
            AnonymousClass41() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                File getcache = System.this.getCacheDir();
                System.this.cachedir9 = getcache.getAbsolutePath();
                System.this.dlDialog9 = new ProgressDialog(System.this);
                System.this.dlDialog9.setProgressStyle(0);
                System.this.dlDialog9.setTitle("Downloading Ghost Commander");
                System.this.dlDialog9.setMessage("Connecting");
                System.this.dlDialog9.show();
                new Thread(new Runnable() { // from class: com.bugtroid.System.1.41.1
                    @Override // java.lang.Runnable
                    public void run() {
                        String filePath = System.this.path9;
                        final int ByteWritten = 0;
                        try {
                            URL fileUrl = new URL(System.this.inet9);
                            URLConnection URLConn = fileUrl.openConnection();
                            InputStream is = URLConn.getInputStream();
                            String fileName = System.this.inet9.substring(System.this.inet9.lastIndexOf("/") + 1);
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
                                        System.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.System.1.41.1.2
                                            @Override // java.lang.Runnable
                                            public void run() {
                                                System.this.dlDialog9.setTitle("Starting...");
                                            }
                                        });
                                        is.close();
                                        os.flush();
                                        os.close();
                                        Thread.sleep(200L);
                                        System.this.dlDialog9.dismiss();
                                        Intent intent = new Intent("android.intent.action.VIEW");
                                        intent.setDataAndType(Uri.fromFile(new File(abs)), "application/vnd.android.package-archive");
                                        System.this.startActivity(intent);
                                        System.this.finish();
                                        return;
                                    }
                                    os.write(buf, 0, ByteRead);
                                    ByteWritten += ByteRead;
                                    System.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.System.1.41.1.1
                                        @Override // java.lang.Runnable
                                        public void run() {
                                            System.this.dlDialog9.setMessage(ByteWritten + " Bytes");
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

        /* renamed from: com.bugtroid.System$1$46  reason: invalid class name */
        /* loaded from: classes.dex */
        class AnonymousClass46 implements DialogInterface.OnClickListener {
            AnonymousClass46() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                File getcache = System.this.getCacheDir();
                System.this.cachedir10 = getcache.getAbsolutePath();
                System.this.dlDialog10 = new ProgressDialog(System.this);
                System.this.dlDialog10.setProgressStyle(0);
                System.this.dlDialog10.setTitle("Downloading Ghost Commander Samba");
                System.this.dlDialog10.setMessage("Connecting");
                System.this.dlDialog10.show();
                new Thread(new Runnable() { // from class: com.bugtroid.System.1.46.1
                    @Override // java.lang.Runnable
                    public void run() {
                        String filePath = System.this.path10;
                        final int ByteWritten = 0;
                        try {
                            URL fileUrl = new URL(System.this.inet10);
                            URLConnection URLConn = fileUrl.openConnection();
                            InputStream is = URLConn.getInputStream();
                            String fileName = System.this.inet10.substring(System.this.inet10.lastIndexOf("/") + 1);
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
                                        System.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.System.1.46.1.2
                                            @Override // java.lang.Runnable
                                            public void run() {
                                                System.this.dlDialog10.setTitle("Starting...");
                                            }
                                        });
                                        is.close();
                                        os.flush();
                                        os.close();
                                        Thread.sleep(200L);
                                        System.this.dlDialog10.dismiss();
                                        Intent intent = new Intent("android.intent.action.VIEW");
                                        intent.setDataAndType(Uri.fromFile(new File(abs)), "application/vnd.android.package-archive");
                                        System.this.startActivity(intent);
                                        System.this.finish();
                                        return;
                                    }
                                    os.write(buf, 0, ByteRead);
                                    ByteWritten += ByteRead;
                                    System.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.System.1.46.1.1
                                        @Override // java.lang.Runnable
                                        public void run() {
                                            System.this.dlDialog10.setMessage(ByteWritten + " Bytes");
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

        /* renamed from: com.bugtroid.System$1$51  reason: invalid class name */
        /* loaded from: classes.dex */
        class AnonymousClass51 implements DialogInterface.OnClickListener {
            AnonymousClass51() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                File getcache = System.this.getCacheDir();
                System.this.cachedir11 = getcache.getAbsolutePath();
                System.this.dlDialog11 = new ProgressDialog(System.this);
                System.this.dlDialog11.setProgressStyle(0);
                System.this.dlDialog11.setTitle("Downloading Ghost Commander SFTP");
                System.this.dlDialog11.setMessage("Connecting");
                System.this.dlDialog11.show();
                new Thread(new Runnable() { // from class: com.bugtroid.System.1.51.1
                    @Override // java.lang.Runnable
                    public void run() {
                        String filePath = System.this.path11;
                        final int ByteWritten = 0;
                        try {
                            URL fileUrl = new URL(System.this.inet11);
                            URLConnection URLConn = fileUrl.openConnection();
                            InputStream is = URLConn.getInputStream();
                            String fileName = System.this.inet11.substring(System.this.inet11.lastIndexOf("/") + 1);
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
                                        System.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.System.1.51.1.2
                                            @Override // java.lang.Runnable
                                            public void run() {
                                                System.this.dlDialog11.setTitle("Starting...");
                                            }
                                        });
                                        is.close();
                                        os.flush();
                                        os.close();
                                        Thread.sleep(200L);
                                        System.this.dlDialog11.dismiss();
                                        Intent intent = new Intent("android.intent.action.VIEW");
                                        intent.setDataAndType(Uri.fromFile(new File(abs)), "application/vnd.android.package-archive");
                                        System.this.startActivity(intent);
                                        System.this.finish();
                                        return;
                                    }
                                    os.write(buf, 0, ByteRead);
                                    ByteWritten += ByteRead;
                                    System.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.System.1.51.1.1
                                        @Override // java.lang.Runnable
                                        public void run() {
                                            System.this.dlDialog11.setMessage(ByteWritten + " Bytes");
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

        /* renamed from: com.bugtroid.System$1$56  reason: invalid class name */
        /* loaded from: classes.dex */
        class AnonymousClass56 implements DialogInterface.OnClickListener {
            AnonymousClass56() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                File getcache = System.this.getCacheDir();
                System.this.cachedir12 = getcache.getAbsolutePath();
                System.this.dlDialog12 = new ProgressDialog(System.this);
                System.this.dlDialog12.setProgressStyle(0);
                System.this.dlDialog12.setTitle("Downloading Android Assistant");
                System.this.dlDialog12.setMessage("Connecting");
                System.this.dlDialog12.show();
                new Thread(new Runnable() { // from class: com.bugtroid.System.1.56.1
                    @Override // java.lang.Runnable
                    public void run() {
                        String filePath = System.this.path12;
                        final int ByteWritten = 0;
                        try {
                            URL fileUrl = new URL(System.this.inet12);
                            URLConnection URLConn = fileUrl.openConnection();
                            InputStream is = URLConn.getInputStream();
                            String fileName = System.this.inet12.substring(System.this.inet12.lastIndexOf("/") + 1);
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
                                        System.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.System.1.56.1.2
                                            @Override // java.lang.Runnable
                                            public void run() {
                                                System.this.dlDialog12.setTitle("Starting...");
                                            }
                                        });
                                        is.close();
                                        os.flush();
                                        os.close();
                                        Thread.sleep(200L);
                                        System.this.dlDialog12.dismiss();
                                        Intent intent = new Intent("android.intent.action.VIEW");
                                        intent.setDataAndType(Uri.fromFile(new File(abs)), "application/vnd.android.package-archive");
                                        System.this.startActivity(intent);
                                        System.this.finish();
                                        return;
                                    }
                                    os.write(buf, 0, ByteRead);
                                    ByteWritten += ByteRead;
                                    System.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.System.1.56.1.1
                                        @Override // java.lang.Runnable
                                        public void run() {
                                            System.this.dlDialog12.setMessage(ByteWritten + " Bytes");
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

        /* renamed from: com.bugtroid.System$1$61  reason: invalid class name */
        /* loaded from: classes.dex */
        class AnonymousClass61 implements DialogInterface.OnClickListener {
            AnonymousClass61() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                File getcache = System.this.getCacheDir();
                System.this.cachedir13 = getcache.getAbsolutePath();
                System.this.dlDialog13 = new ProgressDialog(System.this);
                System.this.dlDialog13.setProgressStyle(0);
                System.this.dlDialog13.setTitle("Downloading Ram Booster");
                System.this.dlDialog13.setMessage("Connecting");
                System.this.dlDialog13.show();
                new Thread(new Runnable() { // from class: com.bugtroid.System.1.61.1
                    @Override // java.lang.Runnable
                    public void run() {
                        String filePath = System.this.path13;
                        final int ByteWritten = 0;
                        try {
                            URL fileUrl = new URL(System.this.inet13);
                            URLConnection URLConn = fileUrl.openConnection();
                            InputStream is = URLConn.getInputStream();
                            String fileName = System.this.inet13.substring(System.this.inet13.lastIndexOf("/") + 1);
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
                                        System.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.System.1.61.1.2
                                            @Override // java.lang.Runnable
                                            public void run() {
                                                System.this.dlDialog13.setTitle("Starting...");
                                            }
                                        });
                                        is.close();
                                        os.flush();
                                        os.close();
                                        Thread.sleep(200L);
                                        System.this.dlDialog13.dismiss();
                                        Intent intent = new Intent("android.intent.action.VIEW");
                                        intent.setDataAndType(Uri.fromFile(new File(abs)), "application/vnd.android.package-archive");
                                        System.this.startActivity(intent);
                                        System.this.finish();
                                        return;
                                    }
                                    os.write(buf, 0, ByteRead);
                                    ByteWritten += ByteRead;
                                    System.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.System.1.61.1.1
                                        @Override // java.lang.Runnable
                                        public void run() {
                                            System.this.dlDialog13.setMessage(ByteWritten + " Bytes");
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

        /* renamed from: com.bugtroid.System$1$66  reason: invalid class name */
        /* loaded from: classes.dex */
        class AnonymousClass66 implements DialogInterface.OnClickListener {
            AnonymousClass66() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                File getcache = System.this.getCacheDir();
                System.this.cachedir14 = getcache.getAbsolutePath();
                System.this.dlDialog14 = new ProgressDialog(System.this);
                System.this.dlDialog14.setProgressStyle(0);
                System.this.dlDialog14.setTitle("Downloading Jetty");
                System.this.dlDialog14.setMessage("Connecting");
                System.this.dlDialog14.show();
                new Thread(new Runnable() { // from class: com.bugtroid.System.1.66.1
                    @Override // java.lang.Runnable
                    public void run() {
                        String filePath = System.this.path14;
                        final int ByteWritten = 0;
                        try {
                            URL fileUrl = new URL(System.this.inet14);
                            URLConnection URLConn = fileUrl.openConnection();
                            InputStream is = URLConn.getInputStream();
                            String fileName = System.this.inet14.substring(System.this.inet14.lastIndexOf("/") + 1);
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
                                        System.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.System.1.66.1.2
                                            @Override // java.lang.Runnable
                                            public void run() {
                                                System.this.dlDialog14.setTitle("Starting...");
                                            }
                                        });
                                        is.close();
                                        os.flush();
                                        os.close();
                                        Thread.sleep(200L);
                                        System.this.dlDialog14.dismiss();
                                        Intent intent = new Intent("android.intent.action.VIEW");
                                        intent.setDataAndType(Uri.fromFile(new File(abs)), "application/vnd.android.package-archive");
                                        System.this.startActivity(intent);
                                        System.this.finish();
                                        return;
                                    }
                                    os.write(buf, 0, ByteRead);
                                    ByteWritten += ByteRead;
                                    System.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.System.1.66.1.1
                                        @Override // java.lang.Runnable
                                        public void run() {
                                            System.this.dlDialog14.setMessage(ByteWritten + " Bytes");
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
