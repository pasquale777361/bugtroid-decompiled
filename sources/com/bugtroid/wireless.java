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
import android.support.v4.widget.ViewDragHelper;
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
public class wireless extends Activity {
    ProgressDialog dlDialog1;
    ProgressDialog dlDialog10;
    ProgressDialog dlDialog11;
    ProgressDialog dlDialog12;
    ProgressDialog dlDialog13;
    ProgressDialog dlDialog14;
    ProgressDialog dlDialog15;
    ProgressDialog dlDialog16;
    ProgressDialog dlDialog17;
    ProgressDialog dlDialog18;
    ProgressDialog dlDialog19;
    ProgressDialog dlDialog2;
    ProgressDialog dlDialog3;
    ProgressDialog dlDialog4;
    ProgressDialog dlDialog5;
    ProgressDialog dlDialog6;
    ProgressDialog dlDialog7;
    ProgressDialog dlDialog8;
    ProgressDialog dlDialog9;
    String path1 = Environment.getExternalStorageDirectory() + "/";
    String inet1 = "http://www.bugtraq-team.com:6013/android/tools/802.11/com.decibelio.claveswifi-1.apk";
    String cachedir1 = "";
    String filename1 = "com.decibelio.claveswifi-1.apk";
    String path2 = Environment.getExternalStorageDirectory() + "/";
    String inet2 = "http://www.bugtraq-team.com:6013/android/tools/802.11/com.farproc.wifi.analyzer-2.apk";
    String cachedir2 = "";
    String filename2 = "com.farproc.wifi.analyzer-2.apk";
    String path3 = Environment.getExternalStorageDirectory() + "/";
    String inet3 = "http://www.bugtraq-team.com:6013/android/tools/802.11/com.flu.LiberadAWifi-1.apk";
    String cachedir3 = "";
    String filename3 = "com.flu.LiberadAWifi-1.apk";
    String path4 = Environment.getExternalStorageDirectory() + "/";
    String inet4 = "http://www.bugtraq-team.com:6013/android/tools/802.11/com.iktwo.mac2wepkey-1.apk";
    String cachedir4 = "";
    String filename4 = "com.iktwo.mac2wepkey-1.apk";
    String path5 = Environment.getExternalStorageDirectory() + "/";
    String inet5 = "http://www.bugtraq-team.com:6013/android/tools/802.11/com.rubengm.wifileaks-1.apk";
    String cachedir5 = "";
    String filename5 = "com.rubengm.wifileaks-1.apk";
    String path6 = Environment.getExternalStorageDirectory() + "/";
    String inet6 = "http://www.bugtraq-team.com:6013/android/tools/802.11/cz.auradesign.wibr-1.apk";
    String cachedir6 = "";
    String filename6 = "cz.auradesign.wibr-1.apk";
    String path7 = Environment.getExternalStorageDirectory() + "/";
    String inet7 = "http://www.bugtraq-team.com:6013/android/tools/802.11/es.glasspixel.wlanaudit-2.apk";
    String cachedir7 = "";
    String filename7 = "es.glasspixel.wlanaudit-2.apk";
    String path8 = Environment.getExternalStorageDirectory() + "/";
    String inet8 = "http://www.bugtraq-team.com:6013/android/tools/802.11/es.pulimento.wifi-2.apk";
    String cachedir8 = "";
    String filename8 = "es.pulimento.wifi-2.apk";
    String path9 = Environment.getExternalStorageDirectory() + "/";
    String inet9 = "http://www.bugtraq-team.com:6013/android/tools/802.11/es.sietebit.wifipass-2.apk";
    String cachedir9 = "";
    String filename9 = "es.sietebit.wifipass-2.apk";
    String path10 = Environment.getExternalStorageDirectory() + "/";
    String inet10 = "http://www.bugtraq-team.com:6013/android/tools/802.11/mx.websec.mac2wepkey.hhg5xx-1.apk";
    String cachedir10 = "";
    String filename10 = "mx.websec.mac2wepkey.hhg5xx-1.apk";
    String path11 = Environment.getExternalStorageDirectory() + "/";
    String inet11 = "http://www.bugtraq-team.com:6013/android/tools/802.11/org.exobel.routerkeygen-1.apk";
    String cachedir11 = "";
    String filename11 = "org.exobel.routerkeygen-1.apk";
    String path12 = Environment.getExternalStorageDirectory() + "/";
    String inet12 = "http://www.bugtraq-team.com:6013/android/tools/802.11/tester.wpa-1.apk";
    String cachedir12 = "";
    String filename12 = "tester.wpa-1.apk";
    String path13 = Environment.getExternalStorageDirectory() + "/";
    String inet13 = "http://www.bugtraq-team.com:6013/android/tools/802.11/com.staircase3.opensignal-1.apk";
    String cachedir13 = "";
    String filename13 = "com.staircase3.opensignal-1.apk";
    String path14 = Environment.getExternalStorageDirectory() + "/";
    String inet14 = "http://www.bugtraq-team.com:6013/android/tools/802.11/org.underdev.penetratepro-1.apk";
    String cachedir14 = "";
    String filename14 = "org.underdev.penetratepro-1.apk";
    String path15 = Environment.getExternalStorageDirectory() + "/";
    String inet15 = "http://www.bugtraq-team.com:6013/android/tools/802.11/net.maxters.droid.airmon-1.apk";
    String cachedir15 = "";
    String filename15 = "net.maxters.droid.airmon-1.apk";
    String path16 = Environment.getExternalStorageDirectory() + "/";
    String inet16 = "http://www.bugtraq-team.com:6013/android/tools/802.11/com.Buckynet.Jazzta.JazztelDecrypter-1.apk";
    String cachedir16 = "";
    String filename16 = "com.Buckynet.Jazzta.JazztelDecrypter-1.apk";
    String path17 = Environment.getExternalStorageDirectory() + "/";
    String inet17 = "http://www.bugtraq-team.com:6013/android/tools/802.11/com.Buckynet.Wifi.Scanner.Wireless.WPSPIN-1.apk";
    String cachedir17 = "";
    String filename17 = "com.Buckynet.Wifi.Scanner.Wireless.WPSPIN-1.apk";
    String path18 = Environment.getExternalStorageDirectory() + "/";
    String inet18 = "http://www.bugtraq-team.com:6013/android/tools/802.11/me.paranoid.wifikill-1.apk";
    String cachedir18 = "";
    String filename18 = "me.paranoid.wifikill-1.apk";
    String path19 = Environment.getExternalStorageDirectory() + "/";
    String inet19 = "http://www.bugtraq-team.com:6013/android/tools/802.11/girsas.wifiradar-1.apk";
    String cachedir19 = "";
    String filename19 = "girsas.wifiradar-1.apk";
    String[] countries = {"Claves wifi", "Wifi Analyzer", "Liberar a Wifi", "Mac2wepkey", "Wifileaks", "WIBR", "Wlanaudit", "Pulwifi", "Wifipass", "Mac2wepkey hhg5xx", "Router Keygen", "Tester WPA", "Opensignal", "Penetrate", "Airmon", "Jazztel Decrypter", "WPSPIN", "WifiKill", "Wifi Radar"};
    int[] flags = {R.drawable.claveswifi, R.drawable.wifianalizer, R.drawable.liberadawifi, R.drawable.mac2wepp, R.drawable.wifileaks, R.drawable.wibr, R.drawable.wlanaudit, R.drawable.pulimentowifi, R.drawable.sietebitwifipass, R.drawable.macwepkey, R.drawable.exobelrouterkeygen, R.drawable.testerwpa, R.drawable.opensignal, R.drawable.penetrate, R.drawable.airmon, R.drawable.jazztel, R.drawable.wpspin, R.drawable.wifikill, R.drawable.wifiradar};
    String[] estado = {"", "", "", "", "", "", "", "", "", "", "", "", "", "", "", "", "", "", ""};

