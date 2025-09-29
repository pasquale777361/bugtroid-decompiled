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
public class Sniffers extends Activity {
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
    String inet1 = "http://www.bugtraq-team.com:6013/android/tools/sniffers/com.crazyricky.androidsslstrip-1.apk";
    String cachedir1 = "";
    String filename1 = "com.crazyricky.androidsslstrip-1.apk";
    String path2 = Environment.getExternalStorageDirectory() + "/";
    String inet2 = "http://www.bugtraq-team.com:6013/android/tools/sniffers/com.evozi.droidsniff-1.apk";
    String cachedir2 = "";
    String filename2 = "com.evozi.droidsniff-1.apk";
    String path3 = Environment.getExternalStorageDirectory() + "/";
    String inet3 = "http://www.bugtraq-team.com:6013/android/tools/sniffers/de.trier.infsec.koch.droidsheep-1.apk";
    String cachedir3 = "";
    String filename3 = "de.trier.infsec.koch.droidsheep-1.apk";
    String path4 = Environment.getExternalStorageDirectory() + "/";
    String inet4 = "http://www.bugtraq-team.com:6013/android/tools/sniffers/it.evilsocket.dsploit-2.apk";
    String cachedir4 = "";
    String filename4 = "it.evilsocket.dsploit-2.apk";
    String path5 = Environment.getExternalStorageDirectory() + "/";
    String inet5 = "http://www.bugtraq-team.com:6013/android/tools/sniffers/lv.n3o.shark-1.apk";
    String cachedir5 = "";
    String filename5 = "lv.n3o.shark-1.apk";
    String path6 = Environment.getExternalStorageDirectory() + "/";
    String inet6 = "http://www.bugtraq-team.com:6013/android/tools/sniffers/lv.n3o.sharkreader-1.apk";
    String cachedir6 = "";
    String filename6 = "lv.n3o.sharkreader-1.apk";
    String path7 = Environment.getExternalStorageDirectory() + "/";
    String inet7 = "http://www.bugtraq-team.com:6013/android/tools/sniffers/net.ponury.faceniff-1.apk";
    String cachedir7 = "";
    String filename7 = "net.ponury.faceniff-1.apk";
    String path8 = Environment.getExternalStorageDirectory() + "/";
    String inet8 = "http://www.bugtraq-team.com:6013/android/tools/sniffers/net.rclemons.arpspoof-1.apk";
    String cachedir8 = "";
    String filename8 = "net.rclemons.arpspoof-1.apk";
    String path9 = Environment.getExternalStorageDirectory() + "/";
    String inet9 = "http://www.bugtraq-team.com:6013/android/tools/sniffers/uk.digitalsquid.netspoofer-2.apk";
    String cachedir9 = "";
    String filename9 = "uk.digitalsquid.netspoofer-2.apk";
    String path10 = Environment.getExternalStorageDirectory() + "/";
    String inet10 = "http://www.bugtraq-team.com:6013/android/tools/sniffers/su.sniff.cepter-1.apk";
    String cachedir10 = "";
    String filename10 = "su.sniff.cepter-1.apk";
    String path11 = Environment.getExternalStorageDirectory() + "/";
    String inet11 = "http://www.bugtraq-team.com:6013/android/tools/sniffers/at.bherbst.net-1.apk";
    String cachedir11 = "";
    String filename11 = "at.bherbst.net-1.apk";
    String path12 = Environment.getExternalStorageDirectory() + "/";
    String inet12 = "http://www.bugtraq-team.com:6013/android/tools/sniffers/net.ponury.piik-1.apk";
    String cachedir12 = "";
    String filename12 = "net.ponury.piik-1.apk";
    String[] countries = {"SSLStrip", "Droid Sniff", "Droidsheep", "Dsploit", "Shark", "Shark Reader", "FaceSniff", "ArpSpoof", "NetSpoofer", "Intercepter-NG", "Port Forwarder", "Piik"};
    int[] flags = {R.drawable.sslstrip, R.drawable.droidsniff, R.drawable.droidsheep, R.drawable.dssploit, R.drawable.shark, R.drawable.sharkreader, R.drawable.faceniff, R.drawable.arpspoof, R.drawable.netspoofer, R.drawable.intercepter, R.drawable.port, R.drawable.piic};
    String[] estado = {"", "", "", "", "", "", "", "", "", "", "", ""};

    @Override // android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.anonimato);
        String[] tools = {"com.crazyricky.androidsslstrip", "com.evozi.droidsniff", "de.trier.infsec.koch.droidsheep", "it.evilsocket.dsploit", "lv.n3o.shark", "lv.n3o.sharkreader", "net.ponury.faceniff", "net.rclemons.arpspoof", "uk.digitalsquid.netspoofer", "su.sniff.cepter", "at.bherbst.net", "net.ponury.piik"};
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

