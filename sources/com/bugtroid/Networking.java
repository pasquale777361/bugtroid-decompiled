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
import android.support.v4.util.TimeUtils;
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
public class Networking extends Activity {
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
    ProgressDialog dlDialog20;
    ProgressDialog dlDialog3;
    ProgressDialog dlDialog4;
    ProgressDialog dlDialog5;
    ProgressDialog dlDialog6;
    ProgressDialog dlDialog7;
    ProgressDialog dlDialog8;
    ProgressDialog dlDialog9;
    String path1 = Environment.getExternalStorageDirectory() + "/";
    String inet1 = "http://www.bugtraq-team.com:6013/android/tools/networking/android.tether-1.apk";
    String cachedir1 = "";
    String filename1 = "android.tether-1.apk";
    String path2 = Environment.getExternalStorageDirectory() + "/";
    String inet2 = "http://www.bugtraq-team.com:6013/android/tools/networking/aws.apps.netPortDb-1.apk";
    String cachedir2 = "";
    String filename2 = "aws.apps.netPortDb-1.apk";
    String path3 = Environment.getExternalStorageDirectory() + "/";
    String inet3 = "http://www.bugtraq-team.com:6013/android/tools/networking/com.android.nmap-1.apk";
    String cachedir3 = "";
    String filename3 = "com.android.nmap-1.apk";
    String path4 = Environment.getExternalStorageDirectory() + "/";
    String inet4 = "http://www.bugtraq-team.com:6013/android/tools/networking/com.foxfi-1.apk";
    String cachedir4 = "";
    String filename4 = "com.foxfi-1.apk";
    String path5 = Environment.getExternalStorageDirectory() + "/";
    String inet5 = "http://www.bugtraq-team.com:6013/android/tools/networking/com.overlook.android.fing-1.apk";
    String cachedir5 = "";
    String filename5 = "com.overlook.android.fing-1.apk";
    String path6 = Environment.getExternalStorageDirectory() + "/";
    String inet6 = "http://www.bugtraq-team.com:6013/android/tools/networking/com.tsts.ipv6-1.apk";
    String cachedir6 = "";
    String filename6 = "com.tsts.ipv6-1.apk";
    String path7 = Environment.getExternalStorageDirectory() + "/";
    String inet7 = "http://www.bugtraq-team.com:6013/android/tools/networking/com.vrsspl.eznetscan-1.apk";
    String cachedir7 = "";
    String filename7 = "com.vrsspl.eznetscan-1.apk";
    String path8 = Environment.getExternalStorageDirectory() + "/";
    String inet8 = "http://www.bugtraq-team.com:6013/android/tools/networking/com.wwnd.netmapper-2.apk";
    String cachedir8 = "";
    String filename8 = "com.wwnd.netmapper-2.apk";
    String path9 = Environment.getExternalStorageDirectory() + "/";
    String inet9 = "http://www.bugtraq-team.com:6013/android/tools/networking/info.lamatricexiste.network-1.apk";
    String cachedir9 = "";
    String filename9 = "info.lamatricexiste.network-1.apk";
    String path10 = Environment.getExternalStorageDirectory() + "/";
    String inet10 = "http://www.bugtraq-team.com:6013/android/tools/networking/lysesoft.andftp-1.apk";
    String cachedir10 = "";
    String filename10 = "lysesoft.andftp-1.apk";
    String path11 = Environment.getExternalStorageDirectory() + "/";
    String inet11 = "http://www.bugtraq-team.com:6013/android/tools/networking/lysesoft.andsmb-1.apk";
    String cachedir11 = "";
    String filename11 = "lysesoft.andsmb-1.apk";
    String path12 = Environment.getExternalStorageDirectory() + "/";
    String inet12 = "http://www.bugtraq-team.com:6013/android/tools/networking/net.fidanov.landroid-1.apk";
    String cachedir12 = "";
    String filename12 = "net.fidanov.landroid-1.apk";
    String path13 = Environment.getExternalStorageDirectory() + "/";
    String inet13 = "http://www.bugtraq-team.com:6013/android/tools/networking/net.mafro.android.wakeonlan-1.apk";
    String cachedir13 = "";
    String filename13 = "net.mafro.android.wakeonlan-1.apk";
    String path14 = Environment.getExternalStorageDirectory() + "/";
    String inet14 = "http://www.bugtraq-team.com:6013/android/tools/networking/org.connectbot-1.apk";
    String cachedir14 = "";
    String filename14 = "org.connectbot-1.apk";
    String path15 = Environment.getExternalStorageDirectory() + "/";
    String inet15 = "http://www.bugtraq-team.com:6013/android/tools/networking/org.sshtunnel-1.apk";
    String cachedir15 = "";
    String filename15 = "org.sshtunnel-1.apk";
    String path16 = Environment.getExternalStorageDirectory() + "/";
    String inet16 = "http://www.bugtraq-team.com:6013/android/tools/networking/com.firebind.android-1.apk";
    String cachedir16 = "";
    String filename16 = "com.firebind.android-1.apk";
    String path17 = Environment.getExternalStorageDirectory() + "/";
    String inet17 = "http://www.bugtraq-team.com:6013/android/tools/networking/me.jromero.connect2sql-1.apk";
    String cachedir17 = "";
    String filename17 = "me.jromero.connect2sql-1.apk";
    String path18 = Environment.getExternalStorageDirectory() + "/";
    String inet18 = "http://www.bugtraq-team.com:6013/android/tools/networking/com.mamsoft.whois-1.apk";
    String cachedir18 = "";
    String filename18 = "com.mamsoft.whois-1.apk";
    String path19 = Environment.getExternalStorageDirectory() + "/";
    String inet19 = "http://www.bugtraq-team.com:6013/android/tools/networking/com.vanheusden.HTTPing-1.apk";
    String cachedir19 = "";
    String filename19 = "com.vanheusden.HTTPing-1.apk";
    String path20 = Environment.getExternalStorageDirectory() + "/";
    String inet20 = "http://www.bugtraq-team.com:6013/android/tools/sniffers/at.bherbst.net-1.apk";
    String cachedir20 = "";
    String filename20 = "at.bherbst.net-1.apk";
    String[] countries = {"Wireless tether", "Network port database", "aNmap", "Foxfi (tether)", "Fing", "Ipv6 and More", "Eznetscan", "Net Scan", "Network Discover", "AndFTP", "AndSMB", "Landroid", "Wake On Lan", "ConnectBot", "SSHtunel", "Firebind", "Connect SQL", "MAMSoft whois", "HTTPing", "Port Forwarder"};
    int[] flags = {R.drawable.wirelesstether, R.drawable.networkportdatabase, R.drawable.nmap_android, R.drawable.foxi, R.drawable.fing, R.drawable.ipv6andmore, R.drawable.eznetscan, R.drawable.netscan, R.drawable.networkdiscover, R.drawable.andftp, R.drawable.andsmb, R.drawable.landroid, R.drawable.wakeonlan, R.drawable.connectbot, R.drawable.sshtunel, R.drawable.firebind, R.drawable.connectsql, R.drawable.whois, R.drawable.httpping, R.drawable.port};
    String[] estado = {"", "", "", "", "", "", "", "", "", "", "", "", "", "", "", "", "", "", "", ""};

