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
public class forense extends Activity {
    ProgressDialog dlDialog1;
    ProgressDialog dlDialog2;
    ProgressDialog dlDialog3;
    ProgressDialog dlDialog4;
    ProgressDialog dlDialog5;
    ProgressDialog dlDialog6;
    ProgressDialog dlDialog7;
    ProgressDialog dlDialog8;
    ProgressDialog dlDialog9;
    String path1 = Environment.getExternalStorageDirectory() + "/";
    String inet1 = "http://www.bugtraq-team.com:6013/android/tools/forensic/com.gsmdev.simcard-1.apk";
    String cachedir1 = "";
    String filename1 = "com.gsmdev.simcard-1.apk";
    String path2 = Environment.getExternalStorageDirectory() + "/";
    String inet2 = "http://www.bugtraq-team.com:6013/android/tools/forensic/com.koushikdutta.loggy-1.apk";
    String cachedir2 = "";
    String filename2 = "com.koushikdutta.loggy-1.apk";
    String path3 = Environment.getExternalStorageDirectory() + "/";
    String inet3 = "http://www.bugtraq-team.com:6013/android/tools/forensic/evz.android.wifi_credentials_recovery-1.apk";
    String cachedir3 = "";
    String filename3 = "evz.android.wifi_credentials_recovery-1.apk";
    String path4 = Environment.getExternalStorageDirectory() + "/";
    String inet4 = "http://www.bugtraq-team.com:6013/android/tools/forensic/fahrbot.apps.undelete-1.apk";
    String cachedir4 = "";
    String filename4 = "fahrbot.apps.undelete-1.apk";
    String path5 = Environment.getExternalStorageDirectory() + "/";
    String inet5 = "http://www.bugtraq-team.com:6013/android/tools/forensic/net.its_here.cellidinfo-1.apk";
    String cachedir5 = "";
    String filename5 = "net.its_here.cellidinfo-1.apk";
    String path6 = Environment.getExternalStorageDirectory() + "/";
    String inet6 = "http://www.bugtraq-team.com:6013/android/tools/forensic/org.jtb.alogcat-1.apk";
    String cachedir6 = "";
    String filename6 = "org.jtb.alogcat-1.apk";
    String path7 = Environment.getExternalStorageDirectory() + "/";
    String inet7 = "http://www.bugtraq-team.com:6013/android/tools/forensic/aws.apps.wifiKeyRecovery-1.apk";
    String cachedir7 = "";
    String filename7 = "aws.apps.wifiKeyRecovery-1.apk";
    String path8 = Environment.getExternalStorageDirectory() + "/";
    String inet8 = "http://www.bugtraq-team.com:6013/android/tools/forensic/com.tequnique.exifviewer-1.apk";
    String cachedir8 = "";
    String filename8 = "com.tequnique.exifviewer-1.apk";
    String path9 = Environment.getExternalStorageDirectory() + "/";
    String inet9 = "http://www.bugtraq-team.com:6013/android/tools/forensic/com.novaspirit.usbcleaver-1.apk";
    String cachedir9 = "";
    String filename9 = "com.novaspirit.usbcleaver-1.apk";
    String[] countries = {"SIM Card", "Loggy", "Wifi Credentials Recovery", "Undelete", "CellID Info", "aLogcat", "Wifi Key Recovery", "Exif Viewer", "USB Cleaver"};
    int[] flags = {R.drawable.simcard, R.drawable.loggy, R.drawable.wificredentialsrecovery, R.drawable.undelete, R.drawable.cellid, R.drawable.alogcat, R.drawable.wifikeyrecovery, R.drawable.exifvewer, R.drawable.usbcleaver};
    String[] estado = {"", "", "", "", "", "", "", "", ""};