    /* renamed from: com.bugtroid.Sniffers$1  reason: invalid class name */
    /* loaded from: classes.dex */
    class AnonymousClass1 implements AdapterView.OnItemClickListener {
        AnonymousClass1() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> parent, View container, int position, long id) {
            switch (position) {
                case 0:
                    if (Sniffers.this.estado[0].equals("Status: Not installed")) {
                        AlertDialog.Builder alertDialog1 = new AlertDialog.Builder(Sniffers.this);
                        alertDialog1.setTitle("SSLStrip Actions...");
                        alertDialog1.setMessage("What do you want?");
                        alertDialog1.setIcon(R.drawable.sslstrip);
                        alertDialog1.setNeutralButton("Install", new DialogInterface$OnClickListenerC01361());
                        alertDialog1.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.Sniffers.1.2
                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(DialogInterface dialog, int which) {
                                Sniffers.this.startActivity(new Intent("android.intent.action.INFO_SSLSTRIP"));
                            }
                        });
                        alertDialog1.show();
                        return;
                    }
                    AlertDialog.Builder alertDialog12 = new AlertDialog.Builder(Sniffers.this);
                    alertDialog12.setTitle("SSLStrip Actions...");
                    alertDialog12.setMessage("What do you want?");
                    alertDialog12.setIcon(R.drawable.sslstrip);
                    alertDialog12.setNeutralButton("Uninstall", new DialogInterface.OnClickListener() { // from class: com.bugtroid.Sniffers.1.3
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Uri packageURI = Uri.parse("package:com.crazyricky.androidsslstrip");
                            Intent uninstallIntent = new Intent("android.intent.action.DELETE", packageURI);
                            Sniffers.this.startActivity(uninstallIntent);
                        }
                    });
                    alertDialog12.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.Sniffers.1.4
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Sniffers.this.startActivity(new Intent("android.intent.action.INFO_SSLSTRIP"));
                        }
                    });
                    alertDialog12.setNegativeButton("Launch", new DialogInterface.OnClickListener() { // from class: com.bugtroid.Sniffers.1.5
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Intent LaunchIntent = Sniffers.this.getPackageManager().getLaunchIntentForPackage("com.crazyricky.androidsslstrip");
                            Sniffers.this.startActivity(LaunchIntent);
                        }
                    });
                    alertDialog12.show();
                    return;
                case 1:
                    if (Sniffers.this.estado[1].equals("Status: Not installed")) {
                        AlertDialog.Builder alertDialog2 = new AlertDialog.Builder(Sniffers.this);
                        alertDialog2.setTitle("Droid Sniff Actions...");
                        alertDialog2.setMessage("What do you want?");
                        alertDialog2.setIcon(R.drawable.droidsniff);
                        alertDialog2.setNeutralButton("Install", new AnonymousClass6());
                        alertDialog2.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.Sniffers.1.7
                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(DialogInterface dialog, int which) {
                                Sniffers.this.startActivity(new Intent("android.intent.action.INFO_DROIDSNIFF"));
                            }
                        });
                        alertDialog2.show();
                        return;
                    }
                    AlertDialog.Builder alertDialog22 = new AlertDialog.Builder(Sniffers.this);
                    alertDialog22.setTitle("Droid Sniff Actions...");
                    alertDialog22.setMessage("What do you want?");
                    alertDialog22.setIcon(R.drawable.droidsniff);
                    alertDialog22.setNeutralButton("Uninstall", new DialogInterface.OnClickListener() { // from class: com.bugtroid.Sniffers.1.8
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Uri packageURI = Uri.parse("package:com.evozi.droidsniff");
                            Intent uninstallIntent = new Intent("android.intent.action.DELETE", packageURI);
                            Sniffers.this.startActivity(uninstallIntent);
                        }
                    });
                    alertDialog22.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.Sniffers.1.9
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Sniffers.this.startActivity(new Intent("android.intent.action.INFO_DROIDSNIFF"));
                        }
                    });
                    alertDialog22.setNegativeButton("Launch", new DialogInterface.OnClickListener() { // from class: com.bugtroid.Sniffers.1.10
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Intent LaunchIntent = Sniffers.this.getPackageManager().getLaunchIntentForPackage("com.evozi.droidsniff");
                            Sniffers.this.startActivity(LaunchIntent);
                        }
                    });
                    alertDialog22.show();
                    return;
                case 2:
                    if (Sniffers.this.estado[2].equals("Status: Not installed")) {
                        AlertDialog.Builder alertDialog3 = new AlertDialog.Builder(Sniffers.this);
                        alertDialog3.setTitle("Droidsheep Actions...");
                        alertDialog3.setMessage("What do you want?");
                        alertDialog3.setIcon(R.drawable.droidsheep);
                        alertDialog3.setNeutralButton("Install", new AnonymousClass11());
                        alertDialog3.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.Sniffers.1.12
                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(DialogInterface dialog, int which) {
                                Sniffers.this.startActivity(new Intent("android.intent.action.INFO_DROIDSHEEP"));
                            }
                        });
                        alertDialog3.show();
                        return;
                    }
                    AlertDialog.Builder alertDialog32 = new AlertDialog.Builder(Sniffers.this);
                    alertDialog32.setTitle("Droidsheep Actions...");
                    alertDialog32.setMessage("What do you want?");
                    alertDialog32.setIcon(R.drawable.droidsheep);
                    alertDialog32.setNeutralButton("Uninstall", new DialogInterface.OnClickListener() { // from class: com.bugtroid.Sniffers.1.13
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Uri packageURI = Uri.parse("package:de.trier.infsec.koch.droidsheep");
                            Intent uninstallIntent = new Intent("android.intent.action.DELETE", packageURI);
                            Sniffers.this.startActivity(uninstallIntent);
                        }
                    });
                    alertDialog32.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.Sniffers.1.14
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Sniffers.this.startActivity(new Intent("android.intent.action.INFO_DROIDSHEEP"));
                        }
                    });
                    alertDialog32.setNegativeButton("Launch", new DialogInterface.OnClickListener() { // from class: com.bugtroid.Sniffers.1.15
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Intent LaunchIntent = Sniffers.this.getPackageManager().getLaunchIntentForPackage("de.trier.infsec.koch.droidsheep");
                            Sniffers.this.startActivity(LaunchIntent);
                        }
                    });
                    alertDialog32.show();
                    return;
                case 3:
                    if (Sniffers.this.estado[3].equals("Status: Not installed")) {
                        AlertDialog.Builder alertDialog4 = new AlertDialog.Builder(Sniffers.this);
                        alertDialog4.setTitle("Dsploit Actions...");
                        alertDialog4.setMessage("What do you want?");
                        alertDialog4.setIcon(R.drawable.dssploit);
                        alertDialog4.setNeutralButton("Install", new AnonymousClass16());
                        alertDialog4.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.Sniffers.1.17
                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(DialogInterface dialog, int which) {
                                Sniffers.this.startActivity(new Intent("android.intent.action.INFO_DSPLOIT"));
                            }
                        });
                        alertDialog4.show();
                        return;
                    }
                    AlertDialog.Builder alertDialog42 = new AlertDialog.Builder(Sniffers.this);
                    alertDialog42.setTitle("Dsploit Actions...");
                    alertDialog42.setMessage("What do you want?");
                    alertDialog42.setIcon(R.drawable.dssploit);
                    alertDialog42.setNeutralButton("Uninstall", new DialogInterface.OnClickListener() { // from class: com.bugtroid.Sniffers.1.18
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Uri packageURI = Uri.parse("package:it.evilsocket.dsploit");
                            Intent uninstallIntent = new Intent("android.intent.action.DELETE", packageURI);
                            Sniffers.this.startActivity(uninstallIntent);
                        }
                    });
                    alertDialog42.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.Sniffers.1.19
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Sniffers.this.startActivity(new Intent("android.intent.action.INFO_DSPLOIT"));
                        }
                    });
                    alertDialog42.setNegativeButton("Launch", new DialogInterface.OnClickListener() { // from class: com.bugtroid.Sniffers.1.20
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Intent LaunchIntent = Sniffers.this.getPackageManager().getLaunchIntentForPackage("it.evilsocket.dsploit");
                            Sniffers.this.startActivity(LaunchIntent);
                        }
                    });
                    alertDialog42.show();
                    return;
                case 4:
                    if (Sniffers.this.estado[4].equals("Status: Not installed")) {
                        AlertDialog.Builder alertDialog5 = new AlertDialog.Builder(Sniffers.this);
                        alertDialog5.setTitle("Shark Actions...");
                        alertDialog5.setMessage("What do you want?");
                        alertDialog5.setIcon(R.drawable.shark);
                        alertDialog5.setNeutralButton("Install", new AnonymousClass21());
                        alertDialog5.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.Sniffers.1.22
                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(DialogInterface dialog, int which) {
                                Sniffers.this.startActivity(new Intent("android.intent.action.INFO_SHARK"));
                            }
                        });
                        alertDialog5.show();
                        return;
                    }
                    AlertDialog.Builder alertDialog52 = new AlertDialog.Builder(Sniffers.this);
                    alertDialog52.setTitle("Shark Actions...");
                    alertDialog52.setMessage("What do you want?");
                    alertDialog52.setIcon(R.drawable.shark);
                    alertDialog52.setNeutralButton("Uninstall", new DialogInterface.OnClickListener() { // from class: com.bugtroid.Sniffers.1.23
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Uri packageURI = Uri.parse("package:lv.n3o.shark");
                            Intent uninstallIntent = new Intent("android.intent.action.DELETE", packageURI);
                            Sniffers.this.startActivity(uninstallIntent);
                        }
                    });
                    alertDialog52.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.Sniffers.1.24
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Sniffers.this.startActivity(new Intent("android.intent.action.INFO_SHARK"));
                        }
                    });
                    alertDialog52.setNegativeButton("Launch", new DialogInterface.OnClickListener() { // from class: com.bugtroid.Sniffers.1.25
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Intent LaunchIntent = Sniffers.this.getPackageManager().getLaunchIntentForPackage("lv.n3o.shark");
                            Sniffers.this.startActivity(LaunchIntent);
                        }
                    });
                    alertDialog52.show();
                    return;
                case 5:
                    if (Sniffers.this.estado[5].equals("Status: Not installed")) {
                        AlertDialog.Builder alertDialog6 = new AlertDialog.Builder(Sniffers.this);
                        alertDialog6.setTitle("Shark Reader Actions...");
                        alertDialog6.setMessage("What do you want?");
                        alertDialog6.setIcon(R.drawable.sharkreader);
                        alertDialog6.setNeutralButton("Install", new AnonymousClass26());
                        alertDialog6.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.Sniffers.1.27
                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(DialogInterface dialog, int which) {
                                Sniffers.this.startActivity(new Intent("android.intent.action.INFO_SHARKREADER"));
                            }
                        });
                        alertDialog6.show();
                        return;
                    }
                    AlertDialog.Builder alertDialog62 = new AlertDialog.Builder(Sniffers.this);
                    alertDialog62.setTitle("Shark Reader Actions...");
                    alertDialog62.setMessage("What do you want?");
                    alertDialog62.setIcon(R.drawable.sharkreader);
                    alertDialog62.setNeutralButton("Uninstall", new DialogInterface.OnClickListener() { // from class: com.bugtroid.Sniffers.1.28
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Uri packageURI = Uri.parse("package:lv.n3o.sharkreader");
                            Intent uninstallIntent = new Intent("android.intent.action.DELETE", packageURI);
                            Sniffers.this.startActivity(uninstallIntent);
                        }
                    });
                    alertDialog62.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.Sniffers.1.29
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Sniffers.this.startActivity(new Intent("android.intent.action.INFO_SHARKREADER"));
                        }
                    });
                    alertDialog62.setNegativeButton("Launch", new DialogInterface.OnClickListener() { // from class: com.bugtroid.Sniffers.1.30
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Intent LaunchIntent = Sniffers.this.getPackageManager().getLaunchIntentForPackage("lv.n3o.sharkreader");
                            Sniffers.this.startActivity(LaunchIntent);
                        }
                    });
                    alertDialog62.show();
                    return;
                case 6:
                    if (Sniffers.this.estado[6].equals("Status: Not installed")) {
                        AlertDialog.Builder alertDialog7 = new AlertDialog.Builder(Sniffers.this);
                        alertDialog7.setTitle("FaceSniff Actions...");
                        alertDialog7.setMessage("What do you want?");
                        alertDialog7.setIcon(R.drawable.faceniff);
                        alertDialog7.setNeutralButton("Install", new AnonymousClass31());
                        alertDialog7.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.Sniffers.1.32
                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(DialogInterface dialog, int which) {
                                Sniffers.this.startActivity(new Intent("android.intent.action.INFO_FACESNIFF"));
                            }
                        });
                        alertDialog7.show();
                        return;
                    }
                    AlertDialog.Builder alertDialog72 = new AlertDialog.Builder(Sniffers.this);
                    alertDialog72.setTitle("FaceSniff Actions...");
                    alertDialog72.setMessage("What do you want?");
                    alertDialog72.setIcon(R.drawable.faceniff);
                    alertDialog72.setNeutralButton("Uninstall", new DialogInterface.OnClickListener() { // from class: com.bugtroid.Sniffers.1.33
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Uri packageURI = Uri.parse("package:net.ponury.faceniff");
                            Intent uninstallIntent = new Intent("android.intent.action.DELETE", packageURI);
                            Sniffers.this.startActivity(uninstallIntent);
                        }
                    });
                    alertDialog72.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.Sniffers.1.34
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Sniffers.this.startActivity(new Intent("android.intent.action.INFO_FACESNIFF"));
                        }
                    });
                    alertDialog72.setNegativeButton("Launch", new DialogInterface.OnClickListener() { // from class: com.bugtroid.Sniffers.1.35
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Intent LaunchIntent = Sniffers.this.getPackageManager().getLaunchIntentForPackage("net.ponury.faceniff");
                            Sniffers.this.startActivity(LaunchIntent);
                        }
                    });
                    alertDialog72.show();
                    return;
                case MotionEventCompat.ACTION_HOVER_MOVE /* 7 */:
                    if (Sniffers.this.estado[7].equals("Status: Not installed")) {
                        AlertDialog.Builder alertDialog8 = new AlertDialog.Builder(Sniffers.this);
                        alertDialog8.setTitle("ArpSpoof Actions...");
                        alertDialog8.setMessage("What do you want?");
                        alertDialog8.setIcon(R.drawable.arpspoof);
                        alertDialog8.setNeutralButton("Install", new AnonymousClass36());
                        alertDialog8.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.Sniffers.1.37
                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(DialogInterface dialog, int which) {
                                Sniffers.this.startActivity(new Intent("android.intent.action.INFO_ARPSPOOF"));
                            }
                        });
                        alertDialog8.show();
                        return;
                    }
                    AlertDialog.Builder alertDialog82 = new AlertDialog.Builder(Sniffers.this);
                    alertDialog82.setTitle("ArpSpoof Actions...");
                    alertDialog82.setMessage("What do you want?");
                    alertDialog82.setIcon(R.drawable.arpspoof);
                    alertDialog82.setNeutralButton("Uninstall", new DialogInterface.OnClickListener() { // from class: com.bugtroid.Sniffers.1.38
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Uri packageURI = Uri.parse("package:net.rclemons.arpspoof");
                            Intent uninstallIntent = new Intent("android.intent.action.DELETE", packageURI);
                            Sniffers.this.startActivity(uninstallIntent);
                        }
                    });
                    alertDialog82.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.Sniffers.1.39
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Sniffers.this.startActivity(new Intent("android.intent.action.INFO_ARPSPOOF"));
                        }
                    });
                    alertDialog82.setNegativeButton("Launch", new DialogInterface.OnClickListener() { // from class: com.bugtroid.Sniffers.1.40
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Intent LaunchIntent = Sniffers.this.getPackageManager().getLaunchIntentForPackage("net.rclemons.arpspoof");
                            Sniffers.this.startActivity(LaunchIntent);
                        }
                    });
                    alertDialog82.show();
                    return;
                case 8:
                    if (Sniffers.this.estado[8].equals("Status: Not installed")) {
                        AlertDialog.Builder alertDialog9 = new AlertDialog.Builder(Sniffers.this);
                        alertDialog9.setTitle("NetSpoofer Actions...");
                        alertDialog9.setMessage("What do you want?");
                        alertDialog9.setIcon(R.drawable.netspoofer);
                        alertDialog9.setNeutralButton("Install", new AnonymousClass41());
                        alertDialog9.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.Sniffers.1.42
                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(DialogInterface dialog, int which) {
                                Sniffers.this.startActivity(new Intent("android.intent.action.INFO_NETSPOOFER"));
                            }
                        });
                        alertDialog9.show();
                        return;
                    }
                    AlertDialog.Builder alertDialog92 = new AlertDialog.Builder(Sniffers.this);
                    alertDialog92.setTitle("NetSpoofer Actions...");
                    alertDialog92.setMessage("What do you want?");
                    alertDialog92.setIcon(R.drawable.netspoofer);
                    alertDialog92.setNeutralButton("Uninstall", new DialogInterface.OnClickListener() { // from class: com.bugtroid.Sniffers.1.43
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Uri packageURI = Uri.parse("package:uk.digitalsquid.netspoofer");
                            Intent uninstallIntent = new Intent("android.intent.action.DELETE", packageURI);
                            Sniffers.this.startActivity(uninstallIntent);
                        }
                    });
                    alertDialog92.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.Sniffers.1.44
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Sniffers.this.startActivity(new Intent("android.intent.action.INFO_NETSPOOFER"));
                        }
                    });
                    alertDialog92.setNegativeButton("Launch", new DialogInterface.OnClickListener() { // from class: com.bugtroid.Sniffers.1.45
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Intent LaunchIntent = Sniffers.this.getPackageManager().getLaunchIntentForPackage("uk.digitalsquid.netspoofer");
                            Sniffers.this.startActivity(LaunchIntent);
                        }
                    });
                    alertDialog92.show();
                    return;
                case MotionEventCompat.ACTION_HOVER_ENTER /* 9 */:
                    if (Sniffers.this.estado[9].equals("Status: Not installed")) {
                        AlertDialog.Builder alertDialog10 = new AlertDialog.Builder(Sniffers.this);
                        alertDialog10.setTitle("Intercepter-NG Actions...");
                        alertDialog10.setMessage("What do you want?");
                        alertDialog10.setIcon(R.drawable.intercepter);
                        alertDialog10.setNeutralButton("Install", new AnonymousClass46());
                        alertDialog10.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.Sniffers.1.47
                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(DialogInterface dialog, int which) {
                                Sniffers.this.startActivity(new Intent("android.intent.action.INFO_INTERCEPTER"));
                            }
                        });
                        alertDialog10.show();
                        return;
                    }
                    AlertDialog.Builder alertDialog102 = new AlertDialog.Builder(Sniffers.this);
                    alertDialog102.setTitle("Intercepter-NG Actions...");
                    alertDialog102.setMessage("What do you want?");
                    alertDialog102.setIcon(R.drawable.intercepter);
                    alertDialog102.setNeutralButton("Uninstall", new DialogInterface.OnClickListener() { // from class: com.bugtroid.Sniffers.1.48
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Uri packageURI = Uri.parse("package:su.sniff.cepter");
                            Intent uninstallIntent = new Intent("android.intent.action.DELETE", packageURI);
                            Sniffers.this.startActivity(uninstallIntent);
                        }
                    });
                    alertDialog102.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.Sniffers.1.49
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Sniffers.this.startActivity(new Intent("android.intent.action.INFO_INTERCEPTER"));
                        }
                    });
                    alertDialog102.setNegativeButton("Launch", new DialogInterface.OnClickListener() { // from class: com.bugtroid.Sniffers.1.50
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Intent LaunchIntent = Sniffers.this.getPackageManager().getLaunchIntentForPackage("su.sniff.cepter");
                            Sniffers.this.startActivity(LaunchIntent);
                        }
                    });
                    alertDialog102.show();
                    return;
                case MotionEventCompat.ACTION_HOVER_EXIT /* 10 */:
                    if (Sniffers.this.estado[10].equals("Status: Not installed")) {
                        AlertDialog.Builder alertDialog11 = new AlertDialog.Builder(Sniffers.this);
                        alertDialog11.setTitle("Port Forwarder Actions...");
                        alertDialog11.setMessage("What do you want?");
                        alertDialog11.setIcon(R.drawable.port);
                        alertDialog11.setNeutralButton("Install", new AnonymousClass51());
                        alertDialog11.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.Sniffers.1.52
                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(DialogInterface dialog, int which) {
                                Sniffers.this.startActivity(new Intent("android.intent.action.INFO_PORTFORWARDER"));
                            }
                        });
                        alertDialog11.show();
                        return;
                    }
                    AlertDialog.Builder alertDialog112 = new AlertDialog.Builder(Sniffers.this);
                    alertDialog112.setTitle("Port Forwarder Actions...");
                    alertDialog112.setMessage("What do you want?");
                    alertDialog112.setIcon(R.drawable.port);
                    alertDialog112.setNeutralButton("Uninstall", new DialogInterface.OnClickListener() { // from class: com.bugtroid.Sniffers.1.53
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Uri packageURI = Uri.parse("package:at.bherbst.net");
                            Intent uninstallIntent = new Intent("android.intent.action.DELETE", packageURI);
                            Sniffers.this.startActivity(uninstallIntent);
                        }
                    });
                    alertDialog112.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.Sniffers.1.54
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Sniffers.this.startActivity(new Intent("android.intent.action.INFO_PORTFORWARDER"));
                        }
                    });
                    alertDialog112.setNegativeButton("Launch", new DialogInterface.OnClickListener() { // from class: com.bugtroid.Sniffers.1.55
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Intent LaunchIntent = Sniffers.this.getPackageManager().getLaunchIntentForPackage("at.bherbst.net");
                            Sniffers.this.startActivity(LaunchIntent);
                        }
                    });
                    alertDialog112.show();
                    return;
                case 11:
                    if (Sniffers.this.estado[11].equals("Status: Not installed")) {
                        AlertDialog.Builder alertDialog122 = new AlertDialog.Builder(Sniffers.this);
                        alertDialog122.setTitle("Piik Actions...");
                        alertDialog122.setMessage("What do you want?");
                        alertDialog122.setIcon(R.drawable.piic);
                        alertDialog122.setNeutralButton("Install", new AnonymousClass56());
                        alertDialog122.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.Sniffers.1.57
                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(DialogInterface dialog, int which) {
                                Sniffers.this.startActivity(new Intent("android.intent.action.INFO_PIIK"));
                            }
                        });
                        alertDialog122.show();
                        return;
                    }
                    AlertDialog.Builder alertDialog123 = new AlertDialog.Builder(Sniffers.this);
                    alertDialog123.setTitle("Piik Actions...");
                    alertDialog123.setMessage("What do you want?");
                    alertDialog123.setIcon(R.drawable.piic);
                    alertDialog123.setNeutralButton("Uninstall", new DialogInterface.OnClickListener() { // from class: com.bugtroid.Sniffers.1.58
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Uri packageURI = Uri.parse("package:net.ponury.piik");
                            Intent uninstallIntent = new Intent("android.intent.action.DELETE", packageURI);
                            Sniffers.this.startActivity(uninstallIntent);
                        }
                    });
                    alertDialog123.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.Sniffers.1.59
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Sniffers.this.startActivity(new Intent("android.intent.action.INFO_PIIK"));
                        }
                    });
                    alertDialog123.setNegativeButton("Launch", new DialogInterface.OnClickListener() { // from class: com.bugtroid.Sniffers.1.60
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Intent LaunchIntent = Sniffers.this.getPackageManager().getLaunchIntentForPackage("net.ponury.piik");
                            Sniffers.this.startActivity(LaunchIntent);
                        }
                    });
                    alertDialog123.show();
                    return;
                default:
                    return;
            }
        }

        /* renamed from: com.bugtroid.Sniffers$1$1  reason: invalid class name and collision with other inner class name */
        /* loaded from: classes.dex */
        class DialogInterface$OnClickListenerC01361 implements DialogInterface.OnClickListener {
            DialogInterface$OnClickListenerC01361() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                File getcache = Sniffers.this.getCacheDir();
                Sniffers.this.cachedir1 = getcache.getAbsolutePath();
                Sniffers.this.dlDialog1 = new ProgressDialog(Sniffers.this);
                Sniffers.this.dlDialog1.setProgressStyle(0);
                Sniffers.this.dlDialog1.setTitle("Downloading SSLStrip");
                Sniffers.this.dlDialog1.setMessage("Connecting");
                Sniffers.this.dlDialog1.show();
                new Thread(new Runnable() { // from class: com.bugtroid.Sniffers.1.1.1
                    @Override // java.lang.Runnable
                    public void run() {
                        String filePath = Sniffers.this.path1;
                        final int ByteWritten = 0;
                        try {
                            URL fileUrl = new URL(Sniffers.this.inet1);
                            URLConnection URLConn = fileUrl.openConnection();
                            InputStream is = URLConn.getInputStream();
                            String fileName = Sniffers.this.inet1.substring(Sniffers.this.inet1.lastIndexOf("/") + 1);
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
                                        Sniffers.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.Sniffers.1.1.1.2
                                            @Override // java.lang.Runnable
                                            public void run() {
                                                Sniffers.this.dlDialog1.setTitle("Starting...");
                                            }
                                        });
                                        is.close();
                                        os.flush();
                                        os.close();
                                        Thread.sleep(200L);
                                        Sniffers.this.dlDialog1.dismiss();
                                        Intent intent = new Intent("android.intent.action.VIEW");
                                        intent.setDataAndType(Uri.fromFile(new File(abs)), "application/vnd.android.package-archive");
                                        Sniffers.this.startActivity(intent);
                                        Sniffers.this.finish();
                                        return;
                                    }
                                    os.write(buf, 0, ByteRead);
                                    ByteWritten += ByteRead;
                                    Sniffers.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.Sniffers.1.1.1.1
                                        @Override // java.lang.Runnable
                                        public void run() {
                                            Sniffers.this.dlDialog1.setMessage(ByteWritten + " Bytes");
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

        /* renamed from: com.bugtroid.Sniffers$1$6  reason: invalid class name */
        /* loaded from: classes.dex */
        class AnonymousClass6 implements DialogInterface.OnClickListener {
            AnonymousClass6() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                File getcache = Sniffers.this.getCacheDir();
                Sniffers.this.cachedir2 = getcache.getAbsolutePath();
                Sniffers.this.dlDialog2 = new ProgressDialog(Sniffers.this);
                Sniffers.this.dlDialog2.setProgressStyle(0);
                Sniffers.this.dlDialog2.setTitle("Downloading Droid Sniff");
                Sniffers.this.dlDialog2.setMessage("Connecting");
                Sniffers.this.dlDialog2.show();
                new Thread(new Runnable() { // from class: com.bugtroid.Sniffers.1.6.1
                    @Override // java.lang.Runnable
                    public void run() {
                        String filePath = Sniffers.this.path2;
                        final int ByteWritten = 0;
                        try {
                            URL fileUrl = new URL(Sniffers.this.inet2);
                            URLConnection URLConn = fileUrl.openConnection();
                            InputStream is = URLConn.getInputStream();
                            String fileName = Sniffers.this.inet2.substring(Sniffers.this.inet2.lastIndexOf("/") + 1);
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
                                        Sniffers.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.Sniffers.1.6.1.2
                                            @Override // java.lang.Runnable
                                            public void run() {
                                                Sniffers.this.dlDialog2.setTitle("Starting...");
                                            }
                                        });
                                        is.close();
                                        os.flush();
                                        os.close();
                                        Thread.sleep(200L);
                                        Sniffers.this.dlDialog2.dismiss();
                                        Intent intent = new Intent("android.intent.action.VIEW");
                                        intent.setDataAndType(Uri.fromFile(new File(abs)), "application/vnd.android.package-archive");
                                        Sniffers.this.startActivity(intent);
                                        Sniffers.this.finish();
                                        return;
                                    }
                                    os.write(buf, 0, ByteRead);
                                    ByteWritten += ByteRead;
                                    Sniffers.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.Sniffers.1.6.1.1
                                        @Override // java.lang.Runnable
                                        public void run() {
                                            Sniffers.this.dlDialog2.setMessage(ByteWritten + " Bytes");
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

        /* renamed from: com.bugtroid.Sniffers$1$11  reason: invalid class name */
        /* loaded from: classes.dex */
        class AnonymousClass11 implements DialogInterface.OnClickListener {
            AnonymousClass11() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                File getcache = Sniffers.this.getCacheDir();
                Sniffers.this.cachedir3 = getcache.getAbsolutePath();
                Sniffers.this.dlDialog3 = new ProgressDialog(Sniffers.this);
                Sniffers.this.dlDialog3.setProgressStyle(0);
                Sniffers.this.dlDialog3.setTitle("Downloading Droidsheep");
                Sniffers.this.dlDialog3.setMessage("Connecting");
                Sniffers.this.dlDialog3.show();
                new Thread(new Runnable() { // from class: com.bugtroid.Sniffers.1.11.1
                    @Override // java.lang.Runnable
                    public void run() {
                        String filePath = Sniffers.this.path3;
                        final int ByteWritten = 0;
                        try {
                            URL fileUrl = new URL(Sniffers.this.inet3);
                            URLConnection URLConn = fileUrl.openConnection();
                            InputStream is = URLConn.getInputStream();
                            String fileName = Sniffers.this.inet3.substring(Sniffers.this.inet3.lastIndexOf("/") + 1);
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
                                        Sniffers.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.Sniffers.1.11.1.2
                                            @Override // java.lang.Runnable
                                            public void run() {
                                                Sniffers.this.dlDialog3.setTitle("Starting...");
                                            }
                                        });
                                        is.close();
                                        os.flush();
                                        os.close();
                                        Thread.sleep(200L);
                                        Sniffers.this.dlDialog3.dismiss();
                                        Intent intent = new Intent("android.intent.action.VIEW");
                                        intent.setDataAndType(Uri.fromFile(new File(abs)), "application/vnd.android.package-archive");
                                        Sniffers.this.startActivity(intent);
                                        Sniffers.this.finish();
                                        return;
                                    }
                                    os.write(buf, 0, ByteRead);
                                    ByteWritten += ByteRead;
                                    Sniffers.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.Sniffers.1.11.1.1
                                        @Override // java.lang.Runnable
                                        public void run() {
                                            Sniffers.this.dlDialog3.setMessage(ByteWritten + " Bytes");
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

        /* renamed from: com.bugtroid.Sniffers$1$16  reason: invalid class name */
        /* loaded from: classes.dex */
        class AnonymousClass16 implements DialogInterface.OnClickListener {
            AnonymousClass16() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                File getcache = Sniffers.this.getCacheDir();
                Sniffers.this.cachedir4 = getcache.getAbsolutePath();
                Sniffers.this.dlDialog4 = new ProgressDialog(Sniffers.this);
                Sniffers.this.dlDialog4.setProgressStyle(0);
                Sniffers.this.dlDialog4.setTitle("Downloading Dsploit");
                Sniffers.this.dlDialog4.setMessage("Connecting");
                Sniffers.this.dlDialog4.show();
                new Thread(new Runnable() { // from class: com.bugtroid.Sniffers.1.16.1
                    @Override // java.lang.Runnable
                    public void run() {
                        String filePath = Sniffers.this.path4;
                        final int ByteWritten = 0;
                        try {
                            URL fileUrl = new URL(Sniffers.this.inet4);
                            URLConnection URLConn = fileUrl.openConnection();
                            InputStream is = URLConn.getInputStream();
                            String fileName = Sniffers.this.inet4.substring(Sniffers.this.inet4.lastIndexOf("/") + 1);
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
                                        Sniffers.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.Sniffers.1.16.1.2
                                            @Override // java.lang.Runnable
                                            public void run() {
                                                Sniffers.this.dlDialog4.setTitle("Starting...");
                                            }
                                        });
                                        is.close();
                                        os.flush();
                                        os.close();
                                        Thread.sleep(200L);
                                        Sniffers.this.dlDialog4.dismiss();
                                        Intent intent = new Intent("android.intent.action.VIEW");
                                        intent.setDataAndType(Uri.fromFile(new File(abs)), "application/vnd.android.package-archive");
                                        Sniffers.this.startActivity(intent);
                                        Sniffers.this.finish();
                                        return;
                                    }
                                    os.write(buf, 0, ByteRead);
                                    ByteWritten += ByteRead;
                                    Sniffers.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.Sniffers.1.16.1.1
                                        @Override // java.lang.Runnable
                                        public void run() {
                                            Sniffers.this.dlDialog4.setMessage(ByteWritten + " Bytes");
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

        /* renamed from: com.bugtroid.Sniffers$1$21  reason: invalid class name */
        /* loaded from: classes.dex */
        class AnonymousClass21 implements DialogInterface.OnClickListener {
            AnonymousClass21() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                File getcache = Sniffers.this.getCacheDir();
                Sniffers.this.cachedir5 = getcache.getAbsolutePath();
                Sniffers.this.dlDialog5 = new ProgressDialog(Sniffers.this);
                Sniffers.this.dlDialog5.setProgressStyle(0);
                Sniffers.this.dlDialog5.setTitle("Downloading Shark");
                Sniffers.this.dlDialog5.setMessage("Connecting");
                Sniffers.this.dlDialog5.show();
                new Thread(new Runnable() { // from class: com.bugtroid.Sniffers.1.21.1
                    @Override // java.lang.Runnable
                    public void run() {
                        String filePath = Sniffers.this.path5;
                        final int ByteWritten = 0;
                        try {
                            URL fileUrl = new URL(Sniffers.this.inet5);
                            URLConnection URLConn = fileUrl.openConnection();
                            InputStream is = URLConn.getInputStream();
                            String fileName = Sniffers.this.inet5.substring(Sniffers.this.inet5.lastIndexOf("/") + 1);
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
                                        Sniffers.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.Sniffers.1.21.1.2
                                            @Override // java.lang.Runnable
                                            public void run() {
                                                Sniffers.this.dlDialog5.setTitle("Starting...");
                                            }
                                        });
                                        is.close();
                                        os.flush();
                                        os.close();
                                        Thread.sleep(200L);
                                        Sniffers.this.dlDialog5.dismiss();
                                        Intent intent = new Intent("android.intent.action.VIEW");
                                        intent.setDataAndType(Uri.fromFile(new File(abs)), "application/vnd.android.package-archive");
                                        Sniffers.this.startActivity(intent);
                                        Sniffers.this.finish();
                                        return;
                                    }
                                    os.write(buf, 0, ByteRead);
                                    ByteWritten += ByteRead;
                                    Sniffers.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.Sniffers.1.21.1.1
                                        @Override // java.lang.Runnable
                                        public void run() {
                                            Sniffers.this.dlDialog5.setMessage(ByteWritten + " Bytes");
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

        /* renamed from: com.bugtroid.Sniffers$1$26  reason: invalid class name */
        /* loaded from: classes.dex */
        class AnonymousClass26 implements DialogInterface.OnClickListener {
            AnonymousClass26() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                File getcache = Sniffers.this.getCacheDir();
                Sniffers.this.cachedir6 = getcache.getAbsolutePath();
                Sniffers.this.dlDialog6 = new ProgressDialog(Sniffers.this);
                Sniffers.this.dlDialog6.setProgressStyle(0);
                Sniffers.this.dlDialog6.setTitle("Downloading Shark Reader");
                Sniffers.this.dlDialog6.setMessage("Connecting");
                Sniffers.this.dlDialog6.show();
                new Thread(new Runnable() { // from class: com.bugtroid.Sniffers.1.26.1
                    @Override // java.lang.Runnable
                    public void run() {
                        String filePath = Sniffers.this.path6;
                        final int ByteWritten = 0;
                        try {
                            URL fileUrl = new URL(Sniffers.this.inet6);
                            URLConnection URLConn = fileUrl.openConnection();
                            InputStream is = URLConn.getInputStream();
                            String fileName = Sniffers.this.inet6.substring(Sniffers.this.inet6.lastIndexOf("/") + 1);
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
                                        Sniffers.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.Sniffers.1.26.1.2
                                            @Override // java.lang.Runnable
                                            public void run() {
                                                Sniffers.this.dlDialog6.setTitle("Starting...");
                                            }
                                        });
                                        is.close();
                                        os.flush();
                                        os.close();
                                        Thread.sleep(200L);
                                        Sniffers.this.dlDialog6.dismiss();
                                        Intent intent = new Intent("android.intent.action.VIEW");
                                        intent.setDataAndType(Uri.fromFile(new File(abs)), "application/vnd.android.package-archive");
                                        Sniffers.this.startActivity(intent);
                                        Sniffers.this.finish();
                                        return;
                                    }
                                    os.write(buf, 0, ByteRead);
                                    ByteWritten += ByteRead;
                                    Sniffers.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.Sniffers.1.26.1.1
                                        @Override // java.lang.Runnable
                                        public void run() {
                                            Sniffers.this.dlDialog6.setMessage(ByteWritten + " Bytes");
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

        /* renamed from: com.bugtroid.Sniffers$1$31  reason: invalid class name */
        /* loaded from: classes.dex */
        class AnonymousClass31 implements DialogInterface.OnClickListener {
            AnonymousClass31() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                File getcache = Sniffers.this.getCacheDir();
                Sniffers.this.cachedir7 = getcache.getAbsolutePath();
                Sniffers.this.dlDialog7 = new ProgressDialog(Sniffers.this);
                Sniffers.this.dlDialog7.setProgressStyle(0);
                Sniffers.this.dlDialog7.setTitle("Downloading FaceSniff");
                Sniffers.this.dlDialog7.setMessage("Connecting");
                Sniffers.this.dlDialog7.show();
                new Thread(new Runnable() { // from class: com.bugtroid.Sniffers.1.31.1
                    @Override // java.lang.Runnable
                    public void run() {
                        String filePath = Sniffers.this.path7;
                        final int ByteWritten = 0;
                        try {
                            URL fileUrl = new URL(Sniffers.this.inet7);
                            URLConnection URLConn = fileUrl.openConnection();
                            InputStream is = URLConn.getInputStream();
                            String fileName = Sniffers.this.inet6.substring(Sniffers.this.inet7.lastIndexOf("/") + 1);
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
                                        Sniffers.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.Sniffers.1.31.1.2
                                            @Override // java.lang.Runnable
                                            public void run() {
                                                Sniffers.this.dlDialog7.setTitle("Starting...");
                                            }
                                        });
                                        is.close();
                                        os.flush();
                                        os.close();
                                        Thread.sleep(200L);
                                        Sniffers.this.dlDialog7.dismiss();
                                        Intent intent = new Intent("android.intent.action.VIEW");
                                        intent.setDataAndType(Uri.fromFile(new File(abs)), "application/vnd.android.package-archive");
                                        Sniffers.this.startActivity(intent);
                                        Sniffers.this.finish();
                                        return;
                                    }
                                    os.write(buf, 0, ByteRead);
                                    ByteWritten += ByteRead;
                                    Sniffers.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.Sniffers.1.31.1.1
                                        @Override // java.lang.Runnable
                                        public void run() {
                                            Sniffers.this.dlDialog7.setMessage(ByteWritten + " Bytes");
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

        /* renamed from: com.bugtroid.Sniffers$1$36  reason: invalid class name */
        /* loaded from: classes.dex */
        class AnonymousClass36 implements DialogInterface.OnClickListener {
            AnonymousClass36() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                File getcache = Sniffers.this.getCacheDir();
                Sniffers.this.cachedir8 = getcache.getAbsolutePath();
                Sniffers.this.dlDialog8 = new ProgressDialog(Sniffers.this);
                Sniffers.this.dlDialog8.setProgressStyle(0);
                Sniffers.this.dlDialog8.setTitle("Downloading ArpSpoof");
                Sniffers.this.dlDialog8.setMessage("Connecting");
                Sniffers.this.dlDialog8.show();
                new Thread(new Runnable() { // from class: com.bugtroid.Sniffers.1.36.1
                    @Override // java.lang.Runnable
                    public void run() {
                        String filePath = Sniffers.this.path8;
                        final int ByteWritten = 0;
                        try {
                            URL fileUrl = new URL(Sniffers.this.inet8);
                            URLConnection URLConn = fileUrl.openConnection();
                            InputStream is = URLConn.getInputStream();
                            String fileName = Sniffers.this.inet8.substring(Sniffers.this.inet8.lastIndexOf("/") + 1);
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
                                        Sniffers.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.Sniffers.1.36.1.2
                                            @Override // java.lang.Runnable
                                            public void run() {
                                                Sniffers.this.dlDialog8.setTitle("Starting...");
                                            }
                                        });
                                        is.close();
                                        os.flush();
                                        os.close();
                                        Thread.sleep(200L);
                                        Sniffers.this.dlDialog8.dismiss();
                                        Intent intent = new Intent("android.intent.action.VIEW");
                                        intent.setDataAndType(Uri.fromFile(new File(abs)), "application/vnd.android.package-archive");
                                        Sniffers.this.startActivity(intent);
                                        Sniffers.this.finish();
                                        return;
                                    }
                                    os.write(buf, 0, ByteRead);
                                    ByteWritten += ByteRead;
                                    Sniffers.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.Sniffers.1.36.1.1
                                        @Override // java.lang.Runnable
                                        public void run() {
                                            Sniffers.this.dlDialog8.setMessage(ByteWritten + " Bytes");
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

        /* renamed from: com.bugtroid.Sniffers$1$41  reason: invalid class name */
        /* loaded from: classes.dex */
        class AnonymousClass41 implements DialogInterface.OnClickListener {
            AnonymousClass41() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                File getcache = Sniffers.this.getCacheDir();
                Sniffers.this.cachedir9 = getcache.getAbsolutePath();
                Sniffers.this.dlDialog9 = new ProgressDialog(Sniffers.this);
                Sniffers.this.dlDialog9.setProgressStyle(0);
                Sniffers.this.dlDialog9.setTitle("Downloading NetSpoofer");
                Sniffers.this.dlDialog9.setMessage("Connecting");
                Sniffers.this.dlDialog9.show();
                new Thread(new Runnable() { // from class: com.bugtroid.Sniffers.1.41.1
                    @Override // java.lang.Runnable
                    public void run() {
                        String filePath = Sniffers.this.path9;
                        final int ByteWritten = 0;
                        try {
                            URL fileUrl = new URL(Sniffers.this.inet9);
                            URLConnection URLConn = fileUrl.openConnection();
                            InputStream is = URLConn.getInputStream();
                            String fileName = Sniffers.this.inet9.substring(Sniffers.this.inet9.lastIndexOf("/") + 1);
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
                                        Sniffers.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.Sniffers.1.41.1.2
                                            @Override // java.lang.Runnable
                                            public void run() {
                                                Sniffers.this.dlDialog9.setTitle("Starting...");
                                            }
                                        });
                                        is.close();
                                        os.flush();
                                        os.close();
                                        Thread.sleep(200L);
                                        Sniffers.this.dlDialog9.dismiss();
                                        Intent intent = new Intent("android.intent.action.VIEW");
                                        intent.setDataAndType(Uri.fromFile(new File(abs)), "application/vnd.android.package-archive");
                                        Sniffers.this.startActivity(intent);
                                        Sniffers.this.finish();
                                        return;
                                    }
                                    os.write(buf, 0, ByteRead);
                                    ByteWritten += ByteRead;
                                    Sniffers.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.Sniffers.1.41.1.1
                                        @Override // java.lang.Runnable
                                        public void run() {
                                            Sniffers.this.dlDialog9.setMessage(ByteWritten + " Bytes");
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

        /* renamed from: com.bugtroid.Sniffers$1$46  reason: invalid class name */
        /* loaded from: classes.dex */
        class AnonymousClass46 implements DialogInterface.OnClickListener {
            AnonymousClass46() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                File getcache = Sniffers.this.getCacheDir();
                Sniffers.this.cachedir10 = getcache.getAbsolutePath();
                Sniffers.this.dlDialog10 = new ProgressDialog(Sniffers.this);
                Sniffers.this.dlDialog10.setProgressStyle(0);
                Sniffers.this.dlDialog10.setTitle("Downloading Intercepter-NG");
                Sniffers.this.dlDialog10.setMessage("Connecting");
                Sniffers.this.dlDialog10.show();
                new Thread(new Runnable() { // from class: com.bugtroid.Sniffers.1.46.1
                    @Override // java.lang.Runnable
                    public void run() {
                        String filePath = Sniffers.this.path10;
                        final int ByteWritten = 0;
                        try {
                            URL fileUrl = new URL(Sniffers.this.inet10);
                            URLConnection URLConn = fileUrl.openConnection();
                            InputStream is = URLConn.getInputStream();
                            String fileName = Sniffers.this.inet10.substring(Sniffers.this.inet10.lastIndexOf("/") + 1);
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
                                        Sniffers.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.Sniffers.1.46.1.2
                                            @Override // java.lang.Runnable
                                            public void run() {
                                                Sniffers.this.dlDialog10.setTitle("Starting...");
                                            }
                                        });
                                        is.close();
                                        os.flush();
                                        os.close();
                                        Thread.sleep(200L);
                                        Sniffers.this.dlDialog10.dismiss();
                                        Intent intent = new Intent("android.intent.action.VIEW");
                                        intent.setDataAndType(Uri.fromFile(new File(abs)), "application/vnd.android.package-archive");
                                        Sniffers.this.startActivity(intent);
                                        Sniffers.this.finish();
                                        return;
                                    }
                                    os.write(buf, 0, ByteRead);
                                    ByteWritten += ByteRead;
                                    Sniffers.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.Sniffers.1.46.1.1
                                        @Override // java.lang.Runnable
                                        public void run() {
                                            Sniffers.this.dlDialog10.setMessage(ByteWritten + " Bytes");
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

        /* renamed from: com.bugtroid.Sniffers$1$51  reason: invalid class name */
        /* loaded from: classes.dex */
        class AnonymousClass51 implements DialogInterface.OnClickListener {
            AnonymousClass51() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                File getcache = Sniffers.this.getCacheDir();
                Sniffers.this.cachedir11 = getcache.getAbsolutePath();
                Sniffers.this.dlDialog11 = new ProgressDialog(Sniffers.this);
                Sniffers.this.dlDialog11.setProgressStyle(0);
                Sniffers.this.dlDialog11.setTitle("Downloading Port Forwarder");
                Sniffers.this.dlDialog11.setMessage("Connecting");
                Sniffers.this.dlDialog11.show();
                new Thread(new Runnable() { // from class: com.bugtroid.Sniffers.1.51.1
                    @Override // java.lang.Runnable
                    public void run() {
                        String filePath = Sniffers.this.path11;
                        final int ByteWritten = 0;
                        try {
                            URL fileUrl = new URL(Sniffers.this.inet11);
                            URLConnection URLConn = fileUrl.openConnection();
                            InputStream is = URLConn.getInputStream();
                            String fileName = Sniffers.this.inet11.substring(Sniffers.this.inet11.lastIndexOf("/") + 1);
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
                                        Sniffers.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.Sniffers.1.51.1.2
                                            @Override // java.lang.Runnable
                                            public void run() {
                                                Sniffers.this.dlDialog11.setTitle("Starting...");
                                            }
                                        });
                                        is.close();
                                        os.flush();
                                        os.close();
                                        Thread.sleep(200L);
                                        Sniffers.this.dlDialog11.dismiss();
                                        Intent intent = new Intent("android.intent.action.VIEW");
                                        intent.setDataAndType(Uri.fromFile(new File(abs)), "application/vnd.android.package-archive");
                                        Sniffers.this.startActivity(intent);
                                        Sniffers.this.finish();
                                        return;
                                    }
                                    os.write(buf, 0, ByteRead);
                                    ByteWritten += ByteRead;
                                    Sniffers.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.Sniffers.1.51.1.1
                                        @Override // java.lang.Runnable
                                        public void run() {
                                            Sniffers.this.dlDialog11.setMessage(ByteWritten + " Bytes");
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

        /* renamed from: com.bugtroid.Sniffers$1$56  reason: invalid class name */
        /* loaded from: classes.dex */
        class AnonymousClass56 implements DialogInterface.OnClickListener {
            AnonymousClass56() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                File getcache = Sniffers.this.getCacheDir();
                Sniffers.this.cachedir12 = getcache.getAbsolutePath();
                Sniffers.this.dlDialog12 = new ProgressDialog(Sniffers.this);
                Sniffers.this.dlDialog12.setProgressStyle(0);
                Sniffers.this.dlDialog12.setTitle("Downloading Piik");
                Sniffers.this.dlDialog12.setMessage("Connecting");
                Sniffers.this.dlDialog12.show();
                new Thread(new Runnable() { // from class: com.bugtroid.Sniffers.1.56.1
                    @Override // java.lang.Runnable
                    public void run() {
                        String filePath = Sniffers.this.path12;
                        final int ByteWritten = 0;
                        try {
                            URL fileUrl = new URL(Sniffers.this.inet12);
                            URLConnection URLConn = fileUrl.openConnection();
                            InputStream is = URLConn.getInputStream();
                            String fileName = Sniffers.this.inet12.substring(Sniffers.this.inet12.lastIndexOf("/") + 1);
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
                                        Sniffers.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.Sniffers.1.56.1.2
                                            @Override // java.lang.Runnable
                                            public void run() {
                                                Sniffers.this.dlDialog12.setTitle("Starting...");
                                            }
                                        });
                                        is.close();
                                        os.flush();
                                        os.close();
                                        Thread.sleep(200L);
                                        Sniffers.this.dlDialog12.dismiss();
                                        Intent intent = new Intent("android.intent.action.VIEW");
                                        intent.setDataAndType(Uri.fromFile(new File(abs)), "application/vnd.android.package-archive");
                                        Sniffers.this.startActivity(intent);
                                        Sniffers.this.finish();
                                        return;
                                    }
                                    os.write(buf, 0, ByteRead);
                                    ByteWritten += ByteRead;
                                    Sniffers.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.Sniffers.1.56.1.1
                                        @Override // java.lang.Runnable
                                        public void run() {
                                            Sniffers.this.dlDialog12.setMessage(ByteWritten + " Bytes");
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
