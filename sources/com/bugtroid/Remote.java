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
import android.widget.Toast;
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
public class Remote extends Activity {
    ProgressDialog dlDialog1;
    ProgressDialog dlDialog10;
    ProgressDialog dlDialog11;
    ProgressDialog dlDialog12;
    ProgressDialog dlDialog2;
    ProgressDialog dlDialog3;
    ProgressDialog dlDialog4;
    ProgressDialog dlDialog5;
    ProgressDialog dlDialog6;
    ProgressDialog dlDialog7;
    ProgressDialog dlDialog8;
    ProgressDialog dlDialog9;
    String path1 = Environment.getExternalStorageDirectory() + "/";
    String inet1 = "http://www.bugtraq-team.com:6013/android/tools/remote/appinventor.ai_Javier_Garcia454.FluCliente-1.apk";
    String cachedir1 = "";
    String filename1 = "appinventor.ai_Javier_Garcia454.FluCliente-1.apk";
    String path2 = Environment.getExternalStorageDirectory() + "/";
    String inet2 = "http://www.bugtraq-team.com:6013/android/tools/remote/com.dyndns-1.apk";
    String cachedir2 = "";
    String filename2 = "com.dyndns-1.apk";
    String path3 = Environment.getExternalStorageDirectory() + "/";
    String inet3 = "http://www.bugtraq-team.com:6013/android/tools/remote/com.ledinh.blueremote-1.apk";
    String cachedir3 = "";
    String filename3 = "com.ledinh.blueremote-1.apk";
    String path4 = Environment.getExternalStorageDirectory() + "/";
    String inet4 = "http://www.bugtraq-team.com:6013/android/tools/remote/com.mdcn.noip-1.apk";
    String cachedir4 = "";
    String filename4 = "com.mdcn.noip-1.apk";
    String path5 = Environment.getExternalStorageDirectory() + "/";
    String inet5 = "http://www.bugtraq-team.com:6013/android/tools/remote/com.sand.airdroid-1.apk";
    String cachedir5 = "";
    String filename5 = "com.sand.airdroid-1.apk";
    String path6 = Environment.getExternalStorageDirectory() + "/";
    String inet6 = "http://www.bugtraq-team.com:6013/android/tools/remote/com.teamviewer.teamviewer.market.mobile-1.apk";
    String cachedir6 = "";
    String filename6 = "com.teamviewer.teamviewer.market.mobile-1.apk";
    String path7 = Environment.getExternalStorageDirectory() + "/";
    String inet7 = "http://www.bugtraq-team.com:6013/android/tools/remote/com.webkey-1.apk";
    String cachedir7 = "";
    String filename7 = "com.webkey-1.apk";
    String path8 = Environment.getExternalStorageDirectory() + "/";
    String inet8 = "http://www.bugtraq-team.com:6013/android/tools/remote/de.fun2code.android.pawserver-1.apk";
    String cachedir8 = "";
    String filename8 = "de.fun2code.android.pawserver-1.apk";
    String path9 = Environment.getExternalStorageDirectory() + "/";
    String inet9 = "http://www.bugtraq-team.com:6013/android/tools/remote/org.l6n.dyndns-1.apk";
    String cachedir9 = "";
    String filename9 = "org.l6n.dyndns-1.apk";
    String path10 = Environment.getExternalStorageDirectory() + "/";
    String inet10 = "http://www.bugtraq-team.com:6013/android/tools/remote/sk.xorsk.btinfo-1.apk";
    String cachedir10 = "";
    String filename10 = "sk.xorsk.btinfo-1.apk";
    String path11 = Environment.getExternalStorageDirectory() + "/";
    String inet11 = "http://www.bugtraq-team.com:6013/android/tools/remote/android.androidVNC-2.apk";
    String cachedir11 = "";
    String filename11 = "android.androidVNC-2.apk";
    String path12 = Environment.getExternalStorageDirectory() + "/";
    String inet12 = "http://www.bugtraq-team.com:6013/android/tools/remote/jf.actualizaip-1.apk";
    String cachedir12 = "";
    String filename12 = "jf.actualizaip-1.apk";
    String[] countries = {"Flu Client", "DynDNS", "Blue Remote", "No-IP", "Airdroid", "TeamViewer", "Webkey", "PAW Server", "Dynamic DNS", "BTinfo", "Android VNC", "No-IP"};
    int[] flags = {R.drawable.flu, R.drawable.dyndns, R.drawable.blueremote, R.drawable.noip, R.drawable.airdroid, R.drawable.teamviewer, R.drawable.webkey, R.drawable.pawserver, R.drawable.dynamicdns, R.drawable.btinfo, R.drawable.androidvnc, R.drawable.noip2};
    String[] estado = {"", "", "", "", "", "", "", "", "", "", "", ""};

    @Override // android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.anonimato);
        String[] tools = {"appinventor.ai_Javier_Garcia454.FluCliente", "com.dyndns", "com.ledinh.blueremote", "com.mdcn.noip", "com.sand.airdroid", "com.teamviewer.teamviewer.market.mobile", "com.webkey", "de.fun2code.android.pawserver", "org.l6n.dyndns", "sk.xorsk.btinfo", "android.androidVNC", "jf.actualizaip"};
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