    @Override // android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.anonimato);
        String[] tools = {"com.gsmdev.simcard", "com.koushikdutta.loggy", "evz.android.wifi_credentials_recovery", "fahrbot.apps.undelete", "net.its_here.cellidinfo", "org.jtb.alogcat", "aws.apps.wifiKeyRecovery", "com.tequnique.exifviewer", "com.novaspirit.usbcleaver"};
        for (int num = 0; num < tools.length; num++) {
            boolean installed = appInstalledOrNot(tools[num]);
            if (installed) {
                this.estado[num] = "Status: Installed";
            } else {
                this.estado[num] = "Status: Not installed";
            }
        }
        List<HashMap<String, String>> aList = new ArrayList<>();
        for (int i = 0; i < 9; i++) {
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

    /* renamed from: com.bugtroid.forense$1  reason: invalid class name */
    /* loaded from: classes.dex */
    class AnonymousClass1 implements AdapterView.OnItemClickListener {
        AnonymousClass1() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> parent, View container, int position, long id) {
            switch (position) {
                case 0:
                    if (forense.this.estado[0].equals("Status: Not installed")) {
                        AlertDialog.Builder alertDialog1 = new AlertDialog.Builder(forense.this);
                        alertDialog1.setTitle("SIM Card Actions...");
                        alertDialog1.setMessage("What do you want?");
                        alertDialog1.setIcon(R.drawable.simcard);
                        alertDialog1.setNeutralButton("Install", new DialogInterface$OnClickListenerC02671());
                        alertDialog1.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.forense.1.2
                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(DialogInterface dialog, int which) {
                                forense.this.startActivity(new Intent("android.intent.action.INFO_SIMCARD"));
                            }
                        });
                        alertDialog1.show();
                        return;
                    }
                    AlertDialog.Builder alertDialog12 = new AlertDialog.Builder(forense.this);
                    alertDialog12.setTitle("SIM Card Actions...");
                    alertDialog12.setMessage("What do you want?");
                    alertDialog12.setIcon(R.drawable.simcard);
                    alertDialog12.setNeutralButton("Uninstall", new DialogInterface.OnClickListener() { // from class: com.bugtroid.forense.1.3
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Uri packageURI = Uri.parse("package:com.gsmdev.simcard");
                            Intent uninstallIntent = new Intent("android.intent.action.DELETE", packageURI);
                            forense.this.startActivity(uninstallIntent);
                        }
                    });
                    alertDialog12.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.forense.1.4
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            forense.this.startActivity(new Intent("android.intent.action.INFO_SIMCARD"));
                        }
                    });
                    alertDialog12.setNegativeButton("Launch", new DialogInterface.OnClickListener() { // from class: com.bugtroid.forense.1.5
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Intent LaunchIntent = forense.this.getPackageManager().getLaunchIntentForPackage("com.gsmdev.simcard");
                            forense.this.startActivity(LaunchIntent);
                        }
                    });
                    alertDialog12.show();
                    return;
                case 1:
                    if (forense.this.estado[1].equals("Status: Not installed")) {
                        AlertDialog.Builder alertDialog2 = new AlertDialog.Builder(forense.this);
                        alertDialog2.setTitle("Loggy Actions...");
                        alertDialog2.setMessage("What do you want?");
                        alertDialog2.setIcon(R.drawable.loggy);
                        alertDialog2.setNeutralButton("Install", new AnonymousClass6());
                        alertDialog2.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.forense.1.7
                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(DialogInterface dialog, int which) {
                                forense.this.startActivity(new Intent("android.intent.action.INFO_LOGGY"));
                            }
                        });
                        alertDialog2.show();
                        return;
                    }
                    AlertDialog.Builder alertDialog22 = new AlertDialog.Builder(forense.this);
                    alertDialog22.setTitle("Loggy Actions...");
                    alertDialog22.setMessage("What do you want?");
                    alertDialog22.setIcon(R.drawable.loggy);
                    alertDialog22.setNeutralButton("Uninstall", new DialogInterface.OnClickListener() { // from class: com.bugtroid.forense.1.8
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Uri packageURI = Uri.parse("package:com.koushikdutta.loggy");
                            Intent uninstallIntent = new Intent("android.intent.action.DELETE", packageURI);
                            forense.this.startActivity(uninstallIntent);
                        }
                    });
                    alertDialog22.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.forense.1.9
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            forense.this.startActivity(new Intent("android.intent.action.INFO_LOGGY"));
                        }
                    });
                    alertDialog22.setNegativeButton("Launch", new DialogInterface.OnClickListener() { // from class: com.bugtroid.forense.1.10
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Intent LaunchIntent = forense.this.getPackageManager().getLaunchIntentForPackage("com.koushikdutta.loggy");
                            forense.this.startActivity(LaunchIntent);
                        }
                    });
                    alertDialog22.show();
                    return;
                case 2:
                    if (forense.this.estado[2].equals("Status: Not installed")) {
                        AlertDialog.Builder alertDialog3 = new AlertDialog.Builder(forense.this);
                        alertDialog3.setTitle("Wifi Credentials Recovery Actions...");
                        alertDialog3.setMessage("What do you want?");
                        alertDialog3.setIcon(R.drawable.wificredentialsrecovery);
                        alertDialog3.setNeutralButton("Install", new AnonymousClass11());
                        alertDialog3.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.forense.1.12
                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(DialogInterface dialog, int which) {
                                forense.this.startActivity(new Intent("android.intent.action.INFO_WIFICREDENTIAL"));
                            }
                        });
                        alertDialog3.show();
                        return;
                    }
                    AlertDialog.Builder alertDialog32 = new AlertDialog.Builder(forense.this);
                    alertDialog32.setTitle("Wifi Credentials Recovery Actions...");
                    alertDialog32.setMessage("What do you want?");
                    alertDialog32.setIcon(R.drawable.wificredentialsrecovery);
                    alertDialog32.setNeutralButton("Uninstall", new DialogInterface.OnClickListener() { // from class: com.bugtroid.forense.1.13
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Uri packageURI = Uri.parse("package:evz.android.wifi_credentials_recovery");
                            Intent uninstallIntent = new Intent("android.intent.action.DELETE", packageURI);
                            forense.this.startActivity(uninstallIntent);
                        }
                    });
                    alertDialog32.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.forense.1.14
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            forense.this.startActivity(new Intent("android.intent.action.INFO_WIFICREDENTIAL"));
                        }
                    });
                    alertDialog32.setNegativeButton("Launch", new DialogInterface.OnClickListener() { // from class: com.bugtroid.forense.1.15
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Intent LaunchIntent = forense.this.getPackageManager().getLaunchIntentForPackage("evz.android.wifi_credentials_recovery");
                            forense.this.startActivity(LaunchIntent);
                        }
                    });
                    alertDialog32.show();
                    return;
                case 3:
                    if (forense.this.estado[3].equals("Status: Not installed")) {
                        AlertDialog.Builder alertDialog4 = new AlertDialog.Builder(forense.this);
                        alertDialog4.setTitle("Undelete Actions...");
                        alertDialog4.setMessage("What do you want?");
                        alertDialog4.setIcon(R.drawable.undelete);
                        alertDialog4.setNeutralButton("Install", new AnonymousClass16());
                        alertDialog4.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.forense.1.17
                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(DialogInterface dialog, int which) {
                                forense.this.startActivity(new Intent("android.intent.action.INFO_UNDELETE"));
                            }
                        });
                        alertDialog4.show();
                        return;
                    }
                    AlertDialog.Builder alertDialog42 = new AlertDialog.Builder(forense.this);
                    alertDialog42.setTitle("Undelete Actions...");
                    alertDialog42.setMessage("What do you want?");
                    alertDialog42.setIcon(R.drawable.undelete);
                    alertDialog42.setNeutralButton("Uninstall", new DialogInterface.OnClickListener() { // from class: com.bugtroid.forense.1.18
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Uri packageURI = Uri.parse("package:fahrbot.apps.undelete");
                            Intent uninstallIntent = new Intent("android.intent.action.DELETE", packageURI);
                            forense.this.startActivity(uninstallIntent);
                        }
                    });
                    alertDialog42.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.forense.1.19
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            forense.this.startActivity(new Intent("android.intent.action.INFO_UNDELETE"));
                        }
                    });
                    alertDialog42.setNegativeButton("Launch", new DialogInterface.OnClickListener() { // from class: com.bugtroid.forense.1.20
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Intent LaunchIntent = forense.this.getPackageManager().getLaunchIntentForPackage("fahrbot.apps.undelete");
                            forense.this.startActivity(LaunchIntent);
                        }
                    });
                    alertDialog42.show();
                    return;
                case 4:
                    if (forense.this.estado[4].equals("Status: Not installed")) {
                        AlertDialog.Builder alertDialog5 = new AlertDialog.Builder(forense.this);
                        alertDialog5.setTitle("CellID Info Actions...");
                        alertDialog5.setMessage("What do you want?");
                        alertDialog5.setIcon(R.drawable.cellid);
                        alertDialog5.setNeutralButton("Install", new AnonymousClass21());
                        alertDialog5.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.forense.1.22
                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(DialogInterface dialog, int which) {
                                forense.this.startActivity(new Intent("android.intent.action.INFO_CELLID"));
                            }
                        });
                        alertDialog5.show();
                        return;
                    }
                    AlertDialog.Builder alertDialog52 = new AlertDialog.Builder(forense.this);
                    alertDialog52.setTitle("CellID Info Actions...");
                    alertDialog52.setMessage("What do you want?");
                    alertDialog52.setIcon(R.drawable.cellid);
                    alertDialog52.setNeutralButton("Uninstall", new DialogInterface.OnClickListener() { // from class: com.bugtroid.forense.1.23
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Uri packageURI = Uri.parse("package:net.its_here.cellidinfo");
                            Intent uninstallIntent = new Intent("android.intent.action.DELETE", packageURI);
                            forense.this.startActivity(uninstallIntent);
                        }
                    });
                    alertDialog52.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.forense.1.24
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            forense.this.startActivity(new Intent("android.intent.action.INFO_CELLID"));
                        }
                    });
                    alertDialog52.setNegativeButton("Launch", new DialogInterface.OnClickListener() { // from class: com.bugtroid.forense.1.25
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Intent LaunchIntent = forense.this.getPackageManager().getLaunchIntentForPackage("net.its_here.cellidinfo");
                            forense.this.startActivity(LaunchIntent);
                        }
                    });
                    alertDialog52.show();
                    return;
                case 5:
                    if (forense.this.estado[5].equals("Status: Not installed")) {
                        AlertDialog.Builder alertDialog6 = new AlertDialog.Builder(forense.this);
                        alertDialog6.setTitle("aLogcat Actions...");
                        alertDialog6.setMessage("What do you want?");
                        alertDialog6.setIcon(R.drawable.alogcat);
                        alertDialog6.setNeutralButton("Install", new AnonymousClass26());
                        alertDialog6.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.forense.1.27
                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(DialogInterface dialog, int which) {
                                forense.this.startActivity(new Intent("android.intent.action.INFO_ALOGCAT"));
                            }
                        });
                        alertDialog6.show();
                        return;
                    }
                    AlertDialog.Builder alertDialog62 = new AlertDialog.Builder(forense.this);
                    alertDialog62.setTitle("aLogcat Actions...");
                    alertDialog62.setMessage("What do you want?");
                    alertDialog62.setIcon(R.drawable.alogcat);
                    alertDialog62.setNeutralButton("Uninstall", new DialogInterface.OnClickListener() { // from class: com.bugtroid.forense.1.28
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Uri packageURI = Uri.parse("package:org.jtb.alogcat");
                            Intent uninstallIntent = new Intent("android.intent.action.DELETE", packageURI);
                            forense.this.startActivity(uninstallIntent);
                        }
                    });
                    alertDialog62.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.forense.1.29
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            forense.this.startActivity(new Intent("android.intent.action.INFO_ALOGCAT"));
                        }
                    });
                    alertDialog62.setNegativeButton("Launch", new DialogInterface.OnClickListener() { // from class: com.bugtroid.forense.1.30
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Intent LaunchIntent = forense.this.getPackageManager().getLaunchIntentForPackage("org.jtb.alogcat");
                            forense.this.startActivity(LaunchIntent);
                        }
                    });
                    alertDialog62.show();
                    return;
                case 6:
                    if (forense.this.estado[6].equals("Status: Not installed")) {
                        AlertDialog.Builder alertDialog7 = new AlertDialog.Builder(forense.this);
                        alertDialog7.setTitle("Wifi Key Recovery Actions...");
                        alertDialog7.setMessage("What do you want?");
                        alertDialog7.setIcon(R.drawable.wifikeyrecovery);
                        alertDialog7.setNeutralButton("Install", new AnonymousClass31());
                        alertDialog7.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.forense.1.32
                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(DialogInterface dialog, int which) {
                                forense.this.startActivity(new Intent("android.intent.action.INFO_WIFIKEY"));
                            }
                        });
                        alertDialog7.show();
                        return;
                    }
                    AlertDialog.Builder alertDialog72 = new AlertDialog.Builder(forense.this);
                    alertDialog72.setTitle("Wifi Key Recovery Actions...");
                    alertDialog72.setMessage("What do you want?");
                    alertDialog72.setIcon(R.drawable.wifikeyrecovery);
                    alertDialog72.setNeutralButton("Uninstall", new DialogInterface.OnClickListener() { // from class: com.bugtroid.forense.1.33
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Uri packageURI = Uri.parse("package:aws.apps.wifiKeyRecovery");
                            Intent uninstallIntent = new Intent("android.intent.action.DELETE", packageURI);
                            forense.this.startActivity(uninstallIntent);
                        }
                    });
                    alertDialog72.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.forense.1.34
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            forense.this.startActivity(new Intent("android.intent.action.INFO_WIFIKEY"));
                        }
                    });
                    alertDialog72.setNegativeButton("Launch", new DialogInterface.OnClickListener() { // from class: com.bugtroid.forense.1.35
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Intent LaunchIntent = forense.this.getPackageManager().getLaunchIntentForPackage("aws.apps.wifiKeyRecovery");
                            forense.this.startActivity(LaunchIntent);
                        }
                    });
                    alertDialog72.show();
                    return;
                case MotionEventCompat.ACTION_HOVER_MOVE /* 7 */:
                    if (forense.this.estado[7].equals("Status: Not installed")) {
                        AlertDialog.Builder alertDialog8 = new AlertDialog.Builder(forense.this);
                        alertDialog8.setTitle("Exif Viewer Actions...");
                        alertDialog8.setMessage("What do you want?");
                        alertDialog8.setIcon(R.drawable.exifvewer);
                        alertDialog8.setNeutralButton("Install", new AnonymousClass36());
                        alertDialog8.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.forense.1.37
                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(DialogInterface dialog, int which) {
                                forense.this.startActivity(new Intent("android.intent.action.INFO_EXIF"));
                            }
                        });
                        alertDialog8.show();
                        return;
                    }
                    AlertDialog.Builder alertDialog82 = new AlertDialog.Builder(forense.this);
                    alertDialog82.setTitle("Exif Viewer Actions...");
                    alertDialog82.setMessage("What do you want?");
                    alertDialog82.setIcon(R.drawable.exifvewer);
                    alertDialog82.setNeutralButton("Uninstall", new DialogInterface.OnClickListener() { // from class: com.bugtroid.forense.1.38
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Uri packageURI = Uri.parse("package:com.tequnique.exifviewer");
                            Intent uninstallIntent = new Intent("android.intent.action.DELETE", packageURI);
                            forense.this.startActivity(uninstallIntent);
                        }
                    });
                    alertDialog82.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.forense.1.39
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            forense.this.startActivity(new Intent("android.intent.action.INFO_EXIF"));
                        }
                    });
                    alertDialog82.setNegativeButton("Launch", new DialogInterface.OnClickListener() { // from class: com.bugtroid.forense.1.40
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Intent LaunchIntent = forense.this.getPackageManager().getLaunchIntentForPackage("com.tequnique.exifviewer");
                            forense.this.startActivity(LaunchIntent);
                        }
                    });
                    alertDialog82.show();
                    return;
                case 8:
                    if (forense.this.estado[8].equals("Status: Not installed")) {
                        AlertDialog.Builder alertDialog9 = new AlertDialog.Builder(forense.this);
                        alertDialog9.setTitle("USB Cleaver Actions...");
                        alertDialog9.setMessage("What do you want?");
                        alertDialog9.setIcon(R.drawable.usbcleaver);
                        alertDialog9.setNeutralButton("Install", new AnonymousClass41());
                        alertDialog9.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.forense.1.42
                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(DialogInterface dialog, int which) {
                                forense.this.startActivity(new Intent("android.intent.action.INFO_USBCLEAVER"));
                            }
                        });
                        alertDialog9.show();
                        return;
                    }
                    AlertDialog.Builder alertDialog92 = new AlertDialog.Builder(forense.this);
                    alertDialog92.setTitle("USB Cleaver Actions...");
                    alertDialog92.setMessage("What do you want?");
                    alertDialog92.setIcon(R.drawable.usbcleaver);
                    alertDialog92.setNeutralButton("Uninstall", new DialogInterface.OnClickListener() { // from class: com.bugtroid.forense.1.43
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Uri packageURI = Uri.parse("package:com.novaspirit.usbcleaver");
                            Intent uninstallIntent = new Intent("android.intent.action.DELETE", packageURI);
                            forense.this.startActivity(uninstallIntent);
                        }
                    });
                    alertDialog92.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.forense.1.44
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            forense.this.startActivity(new Intent("android.intent.action.INFO_USBCLEAVER"));
                        }
                    });
                    alertDialog92.setNegativeButton("Launch", new DialogInterface.OnClickListener() { // from class: com.bugtroid.forense.1.45
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Intent LaunchIntent = forense.this.getPackageManager().getLaunchIntentForPackage("com.novaspirit.usbcleaver");
                            forense.this.startActivity(LaunchIntent);
                        }
                    });
                    alertDialog92.show();
                    return;
                default:
                    return;
            }
        }

        /* renamed from: com.bugtroid.forense$1$1  reason: invalid class name and collision with other inner class name */
        /* loaded from: classes.dex */
        class DialogInterface$OnClickListenerC02671 implements DialogInterface.OnClickListener {
            DialogInterface$OnClickListenerC02671() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                File getcache = forense.this.getCacheDir();
                forense.this.cachedir1 = getcache.getAbsolutePath();
                forense.this.dlDialog1 = new ProgressDialog(forense.this);
                forense.this.dlDialog1.setProgressStyle(0);
                forense.this.dlDialog1.setTitle("Downloading SIM Card");
                forense.this.dlDialog1.setMessage("Connecting");
                forense.this.dlDialog1.show();
                new Thread(new Runnable() { // from class: com.bugtroid.forense.1.1.1
                    @Override // java.lang.Runnable
                    public void run() {
                        String filePath = forense.this.path1;
                        final int ByteWritten = 0;
                        try {
                            URL fileUrl = new URL(forense.this.inet1);
                            URLConnection URLConn = fileUrl.openConnection();
                            InputStream is = URLConn.getInputStream();
                            String fileName = forense.this.inet1.substring(forense.this.inet1.lastIndexOf("/") + 1);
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
                                        forense.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.forense.1.1.1.2
                                            @Override // java.lang.Runnable
                                            public void run() {
                                                forense.this.dlDialog1.setTitle("Starting...");
                                            }
                                        });
                                        is.close();
                                        os.flush();
                                        os.close();
                                        Thread.sleep(200L);
                                        forense.this.dlDialog1.dismiss();
                                        Intent intent = new Intent("android.intent.action.VIEW");
                                        intent.setDataAndType(Uri.fromFile(new File(abs)), "application/vnd.android.package-archive");
                                        forense.this.startActivity(intent);
                                        forense.this.finish();
                                        return;
                                    }
                                    os.write(buf, 0, ByteRead);
                                    ByteWritten += ByteRead;
                                    forense.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.forense.1.1.1.1
                                        @Override // java.lang.Runnable
                                        public void run() {
                                            forense.this.dlDialog1.setMessage(ByteWritten + " Bytes");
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

        /* renamed from: com.bugtroid.forense$1$6  reason: invalid class name */
        /* loaded from: classes.dex */
        class AnonymousClass6 implements DialogInterface.OnClickListener {
            AnonymousClass6() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                File getcache = forense.this.getCacheDir();
                forense.this.cachedir2 = getcache.getAbsolutePath();
                forense.this.dlDialog2 = new ProgressDialog(forense.this);
                forense.this.dlDialog2.setProgressStyle(0);
                forense.this.dlDialog2.setTitle("Downloading Loggy");
                forense.this.dlDialog2.setMessage("Connecting");
                forense.this.dlDialog2.show();
                new Thread(new Runnable() { // from class: com.bugtroid.forense.1.6.1
                    @Override // java.lang.Runnable
                    public void run() {
                        String filePath = forense.this.path2;
                        final int ByteWritten = 0;
                        try {
                            URL fileUrl = new URL(forense.this.inet2);
                            URLConnection URLConn = fileUrl.openConnection();
                            InputStream is = URLConn.getInputStream();
                            String fileName = forense.this.inet2.substring(forense.this.inet2.lastIndexOf("/") + 1);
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
                                        forense.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.forense.1.6.1.2
                                            @Override // java.lang.Runnable
                                            public void run() {
                                                forense.this.dlDialog2.setTitle("Starting...");
                                            }
                                        });
                                        is.close();
                                        os.flush();
                                        os.close();
                                        Thread.sleep(200L);
                                        forense.this.dlDialog2.dismiss();
                                        Intent intent = new Intent("android.intent.action.VIEW");
                                        intent.setDataAndType(Uri.fromFile(new File(abs)), "application/vnd.android.package-archive");
                                        forense.this.startActivity(intent);
                                        forense.this.finish();
                                        return;
                                    }
                                    os.write(buf, 0, ByteRead);
                                    ByteWritten += ByteRead;
                                    forense.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.forense.1.6.1.1
                                        @Override // java.lang.Runnable
                                        public void run() {
                                            forense.this.dlDialog2.setMessage(ByteWritten + " Bytes");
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

        /* renamed from: com.bugtroid.forense$1$11  reason: invalid class name */
        /* loaded from: classes.dex */
        class AnonymousClass11 implements DialogInterface.OnClickListener {
            AnonymousClass11() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                File getcache = forense.this.getCacheDir();
                forense.this.cachedir3 = getcache.getAbsolutePath();
                forense.this.dlDialog3 = new ProgressDialog(forense.this);
                forense.this.dlDialog3.setProgressStyle(0);
                forense.this.dlDialog3.setTitle("Downloading Wifi Credentials Recovery");
                forense.this.dlDialog3.setMessage("Connecting");
                forense.this.dlDialog3.show();
                new Thread(new Runnable() { // from class: com.bugtroid.forense.1.11.1
                    @Override // java.lang.Runnable
                    public void run() {
                        String filePath = forense.this.path3;
                        final int ByteWritten = 0;
                        try {
                            URL fileUrl = new URL(forense.this.inet3);
                            URLConnection URLConn = fileUrl.openConnection();
                            InputStream is = URLConn.getInputStream();
                            String fileName = forense.this.inet3.substring(forense.this.inet3.lastIndexOf("/") + 1);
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
                                        forense.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.forense.1.11.1.2
                                            @Override // java.lang.Runnable
                                            public void run() {
                                                forense.this.dlDialog3.setTitle("Starting");
                                            }
                                        });
                                        is.close();
                                        os.flush();
                                        os.close();
                                        Thread.sleep(200L);
                                        forense.this.dlDialog3.dismiss();
                                        Intent intent = new Intent("android.intent.action.VIEW");
                                        intent.setDataAndType(Uri.fromFile(new File(abs)), "application/vnd.android.package-archive");
                                        forense.this.startActivity(intent);
                                        forense.this.finish();
                                        return;
                                    }
                                    os.write(buf, 0, ByteRead);
                                    ByteWritten += ByteRead;
                                    forense.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.forense.1.11.1.1
                                        @Override // java.lang.Runnable
                                        public void run() {
                                            forense.this.dlDialog3.setMessage(ByteWritten + " Bytes");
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

        /* renamed from: com.bugtroid.forense$1$16  reason: invalid class name */
        /* loaded from: classes.dex */
        class AnonymousClass16 implements DialogInterface.OnClickListener {
            AnonymousClass16() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                File getcache = forense.this.getCacheDir();
                forense.this.cachedir4 = getcache.getAbsolutePath();
                forense.this.dlDialog4 = new ProgressDialog(forense.this);
                forense.this.dlDialog4.setProgressStyle(0);
                forense.this.dlDialog4.setTitle("Downloading Undelete");
                forense.this.dlDialog4.setMessage("Connecting");
                forense.this.dlDialog4.show();
                new Thread(new Runnable() { // from class: com.bugtroid.forense.1.16.1
                    @Override // java.lang.Runnable
                    public void run() {
                        String filePath = forense.this.path4;
                        final int ByteWritten = 0;
                        try {
                            URL fileUrl = new URL(forense.this.inet4);
                            URLConnection URLConn = fileUrl.openConnection();
                            InputStream is = URLConn.getInputStream();
                            String fileName = forense.this.inet4.substring(forense.this.inet4.lastIndexOf("/") + 1);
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
                                        forense.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.forense.1.16.1.2
                                            @Override // java.lang.Runnable
                                            public void run() {
                                                forense.this.dlDialog4.setTitle("Starting...");
                                            }
                                        });
                                        is.close();
                                        os.flush();
                                        os.close();
                                        Thread.sleep(200L);
                                        forense.this.dlDialog4.dismiss();
                                        Intent intent = new Intent("android.intent.action.VIEW");
                                        intent.setDataAndType(Uri.fromFile(new File(abs)), "application/vnd.android.package-archive");
                                        forense.this.startActivity(intent);
                                        forense.this.finish();
                                        return;
                                    }
                                    os.write(buf, 0, ByteRead);
                                    ByteWritten += ByteRead;
                                    forense.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.forense.1.16.1.1
                                        @Override // java.lang.Runnable
                                        public void run() {
                                            forense.this.dlDialog4.setMessage(ByteWritten + " Bytes");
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

        /* renamed from: com.bugtroid.forense$1$21  reason: invalid class name */
        /* loaded from: classes.dex */
        class AnonymousClass21 implements DialogInterface.OnClickListener {
            AnonymousClass21() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                File getcache = forense.this.getCacheDir();
                forense.this.cachedir5 = getcache.getAbsolutePath();
                forense.this.dlDialog5 = new ProgressDialog(forense.this);
                forense.this.dlDialog5.setProgressStyle(0);
                forense.this.dlDialog5.setTitle("Downloading CellID Info");
                forense.this.dlDialog5.setMessage("Connecting");
                forense.this.dlDialog5.show();
                new Thread(new Runnable() { // from class: com.bugtroid.forense.1.21.1
                    @Override // java.lang.Runnable
                    public void run() {
                        String filePath = forense.this.path5;
                        final int ByteWritten = 0;
                        try {
                            URL fileUrl = new URL(forense.this.inet5);
                            URLConnection URLConn = fileUrl.openConnection();
                            InputStream is = URLConn.getInputStream();
                            String fileName = forense.this.inet5.substring(forense.this.inet5.lastIndexOf("/") + 1);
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
                                        forense.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.forense.1.21.1.2
                                            @Override // java.lang.Runnable
                                            public void run() {
                                                forense.this.dlDialog5.setTitle("Starting...");
                                            }
                                        });
                                        is.close();
                                        os.flush();
                                        os.close();
                                        Thread.sleep(200L);
                                        forense.this.dlDialog5.dismiss();
                                        Intent intent = new Intent("android.intent.action.VIEW");
                                        intent.setDataAndType(Uri.fromFile(new File(abs)), "application/vnd.android.package-archive");
                                        forense.this.startActivity(intent);
                                        forense.this.finish();
                                        return;
                                    }
                                    os.write(buf, 0, ByteRead);
                                    ByteWritten += ByteRead;
                                    forense.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.forense.1.21.1.1
                                        @Override // java.lang.Runnable
                                        public void run() {
                                            forense.this.dlDialog5.setMessage(ByteWritten + " Bytes");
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

        /* renamed from: com.bugtroid.forense$1$26  reason: invalid class name */
        /* loaded from: classes.dex */
        class AnonymousClass26 implements DialogInterface.OnClickListener {
            AnonymousClass26() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                File getcache = forense.this.getCacheDir();
                forense.this.cachedir6 = getcache.getAbsolutePath();
                forense.this.dlDialog6 = new ProgressDialog(forense.this);
                forense.this.dlDialog6.setProgressStyle(0);
                forense.this.dlDialog6.setTitle("Downloading aLogcat");
                forense.this.dlDialog6.setMessage("Connecting");
                forense.this.dlDialog6.show();
                new Thread(new Runnable() { // from class: com.bugtroid.forense.1.26.1
                    @Override // java.lang.Runnable
                    public void run() {
                        String filePath = forense.this.path6;
                        final int ByteWritten = 0;
                        try {
                            URL fileUrl = new URL(forense.this.inet6);
                            URLConnection URLConn = fileUrl.openConnection();
                            InputStream is = URLConn.getInputStream();
                            String fileName = forense.this.inet6.substring(forense.this.inet6.lastIndexOf("/") + 1);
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
                                        forense.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.forense.1.26.1.2
                                            @Override // java.lang.Runnable
                                            public void run() {
                                                forense.this.dlDialog6.setTitle("Starting...");
                                            }
                                        });
                                        is.close();
                                        os.flush();
                                        os.close();
                                        Thread.sleep(200L);
                                        forense.this.dlDialog6.dismiss();
                                        Intent intent = new Intent("android.intent.action.VIEW");
                                        intent.setDataAndType(Uri.fromFile(new File(abs)), "application/vnd.android.package-archive");
                                        forense.this.startActivity(intent);
                                        forense.this.finish();
                                        return;
                                    }
                                    os.write(buf, 0, ByteRead);
                                    ByteWritten += ByteRead;
                                    forense.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.forense.1.26.1.1
                                        @Override // java.lang.Runnable
                                        public void run() {
                                            forense.this.dlDialog6.setMessage(ByteWritten + " Bytes");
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

        /* renamed from: com.bugtroid.forense$1$31  reason: invalid class name */
        /* loaded from: classes.dex */
        class AnonymousClass31 implements DialogInterface.OnClickListener {
            AnonymousClass31() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                File getcache = forense.this.getCacheDir();
                forense.this.cachedir7 = getcache.getAbsolutePath();
                forense.this.dlDialog7 = new ProgressDialog(forense.this);
                forense.this.dlDialog7.setProgressStyle(0);
                forense.this.dlDialog7.setTitle("Downloading Wifi Key Recovery");
                forense.this.dlDialog7.setMessage("Connecting");
                forense.this.dlDialog7.show();
                new Thread(new Runnable() { // from class: com.bugtroid.forense.1.31.1
                    @Override // java.lang.Runnable
                    public void run() {
                        String filePath = forense.this.path7;
                        final int ByteWritten = 0;
                        try {
                            URL fileUrl = new URL(forense.this.inet7);
                            URLConnection URLConn = fileUrl.openConnection();
                            InputStream is = URLConn.getInputStream();
                            String fileName = forense.this.inet7.substring(forense.this.inet7.lastIndexOf("/") + 1);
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
                                        forense.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.forense.1.31.1.2
                                            @Override // java.lang.Runnable
                                            public void run() {
                                                forense.this.dlDialog7.setTitle("Starting...");
                                            }
                                        });
                                        is.close();
                                        os.flush();
                                        os.close();
                                        Thread.sleep(200L);
                                        forense.this.dlDialog7.dismiss();
                                        Intent intent = new Intent("android.intent.action.VIEW");
                                        intent.setDataAndType(Uri.fromFile(new File(abs)), "application/vnd.android.package-archive");
                                        forense.this.startActivity(intent);
                                        forense.this.finish();
                                        return;
                                    }
                                    os.write(buf, 0, ByteRead);
                                    ByteWritten += ByteRead;
                                    forense.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.forense.1.31.1.1
                                        @Override // java.lang.Runnable
                                        public void run() {
                                            forense.this.dlDialog7.setMessage(ByteWritten + " Bytes");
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

        /* renamed from: com.bugtroid.forense$1$36  reason: invalid class name */
        /* loaded from: classes.dex */
        class AnonymousClass36 implements DialogInterface.OnClickListener {
            AnonymousClass36() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                File getcache = forense.this.getCacheDir();
                forense.this.cachedir8 = getcache.getAbsolutePath();
                forense.this.dlDialog8 = new ProgressDialog(forense.this);
                forense.this.dlDialog8.setProgressStyle(0);
                forense.this.dlDialog8.setTitle("Downloading Exif Viewer");
                forense.this.dlDialog8.setMessage("Connecting");
                forense.this.dlDialog8.show();
                new Thread(new Runnable() { // from class: com.bugtroid.forense.1.36.1
                    @Override // java.lang.Runnable
                    public void run() {
                        String filePath = forense.this.path8;
                        final int ByteWritten = 0;
                        try {
                            URL fileUrl = new URL(forense.this.inet8);
                            URLConnection URLConn = fileUrl.openConnection();
                            InputStream is = URLConn.getInputStream();
                            String fileName = forense.this.inet8.substring(forense.this.inet8.lastIndexOf("/") + 1);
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
                                        forense.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.forense.1.36.1.2
                                            @Override // java.lang.Runnable
                                            public void run() {
                                                forense.this.dlDialog8.setTitle("Starting...");
                                            }
                                        });
                                        is.close();
                                        os.flush();
                                        os.close();
                                        Thread.sleep(200L);
                                        forense.this.dlDialog8.dismiss();
                                        Intent intent = new Intent("android.intent.action.VIEW");
                                        intent.setDataAndType(Uri.fromFile(new File(abs)), "application/vnd.android.package-archive");
                                        forense.this.startActivity(intent);
                                        forense.this.finish();
                                        return;
                                    }
                                    os.write(buf, 0, ByteRead);
                                    ByteWritten += ByteRead;
                                    forense.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.forense.1.36.1.1
                                        @Override // java.lang.Runnable
                                        public void run() {
                                            forense.this.dlDialog8.setMessage(ByteWritten + " Bytes");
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

        /* renamed from: com.bugtroid.forense$1$41  reason: invalid class name */
        /* loaded from: classes.dex */
        class AnonymousClass41 implements DialogInterface.OnClickListener {
            AnonymousClass41() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                File getcache = forense.this.getCacheDir();
                forense.this.cachedir9 = getcache.getAbsolutePath();
                forense.this.dlDialog9 = new ProgressDialog(forense.this);
                forense.this.dlDialog9.setProgressStyle(0);
                forense.this.dlDialog9.setTitle("Downloading USB Cleaver");
                forense.this.dlDialog9.setMessage("Connecting");
                forense.this.dlDialog9.show();
                new Thread(new Runnable() { // from class: com.bugtroid.forense.1.41.1
                    @Override // java.lang.Runnable
                    public void run() {
                        String filePath = forense.this.path9;
                        final int ByteWritten = 0;
                        try {
                            URL fileUrl = new URL(forense.this.inet9);
                            URLConnection URLConn = fileUrl.openConnection();
                            InputStream is = URLConn.getInputStream();
                            String fileName = forense.this.inet9.substring(forense.this.inet9.lastIndexOf("/") + 1);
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
                                        forense.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.forense.1.41.1.2
                                            @Override // java.lang.Runnable
                                            public void run() {
                                                forense.this.dlDialog9.setTitle("Starting...");
                                            }
                                        });
                                        is.close();
                                        os.flush();
                                        os.close();
                                        Thread.sleep(200L);
                                        forense.this.dlDialog9.dismiss();
                                        Intent intent = new Intent("android.intent.action.VIEW");
                                        intent.setDataAndType(Uri.fromFile(new File(abs)), "application/vnd.android.package-archive");
                                        forense.this.startActivity(intent);
                                        forense.this.finish();
                                        return;
                                    }
                                    os.write(buf, 0, ByteRead);
                                    ByteWritten += ByteRead;
                                    forense.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.forense.1.41.1.1
                                        @Override // java.lang.Runnable
                                        public void run() {
                                            forense.this.dlDialog9.setMessage(ByteWritten + " Bytes");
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