    @Override // android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.anonimato);
        String[] tools = {"android.tether", "aws.apps.netPortDb", "com.android.nmap", "com.foxfi", "com.overlook.android.fing", "com.tsts.ipv6", "com.vrsspl.eznetscan", "com.wwnd.netmapper", "info.lamatricexiste.network", "lysesoft.andftp", "lysesoft.andsmb", "net.fidanov.landroid", "net.mafro.android.wakeonlan", "org.connectbot", "org.sshtunnel", "com.firebind.android", "me.jromero.connect2sql", "com.mamsoft.whois", "com.vanheusden.HTTPing", "at.bherbst.net"};
        for (int num = 0; num < tools.length; num++) {
            boolean installed = appInstalledOrNot(tools[num]);
            if (installed) {
                this.estado[num] = "Status: Installed";
            } else {
                this.estado[num] = "Status: Not installed";
            }
        }
        List<HashMap<String, String>> aList = new ArrayList<>();
        for (int i = 0; i < 20; i++) {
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

    /* renamed from: com.bugtroid.Networking$1  reason: invalid class name */
    /* loaded from: classes.dex */
    class AnonymousClass1 implements AdapterView.OnItemClickListener {
        AnonymousClass1() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> parent, View container, int position, long id) {
            switch (position) {
                case 0:
                    if (Networking.this.estado[0].equals("Status: Not installed")) {
                        AlertDialog.Builder alertDialog1 = new AlertDialog.Builder(Networking.this);
                        alertDialog1.setTitle("Wireless tether Actions...");
                        alertDialog1.setMessage("What do you want?");
                        alertDialog1.setIcon(R.drawable.wirelesstether);
                        alertDialog1.setNeutralButton("Install", new DialogInterface$OnClickListenerC00001());
                        alertDialog1.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.Networking.1.2
                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(DialogInterface dialog, int which) {
                                Networking.this.startActivity(new Intent("android.intent.action.INFO_WIRELESSTETHER"));
                            }
                        });
                        alertDialog1.show();
                        return;
                    }
                    AlertDialog.Builder alertDialog12 = new AlertDialog.Builder(Networking.this);
                    alertDialog12.setTitle("Wireless tether Actions...");
                    alertDialog12.setMessage("What do you want?");
                    alertDialog12.setIcon(R.drawable.wirelesstether);
                    alertDialog12.setNeutralButton("Uninstall", new DialogInterface.OnClickListener() { // from class: com.bugtroid.Networking.1.3
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Uri packageURI = Uri.parse("package:android.tether");
                            Intent uninstallIntent = new Intent("android.intent.action.DELETE", packageURI);
                            Networking.this.startActivity(uninstallIntent);
                        }
                    });
                    alertDialog12.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.Networking.1.4
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Networking.this.startActivity(new Intent("android.intent.action.INFO_WIRELESSTETHER"));
                        }
                    });
                    alertDialog12.setNegativeButton("Launch", new DialogInterface.OnClickListener() { // from class: com.bugtroid.Networking.1.5
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Intent LaunchIntent = Networking.this.getPackageManager().getLaunchIntentForPackage("android.tether");
                            Networking.this.startActivity(LaunchIntent);
                        }
                    });
                    alertDialog12.show();
                    return;
                case 1:
                    if (Networking.this.estado[1].equals("Status: Not installed")) {
                        AlertDialog.Builder alertDialog2 = new AlertDialog.Builder(Networking.this);
                        alertDialog2.setTitle(" Network port database Actions...");
                        alertDialog2.setMessage("What do you want?");
                        alertDialog2.setIcon(R.drawable.networkportdatabase);
                        alertDialog2.setNeutralButton("Install", new AnonymousClass6());
                        alertDialog2.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.Networking.1.7
                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(DialogInterface dialog, int which) {
                                Networking.this.startActivity(new Intent("android.intent.action.INFO_NETWORKPORTDATABASE"));
                            }
                        });
                        alertDialog2.show();
                        return;
                    }
                    AlertDialog.Builder alertDialog22 = new AlertDialog.Builder(Networking.this);
                    alertDialog22.setTitle(" Network port database Actions...");
                    alertDialog22.setMessage("What do you want?");
                    alertDialog22.setIcon(R.drawable.networkportdatabase);
                    alertDialog22.setNeutralButton("Uninstall", new DialogInterface.OnClickListener() { // from class: com.bugtroid.Networking.1.8
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Uri packageURI = Uri.parse("package:aws.apps.netPortDb");
                            Intent uninstallIntent = new Intent("android.intent.action.DELETE", packageURI);
                            Networking.this.startActivity(uninstallIntent);
                        }
                    });
                    alertDialog22.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.Networking.1.9
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Networking.this.startActivity(new Intent("android.intent.action.INFO_NETWORKPORTDATABASE"));
                        }
                    });
                    alertDialog22.setNegativeButton("Launch", new DialogInterface.OnClickListener() { // from class: com.bugtroid.Networking.1.10
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Intent LaunchIntent = Networking.this.getPackageManager().getLaunchIntentForPackage("aws.apps.netPortDb");
                            Networking.this.startActivity(LaunchIntent);
                        }
                    });
                    alertDialog22.show();
                    return;
                case 2:
                    if (Networking.this.estado[2].equals("Status: Not installed")) {
                        AlertDialog.Builder alertDialog3 = new AlertDialog.Builder(Networking.this);
                        alertDialog3.setTitle("aNmap Actions...");
                        alertDialog3.setMessage("What do you want?");
                        alertDialog3.setIcon(R.drawable.nmap_android);
                        alertDialog3.setNeutralButton("Install", new AnonymousClass11());
                        alertDialog3.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.Networking.1.12
                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(DialogInterface dialog, int which) {
                                Networking.this.startActivity(new Intent("android.intent.action.INFO_ANMAP"));
                            }
                        });
                        alertDialog3.show();
                        return;
                    }
                    AlertDialog.Builder alertDialog32 = new AlertDialog.Builder(Networking.this);
                    alertDialog32.setTitle("aNmap Actions...");
                    alertDialog32.setMessage("What do you want?");
                    alertDialog32.setIcon(R.drawable.nmap_android);
                    alertDialog32.setNeutralButton("Uninstall", new DialogInterface.OnClickListener() { // from class: com.bugtroid.Networking.1.13
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Uri packageURI = Uri.parse("package:com.android.nmap");
                            Intent uninstallIntent = new Intent("android.intent.action.DELETE", packageURI);
                            Networking.this.startActivity(uninstallIntent);
                        }
                    });
                    alertDialog32.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.Networking.1.14
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Networking.this.startActivity(new Intent("android.intent.action.INFO_ANMAP"));
                        }
                    });
                    alertDialog32.setNegativeButton("Launch", new DialogInterface.OnClickListener() { // from class: com.bugtroid.Networking.1.15
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Intent LaunchIntent = Networking.this.getPackageManager().getLaunchIntentForPackage("com.android.nmap");
                            Networking.this.startActivity(LaunchIntent);
                        }
                    });
                    alertDialog32.show();
                    return;
                case 3:
                    if (Networking.this.estado[3].equals("Status: Not installed")) {
                        AlertDialog.Builder alertDialog4 = new AlertDialog.Builder(Networking.this);
                        alertDialog4.setTitle("foxfi Actions...");
                        alertDialog4.setMessage("What do you want?");
                        alertDialog4.setIcon(R.drawable.foxi);
                        alertDialog4.setNeutralButton("Install", new AnonymousClass16());
                        alertDialog4.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.Networking.1.17
                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(DialogInterface dialog, int which) {
                                Networking.this.startActivity(new Intent("android.intent.action.INFO_FOXFI"));
                            }
                        });
                        alertDialog4.show();
                        return;
                    }
                    AlertDialog.Builder alertDialog42 = new AlertDialog.Builder(Networking.this);
                    alertDialog42.setTitle("foxfi Actions...");
                    alertDialog42.setMessage("What do you want?");
                    alertDialog42.setIcon(R.drawable.foxi);
                    alertDialog42.setNeutralButton("Uninstall", new DialogInterface.OnClickListener() { // from class: com.bugtroid.Networking.1.18
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Uri packageURI = Uri.parse("package:com.foxfi");
                            Intent uninstallIntent = new Intent("android.intent.action.DELETE", packageURI);
                            Networking.this.startActivity(uninstallIntent);
                        }
                    });
                    alertDialog42.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.Networking.1.19
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Networking.this.startActivity(new Intent("android.intent.action.INFO_FOXFI"));
                        }
                    });
                    alertDialog42.setNegativeButton("Launch", new DialogInterface.OnClickListener() { // from class: com.bugtroid.Networking.1.20
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Intent LaunchIntent = Networking.this.getPackageManager().getLaunchIntentForPackage("com.foxfi");
                            Networking.this.startActivity(LaunchIntent);
                        }
                    });
                    alertDialog42.show();
                    return;
                case 4:
                    if (Networking.this.estado[4].equals("Status: Not installed")) {
                        AlertDialog.Builder alertDialog5 = new AlertDialog.Builder(Networking.this);
                        alertDialog5.setTitle("Fing Actions...");
                        alertDialog5.setMessage("What do you want?");
                        alertDialog5.setIcon(R.drawable.fing);
                        alertDialog5.setNeutralButton("Install", new AnonymousClass21());
                        alertDialog5.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.Networking.1.22
                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(DialogInterface dialog, int which) {
                                Networking.this.startActivity(new Intent("android.intent.action.INFO_FING"));
                            }
                        });
                        alertDialog5.show();
                        return;
                    }
                    AlertDialog.Builder alertDialog52 = new AlertDialog.Builder(Networking.this);
                    alertDialog52.setTitle("Fing Actions...");
                    alertDialog52.setMessage("What do you want?");
                    alertDialog52.setIcon(R.drawable.fing);
                    alertDialog52.setNeutralButton("Uninstall", new DialogInterface.OnClickListener() { // from class: com.bugtroid.Networking.1.23
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Uri packageURI = Uri.parse("package:com.overlook.android.fing");
                            Intent uninstallIntent = new Intent("android.intent.action.DELETE", packageURI);
                            Networking.this.startActivity(uninstallIntent);
                        }
                    });
                    alertDialog52.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.Networking.1.24
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Networking.this.startActivity(new Intent("android.intent.action.INFO_FING"));
                        }
                    });
                    alertDialog52.setNegativeButton("Launch", new DialogInterface.OnClickListener() { // from class: com.bugtroid.Networking.1.25
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Intent LaunchIntent = Networking.this.getPackageManager().getLaunchIntentForPackage("com.overlook.android.fing");
                            Networking.this.startActivity(LaunchIntent);
                        }
                    });
                    alertDialog52.show();
                    return;
                case 5:
                    if (Networking.this.estado[5].equals("Status: Not installed")) {
                        AlertDialog.Builder alertDialog6 = new AlertDialog.Builder(Networking.this);
                        alertDialog6.setTitle("Ipv6 and More Actions...");
                        alertDialog6.setMessage("What do you want?");
                        alertDialog6.setIcon(R.drawable.ipv6andmore);
                        alertDialog6.setNeutralButton("Install", new AnonymousClass26());
                        alertDialog6.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.Networking.1.27
                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(DialogInterface dialog, int which) {
                                Networking.this.startActivity(new Intent("android.intent.action.INFO_IPV6"));
                            }
                        });
                        alertDialog6.show();
                        return;
                    }
                    AlertDialog.Builder alertDialog62 = new AlertDialog.Builder(Networking.this);
                    alertDialog62.setTitle("Ipv6 and More Actions...");
                    alertDialog62.setMessage("What do you want?");
                    alertDialog62.setIcon(R.drawable.ipv6andmore);
                    alertDialog62.setNeutralButton("Uninstall", new DialogInterface.OnClickListener() { // from class: com.bugtroid.Networking.1.28
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Uri packageURI = Uri.parse("package:com.tsts.ipv6");
                            Intent uninstallIntent = new Intent("android.intent.action.DELETE", packageURI);
                            Networking.this.startActivity(uninstallIntent);
                        }
                    });
                    alertDialog62.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.Networking.1.29
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Networking.this.startActivity(new Intent("android.intent.action.INFO_IPV6"));
                        }
                    });
                    alertDialog62.setNegativeButton("Launch", new DialogInterface.OnClickListener() { // from class: com.bugtroid.Networking.1.30
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Intent LaunchIntent = Networking.this.getPackageManager().getLaunchIntentForPackage("com.tsts.ipv6");
                            Networking.this.startActivity(LaunchIntent);
                        }
                    });
                    alertDialog62.show();
                    return;
                case 6:
                    if (Networking.this.estado[6].equals("Status: Not installed")) {
                        AlertDialog.Builder alertDialog7 = new AlertDialog.Builder(Networking.this);
                        alertDialog7.setTitle("Eznetscan Actions...");
                        alertDialog7.setMessage("What do you want?");
                        alertDialog7.setIcon(R.drawable.eznetscan);
                        alertDialog7.setNeutralButton("Install", new AnonymousClass31());
                        alertDialog7.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.Networking.1.32
                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(DialogInterface dialog, int which) {
                                Networking.this.startActivity(new Intent("android.intent.action.INFO_EZNETSCAN"));
                            }
                        });
                        alertDialog7.show();
                        return;
                    }
                    AlertDialog.Builder alertDialog72 = new AlertDialog.Builder(Networking.this);
                    alertDialog72.setTitle("Eznetscan Actions...");
                    alertDialog72.setMessage("What do you want?");
                    alertDialog72.setIcon(R.drawable.eznetscan);
                    alertDialog72.setNeutralButton("Uninstall", new DialogInterface.OnClickListener() { // from class: com.bugtroid.Networking.1.33
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Uri packageURI = Uri.parse("package:com.vrsspl.eznetscan");
                            Intent uninstallIntent = new Intent("android.intent.action.DELETE", packageURI);
                            Networking.this.startActivity(uninstallIntent);
                        }
                    });
                    alertDialog72.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.Networking.1.34
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Networking.this.startActivity(new Intent("android.intent.action.INFO_EZNETSCAN"));
                        }
                    });
                    alertDialog72.setNegativeButton("Launch", new DialogInterface.OnClickListener() { // from class: com.bugtroid.Networking.1.35
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Intent LaunchIntent = Networking.this.getPackageManager().getLaunchIntentForPackage("com.vrsspl.eznetscan");
                            Networking.this.startActivity(LaunchIntent);
                        }
                    });
                    alertDialog72.show();
                    return;
                case MotionEventCompat.ACTION_HOVER_MOVE /* 7 */:
                    if (Networking.this.estado[7].equals("Status: Not installed")) {
                        AlertDialog.Builder alertDialog8 = new AlertDialog.Builder(Networking.this);
                        alertDialog8.setTitle("Net Scan Actions...");
                        alertDialog8.setMessage("What do you want?");
                        alertDialog8.setIcon(R.drawable.netscan);
                        alertDialog8.setNeutralButton("Install", new AnonymousClass36());
                        alertDialog8.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.Networking.1.37
                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(DialogInterface dialog, int which) {
                                Networking.this.startActivity(new Intent("android.intent.action.INFO_NETSCAN"));
                            }
                        });
                        alertDialog8.show();
                        return;
                    }
                    AlertDialog.Builder alertDialog82 = new AlertDialog.Builder(Networking.this);
                    alertDialog82.setTitle("Net Scan Actions...");
                    alertDialog82.setMessage("What do you want?");
                    alertDialog82.setIcon(R.drawable.netscan);
                    alertDialog82.setNeutralButton("Uninstall", new DialogInterface.OnClickListener() { // from class: com.bugtroid.Networking.1.38
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Uri packageURI = Uri.parse("package:com.wwnd.netmapper");
                            Intent uninstallIntent = new Intent("android.intent.action.DELETE", packageURI);
                            Networking.this.startActivity(uninstallIntent);
                        }
                    });
                    alertDialog82.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.Networking.1.39
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Networking.this.startActivity(new Intent("android.intent.action.INFO_NETSCAN"));
                        }
                    });
                    alertDialog82.setNegativeButton("Launch", new DialogInterface.OnClickListener() { // from class: com.bugtroid.Networking.1.40
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Intent LaunchIntent = Networking.this.getPackageManager().getLaunchIntentForPackage("com.wwnd.netmapper");
                            Networking.this.startActivity(LaunchIntent);
                        }
                    });
                    alertDialog82.show();
                    return;
                case 8:
                    if (Networking.this.estado[8].equals("Status: Not installed")) {
                        AlertDialog.Builder alertDialog9 = new AlertDialog.Builder(Networking.this);
                        alertDialog9.setTitle("Network Discover Actions...");
                        alertDialog9.setMessage("What do you want?");
                        alertDialog9.setIcon(R.drawable.networkdiscover);
                        alertDialog9.setNeutralButton("Install", new AnonymousClass41());
                        alertDialog9.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.Networking.1.42
                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(DialogInterface dialog, int which) {
                                Networking.this.startActivity(new Intent("android.intent.action.INFO_NETWORKDISCOVER"));
                            }
                        });
                        alertDialog9.show();
                        return;
                    }
                    AlertDialog.Builder alertDialog92 = new AlertDialog.Builder(Networking.this);
                    alertDialog92.setTitle("Network Discover Actions...");
                    alertDialog92.setMessage("What do you want?");
                    alertDialog92.setIcon(R.drawable.networkdiscover);
                    alertDialog92.setNeutralButton("Uninstall", new DialogInterface.OnClickListener() { // from class: com.bugtroid.Networking.1.43
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Uri packageURI = Uri.parse("package:info.lamatricexiste.network");
                            Intent uninstallIntent = new Intent("android.intent.action.DELETE", packageURI);
                            Networking.this.startActivity(uninstallIntent);
                        }
                    });
                    alertDialog92.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.Networking.1.44
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Networking.this.startActivity(new Intent("android.intent.action.INFO_NETWORKDISCOVER"));
                        }
                    });
                    alertDialog92.setNegativeButton("Launch", new DialogInterface.OnClickListener() { // from class: com.bugtroid.Networking.1.45
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Intent LaunchIntent = Networking.this.getPackageManager().getLaunchIntentForPackage("info.lamatricexiste.network");
                            Networking.this.startActivity(LaunchIntent);
                        }
                    });
                    alertDialog92.show();
                    return;
                case MotionEventCompat.ACTION_HOVER_ENTER /* 9 */:
                    if (Networking.this.estado[9].equals("Status: Not installed")) {
                        AlertDialog.Builder alertDialog10 = new AlertDialog.Builder(Networking.this);
                        alertDialog10.setTitle("AndFTP Actions...");
                        alertDialog10.setMessage("What do you want?");
                        alertDialog10.setIcon(R.drawable.andftp);
                        alertDialog10.setNeutralButton("Install", new AnonymousClass46());
                        alertDialog10.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.Networking.1.47
                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(DialogInterface dialog, int which) {
                                Networking.this.startActivity(new Intent("android.intent.action.INFO_ANDFTP"));
                            }
                        });
                        alertDialog10.show();
                        return;
                    }
                    AlertDialog.Builder alertDialog102 = new AlertDialog.Builder(Networking.this);
                    alertDialog102.setTitle("AndFTP Actions...");
                    alertDialog102.setMessage("What do you want?");
                    alertDialog102.setIcon(R.drawable.andftp);
                    alertDialog102.setNeutralButton("Uninstall", new DialogInterface.OnClickListener() { // from class: com.bugtroid.Networking.1.48
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Uri packageURI = Uri.parse("package:lysesoft.andftp");
                            Intent uninstallIntent = new Intent("android.intent.action.DELETE", packageURI);
                            Networking.this.startActivity(uninstallIntent);
                        }
                    });
                    alertDialog102.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.Networking.1.49
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Networking.this.startActivity(new Intent("android.intent.action.INFO_ANDFTP"));
                        }
                    });
                    alertDialog102.setNegativeButton("Launch", new DialogInterface.OnClickListener() { // from class: com.bugtroid.Networking.1.50
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Intent LaunchIntent = Networking.this.getPackageManager().getLaunchIntentForPackage("lysesoft.andftp");
                            Networking.this.startActivity(LaunchIntent);
                        }
                    });
                    alertDialog102.show();
                    return;
                case MotionEventCompat.ACTION_HOVER_EXIT /* 10 */:
                    if (Networking.this.estado[10].equals("Status: Not installed")) {
                        AlertDialog.Builder alertDialog11 = new AlertDialog.Builder(Networking.this);
                        alertDialog11.setTitle("AndSMB Actions...");
                        alertDialog11.setMessage("What do you want?");
                        alertDialog11.setIcon(R.drawable.andsmb);
                        alertDialog11.setNeutralButton("Install", new AnonymousClass51());
                        alertDialog11.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.Networking.1.52
                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(DialogInterface dialog, int which) {
                                Networking.this.startActivity(new Intent("android.intent.action.INFO_ANDSMB"));
                            }
                        });
                        alertDialog11.show();
                        return;
                    }
                    AlertDialog.Builder alertDialog112 = new AlertDialog.Builder(Networking.this);
                    alertDialog112.setTitle("AndSMB Actions...");
                    alertDialog112.setMessage("What do you want?");
                    alertDialog112.setIcon(R.drawable.andsmb);
                    alertDialog112.setNeutralButton("Uninstall", new DialogInterface.OnClickListener() { // from class: com.bugtroid.Networking.1.53
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Uri packageURI = Uri.parse("package:lysesoft.andsmb");
                            Intent uninstallIntent = new Intent("android.intent.action.DELETE", packageURI);
                            Networking.this.startActivity(uninstallIntent);
                        }
                    });
                    alertDialog112.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.Networking.1.54
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Networking.this.startActivity(new Intent("android.intent.action.INFO_ANDSMB"));
                        }
                    });
                    alertDialog112.setNegativeButton("Launch", new DialogInterface.OnClickListener() { // from class: com.bugtroid.Networking.1.55
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Intent LaunchIntent = Networking.this.getPackageManager().getLaunchIntentForPackage("lysesoft.andsmb");
                            Networking.this.startActivity(LaunchIntent);
                        }
                    });
                    alertDialog112.show();
                    return;
                case 11:
                    if (Networking.this.estado[11].equals("Status: Not installed")) {
                        AlertDialog.Builder alertDialog122 = new AlertDialog.Builder(Networking.this);
                        alertDialog122.setTitle("Landroid Actions...");
                        alertDialog122.setMessage("What do you want?");
                        alertDialog122.setIcon(R.drawable.landroid);
                        alertDialog122.setNeutralButton("Install", new AnonymousClass56());
                        alertDialog122.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.Networking.1.57
                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(DialogInterface dialog, int which) {
                                Networking.this.startActivity(new Intent("android.intent.action.INFO_LANDROID"));
                            }
                        });
                        alertDialog122.show();
                        return;
                    }
                    AlertDialog.Builder alertDialog123 = new AlertDialog.Builder(Networking.this);
                    alertDialog123.setTitle("Landroid Actions...");
                    alertDialog123.setMessage("What do you want?");
                    alertDialog123.setIcon(R.drawable.landroid);
                    alertDialog123.setNeutralButton("Uninstall", new DialogInterface.OnClickListener() { // from class: com.bugtroid.Networking.1.58
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Uri packageURI = Uri.parse("package:net.fidanov.landroid");
                            Intent uninstallIntent = new Intent("android.intent.action.DELETE", packageURI);
                            Networking.this.startActivity(uninstallIntent);
                        }
                    });
                    alertDialog123.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.Networking.1.59
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Networking.this.startActivity(new Intent("android.intent.action.INFO_LANDROID"));
                        }
                    });
                    alertDialog123.setNegativeButton("Launch", new DialogInterface.OnClickListener() { // from class: com.bugtroid.Networking.1.60
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Intent LaunchIntent = Networking.this.getPackageManager().getLaunchIntentForPackage("net.fidanov.landroid");
                            Networking.this.startActivity(LaunchIntent);
                        }
                    });
                    alertDialog123.show();
                    return;
                case 12:
                    if (Networking.this.estado[12].equals("Status: Not installed")) {
                        AlertDialog.Builder alertDialog13 = new AlertDialog.Builder(Networking.this);
                        alertDialog13.setTitle(" Wake On Lan Actions...");
                        alertDialog13.setMessage("What do you want?");
                        alertDialog13.setIcon(R.drawable.wakeonlan);
                        alertDialog13.setNeutralButton("Install", new AnonymousClass61());
                        alertDialog13.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.Networking.1.62
                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(DialogInterface dialog, int which) {
                                Networking.this.startActivity(new Intent("android.intent.action.INFO_WAKEONLAN"));
                            }
                        });
                        alertDialog13.show();
                        return;
                    }
                    AlertDialog.Builder alertDialog132 = new AlertDialog.Builder(Networking.this);
                    alertDialog132.setTitle(" Wake On Lan Actions...");
                    alertDialog132.setMessage("What do you want?");
                    alertDialog132.setIcon(R.drawable.wakeonlan);
                    alertDialog132.setNeutralButton("Uninstall", new DialogInterface.OnClickListener() { // from class: com.bugtroid.Networking.1.63
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Uri packageURI = Uri.parse("package:net.mafro.android.wakeonlan");
                            Intent uninstallIntent = new Intent("android.intent.action.DELETE", packageURI);
                            Networking.this.startActivity(uninstallIntent);
                        }
                    });
                    alertDialog132.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.Networking.1.64
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Networking.this.startActivity(new Intent("android.intent.action.INFO_WAKEONLAN"));
                        }
                    });
                    alertDialog132.setNegativeButton("Launch", new DialogInterface.OnClickListener() { // from class: com.bugtroid.Networking.1.65
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Intent LaunchIntent = Networking.this.getPackageManager().getLaunchIntentForPackage("net.mafro.android.wakeonlan");
                            Networking.this.startActivity(LaunchIntent);
                        }
                    });
                    alertDialog132.show();
                    return;
                case 13:
                    if (Networking.this.estado[13].equals("Status: Not installed")) {
                        AlertDialog.Builder alertDialog14 = new AlertDialog.Builder(Networking.this);
                        alertDialog14.setTitle("ConnectBot Actions...");
                        alertDialog14.setMessage("What do you want?");
                        alertDialog14.setIcon(R.drawable.connectbot);
                        alertDialog14.setNeutralButton("Install", new AnonymousClass66());
                        alertDialog14.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.Networking.1.67
                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(DialogInterface dialog, int which) {
                                Networking.this.startActivity(new Intent("android.intent.action.INFO_CONNECTBOT"));
                            }
                        });
                        alertDialog14.show();
                        return;
                    }
                    AlertDialog.Builder alertDialog142 = new AlertDialog.Builder(Networking.this);
                    alertDialog142.setTitle("ConnectBot Actions...");
                    alertDialog142.setMessage("What do you want?");
                    alertDialog142.setIcon(R.drawable.connectbot);
                    alertDialog142.setNeutralButton("Uninstall", new DialogInterface.OnClickListener() { // from class: com.bugtroid.Networking.1.68
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Uri packageURI = Uri.parse("package:org.connectbot");
                            Intent uninstallIntent = new Intent("android.intent.action.DELETE", packageURI);
                            Networking.this.startActivity(uninstallIntent);
                        }
                    });
                    alertDialog142.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.Networking.1.69
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Networking.this.startActivity(new Intent("android.intent.action.INFO_CONNECTBOT"));
                        }
                    });
                    alertDialog142.setNegativeButton("Launch", new DialogInterface.OnClickListener() { // from class: com.bugtroid.Networking.1.70
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Intent LaunchIntent = Networking.this.getPackageManager().getLaunchIntentForPackage("org.connectbot");
                            Networking.this.startActivity(LaunchIntent);
                        }
                    });
                    alertDialog142.show();
                    return;
                case 14:
                    if (Networking.this.estado[14].equals("Status: Not installed")) {
                        AlertDialog.Builder alertDialog15 = new AlertDialog.Builder(Networking.this);
                        alertDialog15.setTitle("SSHtunel Actions...");
                        alertDialog15.setMessage("What do you want?");
                        alertDialog15.setIcon(R.drawable.sshtunel);
                        alertDialog15.setNeutralButton("Install", new AnonymousClass71());
                        alertDialog15.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.Networking.1.72
                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(DialogInterface dialog, int which) {
                                Networking.this.startActivity(new Intent("android.intent.action.INFO_SSHTUNNEL"));
                            }
                        });
                        alertDialog15.show();
                        return;
                    }
                    AlertDialog.Builder alertDialog152 = new AlertDialog.Builder(Networking.this);
                    alertDialog152.setTitle("SSHtunel Actions...");
                    alertDialog152.setMessage("What do you want?");
                    alertDialog152.setIcon(R.drawable.sshtunel);
                    alertDialog152.setNeutralButton("Uninstall", new DialogInterface.OnClickListener() { // from class: com.bugtroid.Networking.1.73
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Uri packageURI = Uri.parse("package:org.sshtunnel");
                            Intent uninstallIntent = new Intent("android.intent.action.DELETE", packageURI);
                            Networking.this.startActivity(uninstallIntent);
                        }
                    });
                    alertDialog152.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.Networking.1.74
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Networking.this.startActivity(new Intent("android.intent.action.INFO_SSHTUNNEL"));
                        }
                    });
                    alertDialog152.setNegativeButton("Launch", new DialogInterface.OnClickListener() { // from class: com.bugtroid.Networking.1.75
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Intent LaunchIntent = Networking.this.getPackageManager().getLaunchIntentForPackage("org.sshtunnel");
                            Networking.this.startActivity(LaunchIntent);
                        }
                    });
                    alertDialog152.show();
                    return;
                case ViewDragHelper.EDGE_ALL /* 15 */:
                    if (Networking.this.estado[15].equals("Status: Not installed")) {
                        AlertDialog.Builder alertDialog16 = new AlertDialog.Builder(Networking.this);
                        alertDialog16.setTitle("Firebind Actions...");
                        alertDialog16.setMessage("What do you want?");
                        alertDialog16.setIcon(R.drawable.firebind);
                        alertDialog16.setNeutralButton("Install", new AnonymousClass76());
                        alertDialog16.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.Networking.1.77
                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(DialogInterface dialog, int which) {
                                Networking.this.startActivity(new Intent("android.intent.action.INFO_FIREBIND"));
                            }
                        });
                        alertDialog16.show();
                        return;
                    }
                    AlertDialog.Builder alertDialog162 = new AlertDialog.Builder(Networking.this);
                    alertDialog162.setTitle("Firebind Actions...");
                    alertDialog162.setMessage("What do you want?");
                    alertDialog162.setIcon(R.drawable.firebind);
                    alertDialog162.setNeutralButton("Uninstall", new DialogInterface.OnClickListener() { // from class: com.bugtroid.Networking.1.78
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Uri packageURI = Uri.parse("package:com.firebind.android");
                            Intent uninstallIntent = new Intent("android.intent.action.DELETE", packageURI);
                            Networking.this.startActivity(uninstallIntent);
                        }
                    });
                    alertDialog162.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.Networking.1.79
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Networking.this.startActivity(new Intent("android.intent.action.INFO_FIREBIND"));
                        }
                    });
                    alertDialog162.setNegativeButton("Launch", new DialogInterface.OnClickListener() { // from class: com.bugtroid.Networking.1.80
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Intent LaunchIntent = Networking.this.getPackageManager().getLaunchIntentForPackage("com.firebind.android");
                            Networking.this.startActivity(LaunchIntent);
                        }
                    });
                    alertDialog162.show();
                    return;
                case 16:
                    if (Networking.this.estado[16].equals("Status: Not installed")) {
                        AlertDialog.Builder alertDialog17 = new AlertDialog.Builder(Networking.this);
                        alertDialog17.setTitle("Connect SQL Actions...");
                        alertDialog17.setMessage("What do you want?");
                        alertDialog17.setIcon(R.drawable.connectsql);
                        alertDialog17.setNeutralButton("Install", new AnonymousClass81());
                        alertDialog17.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.Networking.1.82
                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(DialogInterface dialog, int which) {
                                Networking.this.startActivity(new Intent("android.intent.action.INFO_CONNECTSQL"));
                            }
                        });
                        alertDialog17.show();
                        return;
                    }
                    AlertDialog.Builder alertDialog172 = new AlertDialog.Builder(Networking.this);
                    alertDialog172.setTitle("Connect SQL Actions...");
                    alertDialog172.setMessage("What do you want?");
                    alertDialog172.setIcon(R.drawable.connectsql);
                    alertDialog172.setNeutralButton("Uninstall", new DialogInterface.OnClickListener() { // from class: com.bugtroid.Networking.1.83
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Uri packageURI = Uri.parse("package:me.jromero.connect2sql");
                            Intent uninstallIntent = new Intent("android.intent.action.DELETE", packageURI);
                            Networking.this.startActivity(uninstallIntent);
                        }
                    });
                    alertDialog172.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.Networking.1.84
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Networking.this.startActivity(new Intent("android.intent.action.INFO_CONNECTSQL"));
                        }
                    });
                    alertDialog172.setNegativeButton("Launch", new DialogInterface.OnClickListener() { // from class: com.bugtroid.Networking.1.85
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Intent LaunchIntent = Networking.this.getPackageManager().getLaunchIntentForPackage("me.jromero.connect2sql");
                            Networking.this.startActivity(LaunchIntent);
                        }
                    });
                    alertDialog172.show();
                    return;
                case 17:
                    if (Networking.this.estado[17].equals("Status: Not installed")) {
                        AlertDialog.Builder alertDialog18 = new AlertDialog.Builder(Networking.this);
                        alertDialog18.setTitle("MAMSoft whois Actions...");
                        alertDialog18.setMessage("What do you want?");
                        alertDialog18.setIcon(R.drawable.whois);
                        alertDialog18.setNeutralButton("Install", new AnonymousClass86());
                        alertDialog18.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.Networking.1.87
                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(DialogInterface dialog, int which) {
                                Networking.this.startActivity(new Intent("android.intent.action.INFO_MAMSOFT"));
                            }
                        });
                        alertDialog18.show();
                        return;
                    }
                    AlertDialog.Builder alertDialog182 = new AlertDialog.Builder(Networking.this);
                    alertDialog182.setTitle("MAMSoft whois Actions...");
                    alertDialog182.setMessage("What do you want?");
                    alertDialog182.setIcon(R.drawable.whois);
                    alertDialog182.setNeutralButton("Uninstall", new DialogInterface.OnClickListener() { // from class: com.bugtroid.Networking.1.88
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Uri packageURI = Uri.parse("package:com.mamsoft.whois");
                            Intent uninstallIntent = new Intent("android.intent.action.DELETE", packageURI);
                            Networking.this.startActivity(uninstallIntent);
                        }
                    });
                    alertDialog182.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.Networking.1.89
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Networking.this.startActivity(new Intent("android.intent.action.INFO_MAMSOFT"));
                        }
                    });
                    alertDialog182.setNegativeButton("Launch", new DialogInterface.OnClickListener() { // from class: com.bugtroid.Networking.1.90
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Intent LaunchIntent = Networking.this.getPackageManager().getLaunchIntentForPackage("com.mamsoft.whois");
                            Networking.this.startActivity(LaunchIntent);
                        }
                    });
                    alertDialog182.show();
                    return;
                case 18:
                    if (Networking.this.estado[18].equals("Status: Not installed")) {
                        AlertDialog.Builder alertDialog19 = new AlertDialog.Builder(Networking.this);
                        alertDialog19.setTitle("HTTPing Actions...");
                        alertDialog19.setMessage("What do you want?");
                        alertDialog19.setIcon(R.drawable.httpping);
                        alertDialog19.setNeutralButton("Install", new AnonymousClass91());
                        alertDialog19.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.Networking.1.92
                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(DialogInterface dialog, int which) {
                                Networking.this.startActivity(new Intent("android.intent.action.INFO_HTTPING"));
                            }
                        });
                        alertDialog19.show();
                        return;
                    }
                    AlertDialog.Builder alertDialog192 = new AlertDialog.Builder(Networking.this);
                    alertDialog192.setTitle("HTTPing Actions...");
                    alertDialog192.setMessage("What do you want?");
                    alertDialog192.setIcon(R.drawable.httpping);
                    alertDialog192.setNeutralButton("Uninstall", new DialogInterface.OnClickListener() { // from class: com.bugtroid.Networking.1.93
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Uri packageURI = Uri.parse("package:com.vanheusden.HTTPing");
                            Intent uninstallIntent = new Intent("android.intent.action.DELETE", packageURI);
                            Networking.this.startActivity(uninstallIntent);
                        }
                    });
                    alertDialog192.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.Networking.1.94
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Networking.this.startActivity(new Intent("android.intent.action.INFO_HTTPING"));
                        }
                    });
                    alertDialog192.setNegativeButton("Launch", new DialogInterface.OnClickListener() { // from class: com.bugtroid.Networking.1.95
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Intent LaunchIntent = Networking.this.getPackageManager().getLaunchIntentForPackage("com.vanheusden.HTTPing");
                            Networking.this.startActivity(LaunchIntent);
                        }
                    });
                    alertDialog192.show();
                    return;
                case TimeUtils.HUNDRED_DAY_FIELD_LEN /* 19 */:
                    if (Networking.this.estado[19].equals("Status: Not installed")) {
                        AlertDialog.Builder alertDialog20 = new AlertDialog.Builder(Networking.this);
                        alertDialog20.setTitle("Port Forwarder Actions...");
                        alertDialog20.setMessage("What do you want?");
                        alertDialog20.setIcon(R.drawable.port);
                        alertDialog20.setNeutralButton("Install", new AnonymousClass96());
                        alertDialog20.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.Networking.1.97
                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(DialogInterface dialog, int which) {
                                Networking.this.startActivity(new Intent("android.intent.action.INFO_PORTFORWARDER"));
                            }
                        });
                        alertDialog20.show();
                        return;
                    }
                    AlertDialog.Builder alertDialog202 = new AlertDialog.Builder(Networking.this);
                    alertDialog202.setTitle("Port Forwarder Actions...");
                    alertDialog202.setMessage("What do you want?");
                    alertDialog202.setIcon(R.drawable.port);
                    alertDialog202.setNeutralButton("Uninstall", new DialogInterface.OnClickListener() { // from class: com.bugtroid.Networking.1.98
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Uri packageURI = Uri.parse("package:at.bherbst.net");
                            Intent uninstallIntent = new Intent("android.intent.action.DELETE", packageURI);
                            Networking.this.startActivity(uninstallIntent);
                        }
                    });
                    alertDialog202.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.Networking.1.99
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Networking.this.startActivity(new Intent("android.intent.action.INFO_PORTFORWARDER"));
                        }
                    });
                    alertDialog202.setNegativeButton("Launch", new DialogInterface.OnClickListener() { // from class: com.bugtroid.Networking.1.100
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Intent LaunchIntent = Networking.this.getPackageManager().getLaunchIntentForPackage("at.bherbst.net");
                            Networking.this.startActivity(LaunchIntent);
                        }
                    });
                    alertDialog202.show();
                    return;
                default:
                    return;
            }
        }

        /* renamed from: com.bugtroid.Networking$1$1  reason: invalid class name and collision with other inner class name */
        /* loaded from: classes.dex */
        class DialogInterface$OnClickListenerC00001 implements DialogInterface.OnClickListener {
            DialogInterface$OnClickListenerC00001() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                File getcache = Networking.this.getCacheDir();
                Networking.this.cachedir1 = getcache.getAbsolutePath();
                Networking.this.dlDialog1 = new ProgressDialog(Networking.this);
                Networking.this.dlDialog1.setProgressStyle(0);
                Networking.this.dlDialog1.setTitle("Downloading Wireless tether");
                Networking.this.dlDialog1.setMessage("Connecting");
                Networking.this.dlDialog1.show();
                new Thread(new Runnable() { // from class: com.bugtroid.Networking.1.1.1
                    @Override // java.lang.Runnable
                    public void run() {
                        String filePath = Networking.this.path1;
                        final int ByteWritten = 0;
                        try {
                            URL fileUrl = new URL(Networking.this.inet1);
                            URLConnection URLConn = fileUrl.openConnection();
                            InputStream is = URLConn.getInputStream();
                            String fileName = Networking.this.inet1.substring(Networking.this.inet1.lastIndexOf("/") + 1);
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
                                        Networking.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.Networking.1.1.1.2
                                            @Override // java.lang.Runnable
                                            public void run() {
                                                Networking.this.dlDialog1.setTitle("Starting...");
                                            }
                                        });
                                        is.close();
                                        os.flush();
                                        os.close();
                                        Thread.sleep(200L);
                                        Networking.this.dlDialog1.dismiss();
                                        Intent intent = new Intent("android.intent.action.VIEW");
                                        intent.setDataAndType(Uri.fromFile(new File(abs)), "application/vnd.android.package-archive");
                                        Networking.this.startActivity(intent);
                                        Networking.this.finish();
                                        return;
                                    }
                                    os.write(buf, 0, ByteRead);
                                    ByteWritten += ByteRead;
                                    Networking.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.Networking.1.1.1.1
                                        @Override // java.lang.Runnable
                                        public void run() {
                                            Networking.this.dlDialog1.setMessage(ByteWritten + " Bytes");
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

        /* renamed from: com.bugtroid.Networking$1$6  reason: invalid class name */
        /* loaded from: classes.dex */
        class AnonymousClass6 implements DialogInterface.OnClickListener {
            AnonymousClass6() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                File getcache = Networking.this.getCacheDir();
                Networking.this.cachedir2 = getcache.getAbsolutePath();
                Networking.this.dlDialog2 = new ProgressDialog(Networking.this);
                Networking.this.dlDialog2.setProgressStyle(0);
                Networking.this.dlDialog2.setTitle("Downloading  Network port database");
                Networking.this.dlDialog2.setMessage("Connecting");
                Networking.this.dlDialog2.show();
                new Thread(new Runnable() { // from class: com.bugtroid.Networking.1.6.1
                    @Override // java.lang.Runnable
                    public void run() {
                        String filePath = Networking.this.path2;
                        final int ByteWritten = 0;
                        try {
                            URL fileUrl = new URL(Networking.this.inet2);
                            URLConnection URLConn = fileUrl.openConnection();
                            InputStream is = URLConn.getInputStream();
                            String fileName = Networking.this.inet2.substring(Networking.this.inet2.lastIndexOf("/") + 1);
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
                                        Networking.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.Networking.1.6.1.2
                                            @Override // java.lang.Runnable
                                            public void run() {
                                                Networking.this.dlDialog2.setTitle("Starting...");
                                            }
                                        });
                                        is.close();
                                        os.flush();
                                        os.close();
                                        Thread.sleep(200L);
                                        Networking.this.dlDialog2.dismiss();
                                        Intent intent = new Intent("android.intent.action.VIEW");
                                        intent.setDataAndType(Uri.fromFile(new File(abs)), "application/vnd.android.package-archive");
                                        Networking.this.startActivity(intent);
                                        Networking.this.finish();
                                        return;
                                    }
                                    os.write(buf, 0, ByteRead);
                                    ByteWritten += ByteRead;
                                    Networking.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.Networking.1.6.1.1
                                        @Override // java.lang.Runnable
                                        public void run() {
                                            Networking.this.dlDialog2.setMessage(ByteWritten + " Bytes");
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

        /* renamed from: com.bugtroid.Networking$1$11  reason: invalid class name */
        /* loaded from: classes.dex */
        class AnonymousClass11 implements DialogInterface.OnClickListener {
            AnonymousClass11() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                File getcache = Networking.this.getCacheDir();
                Networking.this.cachedir3 = getcache.getAbsolutePath();
                Networking.this.dlDialog3 = new ProgressDialog(Networking.this);
                Networking.this.dlDialog3.setProgressStyle(0);
                Networking.this.dlDialog3.setTitle("Downloading aNmap");
                Networking.this.dlDialog3.setMessage("Connecting");
                Networking.this.dlDialog3.show();
                new Thread(new Runnable() { // from class: com.bugtroid.Networking.1.11.1
                    @Override // java.lang.Runnable
                    public void run() {
                        String filePath = Networking.this.path3;
                        final int ByteWritten = 0;
                        try {
                            URL fileUrl = new URL(Networking.this.inet3);
                            URLConnection URLConn = fileUrl.openConnection();
                            InputStream is = URLConn.getInputStream();
                            String fileName = Networking.this.inet3.substring(Networking.this.inet3.lastIndexOf("/") + 1);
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
                                        Networking.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.Networking.1.11.1.2
                                            @Override // java.lang.Runnable
                                            public void run() {
                                                Networking.this.dlDialog3.setTitle("Starting...");
                                            }
                                        });
                                        is.close();
                                        os.flush();
                                        os.close();
                                        Thread.sleep(200L);
                                        Networking.this.dlDialog3.dismiss();
                                        Intent intent = new Intent("android.intent.action.VIEW");
                                        intent.setDataAndType(Uri.fromFile(new File(abs)), "application/vnd.android.package-archive");
                                        Networking.this.startActivity(intent);
                                        Networking.this.finish();
                                        return;
                                    }
                                    os.write(buf, 0, ByteRead);
                                    ByteWritten += ByteRead;
                                    Networking.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.Networking.1.11.1.1
                                        @Override // java.lang.Runnable
                                        public void run() {
                                            Networking.this.dlDialog3.setMessage(ByteWritten + " Bytes");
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

        /* renamed from: com.bugtroid.Networking$1$16  reason: invalid class name */
        /* loaded from: classes.dex */
        class AnonymousClass16 implements DialogInterface.OnClickListener {
            AnonymousClass16() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                File getcache = Networking.this.getCacheDir();
                Networking.this.cachedir4 = getcache.getAbsolutePath();
                Networking.this.dlDialog4 = new ProgressDialog(Networking.this);
                Networking.this.dlDialog4.setProgressStyle(0);
                Networking.this.dlDialog4.setTitle("Downloading foxfi");
                Networking.this.dlDialog4.setMessage("Connecting");
                Networking.this.dlDialog4.show();
                new Thread(new Runnable() { // from class: com.bugtroid.Networking.1.16.1
                    @Override // java.lang.Runnable
                    public void run() {
                        String filePath = Networking.this.path4;
                        final int ByteWritten = 0;
                        try {
                            URL fileUrl = new URL(Networking.this.inet4);
                            URLConnection URLConn = fileUrl.openConnection();
                            InputStream is = URLConn.getInputStream();
                            String fileName = Networking.this.inet4.substring(Networking.this.inet4.lastIndexOf("/") + 1);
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
                                        Networking.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.Networking.1.16.1.2
                                            @Override // java.lang.Runnable
                                            public void run() {
                                                Networking.this.dlDialog4.setTitle("Starting...");
                                            }
                                        });
                                        is.close();
                                        os.flush();
                                        os.close();
                                        Thread.sleep(200L);
                                        Networking.this.dlDialog4.dismiss();
                                        Intent intent = new Intent("android.intent.action.VIEW");
                                        intent.setDataAndType(Uri.fromFile(new File(abs)), "application/vnd.android.package-archive");
                                        Networking.this.startActivity(intent);
                                        Networking.this.finish();
                                        return;
                                    }
                                    os.write(buf, 0, ByteRead);
                                    ByteWritten += ByteRead;
                                    Networking.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.Networking.1.16.1.1
                                        @Override // java.lang.Runnable
                                        public void run() {
                                            Networking.this.dlDialog4.setMessage(ByteWritten + " Bytes");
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

        /* renamed from: com.bugtroid.Networking$1$21  reason: invalid class name */
        /* loaded from: classes.dex */
        class AnonymousClass21 implements DialogInterface.OnClickListener {
            AnonymousClass21() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                File getcache = Networking.this.getCacheDir();
                Networking.this.cachedir5 = getcache.getAbsolutePath();
                Networking.this.dlDialog5 = new ProgressDialog(Networking.this);
                Networking.this.dlDialog5.setProgressStyle(0);
                Networking.this.dlDialog5.setTitle("Downloading Fing");
                Networking.this.dlDialog5.setMessage("Connecting");
                Networking.this.dlDialog5.show();
                new Thread(new Runnable() { // from class: com.bugtroid.Networking.1.21.1
                    @Override // java.lang.Runnable
                    public void run() {
                        String filePath = Networking.this.path5;
                        final int ByteWritten = 0;
                        try {
                            URL fileUrl = new URL(Networking.this.inet5);
                            URLConnection URLConn = fileUrl.openConnection();
                            InputStream is = URLConn.getInputStream();
                            String fileName = Networking.this.inet5.substring(Networking.this.inet5.lastIndexOf("/") + 1);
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
                                        Networking.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.Networking.1.21.1.2
                                            @Override // java.lang.Runnable
                                            public void run() {
                                                Networking.this.dlDialog5.setTitle("Starting...");
                                            }
                                        });
                                        is.close();
                                        os.flush();
                                        os.close();
                                        Thread.sleep(200L);
                                        Networking.this.dlDialog5.dismiss();
                                        Intent intent = new Intent("android.intent.action.VIEW");
                                        intent.setDataAndType(Uri.fromFile(new File(abs)), "application/vnd.android.package-archive");
                                        Networking.this.startActivity(intent);
                                        Networking.this.finish();
                                        return;
                                    }
                                    os.write(buf, 0, ByteRead);
                                    ByteWritten += ByteRead;
                                    Networking.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.Networking.1.21.1.1
                                        @Override // java.lang.Runnable
                                        public void run() {
                                            Networking.this.dlDialog5.setMessage(ByteWritten + " Bytes");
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

        /* renamed from: com.bugtroid.Networking$1$26  reason: invalid class name */
        /* loaded from: classes.dex */
        class AnonymousClass26 implements DialogInterface.OnClickListener {
            AnonymousClass26() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                File getcache = Networking.this.getCacheDir();
                Networking.this.cachedir6 = getcache.getAbsolutePath();
                Networking.this.dlDialog6 = new ProgressDialog(Networking.this);
                Networking.this.dlDialog6.setProgressStyle(0);
                Networking.this.dlDialog6.setTitle("Downloading Ipv6 and More");
                Networking.this.dlDialog6.setMessage("Connecting");
                Networking.this.dlDialog6.show();
                new Thread(new Runnable() { // from class: com.bugtroid.Networking.1.26.1
                    @Override // java.lang.Runnable
                    public void run() {
                        String filePath = Networking.this.path6;
                        final int ByteWritten = 0;
                        try {
                            URL fileUrl = new URL(Networking.this.inet6);
                            URLConnection URLConn = fileUrl.openConnection();
                            InputStream is = URLConn.getInputStream();
                            String fileName = Networking.this.inet6.substring(Networking.this.inet6.lastIndexOf("/") + 1);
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
                                        Networking.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.Networking.1.26.1.2
                                            @Override // java.lang.Runnable
                                            public void run() {
                                                Networking.this.dlDialog6.setTitle("Starting...");
                                            }
                                        });
                                        is.close();
                                        os.flush();
                                        os.close();
                                        Thread.sleep(200L);
                                        Networking.this.dlDialog6.dismiss();
                                        Intent intent = new Intent("android.intent.action.VIEW");
                                        intent.setDataAndType(Uri.fromFile(new File(abs)), "application/vnd.android.package-archive");
                                        Networking.this.startActivity(intent);
                                        Networking.this.finish();
                                        return;
                                    }
                                    os.write(buf, 0, ByteRead);
                                    ByteWritten += ByteRead;
                                    Networking.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.Networking.1.26.1.1
                                        @Override // java.lang.Runnable
                                        public void run() {
                                            Networking.this.dlDialog6.setMessage(ByteWritten + " Bytes");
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

        /* renamed from: com.bugtroid.Networking$1$31  reason: invalid class name */
        /* loaded from: classes.dex */
        class AnonymousClass31 implements DialogInterface.OnClickListener {
            AnonymousClass31() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                File getcache = Networking.this.getCacheDir();
                Networking.this.cachedir7 = getcache.getAbsolutePath();
                Networking.this.dlDialog7 = new ProgressDialog(Networking.this);
                Networking.this.dlDialog7.setProgressStyle(0);
                Networking.this.dlDialog7.setTitle("Downloading Eznetscan");
                Networking.this.dlDialog7.setMessage("Connecting");
                Networking.this.dlDialog7.show();
                new Thread(new Runnable() { // from class: com.bugtroid.Networking.1.31.1
                    @Override // java.lang.Runnable
                    public void run() {
                        String filePath = Networking.this.path7;
                        final int ByteWritten = 0;
                        try {
                            URL fileUrl = new URL(Networking.this.inet7);
                            URLConnection URLConn = fileUrl.openConnection();
                            InputStream is = URLConn.getInputStream();
                            String fileName = Networking.this.inet7.substring(Networking.this.inet7.lastIndexOf("/") + 1);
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
                                        Networking.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.Networking.1.31.1.2
                                            @Override // java.lang.Runnable
                                            public void run() {
                                                Networking.this.dlDialog7.setTitle("Starting...");
                                            }
                                        });
                                        is.close();
                                        os.flush();
                                        os.close();
                                        Thread.sleep(200L);
                                        Networking.this.dlDialog7.dismiss();
                                        Intent intent = new Intent("android.intent.action.VIEW");
                                        intent.setDataAndType(Uri.fromFile(new File(abs)), "application/vnd.android.package-archive");
                                        Networking.this.startActivity(intent);
                                        Networking.this.finish();
                                        return;
                                    }
                                    os.write(buf, 0, ByteRead);
                                    ByteWritten += ByteRead;
                                    Networking.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.Networking.1.31.1.1
                                        @Override // java.lang.Runnable
                                        public void run() {
                                            Networking.this.dlDialog7.setMessage(ByteWritten + " Bytes");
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

        /* renamed from: com.bugtroid.Networking$1$36  reason: invalid class name */
        /* loaded from: classes.dex */
        class AnonymousClass36 implements DialogInterface.OnClickListener {
            AnonymousClass36() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                File getcache = Networking.this.getCacheDir();
                Networking.this.cachedir8 = getcache.getAbsolutePath();
                Networking.this.dlDialog8 = new ProgressDialog(Networking.this);
                Networking.this.dlDialog8.setProgressStyle(0);
                Networking.this.dlDialog8.setTitle("Downloading Net Scan");
                Networking.this.dlDialog8.setMessage("Connecting");
                Networking.this.dlDialog8.show();
                new Thread(new Runnable() { // from class: com.bugtroid.Networking.1.36.1
                    @Override // java.lang.Runnable
                    public void run() {
                        String filePath = Networking.this.path8;
                        final int ByteWritten = 0;
                        try {
                            URL fileUrl = new URL(Networking.this.inet8);
                            URLConnection URLConn = fileUrl.openConnection();
                            InputStream is = URLConn.getInputStream();
                            String fileName = Networking.this.inet8.substring(Networking.this.inet8.lastIndexOf("/") + 1);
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
                                        Networking.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.Networking.1.36.1.2
                                            @Override // java.lang.Runnable
                                            public void run() {
                                                Networking.this.dlDialog8.setTitle("Starting...");
                                            }
                                        });
                                        is.close();
                                        os.flush();
                                        os.close();
                                        Thread.sleep(200L);
                                        Networking.this.dlDialog8.dismiss();
                                        Intent intent = new Intent("android.intent.action.VIEW");
                                        intent.setDataAndType(Uri.fromFile(new File(abs)), "application/vnd.android.package-archive");
                                        Networking.this.startActivity(intent);
                                        Networking.this.finish();
                                        return;
                                    }
                                    os.write(buf, 0, ByteRead);
                                    ByteWritten += ByteRead;
                                    Networking.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.Networking.1.36.1.1
                                        @Override // java.lang.Runnable
                                        public void run() {
                                            Networking.this.dlDialog8.setMessage(ByteWritten + " Bytes");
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

        /* renamed from: com.bugtroid.Networking$1$41  reason: invalid class name */
        /* loaded from: classes.dex */
        class AnonymousClass41 implements DialogInterface.OnClickListener {
            AnonymousClass41() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                File getcache = Networking.this.getCacheDir();
                Networking.this.cachedir9 = getcache.getAbsolutePath();
                Networking.this.dlDialog9 = new ProgressDialog(Networking.this);
                Networking.this.dlDialog9.setProgressStyle(0);
                Networking.this.dlDialog9.setTitle("Downloading Network Discover");
                Networking.this.dlDialog9.setMessage("Connecting");
                Networking.this.dlDialog9.show();
                new Thread(new Runnable() { // from class: com.bugtroid.Networking.1.41.1
                    @Override // java.lang.Runnable
                    public void run() {
                        String filePath = Networking.this.path9;
                        final int ByteWritten = 0;
                        try {
                            URL fileUrl = new URL(Networking.this.inet9);
                            URLConnection URLConn = fileUrl.openConnection();
                            InputStream is = URLConn.getInputStream();
                            String fileName = Networking.this.inet9.substring(Networking.this.inet9.lastIndexOf("/") + 1);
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
                                        Networking.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.Networking.1.41.1.2
                                            @Override // java.lang.Runnable
                                            public void run() {
                                                Networking.this.dlDialog9.setTitle("Starting...");
                                            }
                                        });
                                        is.close();
                                        os.flush();
                                        os.close();
                                        Thread.sleep(200L);
                                        Networking.this.dlDialog9.dismiss();
                                        Intent intent = new Intent("android.intent.action.VIEW");
                                        intent.setDataAndType(Uri.fromFile(new File(abs)), "application/vnd.android.package-archive");
                                        Networking.this.startActivity(intent);
                                        Networking.this.finish();
                                        return;
                                    }
                                    os.write(buf, 0, ByteRead);
                                    ByteWritten += ByteRead;
                                    Networking.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.Networking.1.41.1.1
                                        @Override // java.lang.Runnable
                                        public void run() {
                                            Networking.this.dlDialog9.setMessage(ByteWritten + " Bytes");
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

        /* renamed from: com.bugtroid.Networking$1$46  reason: invalid class name */
        /* loaded from: classes.dex */
        class AnonymousClass46 implements DialogInterface.OnClickListener {
            AnonymousClass46() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                File getcache = Networking.this.getCacheDir();
                Networking.this.cachedir10 = getcache.getAbsolutePath();
                Networking.this.dlDialog10 = new ProgressDialog(Networking.this);
                Networking.this.dlDialog10.setProgressStyle(0);
                Networking.this.dlDialog10.setTitle("Downloading AndFTP");
                Networking.this.dlDialog10.setMessage("Connecting");
                Networking.this.dlDialog10.show();
                new Thread(new Runnable() { // from class: com.bugtroid.Networking.1.46.1
                    @Override // java.lang.Runnable
                    public void run() {
                        String filePath = Networking.this.path10;
                        final int ByteWritten = 0;
                        try {
                            URL fileUrl = new URL(Networking.this.inet10);
                            URLConnection URLConn = fileUrl.openConnection();
                            InputStream is = URLConn.getInputStream();
                            String fileName = Networking.this.inet10.substring(Networking.this.inet10.lastIndexOf("/") + 1);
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
                                        Networking.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.Networking.1.46.1.2
                                            @Override // java.lang.Runnable
                                            public void run() {
                                                Networking.this.dlDialog10.setTitle("Starting...");
                                            }
                                        });
                                        is.close();
                                        os.flush();
                                        os.close();
                                        Thread.sleep(200L);
                                        Networking.this.dlDialog10.dismiss();
                                        Intent intent = new Intent("android.intent.action.VIEW");
                                        intent.setDataAndType(Uri.fromFile(new File(abs)), "application/vnd.android.package-archive");
                                        Networking.this.startActivity(intent);
                                        Networking.this.finish();
                                        return;
                                    }
                                    os.write(buf, 0, ByteRead);
                                    ByteWritten += ByteRead;
                                    Networking.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.Networking.1.46.1.1
                                        @Override // java.lang.Runnable
                                        public void run() {
                                            Networking.this.dlDialog10.setMessage(ByteWritten + " Bytes");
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

        /* renamed from: com.bugtroid.Networking$1$51  reason: invalid class name */
        /* loaded from: classes.dex */
        class AnonymousClass51 implements DialogInterface.OnClickListener {
            AnonymousClass51() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                File getcache = Networking.this.getCacheDir();
                Networking.this.cachedir11 = getcache.getAbsolutePath();
                Networking.this.dlDialog11 = new ProgressDialog(Networking.this);
                Networking.this.dlDialog11.setProgressStyle(0);
                Networking.this.dlDialog11.setTitle("Downloading AndSMB");
                Networking.this.dlDialog11.setMessage("Connecting");
                Networking.this.dlDialog11.show();
                new Thread(new Runnable() { // from class: com.bugtroid.Networking.1.51.1
                    @Override // java.lang.Runnable
                    public void run() {
                        String filePath = Networking.this.path11;
                        final int ByteWritten = 0;
                        try {
                            URL fileUrl = new URL(Networking.this.inet11);
                            URLConnection URLConn = fileUrl.openConnection();
                            InputStream is = URLConn.getInputStream();
                            String fileName = Networking.this.inet11.substring(Networking.this.inet11.lastIndexOf("/") + 1);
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
                                        Networking.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.Networking.1.51.1.2
                                            @Override // java.lang.Runnable
                                            public void run() {
                                                Networking.this.dlDialog11.setTitle("Starting...");
                                            }
                                        });
                                        is.close();
                                        os.flush();
                                        os.close();
                                        Thread.sleep(200L);
                                        Networking.this.dlDialog11.dismiss();
                                        Intent intent = new Intent("android.intent.action.VIEW");
                                        intent.setDataAndType(Uri.fromFile(new File(abs)), "application/vnd.android.package-archive");
                                        Networking.this.startActivity(intent);
                                        Networking.this.finish();
                                        return;
                                    }
                                    os.write(buf, 0, ByteRead);
                                    ByteWritten += ByteRead;
                                    Networking.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.Networking.1.51.1.1
                                        @Override // java.lang.Runnable
                                        public void run() {
                                            Networking.this.dlDialog11.setMessage(ByteWritten + " Bytes");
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

        /* renamed from: com.bugtroid.Networking$1$56  reason: invalid class name */
        /* loaded from: classes.dex */
        class AnonymousClass56 implements DialogInterface.OnClickListener {
            AnonymousClass56() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                File getcache = Networking.this.getCacheDir();
                Networking.this.cachedir12 = getcache.getAbsolutePath();
                Networking.this.dlDialog12 = new ProgressDialog(Networking.this);
                Networking.this.dlDialog12.setProgressStyle(0);
                Networking.this.dlDialog12.setTitle("Downloading Landroid");
                Networking.this.dlDialog12.setMessage("Connecting");
                Networking.this.dlDialog12.show();
                new Thread(new Runnable() { // from class: com.bugtroid.Networking.1.56.1
                    @Override // java.lang.Runnable
                    public void run() {
                        String filePath = Networking.this.path12;
                        final int ByteWritten = 0;
                        try {
                            URL fileUrl = new URL(Networking.this.inet12);
                            URLConnection URLConn = fileUrl.openConnection();
                            InputStream is = URLConn.getInputStream();
                            String fileName = Networking.this.inet12.substring(Networking.this.inet12.lastIndexOf("/") + 1);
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
                                        Networking.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.Networking.1.56.1.2
                                            @Override // java.lang.Runnable
                                            public void run() {
                                                Networking.this.dlDialog12.setTitle("Starting...");
                                            }
                                        });
                                        is.close();
                                        os.flush();
                                        os.close();
                                        Thread.sleep(200L);
                                        Networking.this.dlDialog12.dismiss();
                                        Intent intent = new Intent("android.intent.action.VIEW");
                                        intent.setDataAndType(Uri.fromFile(new File(abs)), "application/vnd.android.package-archive");
                                        Networking.this.startActivity(intent);
                                        Networking.this.finish();
                                        return;
                                    }
                                    os.write(buf, 0, ByteRead);
                                    ByteWritten += ByteRead;
                                    Networking.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.Networking.1.56.1.1
                                        @Override // java.lang.Runnable
                                        public void run() {
                                            Networking.this.dlDialog12.setMessage(ByteWritten + " Bytes");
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

        /* renamed from: com.bugtroid.Networking$1$61  reason: invalid class name */
        /* loaded from: classes.dex */
        class AnonymousClass61 implements DialogInterface.OnClickListener {
            AnonymousClass61() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                File getcache = Networking.this.getCacheDir();
                Networking.this.cachedir13 = getcache.getAbsolutePath();
                Networking.this.dlDialog13 = new ProgressDialog(Networking.this);
                Networking.this.dlDialog13.setProgressStyle(0);
                Networking.this.dlDialog13.setTitle("Downloading  Wake On Lan");
                Networking.this.dlDialog13.setMessage("Connecting");
                Networking.this.dlDialog13.show();
                new Thread(new Runnable() { // from class: com.bugtroid.Networking.1.61.1
                    @Override // java.lang.Runnable
                    public void run() {
                        String filePath = Networking.this.path13;
                        final int ByteWritten = 0;
                        try {
                            URL fileUrl = new URL(Networking.this.inet13);
                            URLConnection URLConn = fileUrl.openConnection();
                            InputStream is = URLConn.getInputStream();
                            String fileName = Networking.this.inet13.substring(Networking.this.inet13.lastIndexOf("/") + 1);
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
                                        Networking.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.Networking.1.61.1.2
                                            @Override // java.lang.Runnable
                                            public void run() {
                                                Networking.this.dlDialog13.setTitle("Starting...");
                                            }
                                        });
                                        is.close();
                                        os.flush();
                                        os.close();
                                        Thread.sleep(200L);
                                        Networking.this.dlDialog13.dismiss();
                                        Intent intent = new Intent("android.intent.action.VIEW");
                                        intent.setDataAndType(Uri.fromFile(new File(abs)), "application/vnd.android.package-archive");
                                        Networking.this.startActivity(intent);
                                        Networking.this.finish();
                                        return;
                                    }
                                    os.write(buf, 0, ByteRead);
                                    ByteWritten += ByteRead;
                                    Networking.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.Networking.1.61.1.1
                                        @Override // java.lang.Runnable
                                        public void run() {
                                            Networking.this.dlDialog13.setMessage(ByteWritten + " Bytes");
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

        /* renamed from: com.bugtroid.Networking$1$66  reason: invalid class name */
        /* loaded from: classes.dex */
        class AnonymousClass66 implements DialogInterface.OnClickListener {
            AnonymousClass66() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                File getcache = Networking.this.getCacheDir();
                Networking.this.cachedir14 = getcache.getAbsolutePath();
                Networking.this.dlDialog14 = new ProgressDialog(Networking.this);
                Networking.this.dlDialog14.setProgressStyle(0);
                Networking.this.dlDialog14.setTitle("Downloading ConnectBot");
                Networking.this.dlDialog14.setMessage("Connecting");
                Networking.this.dlDialog14.show();
                new Thread(new Runnable() { // from class: com.bugtroid.Networking.1.66.1
                    @Override // java.lang.Runnable
                    public void run() {
                        String filePath = Networking.this.path14;
                        final int ByteWritten = 0;
                        try {
                            URL fileUrl = new URL(Networking.this.inet14);
                            URLConnection URLConn = fileUrl.openConnection();
                            InputStream is = URLConn.getInputStream();
                            String fileName = Networking.this.inet14.substring(Networking.this.inet14.lastIndexOf("/") + 1);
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
                                        Networking.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.Networking.1.66.1.2
                                            @Override // java.lang.Runnable
                                            public void run() {
                                                Networking.this.dlDialog14.setTitle("Starting...");
                                            }
                                        });
                                        is.close();
                                        os.flush();
                                        os.close();
                                        Thread.sleep(200L);
                                        Networking.this.dlDialog14.dismiss();
                                        Intent intent = new Intent("android.intent.action.VIEW");
                                        intent.setDataAndType(Uri.fromFile(new File(abs)), "application/vnd.android.package-archive");
                                        Networking.this.startActivity(intent);
                                        Networking.this.finish();
                                        return;
                                    }
                                    os.write(buf, 0, ByteRead);
                                    ByteWritten += ByteRead;
                                    Networking.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.Networking.1.66.1.1
                                        @Override // java.lang.Runnable
                                        public void run() {
                                            Networking.this.dlDialog14.setMessage(ByteWritten + " Bytes");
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

        /* renamed from: com.bugtroid.Networking$1$71  reason: invalid class name */
        /* loaded from: classes.dex */
        class AnonymousClass71 implements DialogInterface.OnClickListener {
            AnonymousClass71() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                File getcache = Networking.this.getCacheDir();
                Networking.this.cachedir15 = getcache.getAbsolutePath();
                Networking.this.dlDialog15 = new ProgressDialog(Networking.this);
                Networking.this.dlDialog15.setProgressStyle(0);
                Networking.this.dlDialog15.setTitle("Downloading SSHtunel");
                Networking.this.dlDialog15.setMessage("Connecting");
                Networking.this.dlDialog15.show();
                new Thread(new Runnable() { // from class: com.bugtroid.Networking.1.71.1
                    @Override // java.lang.Runnable
                    public void run() {
                        String filePath = Networking.this.path15;
                        final int ByteWritten = 0;
                        try {
                            URL fileUrl = new URL(Networking.this.inet15);
                            URLConnection URLConn = fileUrl.openConnection();
                            InputStream is = URLConn.getInputStream();
                            String fileName = Networking.this.inet15.substring(Networking.this.inet15.lastIndexOf("/") + 1);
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
                                        Networking.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.Networking.1.71.1.2
                                            @Override // java.lang.Runnable
                                            public void run() {
                                                Networking.this.dlDialog15.setTitle("Starting...");
                                            }
                                        });
                                        is.close();
                                        os.flush();
                                        os.close();
                                        Thread.sleep(200L);
                                        Networking.this.dlDialog15.dismiss();
                                        Intent intent = new Intent("android.intent.action.VIEW");
                                        intent.setDataAndType(Uri.fromFile(new File(abs)), "application/vnd.android.package-archive");
                                        Networking.this.startActivity(intent);
                                        Networking.this.finish();
                                        return;
                                    }
                                    os.write(buf, 0, ByteRead);
                                    ByteWritten += ByteRead;
                                    Networking.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.Networking.1.71.1.1
                                        @Override // java.lang.Runnable
                                        public void run() {
                                            Networking.this.dlDialog15.setMessage(ByteWritten + " Bytes");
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

        /* renamed from: com.bugtroid.Networking$1$76  reason: invalid class name */
        /* loaded from: classes.dex */
        class AnonymousClass76 implements DialogInterface.OnClickListener {
            AnonymousClass76() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                File getcache = Networking.this.getCacheDir();
                Networking.this.cachedir16 = getcache.getAbsolutePath();
                Networking.this.dlDialog16 = new ProgressDialog(Networking.this);
                Networking.this.dlDialog16.setProgressStyle(0);
                Networking.this.dlDialog16.setTitle("Downloading Firebind");
                Networking.this.dlDialog16.setMessage("Connecting");
                Networking.this.dlDialog16.show();
                new Thread(new Runnable() { // from class: com.bugtroid.Networking.1.76.1
                    @Override // java.lang.Runnable
                    public void run() {
                        String filePath = Networking.this.path16;
                        final int ByteWritten = 0;
                        try {
                            URL fileUrl = new URL(Networking.this.inet16);
                            URLConnection URLConn = fileUrl.openConnection();
                            InputStream is = URLConn.getInputStream();
                            String fileName = Networking.this.inet16.substring(Networking.this.inet16.lastIndexOf("/") + 1);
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
                                        Networking.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.Networking.1.76.1.2
                                            @Override // java.lang.Runnable
                                            public void run() {
                                                Networking.this.dlDialog16.setTitle("Starting...");
                                            }
                                        });
                                        is.close();
                                        os.flush();
                                        os.close();
                                        Thread.sleep(200L);
                                        Networking.this.dlDialog16.dismiss();
                                        Intent intent = new Intent("android.intent.action.VIEW");
                                        intent.setDataAndType(Uri.fromFile(new File(abs)), "application/vnd.android.package-archive");
                                        Networking.this.startActivity(intent);
                                        Networking.this.finish();
                                        return;
                                    }
                                    os.write(buf, 0, ByteRead);
                                    ByteWritten += ByteRead;
                                    Networking.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.Networking.1.76.1.1
                                        @Override // java.lang.Runnable
                                        public void run() {
                                            Networking.this.dlDialog16.setMessage(ByteWritten + " Bytes");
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

        /* renamed from: com.bugtroid.Networking$1$81  reason: invalid class name */
        /* loaded from: classes.dex */
        class AnonymousClass81 implements DialogInterface.OnClickListener {
            AnonymousClass81() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                File getcache = Networking.this.getCacheDir();
                Networking.this.cachedir17 = getcache.getAbsolutePath();
                Networking.this.dlDialog17 = new ProgressDialog(Networking.this);
                Networking.this.dlDialog17.setProgressStyle(0);
                Networking.this.dlDialog17.setTitle("Downloading Connect SQL");
                Networking.this.dlDialog17.setMessage("Connecting");
                Networking.this.dlDialog17.show();
                new Thread(new Runnable() { // from class: com.bugtroid.Networking.1.81.1
                    @Override // java.lang.Runnable
                    public void run() {
                        String filePath = Networking.this.path17;
                        final int ByteWritten = 0;
                        try {
                            URL fileUrl = new URL(Networking.this.inet17);
                            URLConnection URLConn = fileUrl.openConnection();
                            InputStream is = URLConn.getInputStream();
                            String fileName = Networking.this.inet17.substring(Networking.this.inet17.lastIndexOf("/") + 1);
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
                                        Networking.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.Networking.1.81.1.2
                                            @Override // java.lang.Runnable
                                            public void run() {
                                                Networking.this.dlDialog17.setTitle("Starting...");
                                            }
                                        });
                                        is.close();
                                        os.flush();
                                        os.close();
                                        Thread.sleep(200L);
                                        Networking.this.dlDialog17.dismiss();
                                        Intent intent = new Intent("android.intent.action.VIEW");
                                        intent.setDataAndType(Uri.fromFile(new File(abs)), "application/vnd.android.package-archive");
                                        Networking.this.startActivity(intent);
                                        Networking.this.finish();
                                        return;
                                    }
                                    os.write(buf, 0, ByteRead);
                                    ByteWritten += ByteRead;
                                    Networking.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.Networking.1.81.1.1
                                        @Override // java.lang.Runnable
                                        public void run() {
                                            Networking.this.dlDialog17.setMessage(ByteWritten + " Bytes");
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

        /* renamed from: com.bugtroid.Networking$1$86  reason: invalid class name */
        /* loaded from: classes.dex */
        class AnonymousClass86 implements DialogInterface.OnClickListener {
            AnonymousClass86() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                File getcache = Networking.this.getCacheDir();
                Networking.this.cachedir18 = getcache.getAbsolutePath();
                Networking.this.dlDialog18 = new ProgressDialog(Networking.this);
                Networking.this.dlDialog18.setProgressStyle(0);
                Networking.this.dlDialog18.setTitle("Downloading MAMSoft whois");
                Networking.this.dlDialog18.setMessage("Connecting");
                Networking.this.dlDialog18.show();
                new Thread(new Runnable() { // from class: com.bugtroid.Networking.1.86.1
                    @Override // java.lang.Runnable
                    public void run() {
                        String filePath = Networking.this.path18;
                        final int ByteWritten = 0;
                        try {
                            URL fileUrl = new URL(Networking.this.inet18);
                            URLConnection URLConn = fileUrl.openConnection();
                            InputStream is = URLConn.getInputStream();
                            String fileName = Networking.this.inet18.substring(Networking.this.inet18.lastIndexOf("/") + 1);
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
                                        Networking.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.Networking.1.86.1.2
                                            @Override // java.lang.Runnable
                                            public void run() {
                                                Networking.this.dlDialog18.setTitle("Starting...");
                                            }
                                        });
                                        is.close();
                                        os.flush();
                                        os.close();
                                        Thread.sleep(200L);
                                        Networking.this.dlDialog18.dismiss();
                                        Intent intent = new Intent("android.intent.action.VIEW");
                                        intent.setDataAndType(Uri.fromFile(new File(abs)), "application/vnd.android.package-archive");
                                        Networking.this.startActivity(intent);
                                        Networking.this.finish();
                                        return;
                                    }
                                    os.write(buf, 0, ByteRead);
                                    ByteWritten += ByteRead;
                                    Networking.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.Networking.1.86.1.1
                                        @Override // java.lang.Runnable
                                        public void run() {
                                            Networking.this.dlDialog18.setMessage(ByteWritten + " Bytes");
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

        /* renamed from: com.bugtroid.Networking$1$91  reason: invalid class name */
        /* loaded from: classes.dex */
        class AnonymousClass91 implements DialogInterface.OnClickListener {
            AnonymousClass91() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                File getcache = Networking.this.getCacheDir();
                Networking.this.cachedir19 = getcache.getAbsolutePath();
                Networking.this.dlDialog19 = new ProgressDialog(Networking.this);
                Networking.this.dlDialog19.setProgressStyle(0);
                Networking.this.dlDialog19.setTitle("Downloading HTTPing");
                Networking.this.dlDialog19.setMessage("Connecting");
                Networking.this.dlDialog19.show();
                new Thread(new Runnable() { // from class: com.bugtroid.Networking.1.91.1
                    @Override // java.lang.Runnable
                    public void run() {
                        String filePath = Networking.this.path19;
                        final int ByteWritten = 0;
                        try {
                            URL fileUrl = new URL(Networking.this.inet19);
                            URLConnection URLConn = fileUrl.openConnection();
                            InputStream is = URLConn.getInputStream();
                            String fileName = Networking.this.inet19.substring(Networking.this.inet19.lastIndexOf("/") + 1);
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
                                        Networking.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.Networking.1.91.1.2
                                            @Override // java.lang.Runnable
                                            public void run() {
                                                Networking.this.dlDialog19.setTitle("Starting...");
                                            }
                                        });
                                        is.close();
                                        os.flush();
                                        os.close();
                                        Thread.sleep(200L);
                                        Networking.this.dlDialog19.dismiss();
                                        Intent intent = new Intent("android.intent.action.VIEW");
                                        intent.setDataAndType(Uri.fromFile(new File(abs)), "application/vnd.android.package-archive");
                                        Networking.this.startActivity(intent);
                                        Networking.this.finish();
                                        return;
                                    }
                                    os.write(buf, 0, ByteRead);
                                    ByteWritten += ByteRead;
                                    Networking.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.Networking.1.91.1.1
                                        @Override // java.lang.Runnable
                                        public void run() {
                                            Networking.this.dlDialog19.setMessage(ByteWritten + " Bytes");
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

        /* renamed from: com.bugtroid.Networking$1$96  reason: invalid class name */
        /* loaded from: classes.dex */
        class AnonymousClass96 implements DialogInterface.OnClickListener {
            AnonymousClass96() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                File getcache = Networking.this.getCacheDir();
                Networking.this.cachedir20 = getcache.getAbsolutePath();
                Networking.this.dlDialog20 = new ProgressDialog(Networking.this);
                Networking.this.dlDialog20.setProgressStyle(0);
                Networking.this.dlDialog20.setTitle("Downloading Port Forwarder");
                Networking.this.dlDialog20.setMessage("Connecting");
                Networking.this.dlDialog20.show();
                new Thread(new Runnable() { // from class: com.bugtroid.Networking.1.96.1
                    @Override // java.lang.Runnable
                    public void run() {
                        String filePath = Networking.this.path20;
                        final int ByteWritten = 0;
                        try {
                            URL fileUrl = new URL(Networking.this.inet20);
                            URLConnection URLConn = fileUrl.openConnection();
                            InputStream is = URLConn.getInputStream();
                            String fileName = Networking.this.inet20.substring(Networking.this.inet20.lastIndexOf("/") + 1);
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
                                        Networking.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.Networking.1.96.1.2
                                            @Override // java.lang.Runnable
                                            public void run() {
                                                Networking.this.dlDialog20.setTitle("Starting...");
                                            }
                                        });
                                        is.close();
                                        os.flush();
                                        os.close();
                                        Thread.sleep(200L);
                                        Networking.this.dlDialog20.dismiss();
                                        Intent intent = new Intent("android.intent.action.VIEW");
                                        intent.setDataAndType(Uri.fromFile(new File(abs)), "application/vnd.android.package-archive");
                                        Networking.this.startActivity(intent);
                                        Networking.this.finish();
                                        return;
                                    }
                                    os.write(buf, 0, ByteRead);
                                    ByteWritten += ByteRead;
                                    Networking.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.Networking.1.96.1.1
                                        @Override // java.lang.Runnable
                                        public void run() {
                                            Networking.this.dlDialog20.setMessage(ByteWritten + " Bytes");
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