    /* renamed from: com.bugtroid.Remote$1  reason: invalid class name */
    /* loaded from: classes.dex */
    class AnonymousClass1 implements AdapterView.OnItemClickListener {
        AnonymousClass1() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> parent, View container, int position, long id) {
            switch (position) {
                case 0:
                    if (Remote.this.estado[0].equals("Status: Not installed")) {
                        AlertDialog.Builder alertDialog1 = new AlertDialog.Builder(Remote.this);
                        alertDialog1.setTitle("Flu Client Actions...");
                        alertDialog1.setMessage("What do you want?");
                        alertDialog1.setIcon(R.drawable.flu);
                        alertDialog1.setNeutralButton("Install", new DialogInterface$OnClickListenerC00711());
                        alertDialog1.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.Remote.1.2
                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(DialogInterface dialog, int which) {
                                Remote.this.startActivity(new Intent("android.intent.action.INFO_FLUCLIENT"));
                            }
                        });
                        alertDialog1.show();
                        return;
                    }
                    AlertDialog.Builder alertDialog12 = new AlertDialog.Builder(Remote.this);
                    alertDialog12.setTitle("Flu Client Actions...");
                    alertDialog12.setMessage("What do you want?");
                    alertDialog12.setIcon(R.drawable.flu);
                    alertDialog12.setNeutralButton("Uninstall", new DialogInterface.OnClickListener() { // from class: com.bugtroid.Remote.1.3
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Uri packageURI = Uri.parse("package:appinventor.ai_Javier_Garcia454.FluCliente");
                            Intent uninstallIntent = new Intent("android.intent.action.DELETE", packageURI);
                            Remote.this.startActivity(uninstallIntent);
                        }
                    });
                    alertDialog12.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.Remote.1.4
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Remote.this.startActivity(new Intent("android.intent.action.INFO_FLUCLIENT"));
                        }
                    });
                    alertDialog12.setNegativeButton("Launch", new DialogInterface.OnClickListener() { // from class: com.bugtroid.Remote.1.5
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Intent LaunchIntent = Remote.this.getPackageManager().getLaunchIntentForPackage("appinventor.ai_Javier_Garcia454.FluCliente");
                            Remote.this.startActivity(LaunchIntent);
                        }
                    });
                    alertDialog12.show();
                    return;
                case 1:
                    if (Remote.this.estado[1].equals("Status: Not installed")) {
                        AlertDialog.Builder alertDialog2 = new AlertDialog.Builder(Remote.this);
                        alertDialog2.setTitle("DynDNS Actions...");
                        alertDialog2.setMessage("What do you want?");
                        alertDialog2.setIcon(R.drawable.dyndns);
                        alertDialog2.setNeutralButton("Install", new AnonymousClass6());
                        alertDialog2.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.Remote.1.7
                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(DialogInterface dialog, int which) {
                                Remote.this.startActivity(new Intent("android.intent.action.INFO_DYNDNS"));
                            }
                        });
                        alertDialog2.show();
                        return;
                    }
                    AlertDialog.Builder alertDialog22 = new AlertDialog.Builder(Remote.this);
                    alertDialog22.setTitle("DynDNS Actions...");
                    alertDialog22.setMessage("What do you want?");
                    alertDialog22.setIcon(R.drawable.dyndns);
                    alertDialog22.setNeutralButton("Uninstall", new DialogInterface.OnClickListener() { // from class: com.bugtroid.Remote.1.8
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Uri packageURI = Uri.parse("package:com.dyndns");
                            Intent uninstallIntent = new Intent("android.intent.action.DELETE", packageURI);
                            Remote.this.startActivity(uninstallIntent);
                        }
                    });
                    alertDialog22.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.Remote.1.9
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Remote.this.startActivity(new Intent("android.intent.action.INFO_DYNDNS"));
                        }
                    });
                    alertDialog22.setNegativeButton("Launch", new DialogInterface.OnClickListener() { // from class: com.bugtroid.Remote.1.10
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Intent LaunchIntent = Remote.this.getPackageManager().getLaunchIntentForPackage("com.dyndns");
                            Remote.this.startActivity(LaunchIntent);
                        }
                    });
                    alertDialog22.show();
                    return;
                case 2:
                    if (Remote.this.estado[2].equals("Status: Not installed")) {
                        AlertDialog.Builder alertDialog3 = new AlertDialog.Builder(Remote.this);
                        alertDialog3.setTitle("Blue Remote Actions...");
                        alertDialog3.setMessage("What do you want?");
                        alertDialog3.setIcon(R.drawable.blueremote);
                        alertDialog3.setNeutralButton("Install", new DialogInterface.OnClickListener() { // from class: com.bugtroid.Remote.1.11
                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(DialogInterface dialog, int which) {
                            }
                        });
                        alertDialog3.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.Remote.1.12
                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(DialogInterface dialog, int which) {
                                Remote.this.startActivity(new Intent("android.intent.action.INFO_BLUEREMOTE"));
                            }
                        });
                        alertDialog3.show();
                        return;
                    }
                    AlertDialog.Builder alertDialog32 = new AlertDialog.Builder(Remote.this);
                    alertDialog32.setTitle("Blue Remote Actions...");
                    alertDialog32.setMessage("What do you want?");
                    alertDialog32.setIcon(R.drawable.blueremote);
                    alertDialog32.setNeutralButton("Uninstall", new DialogInterface.OnClickListener() { // from class: com.bugtroid.Remote.1.13
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Toast.makeText(Remote.this.getBaseContext(), "You need PRO Version to use this option!", 1).show();
                        }
                    });
                    alertDialog32.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.Remote.1.14
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Remote.this.startActivity(new Intent("android.intent.action.INFO_BLUEREMOTE"));
                        }
                    });
                    alertDialog32.setNegativeButton("Launch", new DialogInterface.OnClickListener() { // from class: com.bugtroid.Remote.1.15
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Toast.makeText(Remote.this.getBaseContext(), "You need PRO Version to use this option!", 1).show();
                        }
                    });
                    alertDialog32.show();
                    return;
                case 3:
                    if (Remote.this.estado[3].equals("Status: Not installed")) {
                        AlertDialog.Builder alertDialog4 = new AlertDialog.Builder(Remote.this);
                        alertDialog4.setTitle("No-IP Actions...");
                        alertDialog4.setMessage("What do you want?");
                        alertDialog4.setIcon(R.drawable.noip);
                        alertDialog4.setNeutralButton("Install", new AnonymousClass16());
                        alertDialog4.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.Remote.1.17
                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(DialogInterface dialog, int which) {
                                Remote.this.startActivity(new Intent("android.intent.action.INFO_NOIP"));
                            }
                        });
                        alertDialog4.show();
                        return;
                    }
                    AlertDialog.Builder alertDialog42 = new AlertDialog.Builder(Remote.this);
                    alertDialog42.setTitle("No-IP Actions...");
                    alertDialog42.setMessage("What do you want?");
                    alertDialog42.setIcon(R.drawable.noip);
                    alertDialog42.setNeutralButton("Uninstall", new DialogInterface.OnClickListener() { // from class: com.bugtroid.Remote.1.18
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Uri packageURI = Uri.parse("package:com.mdcn.noip");
                            Intent uninstallIntent = new Intent("android.intent.action.DELETE", packageURI);
                            Remote.this.startActivity(uninstallIntent);
                        }
                    });
                    alertDialog42.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.Remote.1.19
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Remote.this.startActivity(new Intent("android.intent.action.INFO_NOIP"));
                        }
                    });
                    alertDialog42.setNegativeButton("Launch", new DialogInterface.OnClickListener() { // from class: com.bugtroid.Remote.1.20
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Intent LaunchIntent = Remote.this.getPackageManager().getLaunchIntentForPackage("com.mdcn.noip");
                            Remote.this.startActivity(LaunchIntent);
                        }
                    });
                    alertDialog42.show();
                    return;
                case 4:
                    if (Remote.this.estado[4].equals("Status: Not installed")) {
                        AlertDialog.Builder alertDialog5 = new AlertDialog.Builder(Remote.this);
                        alertDialog5.setTitle("Airdroid Actions...");
                        alertDialog5.setMessage("What do you want?");
                        alertDialog5.setIcon(R.drawable.airdroid);
                        alertDialog5.setNeutralButton("Install", new AnonymousClass21());
                        alertDialog5.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.Remote.1.22
                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(DialogInterface dialog, int which) {
                                Remote.this.startActivity(new Intent("android.intent.action.INFO_AIRDROID"));
                            }
                        });
                        alertDialog5.show();
                        return;
                    }
                    AlertDialog.Builder alertDialog52 = new AlertDialog.Builder(Remote.this);
                    alertDialog52.setTitle("Airdroid Actions...");
                    alertDialog52.setMessage("What do you want?");
                    alertDialog52.setIcon(R.drawable.airdroid);
                    alertDialog52.setNeutralButton("Uninstall", new DialogInterface.OnClickListener() { // from class: com.bugtroid.Remote.1.23
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Uri packageURI = Uri.parse("package:com.sand.airdroid");
                            Intent uninstallIntent = new Intent("android.intent.action.DELETE", packageURI);
                            Remote.this.startActivity(uninstallIntent);
                        }
                    });
                    alertDialog52.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.Remote.1.24
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Remote.this.startActivity(new Intent("android.intent.action.INFO_AIRDROID"));
                        }
                    });
                    alertDialog52.setNegativeButton("Launch", new DialogInterface.OnClickListener() { // from class: com.bugtroid.Remote.1.25
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Intent LaunchIntent = Remote.this.getPackageManager().getLaunchIntentForPackage("om.sand.airdroid");
                            Remote.this.startActivity(LaunchIntent);
                        }
                    });
                    alertDialog52.show();
                    return;
                case 5:
                    if (Remote.this.estado[6].equals("Status: Not installed")) {
                        AlertDialog.Builder alertDialog6 = new AlertDialog.Builder(Remote.this);
                        alertDialog6.setTitle("TeamViewer Actions...");
                        alertDialog6.setMessage("What do you want?");
                        alertDialog6.setIcon(R.drawable.teamviewer);
                        alertDialog6.setNeutralButton("Install", new AnonymousClass26());
                        alertDialog6.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.Remote.1.27
                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(DialogInterface dialog, int which) {
                                Remote.this.startActivity(new Intent("android.intent.action.INFO_TEAMVIWER"));
                            }
                        });
                        alertDialog6.show();
                        return;
                    }
                    AlertDialog.Builder alertDialog62 = new AlertDialog.Builder(Remote.this);
                    alertDialog62.setTitle("TeamViewer Actions...");
                    alertDialog62.setMessage("What do you want?");
                    alertDialog62.setIcon(R.drawable.teamviewer);
                    alertDialog62.setNeutralButton("Uninstall", new DialogInterface.OnClickListener() { // from class: com.bugtroid.Remote.1.28
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Uri packageURI = Uri.parse("package:com.teamviewer.teamviewer.market.mobile");
                            Intent uninstallIntent = new Intent("android.intent.action.DELETE", packageURI);
                            Remote.this.startActivity(uninstallIntent);
                        }
                    });
                    alertDialog62.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.Remote.1.29
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Remote.this.startActivity(new Intent("android.intent.action.INFO_TEAMVIWER"));
                        }
                    });
                    alertDialog62.setNegativeButton("Launch", new DialogInterface.OnClickListener() { // from class: com.bugtroid.Remote.1.30
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Intent LaunchIntent = Remote.this.getPackageManager().getLaunchIntentForPackage("com.teamviewer.teamviewer.market.mobile");
                            Remote.this.startActivity(LaunchIntent);
                        }
                    });
                    alertDialog62.show();
                    return;
                case 6:
                    if (Remote.this.estado[6].equals("Status: Not installed")) {
                        AlertDialog.Builder alertDialog7 = new AlertDialog.Builder(Remote.this);
                        alertDialog7.setTitle("Webkey Actions...");
                        alertDialog7.setMessage("What do you want?");
                        alertDialog7.setIcon(R.drawable.webkey);
                        alertDialog7.setNeutralButton("Install", new AnonymousClass31());
                        alertDialog7.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.Remote.1.32
                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(DialogInterface dialog, int which) {
                                Remote.this.startActivity(new Intent("android.intent.action.INFO_WEBKEY"));
                            }
                        });
                        alertDialog7.show();
                        return;
                    }
                    AlertDialog.Builder alertDialog72 = new AlertDialog.Builder(Remote.this);
                    alertDialog72.setTitle("Webkey Actions...");
                    alertDialog72.setMessage("What do you want?");
                    alertDialog72.setIcon(R.drawable.webkey);
                    alertDialog72.setNeutralButton("Uninstall", new DialogInterface.OnClickListener() { // from class: com.bugtroid.Remote.1.33
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Uri packageURI = Uri.parse("package:com.webkey");
                            Intent uninstallIntent = new Intent("android.intent.action.DELETE", packageURI);
                            Remote.this.startActivity(uninstallIntent);
                        }
                    });
                    alertDialog72.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.Remote.1.34
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Remote.this.startActivity(new Intent("android.intent.action.INFO_WEBKEY"));
                        }
                    });
                    alertDialog72.setNegativeButton("Launch", new DialogInterface.OnClickListener() { // from class: com.bugtroid.Remote.1.35
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Intent LaunchIntent = Remote.this.getPackageManager().getLaunchIntentForPackage("com.webkey");
                            Remote.this.startActivity(LaunchIntent);
                        }
                    });
                    alertDialog72.show();
                    return;
                case MotionEventCompat.ACTION_HOVER_MOVE /* 7 */:
                    if (Remote.this.estado[7].equals("Status: Not installed")) {
                        AlertDialog.Builder alertDialog8 = new AlertDialog.Builder(Remote.this);
                        alertDialog8.setTitle("PAW Server Actions...");
                        alertDialog8.setMessage("What do you want?");
                        alertDialog8.setIcon(R.drawable.pawserver);
                        alertDialog8.setNeutralButton("Install", new AnonymousClass36());
                        alertDialog8.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.Remote.1.37
                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(DialogInterface dialog, int which) {
                                Remote.this.startActivity(new Intent("android.intent.action.INFO_PAW"));
                            }
                        });
                        alertDialog8.show();
                        return;
                    }
                    AlertDialog.Builder alertDialog82 = new AlertDialog.Builder(Remote.this);
                    alertDialog82.setTitle("PAW Server Actions...");
                    alertDialog82.setMessage("What do you want?");
                    alertDialog82.setIcon(R.drawable.pawserver);
                    alertDialog82.setNeutralButton("Uninstall", new DialogInterface.OnClickListener() { // from class: com.bugtroid.Remote.1.38
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Uri packageURI = Uri.parse("package:de.fun2code.android.pawserver");
                            Intent uninstallIntent = new Intent("android.intent.action.DELETE", packageURI);
                            Remote.this.startActivity(uninstallIntent);
                        }
                    });
                    alertDialog82.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.Remote.1.39
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Remote.this.startActivity(new Intent("android.intent.action.INFO_PAW"));
                        }
                    });
                    alertDialog82.setNegativeButton("Launch", new DialogInterface.OnClickListener() { // from class: com.bugtroid.Remote.1.40
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Intent LaunchIntent = Remote.this.getPackageManager().getLaunchIntentForPackage("de.fun2code.android.pawserver");
                            Remote.this.startActivity(LaunchIntent);
                        }
                    });
                    alertDialog82.show();
                    return;
                case 8:
                    if (Remote.this.estado[8].equals("Status: Not installed")) {
                        AlertDialog.Builder alertDialog9 = new AlertDialog.Builder(Remote.this);
                        alertDialog9.setTitle("Dynamic DNS Actions...");
                        alertDialog9.setMessage("What do you want?");
                        alertDialog9.setIcon(R.drawable.dynamicdns);
                        alertDialog9.setNeutralButton("Install", new AnonymousClass41());
                        alertDialog9.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.Remote.1.42
                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(DialogInterface dialog, int which) {
                                Remote.this.startActivity(new Intent("android.intent.action.INFO_DYNAMICDNS"));
                            }
                        });
                        alertDialog9.show();
                        return;
                    }
                    AlertDialog.Builder alertDialog92 = new AlertDialog.Builder(Remote.this);
                    alertDialog92.setTitle("Dynamic DNS Actions...");
                    alertDialog92.setMessage("What do you want?");
                    alertDialog92.setIcon(R.drawable.dynamicdns);
                    alertDialog92.setNeutralButton("Uninstall", new DialogInterface.OnClickListener() { // from class: com.bugtroid.Remote.1.43
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Uri packageURI = Uri.parse("package:org.l6n.dyndns");
                            Intent uninstallIntent = new Intent("android.intent.action.DELETE", packageURI);
                            Remote.this.startActivity(uninstallIntent);
                        }
                    });
                    alertDialog92.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.Remote.1.44
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Remote.this.startActivity(new Intent("android.intent.action.INFO_DYNAMICDNS"));
                        }
                    });
                    alertDialog92.setNegativeButton("Launch", new DialogInterface.OnClickListener() { // from class: com.bugtroid.Remote.1.45
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Intent LaunchIntent = Remote.this.getPackageManager().getLaunchIntentForPackage("org.l6n.dyndns");
                            Remote.this.startActivity(LaunchIntent);
                        }
                    });
                    alertDialog92.show();
                    return;
                case MotionEventCompat.ACTION_HOVER_ENTER /* 9 */:
                    if (Remote.this.estado[9].equals("Status: Not installed")) {
                        AlertDialog.Builder alertDialog10 = new AlertDialog.Builder(Remote.this);
                        alertDialog10.setTitle("BTinfo Actions...");
                        alertDialog10.setMessage("What do you want?");
                        alertDialog10.setIcon(R.drawable.btinfo);
                        alertDialog10.setNeutralButton("Install", new AnonymousClass46());
                        alertDialog10.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.Remote.1.47
                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(DialogInterface dialog, int which) {
                                Remote.this.startActivity(new Intent("android.intent.action.INFO_BTINFO"));
                            }
                        });
                        alertDialog10.show();
                        return;
                    }
                    AlertDialog.Builder alertDialog102 = new AlertDialog.Builder(Remote.this);
                    alertDialog102.setTitle("BTinfo Actions...");
                    alertDialog102.setMessage("What do you want?");
                    alertDialog102.setIcon(R.drawable.btinfo);
                    alertDialog102.setNeutralButton("Uninstall", new DialogInterface.OnClickListener() { // from class: com.bugtroid.Remote.1.48
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Uri packageURI = Uri.parse("package:sk.xorsk.btinfo");
                            Intent uninstallIntent = new Intent("android.intent.action.DELETE", packageURI);
                            Remote.this.startActivity(uninstallIntent);
                        }
                    });
                    alertDialog102.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.Remote.1.49
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Remote.this.startActivity(new Intent("android.intent.action.INFO_BTINFO"));
                        }
                    });
                    alertDialog102.setNegativeButton("Launch", new DialogInterface.OnClickListener() { // from class: com.bugtroid.Remote.1.50
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Intent LaunchIntent = Remote.this.getPackageManager().getLaunchIntentForPackage("sk.xorsk.btinfo");
                            Remote.this.startActivity(LaunchIntent);
                        }
                    });
                    alertDialog102.show();
                    return;
                case MotionEventCompat.ACTION_HOVER_EXIT /* 10 */:
                    if (Remote.this.estado[10].equals("Status: Not installed")) {
                        AlertDialog.Builder alertDialog11 = new AlertDialog.Builder(Remote.this);
                        alertDialog11.setTitle("Android VNC Actions...");
                        alertDialog11.setMessage("What do you want?");
                        alertDialog11.setIcon(R.drawable.androidvnc);
                        alertDialog11.setNeutralButton("Install", new AnonymousClass51());
                        alertDialog11.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.Remote.1.52
                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(DialogInterface dialog, int which) {
                                Remote.this.startActivity(new Intent("android.intent.action.INFO_ANDROIDVNC"));
                            }
                        });
                        alertDialog11.show();
                        return;
                    }
                    AlertDialog.Builder alertDialog112 = new AlertDialog.Builder(Remote.this);
                    alertDialog112.setTitle("Android VNC Actions...");
                    alertDialog112.setMessage("What do you want?");
                    alertDialog112.setIcon(R.drawable.androidvnc);
                    alertDialog112.setNeutralButton("Uninstall", new DialogInterface.OnClickListener() { // from class: com.bugtroid.Remote.1.53
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Uri packageURI = Uri.parse("package:android.androidVNC");
                            Intent uninstallIntent = new Intent("android.intent.action.DELETE", packageURI);
                            Remote.this.startActivity(uninstallIntent);
                        }
                    });
                    alertDialog112.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.Remote.1.54
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Remote.this.startActivity(new Intent("android.intent.action.INFO_ANDROIDVNC"));
                        }
                    });
                    alertDialog112.setNegativeButton("Launch", new DialogInterface.OnClickListener() { // from class: com.bugtroid.Remote.1.55
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Intent LaunchIntent = Remote.this.getPackageManager().getLaunchIntentForPackage("android.androidVNC");
                            Remote.this.startActivity(LaunchIntent);
                        }
                    });
                    alertDialog112.show();
                    return;
                case 11:
                    if (Remote.this.estado[11].equals("Status: Not installed")) {
                        AlertDialog.Builder alertDialog122 = new AlertDialog.Builder(Remote.this);
                        alertDialog122.setTitle("No-IP Actions...");
                        alertDialog122.setMessage("What do you want?");
                        alertDialog122.setIcon(R.drawable.noip2);
                        alertDialog122.setNeutralButton("Install", new AnonymousClass56());
                        alertDialog122.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.Remote.1.57
                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(DialogInterface dialog, int which) {
                                Remote.this.startActivity(new Intent("android.intent.action.INFO_NOIP2"));
                            }
                        });
                        alertDialog122.show();
                        return;
                    }
                    AlertDialog.Builder alertDialog123 = new AlertDialog.Builder(Remote.this);
                    alertDialog123.setTitle("No-IP Actions...");
                    alertDialog123.setMessage("What do you want?");
                    alertDialog123.setIcon(R.drawable.noip2);
                    alertDialog123.setNeutralButton("Uninstall", new DialogInterface.OnClickListener() { // from class: com.bugtroid.Remote.1.58
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Uri packageURI = Uri.parse("package:jf.actualizaip");
                            Intent uninstallIntent = new Intent("android.intent.action.DELETE", packageURI);
                            Remote.this.startActivity(uninstallIntent);
                        }
                    });
                    alertDialog123.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.Remote.1.59
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Remote.this.startActivity(new Intent("android.intent.action.INFO_NOIP2"));
                        }
                    });
                    alertDialog123.setNegativeButton("Launch", new DialogInterface.OnClickListener() { // from class: com.bugtroid.Remote.1.60
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Intent LaunchIntent = Remote.this.getPackageManager().getLaunchIntentForPackage("jf.actualizaip");
                            Remote.this.startActivity(LaunchIntent);
                        }
                    });
                    alertDialog123.show();
                    return;
                default:
                    return;
            }
        }

        /* renamed from: com.bugtroid.Remote$1$1  reason: invalid class name and collision with other inner class name */
        /* loaded from: classes.dex */
        class DialogInterface$OnClickListenerC00711 implements DialogInterface.OnClickListener {
            DialogInterface$OnClickListenerC00711() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                File getcache = Remote.this.getCacheDir();
                Remote.this.cachedir1 = getcache.getAbsolutePath();
                Remote.this.dlDialog1 = new ProgressDialog(Remote.this);
                Remote.this.dlDialog1.setProgressStyle(0);
                Remote.this.dlDialog1.setTitle("Downloading DynDNS");
                Remote.this.dlDialog1.setMessage("Connecting");
                Remote.this.dlDialog1.show();
                new Thread(new Runnable() { // from class: com.bugtroid.Remote.1.1.1
                    @Override // java.lang.Runnable
                    public void run() {
                        String filePath = Remote.this.path1;
                        final int ByteWritten = 0;
                        try {
                            URL fileUrl = new URL(Remote.this.inet1);
                            URLConnection URLConn = fileUrl.openConnection();
                            InputStream is = URLConn.getInputStream();
                            String fileName = Remote.this.inet1.substring(Remote.this.inet1.lastIndexOf("/") + 1);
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
                                        Remote.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.Remote.1.1.1.2
                                            @Override // java.lang.Runnable
                                            public void run() {
                                                Remote.this.dlDialog1.setTitle("Starting...");
                                            }
                                        });
                                        is.close();
                                        os.flush();
                                        os.close();
                                        Thread.sleep(200L);
                                        Remote.this.dlDialog1.dismiss();
                                        Intent intent = new Intent("android.intent.action.VIEW");
                                        intent.setDataAndType(Uri.fromFile(new File(abs)), "application/vnd.android.package-archive");
                                        Remote.this.startActivity(intent);
                                        Remote.this.finish();
                                        return;
                                    }
                                    os.write(buf, 0, ByteRead);
                                    ByteWritten += ByteRead;
                                    Remote.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.Remote.1.1.1.1
                                        @Override // java.lang.Runnable
                                        public void run() {
                                            Remote.this.dlDialog1.setMessage(ByteWritten + " Bytes");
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

        /* renamed from: com.bugtroid.Remote$1$6  reason: invalid class name */
        /* loaded from: classes.dex */
        class AnonymousClass6 implements DialogInterface.OnClickListener {
            AnonymousClass6() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                File getcache = Remote.this.getCacheDir();
                Remote.this.cachedir2 = getcache.getAbsolutePath();
                Remote.this.dlDialog2 = new ProgressDialog(Remote.this);
                Remote.this.dlDialog2.setProgressStyle(0);
                Remote.this.dlDialog2.setTitle("Downloading DynDNS");
                Remote.this.dlDialog2.setMessage("Connecting");
                Remote.this.dlDialog2.show();
                new Thread(new Runnable() { // from class: com.bugtroid.Remote.1.6.1
                    @Override // java.lang.Runnable
                    public void run() {
                        String filePath = Remote.this.path2;
                        final int ByteWritten = 0;
                        try {
                            URL fileUrl = new URL(Remote.this.inet2);
                            URLConnection URLConn = fileUrl.openConnection();
                            InputStream is = URLConn.getInputStream();
                            String fileName = Remote.this.inet2.substring(Remote.this.inet2.lastIndexOf("/") + 1);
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
                                        Remote.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.Remote.1.6.1.2
                                            @Override // java.lang.Runnable
                                            public void run() {
                                                Remote.this.dlDialog2.setTitle("Starting...");
                                            }
                                        });
                                        is.close();
                                        os.flush();
                                        os.close();
                                        Thread.sleep(200L);
                                        Remote.this.dlDialog2.dismiss();
                                        Intent intent = new Intent("android.intent.action.VIEW");
                                        intent.setDataAndType(Uri.fromFile(new File(abs)), "application/vnd.android.package-archive");
                                        Remote.this.startActivity(intent);
                                        Remote.this.finish();
                                        return;
                                    }
                                    os.write(buf, 0, ByteRead);
                                    ByteWritten += ByteRead;
                                    Remote.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.Remote.1.6.1.1
                                        @Override // java.lang.Runnable
                                        public void run() {
                                            Remote.this.dlDialog2.setMessage(ByteWritten + " Bytes");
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

        /* renamed from: com.bugtroid.Remote$1$16  reason: invalid class name */
        /* loaded from: classes.dex */
        class AnonymousClass16 implements DialogInterface.OnClickListener {
            AnonymousClass16() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                File getcache = Remote.this.getCacheDir();
                Remote.this.cachedir4 = getcache.getAbsolutePath();
                Remote.this.dlDialog4 = new ProgressDialog(Remote.this);
                Remote.this.dlDialog4.setProgressStyle(0);
                Remote.this.dlDialog4.setTitle("Downloading No-IP");
                Remote.this.dlDialog4.setMessage("Connecting");
                Remote.this.dlDialog4.show();
                new Thread(new Runnable() { // from class: com.bugtroid.Remote.1.16.1
                    @Override // java.lang.Runnable
                    public void run() {
                        String filePath = Remote.this.path4;
                        final int ByteWritten = 0;
                        try {
                            URL fileUrl = new URL(Remote.this.inet4);
                            URLConnection URLConn = fileUrl.openConnection();
                            InputStream is = URLConn.getInputStream();
                            String fileName = Remote.this.inet4.substring(Remote.this.inet4.lastIndexOf("/") + 1);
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
                                        Remote.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.Remote.1.16.1.2
                                            @Override // java.lang.Runnable
                                            public void run() {
                                                Remote.this.dlDialog4.setTitle("Starting...");
                                            }
                                        });
                                        is.close();
                                        os.flush();
                                        os.close();
                                        Thread.sleep(200L);
                                        Remote.this.dlDialog4.dismiss();
                                        Intent intent = new Intent("android.intent.action.VIEW");
                                        intent.setDataAndType(Uri.fromFile(new File(abs)), "application/vnd.android.package-archive");
                                        Remote.this.startActivity(intent);
                                        Remote.this.finish();
                                        return;
                                    }
                                    os.write(buf, 0, ByteRead);
                                    ByteWritten += ByteRead;
                                    Remote.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.Remote.1.16.1.1
                                        @Override // java.lang.Runnable
                                        public void run() {
                                            Remote.this.dlDialog4.setMessage(ByteWritten + " Bytes");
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

        /* renamed from: com.bugtroid.Remote$1$21  reason: invalid class name */
        /* loaded from: classes.dex */
        class AnonymousClass21 implements DialogInterface.OnClickListener {
            AnonymousClass21() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                File getcache = Remote.this.getCacheDir();
                Remote.this.cachedir5 = getcache.getAbsolutePath();
                Remote.this.dlDialog5 = new ProgressDialog(Remote.this);
                Remote.this.dlDialog5.setProgressStyle(0);
                Remote.this.dlDialog5.setTitle("Downloading Airdroid");
                Remote.this.dlDialog5.setMessage("Connecting");
                Remote.this.dlDialog5.show();
                new Thread(new Runnable() { // from class: com.bugtroid.Remote.1.21.1
                    @Override // java.lang.Runnable
                    public void run() {
                        String filePath = Remote.this.path5;
                        final int ByteWritten = 0;
                        try {
                            URL fileUrl = new URL(Remote.this.inet5);
                            URLConnection URLConn = fileUrl.openConnection();
                            InputStream is = URLConn.getInputStream();
                            String fileName = Remote.this.inet5.substring(Remote.this.inet5.lastIndexOf("/") + 1);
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
                                        Remote.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.Remote.1.21.1.2
                                            @Override // java.lang.Runnable
                                            public void run() {
                                                Remote.this.dlDialog5.setTitle("Starting...");
                                            }
                                        });
                                        is.close();
                                        os.flush();
                                        os.close();
                                        Thread.sleep(200L);
                                        Remote.this.dlDialog5.dismiss();
                                        Intent intent = new Intent("android.intent.action.VIEW");
                                        intent.setDataAndType(Uri.fromFile(new File(abs)), "application/vnd.android.package-archive");
                                        Remote.this.startActivity(intent);
                                        Remote.this.finish();
                                        return;
                                    }
                                    os.write(buf, 0, ByteRead);
                                    ByteWritten += ByteRead;
                                    Remote.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.Remote.1.21.1.1
                                        @Override // java.lang.Runnable
                                        public void run() {
                                            Remote.this.dlDialog5.setMessage(ByteWritten + " Bytes");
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

        /* renamed from: com.bugtroid.Remote$1$26  reason: invalid class name */
        /* loaded from: classes.dex */
        class AnonymousClass26 implements DialogInterface.OnClickListener {
            AnonymousClass26() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                File getcache = Remote.this.getCacheDir();
                Remote.this.cachedir6 = getcache.getAbsolutePath();
                Remote.this.dlDialog6 = new ProgressDialog(Remote.this);
                Remote.this.dlDialog6.setProgressStyle(0);
                Remote.this.dlDialog6.setTitle("Downloading TeamViewer");
                Remote.this.dlDialog6.setMessage("Connecting");
                Remote.this.dlDialog6.show();
                new Thread(new Runnable() { // from class: com.bugtroid.Remote.1.26.1
                    @Override // java.lang.Runnable
                    public void run() {
                        String filePath = Remote.this.path6;
                        final int ByteWritten = 0;
                        try {
                            URL fileUrl = new URL(Remote.this.inet6);
                            URLConnection URLConn = fileUrl.openConnection();
                            InputStream is = URLConn.getInputStream();
                            String fileName = Remote.this.inet6.substring(Remote.this.inet6.lastIndexOf("/") + 1);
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
                                        Remote.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.Remote.1.26.1.2
                                            @Override // java.lang.Runnable
                                            public void run() {
                                                Remote.this.dlDialog6.setTitle("Starting...");
                                            }
                                        });
                                        is.close();
                                        os.flush();
                                        os.close();
                                        Thread.sleep(200L);
                                        Remote.this.dlDialog6.dismiss();
                                        Intent intent = new Intent("android.intent.action.VIEW");
                                        intent.setDataAndType(Uri.fromFile(new File(abs)), "application/vnd.android.package-archive");
                                        Remote.this.startActivity(intent);
                                        Remote.this.finish();
                                        return;
                                    }
                                    os.write(buf, 0, ByteRead);
                                    ByteWritten += ByteRead;
                                    Remote.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.Remote.1.26.1.1
                                        @Override // java.lang.Runnable
                                        public void run() {
                                            Remote.this.dlDialog6.setMessage(ByteWritten + " Bytes");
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

        /* renamed from: com.bugtroid.Remote$1$31  reason: invalid class name */
        /* loaded from: classes.dex */
        class AnonymousClass31 implements DialogInterface.OnClickListener {
            AnonymousClass31() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                File getcache = Remote.this.getCacheDir();
                Remote.this.cachedir7 = getcache.getAbsolutePath();
                Remote.this.dlDialog7 = new ProgressDialog(Remote.this);
                Remote.this.dlDialog7.setProgressStyle(0);
                Remote.this.dlDialog7.setTitle("Downloading Webkey");
                Remote.this.dlDialog7.setMessage("Connecting");
                Remote.this.dlDialog7.show();
                new Thread(new Runnable() { // from class: com.bugtroid.Remote.1.31.1
                    @Override // java.lang.Runnable
                    public void run() {
                        String filePath = Remote.this.path7;
                        final int ByteWritten = 0;
                        try {
                            URL fileUrl = new URL(Remote.this.inet7);
                            URLConnection URLConn = fileUrl.openConnection();
                            InputStream is = URLConn.getInputStream();
                            String fileName = Remote.this.inet7.substring(Remote.this.inet7.lastIndexOf("/") + 1);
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
                                        Remote.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.Remote.1.31.1.2
                                            @Override // java.lang.Runnable
                                            public void run() {
                                                Remote.this.dlDialog7.setTitle("Starting...");
                                            }
                                        });
                                        is.close();
                                        os.flush();
                                        os.close();
                                        Thread.sleep(200L);
                                        Remote.this.dlDialog7.dismiss();
                                        Intent intent = new Intent("android.intent.action.VIEW");
                                        intent.setDataAndType(Uri.fromFile(new File(abs)), "application/vnd.android.package-archive");
                                        Remote.this.startActivity(intent);
                                        Remote.this.finish();
                                        return;
                                    }
                                    os.write(buf, 0, ByteRead);
                                    ByteWritten += ByteRead;
                                    Remote.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.Remote.1.31.1.1
                                        @Override // java.lang.Runnable
                                        public void run() {
                                            Remote.this.dlDialog7.setMessage(ByteWritten + " Bytes");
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

        /* renamed from: com.bugtroid.Remote$1$36  reason: invalid class name */
        /* loaded from: classes.dex */
        class AnonymousClass36 implements DialogInterface.OnClickListener {
            AnonymousClass36() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                File getcache = Remote.this.getCacheDir();
                Remote.this.cachedir8 = getcache.getAbsolutePath();
                Remote.this.dlDialog8 = new ProgressDialog(Remote.this);
                Remote.this.dlDialog8.setProgressStyle(0);
                Remote.this.dlDialog8.setTitle("Downloading PAW Server");
                Remote.this.dlDialog8.setMessage("Connecting");
                Remote.this.dlDialog8.show();
                new Thread(new Runnable() { // from class: com.bugtroid.Remote.1.36.1
                    @Override // java.lang.Runnable
                    public void run() {
                        String filePath = Remote.this.path8;
                        final int ByteWritten = 0;
                        try {
                            URL fileUrl = new URL(Remote.this.inet8);
                            URLConnection URLConn = fileUrl.openConnection();
                            InputStream is = URLConn.getInputStream();
                            String fileName = Remote.this.inet8.substring(Remote.this.inet8.lastIndexOf("/") + 1);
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
                                        Remote.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.Remote.1.36.1.2
                                            @Override // java.lang.Runnable
                                            public void run() {
                                                Remote.this.dlDialog8.setTitle("Starting...");
                                            }
                                        });
                                        is.close();
                                        os.flush();
                                        os.close();
                                        Thread.sleep(200L);
                                        Remote.this.dlDialog8.dismiss();
                                        Intent intent = new Intent("android.intent.action.VIEW");
                                        intent.setDataAndType(Uri.fromFile(new File(abs)), "application/vnd.android.package-archive");
                                        Remote.this.startActivity(intent);
                                        Remote.this.finish();
                                        return;
                                    }
                                    os.write(buf, 0, ByteRead);
                                    ByteWritten += ByteRead;
                                    Remote.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.Remote.1.36.1.1
                                        @Override // java.lang.Runnable
                                        public void run() {
                                            Remote.this.dlDialog8.setMessage(ByteWritten + " Bytes");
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

        /* renamed from: com.bugtroid.Remote$1$41  reason: invalid class name */
        /* loaded from: classes.dex */
        class AnonymousClass41 implements DialogInterface.OnClickListener {
            AnonymousClass41() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                File getcache = Remote.this.getCacheDir();
                Remote.this.cachedir9 = getcache.getAbsolutePath();
                Remote.this.dlDialog9 = new ProgressDialog(Remote.this);
                Remote.this.dlDialog9.setProgressStyle(0);
                Remote.this.dlDialog9.setTitle("Downloading Dynamic DNS");
                Remote.this.dlDialog9.setMessage("Connecting");
                Remote.this.dlDialog9.show();
                new Thread(new Runnable() { // from class: com.bugtroid.Remote.1.41.1
                    @Override // java.lang.Runnable
                    public void run() {
                        String filePath = Remote.this.path9;
                        final int ByteWritten = 0;
                        try {
                            URL fileUrl = new URL(Remote.this.inet9);
                            URLConnection URLConn = fileUrl.openConnection();
                            InputStream is = URLConn.getInputStream();
                            String fileName = Remote.this.inet9.substring(Remote.this.inet9.lastIndexOf("/") + 1);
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
                                        Remote.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.Remote.1.41.1.2
                                            @Override // java.lang.Runnable
                                            public void run() {
                                                Remote.this.dlDialog9.setTitle("Starting...");
                                            }
                                        });
                                        is.close();
                                        os.flush();
                                        os.close();
                                        Thread.sleep(200L);
                                        Remote.this.dlDialog9.dismiss();
                                        Intent intent = new Intent("android.intent.action.VIEW");
                                        intent.setDataAndType(Uri.fromFile(new File(abs)), "application/vnd.android.package-archive");
                                        Remote.this.startActivity(intent);
                                        Remote.this.finish();
                                        return;
                                    }
                                    os.write(buf, 0, ByteRead);
                                    ByteWritten += ByteRead;
                                    Remote.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.Remote.1.41.1.1
                                        @Override // java.lang.Runnable
                                        public void run() {
                                            Remote.this.dlDialog9.setMessage(ByteWritten + " Bytes");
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

        /* renamed from: com.bugtroid.Remote$1$46  reason: invalid class name */
        /* loaded from: classes.dex */
        class AnonymousClass46 implements DialogInterface.OnClickListener {
            AnonymousClass46() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                File getcache = Remote.this.getCacheDir();
                Remote.this.cachedir10 = getcache.getAbsolutePath();
                Remote.this.dlDialog10 = new ProgressDialog(Remote.this);
                Remote.this.dlDialog10.setProgressStyle(0);
                Remote.this.dlDialog10.setTitle("Downloading BTinfo");
                Remote.this.dlDialog10.setMessage("Connecting");
                Remote.this.dlDialog10.show();
                new Thread(new Runnable() { // from class: com.bugtroid.Remote.1.46.1
                    @Override // java.lang.Runnable
                    public void run() {
                        String filePath = Remote.this.path10;
                        final int ByteWritten = 0;
                        try {
                            URL fileUrl = new URL(Remote.this.inet10);
                            URLConnection URLConn = fileUrl.openConnection();
                            InputStream is = URLConn.getInputStream();
                            String fileName = Remote.this.inet10.substring(Remote.this.inet10.lastIndexOf("/") + 1);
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
                                        Remote.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.Remote.1.46.1.2
                                            @Override // java.lang.Runnable
                                            public void run() {
                                                Remote.this.dlDialog10.setTitle("Starting...");
                                            }
                                        });
                                        is.close();
                                        os.flush();
                                        os.close();
                                        Thread.sleep(200L);
                                        Remote.this.dlDialog10.dismiss();
                                        Intent intent = new Intent("android.intent.action.VIEW");
                                        intent.setDataAndType(Uri.fromFile(new File(abs)), "application/vnd.android.package-archive");
                                        Remote.this.startActivity(intent);
                                        Remote.this.finish();
                                        return;
                                    }
                                    os.write(buf, 0, ByteRead);
                                    ByteWritten += ByteRead;
                                    Remote.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.Remote.1.46.1.1
                                        @Override // java.lang.Runnable
                                        public void run() {
                                            Remote.this.dlDialog10.setMessage(ByteWritten + " Bytes");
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

        /* renamed from: com.bugtroid.Remote$1$51  reason: invalid class name */
        /* loaded from: classes.dex */
        class AnonymousClass51 implements DialogInterface.OnClickListener {
            AnonymousClass51() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                File getcache = Remote.this.getCacheDir();
                Remote.this.cachedir11 = getcache.getAbsolutePath();
                Remote.this.dlDialog11 = new ProgressDialog(Remote.this);
                Remote.this.dlDialog11.setProgressStyle(0);
                Remote.this.dlDialog11.setTitle("Downloading Android VNC");
                Remote.this.dlDialog11.setMessage("Connecting");
                Remote.this.dlDialog11.show();
                new Thread(new Runnable() { // from class: com.bugtroid.Remote.1.51.1
                    @Override // java.lang.Runnable
                    public void run() {
                        String filePath = Remote.this.path11;
                        final int ByteWritten = 0;
                        try {
                            URL fileUrl = new URL(Remote.this.inet11);
                            URLConnection URLConn = fileUrl.openConnection();
                            InputStream is = URLConn.getInputStream();
                            String fileName = Remote.this.inet11.substring(Remote.this.inet11.lastIndexOf("/") + 1);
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
                                        Remote.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.Remote.1.51.1.2
                                            @Override // java.lang.Runnable
                                            public void run() {
                                                Remote.this.dlDialog11.setTitle("Starting...");
                                            }
                                        });
                                        is.close();
                                        os.flush();
                                        os.close();
                                        Thread.sleep(200L);
                                        Remote.this.dlDialog11.dismiss();
                                        Intent intent = new Intent("android.intent.action.VIEW");
                                        intent.setDataAndType(Uri.fromFile(new File(abs)), "application/vnd.android.package-archive");
                                        Remote.this.startActivity(intent);
                                        Remote.this.finish();
                                        return;
                                    }
                                    os.write(buf, 0, ByteRead);
                                    ByteWritten += ByteRead;
                                    Remote.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.Remote.1.51.1.1
                                        @Override // java.lang.Runnable
                                        public void run() {
                                            Remote.this.dlDialog11.setMessage(ByteWritten + " Bytes");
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

        /* renamed from: com.bugtroid.Remote$1$56  reason: invalid class name */
        /* loaded from: classes.dex */
        class AnonymousClass56 implements DialogInterface.OnClickListener {
            AnonymousClass56() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                File getcache = Remote.this.getCacheDir();
                Remote.this.cachedir12 = getcache.getAbsolutePath();
                Remote.this.dlDialog12 = new ProgressDialog(Remote.this);
                Remote.this.dlDialog12.setProgressStyle(0);
                Remote.this.dlDialog12.setTitle("Downloading No-IP");
                Remote.this.dlDialog12.setMessage("Connecting");
                Remote.this.dlDialog12.show();
                new Thread(new Runnable() { // from class: com.bugtroid.Remote.1.56.1
                    @Override // java.lang.Runnable
                    public void run() {
                        String filePath = Remote.this.path12;
                        final int ByteWritten = 0;
                        try {
                            URL fileUrl = new URL(Remote.this.inet12);
                            URLConnection URLConn = fileUrl.openConnection();
                            InputStream is = URLConn.getInputStream();
                            String fileName = Remote.this.inet12.substring(Remote.this.inet12.lastIndexOf("/") + 1);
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
                                        Remote.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.Remote.1.56.1.2
                                            @Override // java.lang.Runnable
                                            public void run() {
                                                Remote.this.dlDialog12.setTitle("Starting...");
                                            }
                                        });
                                        is.close();
                                        os.flush();
                                        os.close();
                                        Thread.sleep(200L);
                                        Remote.this.dlDialog12.dismiss();
                                        Intent intent = new Intent("android.intent.action.VIEW");
                                        intent.setDataAndType(Uri.fromFile(new File(abs)), "application/vnd.android.package-archive");
                                        Remote.this.startActivity(intent);
                                        Remote.this.finish();
                                        return;
                                    }
                                    os.write(buf, 0, ByteRead);
                                    ByteWritten += ByteRead;
                                    Remote.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.Remote.1.56.1.1
                                        @Override // java.lang.Runnable
                                        public void run() {
                                            Remote.this.dlDialog12.setMessage(ByteWritten + " Bytes");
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