    @Override // android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.anonimato);
        String[] tools = {"com.decibelio.claveswifi", "com.farproc.wifi.analyzer", "com.flu.LiberadAWifi", "com.iktwo.mac2wepkey", "com.rubengm.wifileaks", "cz.auradesign.wibr", "es.glasspixel.wlanaudit", "es.pulimento.wifi", "es.sietebit.wifipass", "mx.websec.mac2wepkey.hhg5xx", "org.exobel.routerkeygen", "tester.wpa", "com.staircase3.opensignal", "org.underdev.penetratepro", "net.maxters.droid.airmon", "com.Buckynet.Jazzta.JazztelDecrypter", "com.Buckynet.Wifi.Scanner.Wireless.WPSPIN", "me.paranoid.wifikill", "girsas.wifiradar"};
        for (int num = 0; num < tools.length; num++) {
            boolean installed = appInstalledOrNot(tools[num]);
            if (installed) {
                this.estado[num] = "Status: Installed";
            } else {
                this.estado[num] = "Status: Not installed";
            }
        }
        List<HashMap<String, String>> aList = new ArrayList<>();
        for (int i = 0; i < 19; i++) {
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

    /* renamed from: com.bugtroid.wireless$1  reason: invalid class name */
    /* loaded from: classes.dex */
    class AnonymousClass1 implements AdapterView.OnItemClickListener {
        AnonymousClass1() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> parent, View container, int position, long id) {
            switch (position) {
                case 0:
                    if (wireless.this.estado[0].equals("Status: Not installed")) {
                        AlertDialog.Builder alertDialog1 = new AlertDialog.Builder(wireless.this);
                        alertDialog1.setTitle("Claves wifi Actions...");
                        alertDialog1.setMessage("What do you want?");
                        alertDialog1.setIcon(R.drawable.claveswifi);
                        alertDialog1.setNeutralButton("Install", new DialogInterface$OnClickListenerC03051());
                        alertDialog1.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.wireless.1.2
                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(DialogInterface dialog, int which) {
                                wireless.this.startActivity(new Intent("android.intent.action.INFO_CLAVESWIFI"));
                            }
                        });
                        alertDialog1.show();
                        return;
                    }
                    AlertDialog.Builder alertDialog12 = new AlertDialog.Builder(wireless.this);
                    alertDialog12.setTitle("Claves wifi Actions...");
                    alertDialog12.setMessage("What do you want?");
                    alertDialog12.setIcon(R.drawable.claveswifi);
                    alertDialog12.setNeutralButton("Uninstall", new DialogInterface.OnClickListener() { // from class: com.bugtroid.wireless.1.3
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Uri packageURI = Uri.parse("package:com.decibelio.claveswifi");
                            Intent uninstallIntent = new Intent("android.intent.action.DELETE", packageURI);
                            wireless.this.startActivity(uninstallIntent);
                        }
                    });
                    alertDialog12.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.wireless.1.4
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            wireless.this.startActivity(new Intent("android.intent.action.INFO_CLAVESWIFI"));
                        }
                    });
                    alertDialog12.setNegativeButton("Launch", new DialogInterface.OnClickListener() { // from class: com.bugtroid.wireless.1.5
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Intent LaunchIntent = wireless.this.getPackageManager().getLaunchIntentForPackage("com.decibelio.claveswifi");
                            wireless.this.startActivity(LaunchIntent);
                        }
                    });
                    alertDialog12.show();
                    return;
                case 1:
                    if (wireless.this.estado[1].equals("Status: Not installed")) {
                        AlertDialog.Builder alertDialog2 = new AlertDialog.Builder(wireless.this);
                        alertDialog2.setTitle(" Wifi Analyzer Actions...");
                        alertDialog2.setMessage("What do you want?");
                        alertDialog2.setIcon(R.drawable.wifianalizer);
                        alertDialog2.setNeutralButton("Install", new AnonymousClass6());
                        alertDialog2.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.wireless.1.7
                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(DialogInterface dialog, int which) {
                                wireless.this.startActivity(new Intent("android.intent.action.INFO_WIFIANALIZER"));
                            }
                        });
                        alertDialog2.show();
                        return;
                    }
                    AlertDialog.Builder alertDialog22 = new AlertDialog.Builder(wireless.this);
                    alertDialog22.setTitle(" Wifi Analyzer Actions...");
                    alertDialog22.setMessage("What do you want?");
                    alertDialog22.setIcon(R.drawable.wifianalizer);
                    alertDialog22.setNeutralButton("Uninstall", new DialogInterface.OnClickListener() { // from class: com.bugtroid.wireless.1.8
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Uri packageURI = Uri.parse("package:com.farproc.wifi.analyzer");
                            Intent uninstallIntent = new Intent("android.intent.action.DELETE", packageURI);
                            wireless.this.startActivity(uninstallIntent);
                        }
                    });
                    alertDialog22.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.wireless.1.9
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            wireless.this.startActivity(new Intent("android.intent.action.INFO_WIFIANALIZER"));
                        }
                    });
                    alertDialog22.setNegativeButton("Launch", new DialogInterface.OnClickListener() { // from class: com.bugtroid.wireless.1.10
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Intent LaunchIntent = wireless.this.getPackageManager().getLaunchIntentForPackage("com.farproc.wifi.analyzer");
                            wireless.this.startActivity(LaunchIntent);
                        }
                    });
                    alertDialog22.show();
                    return;
                case 2:
                    if (wireless.this.estado[2].equals("Status: Not installed")) {
                        AlertDialog.Builder alertDialog3 = new AlertDialog.Builder(wireless.this);
                        alertDialog3.setTitle("Liberad a Wifi Actions...");
                        alertDialog3.setMessage("What do you want?");
                        alertDialog3.setIcon(R.drawable.liberadawifi);
                        alertDialog3.setNeutralButton("Install", new AnonymousClass11());
                        alertDialog3.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.wireless.1.12
                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(DialogInterface dialog, int which) {
                                wireless.this.startActivity(new Intent("android.intent.action.INFO_LIBERARAWIFI"));
                            }
                        });
                        alertDialog3.show();
                        return;
                    }
                    AlertDialog.Builder alertDialog32 = new AlertDialog.Builder(wireless.this);
                    alertDialog32.setTitle("Liberad a Wifi Actions...");
                    alertDialog32.setMessage("What do you want?");
                    alertDialog32.setIcon(R.drawable.liberadawifi);
                    alertDialog32.setNeutralButton("Uninstall", new DialogInterface.OnClickListener() { // from class: com.bugtroid.wireless.1.13
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Uri packageURI = Uri.parse("package:com.flu.LiberadAWifi");
                            Intent uninstallIntent = new Intent("android.intent.action.DELETE", packageURI);
                            wireless.this.startActivity(uninstallIntent);
                        }
                    });
                    alertDialog32.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.wireless.1.14
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            wireless.this.startActivity(new Intent("android.intent.action.INFO_LIBERARAWIFI"));
                        }
                    });
                    alertDialog32.setNegativeButton("Launch", new DialogInterface.OnClickListener() { // from class: com.bugtroid.wireless.1.15
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Intent LaunchIntent = wireless.this.getPackageManager().getLaunchIntentForPackage("com.flu.LiberadAWifi");
                            wireless.this.startActivity(LaunchIntent);
                        }
                    });
                    alertDialog32.show();
                    return;
                case 3:
                    if (wireless.this.estado[3].equals("Status: Not installed")) {
                        AlertDialog.Builder alertDialog4 = new AlertDialog.Builder(wireless.this);
                        alertDialog4.setTitle("Mac2wepkey Actions...");
                        alertDialog4.setMessage("What do you want?");
                        alertDialog4.setIcon(R.drawable.mac2wepp);
                        alertDialog4.setNeutralButton("Install", new AnonymousClass16());
                        alertDialog4.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.wireless.1.17
                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(DialogInterface dialog, int which) {
                                wireless.this.startActivity(new Intent("android.intent.action.INFO_MAC2WEPKEY"));
                            }
                        });
                        alertDialog4.show();
                        return;
                    }
                    AlertDialog.Builder alertDialog42 = new AlertDialog.Builder(wireless.this);
                    alertDialog42.setTitle("Mac2wepkey Actions...");
                    alertDialog42.setMessage("What do you want?");
                    alertDialog42.setIcon(R.drawable.mac2wepp);
                    alertDialog42.setNeutralButton("Uninstall", new DialogInterface.OnClickListener() { // from class: com.bugtroid.wireless.1.18
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Uri packageURI = Uri.parse("package:com.iktwo.mac2wepkey");
                            Intent uninstallIntent = new Intent("android.intent.action.DELETE", packageURI);
                            wireless.this.startActivity(uninstallIntent);
                        }
                    });
                    alertDialog42.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.wireless.1.19
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            wireless.this.startActivity(new Intent("android.intent.action.INFO_MAC2WEPKEY"));
                        }
                    });
                    alertDialog42.setNegativeButton("Launch", new DialogInterface.OnClickListener() { // from class: com.bugtroid.wireless.1.20
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Intent LaunchIntent = wireless.this.getPackageManager().getLaunchIntentForPackage("com.iktwo.mac2wepkey");
                            wireless.this.startActivity(LaunchIntent);
                        }
                    });
                    alertDialog42.show();
                    return;
                case 4:
                    if (wireless.this.estado[4].equals("Status: Not installed")) {
                        AlertDialog.Builder alertDialog5 = new AlertDialog.Builder(wireless.this);
                        alertDialog5.setTitle("Wifileaks Actions...");
                        alertDialog5.setMessage("What do you want?");
                        alertDialog5.setIcon(R.drawable.wifileaks);
                        alertDialog5.setNeutralButton("Install", new AnonymousClass21());
                        alertDialog5.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.wireless.1.22
                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(DialogInterface dialog, int which) {
                                wireless.this.startActivity(new Intent("android.intent.action.INFO_WIFILEAKS"));
                            }
                        });
                        alertDialog5.show();
                        return;
                    }
                    AlertDialog.Builder alertDialog52 = new AlertDialog.Builder(wireless.this);
                    alertDialog52.setTitle("Wifileaks Actions...");
                    alertDialog52.setMessage("What do you want?");
                    alertDialog52.setIcon(R.drawable.wifileaks);
                    alertDialog52.setNeutralButton("Uninstall", new DialogInterface.OnClickListener() { // from class: com.bugtroid.wireless.1.23
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Uri packageURI = Uri.parse("package:com.rubengm.wifileaks");
                            Intent uninstallIntent = new Intent("android.intent.action.DELETE", packageURI);
                            wireless.this.startActivity(uninstallIntent);
                        }
                    });
                    alertDialog52.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.wireless.1.24
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            wireless.this.startActivity(new Intent("android.intent.action.INFO_WIFILEAKS"));
                        }
                    });
                    alertDialog52.setNegativeButton("Launch", new DialogInterface.OnClickListener() { // from class: com.bugtroid.wireless.1.25
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Intent LaunchIntent = wireless.this.getPackageManager().getLaunchIntentForPackage("com.rubengm.wifileaks");
                            wireless.this.startActivity(LaunchIntent);
                        }
                    });
                    alertDialog52.show();
                    return;
                case 5:
                    if (wireless.this.estado[5].equals("Status: Not installed")) {
                        AlertDialog.Builder alertDialog6 = new AlertDialog.Builder(wireless.this);
                        alertDialog6.setTitle("WIBR Actions...");
                        alertDialog6.setMessage("What do you want?");
                        alertDialog6.setIcon(R.drawable.wibr);
                        alertDialog6.setNeutralButton("Install", new AnonymousClass26());
                        alertDialog6.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.wireless.1.27
                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(DialogInterface dialog, int which) {
                                wireless.this.startActivity(new Intent("android.intent.action.INFO_WIBR"));
                            }
                        });
                        alertDialog6.show();
                        return;
                    }
                    AlertDialog.Builder alertDialog62 = new AlertDialog.Builder(wireless.this);
                    alertDialog62.setTitle("WIBR Actions...");
                    alertDialog62.setMessage("What do you want?");
                    alertDialog62.setIcon(R.drawable.wibr);
                    alertDialog62.setNeutralButton("Uninstall", new DialogInterface.OnClickListener() { // from class: com.bugtroid.wireless.1.28
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Uri packageURI = Uri.parse("package:cz.auradesign.wibr");
                            Intent uninstallIntent = new Intent("android.intent.action.DELETE", packageURI);
                            wireless.this.startActivity(uninstallIntent);
                        }
                    });
                    alertDialog62.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.wireless.1.29
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            wireless.this.startActivity(new Intent("android.intent.action.INFO_WIBR"));
                        }
                    });
                    alertDialog62.setNegativeButton("Launch", new DialogInterface.OnClickListener() { // from class: com.bugtroid.wireless.1.30
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Intent LaunchIntent = wireless.this.getPackageManager().getLaunchIntentForPackage("cz.auradesign.wibr");
                            wireless.this.startActivity(LaunchIntent);
                        }
                    });
                    alertDialog62.show();
                    return;
                case 6:
                    if (wireless.this.estado[6].equals("Status: Not installed")) {
                        AlertDialog.Builder alertDialog7 = new AlertDialog.Builder(wireless.this);
                        alertDialog7.setTitle("Wlanaudit Actions...");
                        alertDialog7.setMessage("What do you want?");
                        alertDialog7.setIcon(R.drawable.wlanaudit);
                        alertDialog7.setNeutralButton("Install", new AnonymousClass31());
                        alertDialog7.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.wireless.1.32
                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(DialogInterface dialog, int which) {
                                wireless.this.startActivity(new Intent("android.intent.action.INFO_WLANAUDIT"));
                            }
                        });
                        alertDialog7.show();
                        return;
                    }
                    AlertDialog.Builder alertDialog72 = new AlertDialog.Builder(wireless.this);
                    alertDialog72.setTitle("Wlanaudit Actions...");
                    alertDialog72.setMessage("What do you want?");
                    alertDialog72.setIcon(R.drawable.wlanaudit);
                    alertDialog72.setNeutralButton("Uninstall", new DialogInterface.OnClickListener() { // from class: com.bugtroid.wireless.1.33
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Uri packageURI = Uri.parse("package:es.glasspixel.wlanaudit");
                            Intent uninstallIntent = new Intent("android.intent.action.DELETE", packageURI);
                            wireless.this.startActivity(uninstallIntent);
                        }
                    });
                    alertDialog72.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.wireless.1.34
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            wireless.this.startActivity(new Intent("android.intent.action.INFO_WLANAUDIT"));
                        }
                    });
                    alertDialog72.setNegativeButton("Launch", new DialogInterface.OnClickListener() { // from class: com.bugtroid.wireless.1.35
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Intent LaunchIntent = wireless.this.getPackageManager().getLaunchIntentForPackage("es.glasspixel.wlanaudit");
                            wireless.this.startActivity(LaunchIntent);
                        }
                    });
                    alertDialog72.show();
                    return;
                case MotionEventCompat.ACTION_HOVER_MOVE /* 7 */:
                    if (wireless.this.estado[7].equals("Status: Not installed")) {
                        AlertDialog.Builder alertDialog8 = new AlertDialog.Builder(wireless.this);
                        alertDialog8.setTitle("Pulwifi Actions...");
                        alertDialog8.setMessage("What do you want?");
                        alertDialog8.setIcon(R.drawable.pulimentowifi);
                        alertDialog8.setNeutralButton("Install", new AnonymousClass36());
                        alertDialog8.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.wireless.1.37
                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(DialogInterface dialog, int which) {
                                wireless.this.startActivity(new Intent("android.intent.action.INFO_PULWIFI"));
                            }
                        });
                        alertDialog8.show();
                        return;
                    }
                    AlertDialog.Builder alertDialog82 = new AlertDialog.Builder(wireless.this);
                    alertDialog82.setTitle("Pulwifi Actions...");
                    alertDialog82.setMessage("What do you want?");
                    alertDialog82.setIcon(R.drawable.pulimentowifi);
                    alertDialog82.setNeutralButton("Uninstall", new DialogInterface.OnClickListener() { // from class: com.bugtroid.wireless.1.38
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Uri packageURI = Uri.parse("package:es.pulimento.wifi");
                            Intent uninstallIntent = new Intent("android.intent.action.DELETE", packageURI);
                            wireless.this.startActivity(uninstallIntent);
                        }
                    });
                    alertDialog82.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.wireless.1.39
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            wireless.this.startActivity(new Intent("android.intent.action.INFO_PULWIFI"));
                        }
                    });
                    alertDialog82.setNegativeButton("Launch", new DialogInterface.OnClickListener() { // from class: com.bugtroid.wireless.1.40
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Intent LaunchIntent = wireless.this.getPackageManager().getLaunchIntentForPackage("es.pulimento.wifi");
                            wireless.this.startActivity(LaunchIntent);
                        }
                    });
                    alertDialog82.show();
                    return;
                case 8:
                    if (wireless.this.estado[8].equals("Status: Not installed")) {
                        AlertDialog.Builder alertDialog9 = new AlertDialog.Builder(wireless.this);
                        alertDialog9.setTitle("Wifipass Actions...");
                        alertDialog9.setMessage("What do you want?");
                        alertDialog9.setIcon(R.drawable.sietebitwifipass);
                        alertDialog9.setNeutralButton("Install", new AnonymousClass41());
                        alertDialog9.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.wireless.1.42
                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(DialogInterface dialog, int which) {
                                wireless.this.startActivity(new Intent("android.intent.action.INFO_WIFIPASS"));
                            }
                        });
                        alertDialog9.show();
                        return;
                    }
                    AlertDialog.Builder alertDialog92 = new AlertDialog.Builder(wireless.this);
                    alertDialog92.setTitle("Wifipass Actions...");
                    alertDialog92.setMessage("What do you want?");
                    alertDialog92.setIcon(R.drawable.sietebitwifipass);
                    alertDialog92.setNeutralButton("Uninstall", new DialogInterface.OnClickListener() { // from class: com.bugtroid.wireless.1.43
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Uri packageURI = Uri.parse("package:es.sietebit.wifipass");
                            Intent uninstallIntent = new Intent("android.intent.action.DELETE", packageURI);
                            wireless.this.startActivity(uninstallIntent);
                        }
                    });
                    alertDialog92.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.wireless.1.44
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            wireless.this.startActivity(new Intent("android.intent.action.INFO_WIFIPASS"));
                        }
                    });
                    alertDialog92.setNegativeButton("Launch", new DialogInterface.OnClickListener() { // from class: com.bugtroid.wireless.1.45
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Intent LaunchIntent = wireless.this.getPackageManager().getLaunchIntentForPackage("es.sietebit.wifipass");
                            wireless.this.startActivity(LaunchIntent);
                        }
                    });
                    alertDialog92.show();
                    return;
                case MotionEventCompat.ACTION_HOVER_ENTER /* 9 */:
                    if (wireless.this.estado[9].equals("Status: Not installed")) {
                        AlertDialog.Builder alertDialog10 = new AlertDialog.Builder(wireless.this);
                        alertDialog10.setTitle("Mac2wepkey hhg5xx Actions...");
                        alertDialog10.setMessage("What do you want?");
                        alertDialog10.setIcon(R.drawable.macwepkey);
                        alertDialog10.setNeutralButton("Install", new AnonymousClass46());
                        alertDialog10.setPositiveButton("information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.wireless.1.47
                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(DialogInterface dialog, int which) {
                                wireless.this.startActivity(new Intent("android.intent.action.INFO_MAC2WEPKEY2"));
                            }
                        });
                        alertDialog10.show();
                        return;
                    }
                    AlertDialog.Builder alertDialog102 = new AlertDialog.Builder(wireless.this);
                    alertDialog102.setTitle("Mac2wepkey hhg5xx Actions...");
                    alertDialog102.setMessage("What do you want?");
                    alertDialog102.setIcon(R.drawable.macwepkey);
                    alertDialog102.setNeutralButton("Uninstall", new DialogInterface.OnClickListener() { // from class: com.bugtroid.wireless.1.48
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Uri packageURI = Uri.parse("package:mx.websec.mac2wepkey.hhg5xx");
                            Intent uninstallIntent = new Intent("android.intent.action.DELETE", packageURI);
                            wireless.this.startActivity(uninstallIntent);
                        }
                    });
                    alertDialog102.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.wireless.1.49
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            wireless.this.startActivity(new Intent("android.intent.action.INFO_MAC2WEPKEY2"));
                        }
                    });
                    alertDialog102.setNegativeButton("Launch", new DialogInterface.OnClickListener() { // from class: com.bugtroid.wireless.1.50
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Intent LaunchIntent = wireless.this.getPackageManager().getLaunchIntentForPackage("mx.websec.mac2wepkey.hhg5xx");
                            wireless.this.startActivity(LaunchIntent);
                        }
                    });
                    alertDialog102.show();
                    return;
                case MotionEventCompat.ACTION_HOVER_EXIT /* 10 */:
                    if (wireless.this.estado[10].equals("Status: Not installed")) {
                        AlertDialog.Builder alertDialog11 = new AlertDialog.Builder(wireless.this);
                        alertDialog11.setTitle("Router Keygen Actions...");
                        alertDialog11.setMessage("What do you want?");
                        alertDialog11.setIcon(R.drawable.exobelrouterkeygen);
                        alertDialog11.setNeutralButton("Install", new AnonymousClass51());
                        alertDialog11.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.wireless.1.52
                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(DialogInterface dialog, int which) {
                                wireless.this.startActivity(new Intent("android.intent.action.INFO_ROUTERKEYGEN"));
                            }
                        });
                        alertDialog11.show();
                        return;
                    }
                    AlertDialog.Builder alertDialog112 = new AlertDialog.Builder(wireless.this);
                    alertDialog112.setTitle("Router Keygen Actions...");
                    alertDialog112.setMessage("What do you want?");
                    alertDialog112.setIcon(R.drawable.exobelrouterkeygen);
                    alertDialog112.setNeutralButton("Uninstall", new DialogInterface.OnClickListener() { // from class: com.bugtroid.wireless.1.53
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Uri packageURI = Uri.parse("package:org.exobel.routerkeygen");
                            Intent uninstallIntent = new Intent("android.intent.action.DELETE", packageURI);
                            wireless.this.startActivity(uninstallIntent);
                        }
                    });
                    alertDialog112.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.wireless.1.54
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            wireless.this.startActivity(new Intent("android.intent.action.INFO_ROUTERKEYGEN"));
                        }
                    });
                    alertDialog112.setNegativeButton("Launch", new DialogInterface.OnClickListener() { // from class: com.bugtroid.wireless.1.55
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Intent LaunchIntent = wireless.this.getPackageManager().getLaunchIntentForPackage("org.exobel.routerkeygen");
                            wireless.this.startActivity(LaunchIntent);
                        }
                    });
                    alertDialog112.show();
                    return;
                case 11:
                    if (wireless.this.estado[11].equals("Status: Not installed")) {
                        AlertDialog.Builder alertDialog122 = new AlertDialog.Builder(wireless.this);
                        alertDialog122.setTitle("Tester WPA Actions...");
                        alertDialog122.setMessage("What do you want?");
                        alertDialog122.setIcon(R.drawable.testerwpa);
                        alertDialog122.setNeutralButton("Install", new AnonymousClass56());
                        alertDialog122.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.wireless.1.57
                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(DialogInterface dialog, int which) {
                                wireless.this.startActivity(new Intent("android.intent.action.INFO_TESTERWPA"));
                            }
                        });
                        alertDialog122.show();
                        return;
                    }
                    AlertDialog.Builder alertDialog123 = new AlertDialog.Builder(wireless.this);
                    alertDialog123.setTitle("Tester WPA Actions...");
                    alertDialog123.setMessage("What do you want?");
                    alertDialog123.setIcon(R.drawable.testerwpa);
                    alertDialog123.setNeutralButton("Uninstall", new DialogInterface.OnClickListener() { // from class: com.bugtroid.wireless.1.58
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Uri packageURI = Uri.parse("package:tester.wpa");
                            Intent uninstallIntent = new Intent("android.intent.action.DELETE", packageURI);
                            wireless.this.startActivity(uninstallIntent);
                        }
                    });
                    alertDialog123.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.wireless.1.59
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            wireless.this.startActivity(new Intent("android.intent.action.INFO_TESTERWPA"));
                        }
                    });
                    alertDialog123.setNegativeButton("Launch", new DialogInterface.OnClickListener() { // from class: com.bugtroid.wireless.1.60
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Intent LaunchIntent = wireless.this.getPackageManager().getLaunchIntentForPackage("tester.wpa");
                            wireless.this.startActivity(LaunchIntent);
                        }
                    });
                    alertDialog123.show();
                    return;
                case 12:
                    if (wireless.this.estado[12].equals("Status: Not installed")) {
                        AlertDialog.Builder alertDialog13 = new AlertDialog.Builder(wireless.this);
                        alertDialog13.setTitle("Opensignal Actions...");
                        alertDialog13.setMessage("What do you want?");
                        alertDialog13.setIcon(R.drawable.opensignal);
                        alertDialog13.setNeutralButton("Install", new AnonymousClass61());
                        alertDialog13.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.wireless.1.62
                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(DialogInterface dialog, int which) {
                                wireless.this.startActivity(new Intent("android.intent.action.INFO_OPENSIGNAL"));
                            }
                        });
                        alertDialog13.show();
                        return;
                    }
                    AlertDialog.Builder alertDialog132 = new AlertDialog.Builder(wireless.this);
                    alertDialog132.setTitle("Opensignal Actions...");
                    alertDialog132.setMessage("What do you want?");
                    alertDialog132.setIcon(R.drawable.opensignal);
                    alertDialog132.setNeutralButton("Uninstall", new DialogInterface.OnClickListener() { // from class: com.bugtroid.wireless.1.63
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Uri packageURI = Uri.parse("package:com.staircase3.opensignal");
                            Intent uninstallIntent = new Intent("android.intent.action.DELETE", packageURI);
                            wireless.this.startActivity(uninstallIntent);
                        }
                    });
                    alertDialog132.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.wireless.1.64
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            wireless.this.startActivity(new Intent("android.intent.action.INFO_OPENSIGNAL"));
                        }
                    });
                    alertDialog132.setNegativeButton("Launch", new DialogInterface.OnClickListener() { // from class: com.bugtroid.wireless.1.65
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Intent LaunchIntent = wireless.this.getPackageManager().getLaunchIntentForPackage("com.staircase3.opensignal");
                            wireless.this.startActivity(LaunchIntent);
                        }
                    });
                    alertDialog132.show();
                    return;
                case 13:
                    if (wireless.this.estado[13].equals("Status: Not installed")) {
                        AlertDialog.Builder alertDialog14 = new AlertDialog.Builder(wireless.this);
                        alertDialog14.setTitle("Penetrate Actions...");
                        alertDialog14.setMessage("What do you want?");
                        alertDialog14.setIcon(R.drawable.penetrate);
                        alertDialog14.setNeutralButton("Install", new AnonymousClass66());
                        alertDialog14.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.wireless.1.67
                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(DialogInterface dialog, int which) {
                                wireless.this.startActivity(new Intent("android.intent.action.INFO_PENETRATE"));
                            }
                        });
                        alertDialog14.show();
                        return;
                    }
                    AlertDialog.Builder alertDialog142 = new AlertDialog.Builder(wireless.this);
                    alertDialog142.setTitle("Penetrate Actions...");
                    alertDialog142.setMessage("What do you want?");
                    alertDialog142.setIcon(R.drawable.penetrate);
                    alertDialog142.setNeutralButton("Uninstall", new DialogInterface.OnClickListener() { // from class: com.bugtroid.wireless.1.68
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Uri packageURI = Uri.parse("package:org.underdev.penetratepro");
                            Intent uninstallIntent = new Intent("android.intent.action.DELETE", packageURI);
                            wireless.this.startActivity(uninstallIntent);
                        }
                    });
                    alertDialog142.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.wireless.1.69
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            wireless.this.startActivity(new Intent("android.intent.action.INFO_PENETRATE"));
                        }
                    });
                    alertDialog142.setNegativeButton("Launch", new DialogInterface.OnClickListener() { // from class: com.bugtroid.wireless.1.70
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Intent LaunchIntent = wireless.this.getPackageManager().getLaunchIntentForPackage("org.underdev.penetratepro");
                            wireless.this.startActivity(LaunchIntent);
                        }
                    });
                    alertDialog142.show();
                    return;
                case 14:
                    if (wireless.this.estado[14].equals("Status: Not installed")) {
                        AlertDialog.Builder alertDialog15 = new AlertDialog.Builder(wireless.this);
                        alertDialog15.setTitle("Airmon Actions...");
                        alertDialog15.setMessage("What do you want?");
                        alertDialog15.setIcon(R.drawable.airmon);
                        alertDialog15.setNeutralButton("Install", new AnonymousClass71());
                        alertDialog15.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.wireless.1.72
                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(DialogInterface dialog, int which) {
                                wireless.this.startActivity(new Intent("android.intent.action.INFO_AIRMON"));
                            }
                        });
                        alertDialog15.show();
                        return;
                    }
                    AlertDialog.Builder alertDialog152 = new AlertDialog.Builder(wireless.this);
                    alertDialog152.setTitle("Airmon Actions...");
                    alertDialog152.setMessage("What do you want?");
                    alertDialog152.setIcon(R.drawable.airmon);
                    alertDialog152.setNeutralButton("Uninstall", new DialogInterface.OnClickListener() { // from class: com.bugtroid.wireless.1.73
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Uri packageURI = Uri.parse("package:net.maxters.droid.airmon");
                            Intent uninstallIntent = new Intent("android.intent.action.DELETE", packageURI);
                            wireless.this.startActivity(uninstallIntent);
                        }
                    });
                    alertDialog152.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.wireless.1.74
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            wireless.this.startActivity(new Intent("android.intent.action.INFO_AIRMON"));
                        }
                    });
                    alertDialog152.setNegativeButton("Launch", new DialogInterface.OnClickListener() { // from class: com.bugtroid.wireless.1.75
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Intent LaunchIntent = wireless.this.getPackageManager().getLaunchIntentForPackage("net.maxters.droid.airmon");
                            wireless.this.startActivity(LaunchIntent);
                        }
                    });
                    alertDialog152.show();
                    return;
                case ViewDragHelper.EDGE_ALL /* 15 */:
                    if (wireless.this.estado[15].equals("Status: Not installed")) {
                        AlertDialog.Builder alertDialog16 = new AlertDialog.Builder(wireless.this);
                        alertDialog16.setTitle("Jazztel Decrypter Actions...");
                        alertDialog16.setMessage("What do you want?");
                        alertDialog16.setIcon(R.drawable.jazztel);
                        alertDialog16.setNeutralButton("Install", new AnonymousClass76());
                        alertDialog16.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.wireless.1.77
                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(DialogInterface dialog, int which) {
                                wireless.this.startActivity(new Intent("android.intent.action.INFO_JAZZTEL"));
                            }
                        });
                        alertDialog16.show();
                        return;
                    }
                    AlertDialog.Builder alertDialog162 = new AlertDialog.Builder(wireless.this);
                    alertDialog162.setTitle("Jazztel Decrypter Actions...");
                    alertDialog162.setMessage("What do you want?");
                    alertDialog162.setIcon(R.drawable.jazztel);
                    alertDialog162.setNeutralButton("Uninstall", new DialogInterface.OnClickListener() { // from class: com.bugtroid.wireless.1.78
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Uri packageURI = Uri.parse("package:com.Buckynet.Jazzta.JazztelDecrypter");
                            Intent uninstallIntent = new Intent("android.intent.action.DELETE", packageURI);
                            wireless.this.startActivity(uninstallIntent);
                        }
                    });
                    alertDialog162.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.wireless.1.79
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            wireless.this.startActivity(new Intent("android.intent.action.INFO_JAZZTEL"));
                        }
                    });
                    alertDialog162.setNegativeButton("Launch", new DialogInterface.OnClickListener() { // from class: com.bugtroid.wireless.1.80
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Intent LaunchIntent = wireless.this.getPackageManager().getLaunchIntentForPackage("net.maxters.droid.airmon");
                            wireless.this.startActivity(LaunchIntent);
                        }
                    });
                    alertDialog162.show();
                    return;
                case 16:
                    if (wireless.this.estado[16].equals("Status: Not installed")) {
                        AlertDialog.Builder alertDialog17 = new AlertDialog.Builder(wireless.this);
                        alertDialog17.setTitle("WPSPIN Actions...");
                        alertDialog17.setMessage("What do you want?");
                        alertDialog17.setIcon(R.drawable.wpspin);
                        alertDialog17.setNeutralButton("Install", new AnonymousClass81());
                        alertDialog17.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.wireless.1.82
                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(DialogInterface dialog, int which) {
                                wireless.this.startActivity(new Intent("android.intent.action.INFO_WPSPIN"));
                            }
                        });
                        alertDialog17.show();
                        return;
                    }
                    AlertDialog.Builder alertDialog172 = new AlertDialog.Builder(wireless.this);
                    alertDialog172.setTitle("WPSPIN Actions...");
                    alertDialog172.setMessage("What do you want?");
                    alertDialog172.setIcon(R.drawable.wpspin);
                    alertDialog172.setNeutralButton("Uninstall", new DialogInterface.OnClickListener() { // from class: com.bugtroid.wireless.1.83
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Uri packageURI = Uri.parse("package:com.Buckynet.Wifi.Scanner.Wireless.WPSPIN");
                            Intent uninstallIntent = new Intent("android.intent.action.DELETE", packageURI);
                            wireless.this.startActivity(uninstallIntent);
                        }
                    });
                    alertDialog172.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.wireless.1.84
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            wireless.this.startActivity(new Intent("android.intent.action.INFO_WPSPIN"));
                        }
                    });
                    alertDialog172.setNegativeButton("Launch", new DialogInterface.OnClickListener() { // from class: com.bugtroid.wireless.1.85
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Intent LaunchIntent = wireless.this.getPackageManager().getLaunchIntentForPackage("com.Buckynet.Wifi.Scanner.Wireless.WPSPIN");
                            wireless.this.startActivity(LaunchIntent);
                        }
                    });
                    alertDialog172.show();
                    return;
                case 17:
                    if (wireless.this.estado[17].equals("Status: Not installed")) {
                        AlertDialog.Builder alertDialog18 = new AlertDialog.Builder(wireless.this);
                        alertDialog18.setTitle("WifiKill Actions...");
                        alertDialog18.setMessage("What do you want?");
                        alertDialog18.setIcon(R.drawable.wifikill);
                        alertDialog18.setNeutralButton("Install", new AnonymousClass86());
                        alertDialog18.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.wireless.1.87
                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(DialogInterface dialog, int which) {
                                wireless.this.startActivity(new Intent("android.intent.action.INFO_WIFIKILL"));
                            }
                        });
                        alertDialog18.show();
                        return;
                    }
                    AlertDialog.Builder alertDialog182 = new AlertDialog.Builder(wireless.this);
                    alertDialog182.setTitle("WifiKill Actions...");
                    alertDialog182.setMessage("What do you want?");
                    alertDialog182.setIcon(R.drawable.wifikill);
                    alertDialog182.setNeutralButton("Uninstall", new DialogInterface.OnClickListener() { // from class: com.bugtroid.wireless.1.88
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Uri packageURI = Uri.parse("package:me.paranoid.wifikill");
                            Intent uninstallIntent = new Intent("android.intent.action.DELETE", packageURI);
                            wireless.this.startActivity(uninstallIntent);
                        }
                    });
                    alertDialog182.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.wireless.1.89
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            wireless.this.startActivity(new Intent("android.intent.action.INFO_WIFIKILL"));
                        }
                    });
                    alertDialog182.setNegativeButton("Launch", new DialogInterface.OnClickListener() { // from class: com.bugtroid.wireless.1.90
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Intent LaunchIntent = wireless.this.getPackageManager().getLaunchIntentForPackage("me.paranoid.wifikill");
                            wireless.this.startActivity(LaunchIntent);
                        }
                    });
                    alertDialog182.show();
                    return;
                case 18:
                    if (wireless.this.estado[18].equals("Status: Not installed")) {
                        AlertDialog.Builder alertDialog19 = new AlertDialog.Builder(wireless.this);
                        alertDialog19.setTitle("Wifi Radar Actions...");
                        alertDialog19.setMessage("What do you want?");
                        alertDialog19.setIcon(R.drawable.wifiradar);
                        alertDialog19.setNeutralButton("Install", new AnonymousClass91());
                        alertDialog19.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.wireless.1.92
                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(DialogInterface dialog, int which) {
                                wireless.this.startActivity(new Intent("android.intent.action.INFO_WIFIRADAR"));
                            }
                        });
                        alertDialog19.show();
                        return;
                    }
                    AlertDialog.Builder alertDialog192 = new AlertDialog.Builder(wireless.this);
                    alertDialog192.setTitle("Wifi Radar Actions...");
                    alertDialog192.setMessage("What do you want?");
                    alertDialog192.setIcon(R.drawable.wifiradar);
                    alertDialog192.setNeutralButton("Uninstall", new DialogInterface.OnClickListener() { // from class: com.bugtroid.wireless.1.93
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Uri packageURI = Uri.parse("package:girsas.wifiradar");
                            Intent uninstallIntent = new Intent("android.intent.action.DELETE", packageURI);
                            wireless.this.startActivity(uninstallIntent);
                        }
                    });
                    alertDialog192.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.wireless.1.94
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            wireless.this.startActivity(new Intent("android.intent.action.INFO_WIFIRADAR"));
                        }
                    });
                    alertDialog192.setNegativeButton("Launch", new DialogInterface.OnClickListener() { // from class: com.bugtroid.wireless.1.95
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Intent LaunchIntent = wireless.this.getPackageManager().getLaunchIntentForPackage("girsas.wifiradar");
                            wireless.this.startActivity(LaunchIntent);
                        }
                    });
                    alertDialog192.show();
                    return;
                default:
                    return;
            }
        }

        /* renamed from: com.bugtroid.wireless$1$1  reason: invalid class name and collision with other inner class name */
        /* loaded from: classes.dex */
        class DialogInterface$OnClickListenerC03051 implements DialogInterface.OnClickListener {
            DialogInterface$OnClickListenerC03051() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                File getcache = wireless.this.getCacheDir();
                wireless.this.cachedir1 = getcache.getAbsolutePath();
                wireless.this.dlDialog1 = new ProgressDialog(wireless.this);
                wireless.this.dlDialog1.setProgressStyle(0);
                wireless.this.dlDialog1.setTitle("Downloading Claves wifi");
                wireless.this.dlDialog1.setMessage("Connecting");
                wireless.this.dlDialog1.show();
                new Thread(new Runnable() { // from class: com.bugtroid.wireless.1.1.1
                    @Override // java.lang.Runnable
                    public void run() {
                        String filePath = wireless.this.path1;
                        final int ByteWritten = 0;
                        try {
                            URL fileUrl = new URL(wireless.this.inet1);
                            URLConnection URLConn = fileUrl.openConnection();
                            InputStream is = URLConn.getInputStream();
                            String fileName = wireless.this.inet1.substring(wireless.this.inet1.lastIndexOf("/") + 1);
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
                                        wireless.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.wireless.1.1.1.2
                                            @Override // java.lang.Runnable
                                            public void run() {
                                                wireless.this.dlDialog1.setTitle("Starting...");
                                            }
                                        });
                                        is.close();
                                        os.flush();
                                        os.close();
                                        Thread.sleep(200L);
                                        wireless.this.dlDialog1.dismiss();
                                        Intent intent = new Intent("android.intent.action.VIEW");
                                        intent.setDataAndType(Uri.fromFile(new File(abs)), "application/vnd.android.package-archive");
                                        wireless.this.startActivity(intent);
                                        wireless.this.finish();
                                        return;
                                    }
                                    os.write(buf, 0, ByteRead);
                                    ByteWritten += ByteRead;
                                    wireless.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.wireless.1.1.1.1
                                        @Override // java.lang.Runnable
                                        public void run() {
                                            wireless.this.dlDialog1.setMessage(ByteWritten + " Bytes");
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

        /* renamed from: com.bugtroid.wireless$1$6  reason: invalid class name */
        /* loaded from: classes.dex */
        class AnonymousClass6 implements DialogInterface.OnClickListener {
            AnonymousClass6() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                File getcache = wireless.this.getCacheDir();
                wireless.this.cachedir2 = getcache.getAbsolutePath();
                wireless.this.dlDialog2 = new ProgressDialog(wireless.this);
                wireless.this.dlDialog2.setProgressStyle(0);
                wireless.this.dlDialog2.setTitle("Downloading  Wifi Analyzer");
                wireless.this.dlDialog2.setMessage("Connecting");
                wireless.this.dlDialog2.show();
                new Thread(new Runnable() { // from class: com.bugtroid.wireless.1.6.1
                    @Override // java.lang.Runnable
                    public void run() {
                        String filePath = wireless.this.path2;
                        final int ByteWritten = 0;
                        try {
                            URL fileUrl = new URL(wireless.this.inet2);
                            URLConnection URLConn = fileUrl.openConnection();
                            InputStream is = URLConn.getInputStream();
                            String fileName = wireless.this.inet2.substring(wireless.this.inet2.lastIndexOf("/") + 1);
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
                                        wireless.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.wireless.1.6.1.2
                                            @Override // java.lang.Runnable
                                            public void run() {
                                                wireless.this.dlDialog2.setTitle("Starting...");
                                            }
                                        });
                                        is.close();
                                        os.flush();
                                        os.close();
                                        Thread.sleep(200L);
                                        wireless.this.dlDialog2.dismiss();
                                        Intent intent = new Intent("android.intent.action.VIEW");
                                        intent.setDataAndType(Uri.fromFile(new File(abs)), "application/vnd.android.package-archive");
                                        wireless.this.startActivity(intent);
                                        wireless.this.finish();
                                        return;
                                    }
                                    os.write(buf, 0, ByteRead);
                                    ByteWritten += ByteRead;
                                    wireless.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.wireless.1.6.1.1
                                        @Override // java.lang.Runnable
                                        public void run() {
                                            wireless.this.dlDialog2.setMessage(ByteWritten + " Bytes");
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

        /* renamed from: com.bugtroid.wireless$1$11  reason: invalid class name */
        /* loaded from: classes.dex */
        class AnonymousClass11 implements DialogInterface.OnClickListener {
            AnonymousClass11() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                File getcache = wireless.this.getCacheDir();
                wireless.this.cachedir3 = getcache.getAbsolutePath();
                wireless.this.dlDialog3 = new ProgressDialog(wireless.this);
                wireless.this.dlDialog3.setProgressStyle(0);
                wireless.this.dlDialog3.setTitle("Downloading Liberad a Wifi");
                wireless.this.dlDialog3.setMessage("Connecting");
                wireless.this.dlDialog3.show();
                new Thread(new Runnable() { // from class: com.bugtroid.wireless.1.11.1
                    @Override // java.lang.Runnable
                    public void run() {
                        String filePath = wireless.this.path3;
                        final int ByteWritten = 0;
                        try {
                            URL fileUrl = new URL(wireless.this.inet3);
                            URLConnection URLConn = fileUrl.openConnection();
                            InputStream is = URLConn.getInputStream();
                            String fileName = wireless.this.inet3.substring(wireless.this.inet3.lastIndexOf("/") + 1);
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
                                        wireless.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.wireless.1.11.1.2
                                            @Override // java.lang.Runnable
                                            public void run() {
                                                wireless.this.dlDialog3.setTitle("Starting...");
                                            }
                                        });
                                        is.close();
                                        os.flush();
                                        os.close();
                                        Thread.sleep(200L);
                                        wireless.this.dlDialog3.dismiss();
                                        Intent intent = new Intent("android.intent.action.VIEW");
                                        intent.setDataAndType(Uri.fromFile(new File(abs)), "application/vnd.android.package-archive");
                                        wireless.this.startActivity(intent);
                                        wireless.this.finish();
                                        return;
                                    }
                                    os.write(buf, 0, ByteRead);
                                    ByteWritten += ByteRead;
                                    wireless.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.wireless.1.11.1.1
                                        @Override // java.lang.Runnable
                                        public void run() {
                                            wireless.this.dlDialog3.setMessage(ByteWritten + " Bytes");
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

        /* renamed from: com.bugtroid.wireless$1$16  reason: invalid class name */
        /* loaded from: classes.dex */
        class AnonymousClass16 implements DialogInterface.OnClickListener {
            AnonymousClass16() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                File getcache = wireless.this.getCacheDir();
                wireless.this.cachedir4 = getcache.getAbsolutePath();
                wireless.this.dlDialog4 = new ProgressDialog(wireless.this);
                wireless.this.dlDialog4.setProgressStyle(0);
                wireless.this.dlDialog4.setTitle("Downloading Mac2wepkey");
                wireless.this.dlDialog4.setMessage("Connecting");
                wireless.this.dlDialog4.show();
                new Thread(new Runnable() { // from class: com.bugtroid.wireless.1.16.1
                    @Override // java.lang.Runnable
                    public void run() {
                        String filePath = wireless.this.path4;
                        final int ByteWritten = 0;
                        try {
                            URL fileUrl = new URL(wireless.this.inet4);
                            URLConnection URLConn = fileUrl.openConnection();
                            InputStream is = URLConn.getInputStream();
                            String fileName = wireless.this.inet4.substring(wireless.this.inet4.lastIndexOf("/") + 1);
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
                                        wireless.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.wireless.1.16.1.2
                                            @Override // java.lang.Runnable
                                            public void run() {
                                                wireless.this.dlDialog4.setTitle("Starting...");
                                            }
                                        });
                                        is.close();
                                        os.flush();
                                        os.close();
                                        Thread.sleep(200L);
                                        wireless.this.dlDialog4.dismiss();
                                        Intent intent = new Intent("android.intent.action.VIEW");
                                        intent.setDataAndType(Uri.fromFile(new File(abs)), "application/vnd.android.package-archive");
                                        wireless.this.startActivity(intent);
                                        wireless.this.finish();
                                        return;
                                    }
                                    os.write(buf, 0, ByteRead);
                                    ByteWritten += ByteRead;
                                    wireless.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.wireless.1.16.1.1
                                        @Override // java.lang.Runnable
                                        public void run() {
                                            wireless.this.dlDialog4.setMessage(ByteWritten + " Bytes");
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

        /* renamed from: com.bugtroid.wireless$1$21  reason: invalid class name */
        /* loaded from: classes.dex */
        class AnonymousClass21 implements DialogInterface.OnClickListener {
            AnonymousClass21() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                File getcache = wireless.this.getCacheDir();
                wireless.this.cachedir5 = getcache.getAbsolutePath();
                wireless.this.dlDialog5 = new ProgressDialog(wireless.this);
                wireless.this.dlDialog5.setProgressStyle(0);
                wireless.this.dlDialog5.setTitle("Downloading Wifileaks");
                wireless.this.dlDialog5.setMessage("Connecting");
                wireless.this.dlDialog5.show();
                new Thread(new Runnable() { // from class: com.bugtroid.wireless.1.21.1
                    @Override // java.lang.Runnable
                    public void run() {
                        String filePath = wireless.this.path5;
                        final int ByteWritten = 0;
                        try {
                            URL fileUrl = new URL(wireless.this.inet5);
                            URLConnection URLConn = fileUrl.openConnection();
                            InputStream is = URLConn.getInputStream();
                            String fileName = wireless.this.inet5.substring(wireless.this.inet5.lastIndexOf("/") + 1);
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
                                        wireless.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.wireless.1.21.1.2
                                            @Override // java.lang.Runnable
                                            public void run() {
                                                wireless.this.dlDialog5.setTitle("Starting...");
                                            }
                                        });
                                        is.close();
                                        os.flush();
                                        os.close();
                                        Thread.sleep(200L);
                                        wireless.this.dlDialog5.dismiss();
                                        Intent intent = new Intent("android.intent.action.VIEW");
                                        intent.setDataAndType(Uri.fromFile(new File(abs)), "application/vnd.android.package-archive");
                                        wireless.this.startActivity(intent);
                                        wireless.this.finish();
                                        return;
                                    }
                                    os.write(buf, 0, ByteRead);
                                    ByteWritten += ByteRead;
                                    wireless.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.wireless.1.21.1.1
                                        @Override // java.lang.Runnable
                                        public void run() {
                                            wireless.this.dlDialog5.setMessage(ByteWritten + " Bytes");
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

        /* renamed from: com.bugtroid.wireless$1$26  reason: invalid class name */
        /* loaded from: classes.dex */
        class AnonymousClass26 implements DialogInterface.OnClickListener {
            AnonymousClass26() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                File getcache = wireless.this.getCacheDir();
                wireless.this.cachedir6 = getcache.getAbsolutePath();
                wireless.this.dlDialog6 = new ProgressDialog(wireless.this);
                wireless.this.dlDialog6.setProgressStyle(0);
                wireless.this.dlDialog6.setTitle("Downloading WIBR");
                wireless.this.dlDialog6.setMessage("Connecting");
                wireless.this.dlDialog6.show();
                new Thread(new Runnable() { // from class: com.bugtroid.wireless.1.26.1
                    @Override // java.lang.Runnable
                    public void run() {
                        String filePath = wireless.this.path6;
                        final int ByteWritten = 0;
                        try {
                            URL fileUrl = new URL(wireless.this.inet6);
                            URLConnection URLConn = fileUrl.openConnection();
                            InputStream is = URLConn.getInputStream();
                            String fileName = wireless.this.inet6.substring(wireless.this.inet6.lastIndexOf("/") + 1);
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
                                        wireless.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.wireless.1.26.1.2
                                            @Override // java.lang.Runnable
                                            public void run() {
                                                wireless.this.dlDialog6.setTitle("Starting...");
                                            }
                                        });
                                        is.close();
                                        os.flush();
                                        os.close();
                                        Thread.sleep(200L);
                                        wireless.this.dlDialog6.dismiss();
                                        Intent intent = new Intent("android.intent.action.VIEW");
                                        intent.setDataAndType(Uri.fromFile(new File(abs)), "application/vnd.android.package-archive");
                                        wireless.this.startActivity(intent);
                                        wireless.this.finish();
                                        return;
                                    }
                                    os.write(buf, 0, ByteRead);
                                    ByteWritten += ByteRead;
                                    wireless.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.wireless.1.26.1.1
                                        @Override // java.lang.Runnable
                                        public void run() {
                                            wireless.this.dlDialog6.setMessage(ByteWritten + " Bytes");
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

        /* renamed from: com.bugtroid.wireless$1$31  reason: invalid class name */
        /* loaded from: classes.dex */
        class AnonymousClass31 implements DialogInterface.OnClickListener {
            AnonymousClass31() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                File getcache = wireless.this.getCacheDir();
                wireless.this.cachedir7 = getcache.getAbsolutePath();
                wireless.this.dlDialog7 = new ProgressDialog(wireless.this);
                wireless.this.dlDialog7.setProgressStyle(0);
                wireless.this.dlDialog7.setTitle("Downloading Wlanaudit");
                wireless.this.dlDialog7.setMessage("Connecting");
                wireless.this.dlDialog7.show();
                new Thread(new Runnable() { // from class: com.bugtroid.wireless.1.31.1
                    @Override // java.lang.Runnable
                    public void run() {
                        String filePath = wireless.this.path7;
                        final int ByteWritten = 0;
                        try {
                            URL fileUrl = new URL(wireless.this.inet7);
                            URLConnection URLConn = fileUrl.openConnection();
                            InputStream is = URLConn.getInputStream();
                            String fileName = wireless.this.inet7.substring(wireless.this.inet7.lastIndexOf("/") + 1);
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
                                        wireless.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.wireless.1.31.1.2
                                            @Override // java.lang.Runnable
                                            public void run() {
                                                wireless.this.dlDialog7.setTitle("Starting...");
                                            }
                                        });
                                        is.close();
                                        os.flush();
                                        os.close();
                                        Thread.sleep(200L);
                                        wireless.this.dlDialog7.dismiss();
                                        Intent intent = new Intent("android.intent.action.VIEW");
                                        intent.setDataAndType(Uri.fromFile(new File(abs)), "application/vnd.android.package-archive");
                                        wireless.this.startActivity(intent);
                                        wireless.this.finish();
                                        return;
                                    }
                                    os.write(buf, 0, ByteRead);
                                    ByteWritten += ByteRead;
                                    wireless.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.wireless.1.31.1.1
                                        @Override // java.lang.Runnable
                                        public void run() {
                                            wireless.this.dlDialog7.setMessage(ByteWritten + " Bytes");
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

        /* renamed from: com.bugtroid.wireless$1$36  reason: invalid class name */
        /* loaded from: classes.dex */
        class AnonymousClass36 implements DialogInterface.OnClickListener {
            AnonymousClass36() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                File getcache = wireless.this.getCacheDir();
                wireless.this.cachedir8 = getcache.getAbsolutePath();
                wireless.this.dlDialog8 = new ProgressDialog(wireless.this);
                wireless.this.dlDialog8.setProgressStyle(0);
                wireless.this.dlDialog8.setTitle("Downloading Pulwifi");
                wireless.this.dlDialog8.setMessage("Connecting");
                wireless.this.dlDialog8.show();
                new Thread(new Runnable() { // from class: com.bugtroid.wireless.1.36.1
                    @Override // java.lang.Runnable
                    public void run() {
                        String filePath = wireless.this.path8;
                        final int ByteWritten = 0;
                        try {
                            URL fileUrl = new URL(wireless.this.inet8);
                            URLConnection URLConn = fileUrl.openConnection();
                            InputStream is = URLConn.getInputStream();
                            String fileName = wireless.this.inet8.substring(wireless.this.inet8.lastIndexOf("/") + 1);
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
                                        wireless.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.wireless.1.36.1.2
                                            @Override // java.lang.Runnable
                                            public void run() {
                                                wireless.this.dlDialog8.setTitle("Starting...");
                                            }
                                        });
                                        is.close();
                                        os.flush();
                                        os.close();
                                        Thread.sleep(200L);
                                        wireless.this.dlDialog8.dismiss();
                                        Intent intent = new Intent("android.intent.action.VIEW");
                                        intent.setDataAndType(Uri.fromFile(new File(abs)), "application/vnd.android.package-archive");
                                        wireless.this.startActivity(intent);
                                        wireless.this.finish();
                                        return;
                                    }
                                    os.write(buf, 0, ByteRead);
                                    ByteWritten += ByteRead;
                                    wireless.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.wireless.1.36.1.1
                                        @Override // java.lang.Runnable
                                        public void run() {
                                            wireless.this.dlDialog8.setMessage(ByteWritten + " Bytes");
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

        /* renamed from: com.bugtroid.wireless$1$41  reason: invalid class name */
        /* loaded from: classes.dex */
        class AnonymousClass41 implements DialogInterface.OnClickListener {
            AnonymousClass41() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                File getcache = wireless.this.getCacheDir();
                wireless.this.cachedir9 = getcache.getAbsolutePath();
                wireless.this.dlDialog9 = new ProgressDialog(wireless.this);
                wireless.this.dlDialog9.setProgressStyle(0);
                wireless.this.dlDialog9.setTitle("Downloading Wifipass");
                wireless.this.dlDialog9.setMessage("Connecting");
                wireless.this.dlDialog9.show();
                new Thread(new Runnable() { // from class: com.bugtroid.wireless.1.41.1
                    @Override // java.lang.Runnable
                    public void run() {
                        String filePath = wireless.this.path9;
                        final int ByteWritten = 0;
                        try {
                            URL fileUrl = new URL(wireless.this.inet9);
                            URLConnection URLConn = fileUrl.openConnection();
                            InputStream is = URLConn.getInputStream();
                            String fileName = wireless.this.inet9.substring(wireless.this.inet9.lastIndexOf("/") + 1);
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
                                        wireless.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.wireless.1.41.1.2
                                            @Override // java.lang.Runnable
                                            public void run() {
                                                wireless.this.dlDialog9.setTitle("Starting...");
                                            }
                                        });
                                        is.close();
                                        os.flush();
                                        os.close();
                                        Thread.sleep(200L);
                                        wireless.this.dlDialog9.dismiss();
                                        Intent intent = new Intent("android.intent.action.VIEW");
                                        intent.setDataAndType(Uri.fromFile(new File(abs)), "application/vnd.android.package-archive");
                                        wireless.this.startActivity(intent);
                                        wireless.this.finish();
                                        return;
                                    }
                                    os.write(buf, 0, ByteRead);
                                    ByteWritten += ByteRead;
                                    wireless.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.wireless.1.41.1.1
                                        @Override // java.lang.Runnable
                                        public void run() {
                                            wireless.this.dlDialog9.setMessage(ByteWritten + " Bytes");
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

        /* renamed from: com.bugtroid.wireless$1$46  reason: invalid class name */
        /* loaded from: classes.dex */
        class AnonymousClass46 implements DialogInterface.OnClickListener {
            AnonymousClass46() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                File getcache = wireless.this.getCacheDir();
                wireless.this.cachedir10 = getcache.getAbsolutePath();
                wireless.this.dlDialog10 = new ProgressDialog(wireless.this);
                wireless.this.dlDialog10.setProgressStyle(0);
                wireless.this.dlDialog10.setTitle("Downloading Mac2wepkey hhg5xx");
                wireless.this.dlDialog10.setMessage("Connecting");
                wireless.this.dlDialog10.show();
                new Thread(new Runnable() { // from class: com.bugtroid.wireless.1.46.1
                    @Override // java.lang.Runnable
                    public void run() {
                        String filePath = wireless.this.path10;
                        final int ByteWritten = 0;
                        try {
                            URL fileUrl = new URL(wireless.this.inet10);
                            URLConnection URLConn = fileUrl.openConnection();
                            InputStream is = URLConn.getInputStream();
                            String fileName = wireless.this.inet10.substring(wireless.this.inet10.lastIndexOf("/") + 1);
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
                                        wireless.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.wireless.1.46.1.2
                                            @Override // java.lang.Runnable
                                            public void run() {
                                                wireless.this.dlDialog10.setTitle("Starting...");
                                            }
                                        });
                                        is.close();
                                        os.flush();
                                        os.close();
                                        Thread.sleep(200L);
                                        wireless.this.dlDialog10.dismiss();
                                        Intent intent = new Intent("android.intent.action.VIEW");
                                        intent.setDataAndType(Uri.fromFile(new File(abs)), "application/vnd.android.package-archive");
                                        wireless.this.startActivity(intent);
                                        wireless.this.finish();
                                        return;
                                    }
                                    os.write(buf, 0, ByteRead);
                                    ByteWritten += ByteRead;
                                    wireless.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.wireless.1.46.1.1
                                        @Override // java.lang.Runnable
                                        public void run() {
                                            wireless.this.dlDialog10.setMessage(ByteWritten + " Bytes");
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

        /* renamed from: com.bugtroid.wireless$1$51  reason: invalid class name */
        /* loaded from: classes.dex */
        class AnonymousClass51 implements DialogInterface.OnClickListener {
            AnonymousClass51() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                File getcache = wireless.this.getCacheDir();
                wireless.this.cachedir11 = getcache.getAbsolutePath();
                wireless.this.dlDialog11 = new ProgressDialog(wireless.this);
                wireless.this.dlDialog11.setProgressStyle(0);
                wireless.this.dlDialog11.setTitle("Downloading Router Keygen");
                wireless.this.dlDialog11.setMessage("Connecting");
                wireless.this.dlDialog11.show();
                new Thread(new Runnable() { // from class: com.bugtroid.wireless.1.51.1
                    @Override // java.lang.Runnable
                    public void run() {
                        String filePath = wireless.this.path11;
                        final int ByteWritten = 0;
                        try {
                            URL fileUrl = new URL(wireless.this.inet11);
                            URLConnection URLConn = fileUrl.openConnection();
                            InputStream is = URLConn.getInputStream();
                            String fileName = wireless.this.inet11.substring(wireless.this.inet11.lastIndexOf("/") + 1);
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
                                        wireless.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.wireless.1.51.1.2
                                            @Override // java.lang.Runnable
                                            public void run() {
                                                wireless.this.dlDialog11.setTitle("Starting...");
                                            }
                                        });
                                        is.close();
                                        os.flush();
                                        os.close();
                                        Thread.sleep(200L);
                                        wireless.this.dlDialog11.dismiss();
                                        Intent intent = new Intent("android.intent.action.VIEW");
                                        intent.setDataAndType(Uri.fromFile(new File(abs)), "application/vnd.android.package-archive");
                                        wireless.this.startActivity(intent);
                                        wireless.this.finish();
                                        return;
                                    }
                                    os.write(buf, 0, ByteRead);
                                    ByteWritten += ByteRead;
                                    wireless.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.wireless.1.51.1.1
                                        @Override // java.lang.Runnable
                                        public void run() {
                                            wireless.this.dlDialog11.setMessage(ByteWritten + " Bytes");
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

        /* renamed from: com.bugtroid.wireless$1$56  reason: invalid class name */
        /* loaded from: classes.dex */
        class AnonymousClass56 implements DialogInterface.OnClickListener {
            AnonymousClass56() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                File getcache = wireless.this.getCacheDir();
                wireless.this.cachedir12 = getcache.getAbsolutePath();
                wireless.this.dlDialog12 = new ProgressDialog(wireless.this);
                wireless.this.dlDialog12.setProgressStyle(0);
                wireless.this.dlDialog12.setTitle("Downloading Tester WPA");
                wireless.this.dlDialog12.setMessage("Connecting");
                wireless.this.dlDialog12.show();
                new Thread(new Runnable() { // from class: com.bugtroid.wireless.1.56.1
                    @Override // java.lang.Runnable
                    public void run() {
                        String filePath = wireless.this.path12;
                        final int ByteWritten = 0;
                        try {
                            URL fileUrl = new URL(wireless.this.inet12);
                            URLConnection URLConn = fileUrl.openConnection();
                            InputStream is = URLConn.getInputStream();
                            String fileName = wireless.this.inet12.substring(wireless.this.inet12.lastIndexOf("/") + 1);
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
                                        wireless.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.wireless.1.56.1.2
                                            @Override // java.lang.Runnable
                                            public void run() {
                                                wireless.this.dlDialog12.setTitle("Starting...");
                                            }
                                        });
                                        is.close();
                                        os.flush();
                                        os.close();
                                        Thread.sleep(200L);
                                        wireless.this.dlDialog12.dismiss();
                                        Intent intent = new Intent("android.intent.action.VIEW");
                                        intent.setDataAndType(Uri.fromFile(new File(abs)), "application/vnd.android.package-archive");
                                        wireless.this.startActivity(intent);
                                        wireless.this.finish();
                                        return;
                                    }
                                    os.write(buf, 0, ByteRead);
                                    ByteWritten += ByteRead;
                                    wireless.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.wireless.1.56.1.1
                                        @Override // java.lang.Runnable
                                        public void run() {
                                            wireless.this.dlDialog12.setMessage(ByteWritten + " Bytes");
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

        /* renamed from: com.bugtroid.wireless$1$61  reason: invalid class name */
        /* loaded from: classes.dex */
        class AnonymousClass61 implements DialogInterface.OnClickListener {
            AnonymousClass61() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                File getcache = wireless.this.getCacheDir();
                wireless.this.cachedir13 = getcache.getAbsolutePath();
                wireless.this.dlDialog13 = new ProgressDialog(wireless.this);
                wireless.this.dlDialog13.setProgressStyle(0);
                wireless.this.dlDialog13.setTitle("Downloading Opensignal");
                wireless.this.dlDialog13.setMessage("Connecting");
                wireless.this.dlDialog13.show();
                new Thread(new Runnable() { // from class: com.bugtroid.wireless.1.61.1
                    @Override // java.lang.Runnable
                    public void run() {
                        String filePath = wireless.this.path13;
                        final int ByteWritten = 0;
                        try {
                            URL fileUrl = new URL(wireless.this.inet13);
                            URLConnection URLConn = fileUrl.openConnection();
                            InputStream is = URLConn.getInputStream();
                            String fileName = wireless.this.inet13.substring(wireless.this.inet13.lastIndexOf("/") + 1);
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
                                        wireless.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.wireless.1.61.1.2
                                            @Override // java.lang.Runnable
                                            public void run() {
                                                wireless.this.dlDialog13.setTitle("Starting...");
                                            }
                                        });
                                        is.close();
                                        os.flush();
                                        os.close();
                                        Thread.sleep(200L);
                                        wireless.this.dlDialog13.dismiss();
                                        Intent intent = new Intent("android.intent.action.VIEW");
                                        intent.setDataAndType(Uri.fromFile(new File(abs)), "application/vnd.android.package-archive");
                                        wireless.this.startActivity(intent);
                                        wireless.this.finish();
                                        return;
                                    }
                                    os.write(buf, 0, ByteRead);
                                    ByteWritten += ByteRead;
                                    wireless.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.wireless.1.61.1.1
                                        @Override // java.lang.Runnable
                                        public void run() {
                                            wireless.this.dlDialog13.setMessage(ByteWritten + " Bytes");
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

        /* renamed from: com.bugtroid.wireless$1$66  reason: invalid class name */
        /* loaded from: classes.dex */
        class AnonymousClass66 implements DialogInterface.OnClickListener {
            AnonymousClass66() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                File getcache = wireless.this.getCacheDir();
                wireless.this.cachedir14 = getcache.getAbsolutePath();
                wireless.this.dlDialog14 = new ProgressDialog(wireless.this);
                wireless.this.dlDialog14.setProgressStyle(0);
                wireless.this.dlDialog14.setTitle("Downloading Penetrate");
                wireless.this.dlDialog14.setMessage("Connecting");
                wireless.this.dlDialog14.show();
                new Thread(new Runnable() { // from class: com.bugtroid.wireless.1.66.1
                    @Override // java.lang.Runnable
                    public void run() {
                        String filePath = wireless.this.path14;
                        final int ByteWritten = 0;
                        try {
                            URL fileUrl = new URL(wireless.this.inet14);
                            URLConnection URLConn = fileUrl.openConnection();
                            InputStream is = URLConn.getInputStream();
                            String fileName = wireless.this.inet14.substring(wireless.this.inet14.lastIndexOf("/") + 1);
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
                                        wireless.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.wireless.1.66.1.2
                                            @Override // java.lang.Runnable
                                            public void run() {
                                                wireless.this.dlDialog14.setTitle("Starting...");
                                            }
                                        });
                                        is.close();
                                        os.flush();
                                        os.close();
                                        Thread.sleep(200L);
                                        wireless.this.dlDialog14.dismiss();
                                        Intent intent = new Intent("android.intent.action.VIEW");
                                        intent.setDataAndType(Uri.fromFile(new File(abs)), "application/vnd.android.package-archive");
                                        wireless.this.startActivity(intent);
                                        wireless.this.finish();
                                        return;
                                    }
                                    os.write(buf, 0, ByteRead);
                                    ByteWritten += ByteRead;
                                    wireless.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.wireless.1.66.1.1
                                        @Override // java.lang.Runnable
                                        public void run() {
                                            wireless.this.dlDialog14.setMessage(ByteWritten + " Bytes");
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

        /* renamed from: com.bugtroid.wireless$1$71  reason: invalid class name */
        /* loaded from: classes.dex */
        class AnonymousClass71 implements DialogInterface.OnClickListener {
            AnonymousClass71() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                File getcache = wireless.this.getCacheDir();
                wireless.this.cachedir15 = getcache.getAbsolutePath();
                wireless.this.dlDialog15 = new ProgressDialog(wireless.this);
                wireless.this.dlDialog15.setProgressStyle(0);
                wireless.this.dlDialog15.setTitle("Downloading Airmon");
                wireless.this.dlDialog15.setMessage("Connecting");
                wireless.this.dlDialog15.show();
                new Thread(new Runnable() { // from class: com.bugtroid.wireless.1.71.1
                    @Override // java.lang.Runnable
                    public void run() {
                        String filePath = wireless.this.path15;
                        final int ByteWritten = 0;
                        try {
                            URL fileUrl = new URL(wireless.this.inet15);
                            URLConnection URLConn = fileUrl.openConnection();
                            InputStream is = URLConn.getInputStream();
                            String fileName = wireless.this.inet15.substring(wireless.this.inet15.lastIndexOf("/") + 1);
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
                                        wireless.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.wireless.1.71.1.2
                                            @Override // java.lang.Runnable
                                            public void run() {
                                                wireless.this.dlDialog15.setTitle("Starting...");
                                            }
                                        });
                                        is.close();
                                        os.flush();
                                        os.close();
                                        Thread.sleep(200L);
                                        wireless.this.dlDialog15.dismiss();
                                        Intent intent = new Intent("android.intent.action.VIEW");
                                        intent.setDataAndType(Uri.fromFile(new File(abs)), "application/vnd.android.package-archive");
                                        wireless.this.startActivity(intent);
                                        wireless.this.finish();
                                        return;
                                    }
                                    os.write(buf, 0, ByteRead);
                                    ByteWritten += ByteRead;
                                    wireless.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.wireless.1.71.1.1
                                        @Override // java.lang.Runnable
                                        public void run() {
                                            wireless.this.dlDialog15.setMessage(ByteWritten + " Bytes");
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

        /* renamed from: com.bugtroid.wireless$1$76  reason: invalid class name */
        /* loaded from: classes.dex */
        class AnonymousClass76 implements DialogInterface.OnClickListener {
            AnonymousClass76() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                File getcache = wireless.this.getCacheDir();
                wireless.this.cachedir16 = getcache.getAbsolutePath();
                wireless.this.dlDialog16 = new ProgressDialog(wireless.this);
                wireless.this.dlDialog16.setProgressStyle(0);
                wireless.this.dlDialog16.setTitle("Downloading Jazztel Decrypter");
                wireless.this.dlDialog16.setMessage("Connecting");
                wireless.this.dlDialog16.show();
                new Thread(new Runnable() { // from class: com.bugtroid.wireless.1.76.1
                    @Override // java.lang.Runnable
                    public void run() {
                        String filePath = wireless.this.path16;
                        final int ByteWritten = 0;
                        try {
                            URL fileUrl = new URL(wireless.this.inet16);
                            URLConnection URLConn = fileUrl.openConnection();
                            InputStream is = URLConn.getInputStream();
                            String fileName = wireless.this.inet16.substring(wireless.this.inet16.lastIndexOf("/") + 1);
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
                                        wireless.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.wireless.1.76.1.2
                                            @Override // java.lang.Runnable
                                            public void run() {
                                                wireless.this.dlDialog16.setTitle("Starting...");
                                            }
                                        });
                                        is.close();
                                        os.flush();
                                        os.close();
                                        Thread.sleep(200L);
                                        wireless.this.dlDialog16.dismiss();
                                        Intent intent = new Intent("android.intent.action.VIEW");
                                        intent.setDataAndType(Uri.fromFile(new File(abs)), "application/vnd.android.package-archive");
                                        wireless.this.startActivity(intent);
                                        wireless.this.finish();
                                        return;
                                    }
                                    os.write(buf, 0, ByteRead);
                                    ByteWritten += ByteRead;
                                    wireless.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.wireless.1.76.1.1
                                        @Override // java.lang.Runnable
                                        public void run() {
                                            wireless.this.dlDialog16.setMessage(ByteWritten + " Bytes");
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

        /* renamed from: com.bugtroid.wireless$1$81  reason: invalid class name */
        /* loaded from: classes.dex */
        class AnonymousClass81 implements DialogInterface.OnClickListener {
            AnonymousClass81() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                File getcache = wireless.this.getCacheDir();
                wireless.this.cachedir17 = getcache.getAbsolutePath();
                wireless.this.dlDialog17 = new ProgressDialog(wireless.this);
                wireless.this.dlDialog17.setProgressStyle(0);
                wireless.this.dlDialog17.setTitle("Downloading WPSPIN");
                wireless.this.dlDialog17.setMessage("Connecting");
                wireless.this.dlDialog17.show();
                new Thread(new Runnable() { // from class: com.bugtroid.wireless.1.81.1
                    @Override // java.lang.Runnable
                    public void run() {
                        String filePath = wireless.this.path17;
                        final int ByteWritten = 0;
                        try {
                            URL fileUrl = new URL(wireless.this.inet17);
                            URLConnection URLConn = fileUrl.openConnection();
                            InputStream is = URLConn.getInputStream();
                            String fileName = wireless.this.inet17.substring(wireless.this.inet17.lastIndexOf("/") + 1);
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
                                        wireless.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.wireless.1.81.1.2
                                            @Override // java.lang.Runnable
                                            public void run() {
                                                wireless.this.dlDialog17.setTitle("Starting...");
                                            }
                                        });
                                        is.close();
                                        os.flush();
                                        os.close();
                                        Thread.sleep(200L);
                                        wireless.this.dlDialog17.dismiss();
                                        Intent intent = new Intent("android.intent.action.VIEW");
                                        intent.setDataAndType(Uri.fromFile(new File(abs)), "application/vnd.android.package-archive");
                                        wireless.this.startActivity(intent);
                                        wireless.this.finish();
                                        return;
                                    }
                                    os.write(buf, 0, ByteRead);
                                    ByteWritten += ByteRead;
                                    wireless.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.wireless.1.81.1.1
                                        @Override // java.lang.Runnable
                                        public void run() {
                                            wireless.this.dlDialog17.setMessage(ByteWritten + " Bytes");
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

        /* renamed from: com.bugtroid.wireless$1$86  reason: invalid class name */
        /* loaded from: classes.dex */
        class AnonymousClass86 implements DialogInterface.OnClickListener {
            AnonymousClass86() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                File getcache = wireless.this.getCacheDir();
                wireless.this.cachedir18 = getcache.getAbsolutePath();
                wireless.this.dlDialog18 = new ProgressDialog(wireless.this);
                wireless.this.dlDialog18.setProgressStyle(0);
                wireless.this.dlDialog18.setTitle("Downloading WifiKill");
                wireless.this.dlDialog18.setMessage("Connecting");
                wireless.this.dlDialog18.show();
                new Thread(new Runnable() { // from class: com.bugtroid.wireless.1.86.1
                    @Override // java.lang.Runnable
                    public void run() {
                        String filePath = wireless.this.path18;
                        final int ByteWritten = 0;
                        try {
                            URL fileUrl = new URL(wireless.this.inet18);
                            URLConnection URLConn = fileUrl.openConnection();
                            InputStream is = URLConn.getInputStream();
                            String fileName = wireless.this.inet18.substring(wireless.this.inet18.lastIndexOf("/") + 1);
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
                                        wireless.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.wireless.1.86.1.2
                                            @Override // java.lang.Runnable
                                            public void run() {
                                                wireless.this.dlDialog18.setTitle("Starting...");
                                            }
                                        });
                                        is.close();
                                        os.flush();
                                        os.close();
                                        Thread.sleep(200L);
                                        wireless.this.dlDialog18.dismiss();
                                        Intent intent = new Intent("android.intent.action.VIEW");
                                        intent.setDataAndType(Uri.fromFile(new File(abs)), "application/vnd.android.package-archive");
                                        wireless.this.startActivity(intent);
                                        wireless.this.finish();
                                        return;
                                    }
                                    os.write(buf, 0, ByteRead);
                                    ByteWritten += ByteRead;
                                    wireless.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.wireless.1.86.1.1
                                        @Override // java.lang.Runnable
                                        public void run() {
                                            wireless.this.dlDialog18.setMessage(ByteWritten + " Bytes");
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

        /* renamed from: com.bugtroid.wireless$1$91  reason: invalid class name */
        /* loaded from: classes.dex */
        class AnonymousClass91 implements DialogInterface.OnClickListener {
            AnonymousClass91() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                File getcache = wireless.this.getCacheDir();
                wireless.this.cachedir19 = getcache.getAbsolutePath();
                wireless.this.dlDialog19 = new ProgressDialog(wireless.this);
                wireless.this.dlDialog19.setProgressStyle(0);
                wireless.this.dlDialog19.setTitle("Downloading Wifi Radar");
                wireless.this.dlDialog19.setMessage("Connecting");
                wireless.this.dlDialog19.show();
                new Thread(new Runnable() { // from class: com.bugtroid.wireless.1.91.1
                    @Override // java.lang.Runnable
                    public void run() {
                        String filePath = wireless.this.path19;
                        final int ByteWritten = 0;
                        try {
                            URL fileUrl = new URL(wireless.this.inet19);
                            URLConnection URLConn = fileUrl.openConnection();
                            InputStream is = URLConn.getInputStream();
                            String fileName = wireless.this.inet19.substring(wireless.this.inet19.lastIndexOf("/") + 1);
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
                                        wireless.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.wireless.1.91.1.2
                                            @Override // java.lang.Runnable
                                            public void run() {
                                                wireless.this.dlDialog19.setTitle("Starting...");
                                            }
                                        });
                                        is.close();
                                        os.flush();
                                        os.close();
                                        Thread.sleep(200L);
                                        wireless.this.dlDialog19.dismiss();
                                        Intent intent = new Intent("android.intent.action.VIEW");
                                        intent.setDataAndType(Uri.fromFile(new File(abs)), "application/vnd.android.package-archive");
                                        wireless.this.startActivity(intent);
                                        wireless.this.finish();
                                        return;
                                    }
                                    os.write(buf, 0, ByteRead);
                                    ByteWritten += ByteRead;
                                    wireless.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.wireless.1.91.1.1
                                        @Override // java.lang.Runnable
                                        public void run() {
                                            wireless.this.dlDialog19.setMessage(ByteWritten + " Bytes");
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
