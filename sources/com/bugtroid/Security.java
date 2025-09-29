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
public class Security extends Activity {
    ProgressDialog dlDialog1;
    ProgressDialog dlDialog10;
    ProgressDialog dlDialog2;
    ProgressDialog dlDialog3;
    ProgressDialog dlDialog4;
    ProgressDialog dlDialog5;
    ProgressDialog dlDialog6;
    ProgressDialog dlDialog7;
    ProgressDialog dlDialog8;
    ProgressDialog dlDialog9;
    String path1 = Environment.getExternalStorageDirectory() + "/";
    String inet1 = "http://www.bugtraq-team.com:6013/android/tools/security/com.acis-1.apk";
    String cachedir1 = "";
    String filename1 = "com.acis-1.apk";
    String path2 = Environment.getExternalStorageDirectory() + "/";
    String inet2 = "http://www.bugtraq-team.com:6013/android/tools/security/com.android.keepass-2.apk";
    String cachedir2 = "";
    String filename2 = "com.android.keepass-2.apk";
    String path3 = Environment.getExternalStorageDirectory() + "/";
    String inet3 = "http://www.bugtraq-team.com:6013/android/tools/security/com.googlecode.droidwall.free-1.apk";
    String cachedir3 = "";
    String filename3 = "com.googlecode.droidwall.free-1.apk";
    String path4 = Environment.getExternalStorageDirectory() + "/";
    String inet4 = "http://www.bugtraq-team.com:6013/android/tools/security/com.gurkedev.wifiprotector-1.apk";
    String cachedir4 = "";
    String filename4 = "com.gurkedev.wifiprotector-1.apk";
    String path5 = Environment.getExternalStorageDirectory() + "/";
    String inet5 = "http://www.bugtraq-team.com:6013/android/tools/security/com.mwr.droidhg.agent-1.apk";
    String cachedir5 = "";
    String filename5 = "com.mwr.droidhg.agent-1.apk";
    String path6 = Environment.getExternalStorageDirectory() + "/";
    String inet6 = "http://www.bugtraq-team.com:6013/android/tools/security/com.mwr.mercury-1.apk";
    String cachedir6 = "";
    String filename6 = "com.mwr.mercury-1.apk";
    String path7 = Environment.getExternalStorageDirectory() + "/";
    String inet7 = "http://www.bugtraq-team.com:6013/android/tools/security/in.webrilliance.securitykeygenerator.pro-1.apk";
    String cachedir7 = "";
    String filename7 = "in.webrilliance.securitykeygenerator.pro-1.apk";
    String path8 = Environment.getExternalStorageDirectory() + "/";
    String inet8 = "http://www.bugtraq-team.com:6013/android/tools/security/org.baole.app.blacklist-1.apk";
    String cachedir8 = "";
    String filename8 = "org.baole.app.blacklist-1.apk";
    String path9 = Environment.getExternalStorageDirectory() + "/";
    String inet9 = "http://www.bugtraq-team.com:6013/android/tools/security/org.thoughtcrime.redphone-1.apk";
    String cachedir9 = "";
    String filename9 = "org.thoughtcrime.redphone-1.apk";
    String path10 = Environment.getExternalStorageDirectory() + "/";
    String inet10 = "http://www.bugtraq-team.com:6013/android/tools/security/de.trier.infsec.koch.droidsheep.guard.free-1.apk";
    String cachedir10 = "";
    String filename10 = "de.trier.infsec.koch.droidsheep.guard.free-1.apk";
    String[] countries = {"Stripg Guard", "Keepass", "Droidwall", "Wifi Protector", "Mercury 1", "Mercury 2", "Security key Generator", "Blacklist apk", "RedPhone", "DroidSheep Guard"};
    int[] flags = {R.drawable.stripgguard, R.drawable.androidkeepass, R.drawable.droidwall, R.drawable.wifiprotector, R.drawable.mercury, R.drawable.mercury, R.drawable.securitykey, R.drawable.blacklist, R.drawable.redphone, R.drawable.droidsheepguard};
    String[] estado = {"", "", "", "", "", "", "", "", "", ""};

    @Override // android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.anonimato);
        String[] tools = {"com.acis", "com.android.keepass", "com.googlecode.droidwall.free", "com.gurkedev.wifiprotector", "com.mwr.droidhg.agent", "com.mwr.mercury", "in.webrilliance.securitykeygenerator.pro", "org.baole.app.blacklist", "org.thoughtcrime.redphone", "de.trier.infsec.koch.droidsheep.guard.free"};
        for (int num = 0; num < tools.length; num++) {
            boolean installed = appInstalledOrNot(tools[num]);
            if (installed) {
                this.estado[num] = "Status: Installed";
            } else {
                this.estado[num] = "Status: Not installed";
            }
        }
        List<HashMap<String, String>> aList = new ArrayList<>();
        for (int i = 0; i < 10; i++) {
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

    /* renamed from: com.bugtroid.Security$1  reason: invalid class name */
    /* loaded from: classes.dex */
    class AnonymousClass1 implements AdapterView.OnItemClickListener {
        AnonymousClass1() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> parent, View container, int position, long id) {
            switch (position) {
                case 0:
                    if (Security.this.estado[0].equals("Status: Not installed")) {
                        AlertDialog.Builder alertDialog1 = new AlertDialog.Builder(Security.this);
                        alertDialog1.setTitle("Stripg Guard Actions...");
                        alertDialog1.setMessage("What do you want?");
                        alertDialog1.setIcon(R.drawable.stripgguard);
                        alertDialog1.setNeutralButton("Install", new DialogInterface$OnClickListenerC01091());
                        alertDialog1.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.Security.1.2
                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(DialogInterface dialog, int which) {
                                Security.this.startActivity(new Intent("android.intent.action.INFO_STRIPGUARD"));
                            }
                        });
                        alertDialog1.show();
                        return;
                    }
                    AlertDialog.Builder alertDialog12 = new AlertDialog.Builder(Security.this);
                    alertDialog12.setTitle("Stripg Guard Actions...");
                    alertDialog12.setMessage("What do you want?");
                    alertDialog12.setIcon(R.drawable.stripgguard);
                    alertDialog12.setNeutralButton("Uninstall", new DialogInterface.OnClickListener() { // from class: com.bugtroid.Security.1.3
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Uri packageURI = Uri.parse("package:com.acis");
                            Intent uninstallIntent = new Intent("android.intent.action.DELETE", packageURI);
                            Security.this.startActivity(uninstallIntent);
                        }
                    });
                    alertDialog12.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.Security.1.4
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Security.this.startActivity(new Intent("android.intent.action.INFO_STRIPGUARD"));
                        }
                    });
                    alertDialog12.setNegativeButton("Launch", new DialogInterface.OnClickListener() { // from class: com.bugtroid.Security.1.5
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Intent LaunchIntent = Security.this.getPackageManager().getLaunchIntentForPackage("com.acis");
                            Security.this.startActivity(LaunchIntent);
                        }
                    });
                    alertDialog12.show();
                    return;
                case 1:
                    if (Security.this.estado[1].equals("Status: Not installed")) {
                        AlertDialog.Builder alertDialog2 = new AlertDialog.Builder(Security.this);
                        alertDialog2.setTitle("Keepass Actions...");
                        alertDialog2.setMessage("What do you want?");
                        alertDialog2.setIcon(R.drawable.androidkeepass);
                        alertDialog2.setNeutralButton("Install", new AnonymousClass6());
                        alertDialog2.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.Security.1.7
                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(DialogInterface dialog, int which) {
                                Security.this.startActivity(new Intent("android.intent.action.INFO_KEEPASS"));
                            }
                        });
                        alertDialog2.show();
                        return;
                    }
                    AlertDialog.Builder alertDialog22 = new AlertDialog.Builder(Security.this);
                    alertDialog22.setTitle("Keepass Actions...");
                    alertDialog22.setMessage("What do you want?");
                    alertDialog22.setIcon(R.drawable.androidkeepass);
                    alertDialog22.setNeutralButton("Uninstall", new DialogInterface.OnClickListener() { // from class: com.bugtroid.Security.1.8
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Uri packageURI = Uri.parse("package:com.android.keepass");
                            Intent uninstallIntent = new Intent("android.intent.action.DELETE", packageURI);
                            Security.this.startActivity(uninstallIntent);
                        }
                    });
                    alertDialog22.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.Security.1.9
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Security.this.startActivity(new Intent("android.intent.action.INFO_KEEPASS"));
                        }
                    });
                    alertDialog22.setNegativeButton("Launch", new DialogInterface.OnClickListener() { // from class: com.bugtroid.Security.1.10
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Intent LaunchIntent = Security.this.getPackageManager().getLaunchIntentForPackage("com.android.keepass");
                            Security.this.startActivity(LaunchIntent);
                        }
                    });
                    alertDialog22.show();
                    return;
                case 2:
                    if (Security.this.estado[2].equals("Status: Not installed")) {
                        AlertDialog.Builder alertDialog3 = new AlertDialog.Builder(Security.this);
                        alertDialog3.setTitle("Droidwall Actions...");
                        alertDialog3.setMessage("What do you want?");
                        alertDialog3.setIcon(R.drawable.droidwall);
                        alertDialog3.setNeutralButton("Install", new AnonymousClass11());
                        alertDialog3.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.Security.1.12
                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(DialogInterface dialog, int which) {
                                Security.this.startActivity(new Intent("android.intent.action.INFO_DROIDWALL"));
                            }
                        });
                        alertDialog3.show();
                        return;
                    }
                    AlertDialog.Builder alertDialog32 = new AlertDialog.Builder(Security.this);
                    alertDialog32.setTitle("Droidwall Actions...");
                    alertDialog32.setMessage("What do you want?");
                    alertDialog32.setIcon(R.drawable.droidwall);
                    alertDialog32.setNeutralButton("Uninstall", new DialogInterface.OnClickListener() { // from class: com.bugtroid.Security.1.13
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Uri packageURI = Uri.parse("package:com.googlecode.droidwall.free");
                            Intent uninstallIntent = new Intent("android.intent.action.DELETE", packageURI);
                            Security.this.startActivity(uninstallIntent);
                        }
                    });
                    alertDialog32.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.Security.1.14
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Security.this.startActivity(new Intent("android.intent.action.INFO_DROIDWALL"));
                        }
                    });
                    alertDialog32.setNegativeButton("Launch", new DialogInterface.OnClickListener() { // from class: com.bugtroid.Security.1.15
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Intent LaunchIntent = Security.this.getPackageManager().getLaunchIntentForPackage("com.googlecode.droidwall.free");
                            Security.this.startActivity(LaunchIntent);
                        }
                    });
                    alertDialog32.show();
                    return;
                case 3:
                    if (Security.this.estado[3].equals("Status: Not installed")) {
                        AlertDialog.Builder alertDialog4 = new AlertDialog.Builder(Security.this);
                        alertDialog4.setTitle("Wifi Protector Actions...");
                        alertDialog4.setMessage("What do you want?");
                        alertDialog4.setIcon(R.drawable.wifiprotector);
                        alertDialog4.setNeutralButton("Install", new AnonymousClass16());
                        alertDialog4.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.Security.1.17
                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(DialogInterface dialog, int which) {
                                Security.this.startActivity(new Intent("android.intent.action.INFO_WIFIPROTECTOR"));
                            }
                        });
                        alertDialog4.show();
                        return;
                    }
                    AlertDialog.Builder alertDialog42 = new AlertDialog.Builder(Security.this);
                    alertDialog42.setTitle("Wifi Protector Actions...");
                    alertDialog42.setMessage("What do you want?");
                    alertDialog42.setIcon(R.drawable.wifiprotector);
                    alertDialog42.setNeutralButton("Uninstall", new DialogInterface.OnClickListener() { // from class: com.bugtroid.Security.1.18
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Uri packageURI = Uri.parse("package:com.gurkedev.wifiprotector");
                            Intent uninstallIntent = new Intent("android.intent.action.DELETE", packageURI);
                            Security.this.startActivity(uninstallIntent);
                        }
                    });
                    alertDialog42.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.Security.1.19
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Security.this.startActivity(new Intent("android.intent.action.INFO_WIFIPROTECTOR"));
                        }
                    });
                    alertDialog42.setNegativeButton("Launch", new DialogInterface.OnClickListener() { // from class: com.bugtroid.Security.1.20
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Intent LaunchIntent = Security.this.getPackageManager().getLaunchIntentForPackage("com.gurkedev.wifiprotector");
                            Security.this.startActivity(LaunchIntent);
                        }
                    });
                    alertDialog42.show();
                    return;
                case 4:
                    if (Security.this.estado[4].equals("Status: Not installed")) {
                        AlertDialog.Builder alertDialog5 = new AlertDialog.Builder(Security.this);
                        alertDialog5.setTitle("Mercury 1 Actions...");
                        alertDialog5.setMessage("What do you want?");
                        alertDialog5.setIcon(R.drawable.mercury);
                        alertDialog5.setNeutralButton("Install", new AnonymousClass21());
                        alertDialog5.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.Security.1.22
                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(DialogInterface dialog, int which) {
                                Security.this.startActivity(new Intent("android.intent.action.INFO_MERCURY1"));
                            }
                        });
                        alertDialog5.show();
                        return;
                    }
                    AlertDialog.Builder alertDialog52 = new AlertDialog.Builder(Security.this);
                    alertDialog52.setTitle("Mercury 1 Actions...");
                    alertDialog52.setMessage("What do you want?");
                    alertDialog52.setIcon(R.drawable.mercury);
                    alertDialog52.setNeutralButton("Uninstall", new DialogInterface.OnClickListener() { // from class: com.bugtroid.Security.1.23
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Uri packageURI = Uri.parse("package:com.mwr.droidhg.agent");
                            Intent uninstallIntent = new Intent("android.intent.action.DELETE", packageURI);
                            Security.this.startActivity(uninstallIntent);
                        }
                    });
                    alertDialog52.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.Security.1.24
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Security.this.startActivity(new Intent("android.intent.action.INFO_MERCURY1"));
                        }
                    });
                    alertDialog52.setNegativeButton("Launch", new DialogInterface.OnClickListener() { // from class: com.bugtroid.Security.1.25
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Intent LaunchIntent = Security.this.getPackageManager().getLaunchIntentForPackage("com.mwr.droidhg.agent");
                            Security.this.startActivity(LaunchIntent);
                        }
                    });
                    alertDialog52.show();
                    return;
                case 5:
                    if (Security.this.estado[5].equals("Status: Not installed")) {
                        AlertDialog.Builder alertDialog6 = new AlertDialog.Builder(Security.this);
                        alertDialog6.setTitle("Mercury 2 Actions...");
                        alertDialog6.setMessage("What do you want?");
                        alertDialog6.setIcon(R.drawable.mercury);
                        alertDialog6.setNeutralButton("Install", new AnonymousClass26());
                        alertDialog6.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.Security.1.27
                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(DialogInterface dialog, int which) {
                                Security.this.startActivity(new Intent("android.intent.action.INFO_MERCURY2"));
                            }
                        });
                        alertDialog6.show();
                        return;
                    }
                    AlertDialog.Builder alertDialog62 = new AlertDialog.Builder(Security.this);
                    alertDialog62.setTitle("Mercury 2 Actions...");
                    alertDialog62.setMessage("What do you want?");
                    alertDialog62.setIcon(R.drawable.mercury);
                    alertDialog62.setNeutralButton("Uninstall", new DialogInterface.OnClickListener() { // from class: com.bugtroid.Security.1.28
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Uri packageURI = Uri.parse("package:com.mwr.mercury");
                            Intent uninstallIntent = new Intent("android.intent.action.DELETE", packageURI);
                            Security.this.startActivity(uninstallIntent);
                        }
                    });
                    alertDialog62.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.Security.1.29
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Security.this.startActivity(new Intent("android.intent.action.INFO_MERCURY2"));
                        }
                    });
                    alertDialog62.setNegativeButton("Launch", new DialogInterface.OnClickListener() { // from class: com.bugtroid.Security.1.30
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Intent LaunchIntent = Security.this.getPackageManager().getLaunchIntentForPackage("com.mwr.mercury");
                            Security.this.startActivity(LaunchIntent);
                        }
                    });
                    alertDialog62.show();
                    return;
                case 6:
                    if (Security.this.estado[6].equals("Status: Not installed")) {
                        AlertDialog.Builder alertDialog7 = new AlertDialog.Builder(Security.this);
                        alertDialog7.setTitle("Security key Generator Actions...");
                        alertDialog7.setMessage("What do you want?");
                        alertDialog7.setIcon(R.drawable.securitykey);
                        alertDialog7.setNeutralButton("Install", new AnonymousClass31());
                        alertDialog7.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.Security.1.32
                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(DialogInterface dialog, int which) {
                                Security.this.startActivity(new Intent("android.intent.action.INFO_SECUTIRYKEY"));
                            }
                        });
                        alertDialog7.show();
                        return;
                    }
                    AlertDialog.Builder alertDialog72 = new AlertDialog.Builder(Security.this);
                    alertDialog72.setTitle("Security key Generator Actions...");
                    alertDialog72.setMessage("What do you want?");
                    alertDialog72.setIcon(R.drawable.securitykey);
                    alertDialog72.setNeutralButton("Uninstall", new DialogInterface.OnClickListener() { // from class: com.bugtroid.Security.1.33
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Uri packageURI = Uri.parse("package:in.webrilliance.securitykeygenerator.pro");
                            Intent uninstallIntent = new Intent("android.intent.action.DELETE", packageURI);
                            Security.this.startActivity(uninstallIntent);
                        }
                    });
                    alertDialog72.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.Security.1.34
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Security.this.startActivity(new Intent("android.intent.action.INFO_SECUTIRYKEY"));
                        }
                    });
                    alertDialog72.setNegativeButton("Launch", new DialogInterface.OnClickListener() { // from class: com.bugtroid.Security.1.35
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Intent LaunchIntent = Security.this.getPackageManager().getLaunchIntentForPackage("in.webrilliance.securitykeygenerator.pro");
                            Security.this.startActivity(LaunchIntent);
                        }
                    });
                    alertDialog72.show();
                    return;
                case MotionEventCompat.ACTION_HOVER_MOVE /* 7 */:
                    if (Security.this.estado[7].equals("Status: Not installed")) {
                        AlertDialog.Builder alertDialog8 = new AlertDialog.Builder(Security.this);
                        alertDialog8.setTitle("Blacklist Actions...");
                        alertDialog8.setMessage("What do you want?");
                        alertDialog8.setIcon(R.drawable.blacklist);
                        alertDialog8.setNeutralButton("Install", new AnonymousClass36());
                        alertDialog8.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.Security.1.37
                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(DialogInterface dialog, int which) {
                                Security.this.startActivity(new Intent("android.intent.action.INFO_BLACKLIST"));
                            }
                        });
                        alertDialog8.show();
                        return;
                    }
                    AlertDialog.Builder alertDialog82 = new AlertDialog.Builder(Security.this);
                    alertDialog82.setTitle("Blacklist Actions...");
                    alertDialog82.setMessage("What do you want?");
                    alertDialog82.setIcon(R.drawable.blacklist);
                    alertDialog82.setNeutralButton("Uninstall", new DialogInterface.OnClickListener() { // from class: com.bugtroid.Security.1.38
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Uri packageURI = Uri.parse("package:org.baole.app.blacklist");
                            Intent uninstallIntent = new Intent("android.intent.action.DELETE", packageURI);
                            Security.this.startActivity(uninstallIntent);
                        }
                    });
                    alertDialog82.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.Security.1.39
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Security.this.startActivity(new Intent("android.intent.action.INFO_BLACKLIST"));
                        }
                    });
                    alertDialog82.setNegativeButton("Launch", new DialogInterface.OnClickListener() { // from class: com.bugtroid.Security.1.40
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Intent LaunchIntent = Security.this.getPackageManager().getLaunchIntentForPackage("org.baole.app.blacklist");
                            Security.this.startActivity(LaunchIntent);
                        }
                    });
                    alertDialog82.show();
                    return;
                case 8:
                    if (Security.this.estado[8].equals("Status: Not installed")) {
                        AlertDialog.Builder alertDialog9 = new AlertDialog.Builder(Security.this);
                        alertDialog9.setTitle("RedPhone Actions...");
                        alertDialog9.setMessage("What do you want?");
                        alertDialog9.setIcon(R.drawable.redphone);
                        alertDialog9.setNeutralButton("Install", new AnonymousClass41());
                        alertDialog9.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.Security.1.42
                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(DialogInterface dialog, int which) {
                                Security.this.startActivity(new Intent("android.intent.action.INFO_REDPHONE"));
                            }
                        });
                        alertDialog9.show();
                        return;
                    }
                    AlertDialog.Builder alertDialog92 = new AlertDialog.Builder(Security.this);
                    alertDialog92.setTitle("RedPhone Actions...");
                    alertDialog92.setMessage("What do you want?");
                    alertDialog92.setIcon(R.drawable.redphone);
                    alertDialog92.setNeutralButton("Uninstall", new DialogInterface.OnClickListener() { // from class: com.bugtroid.Security.1.43
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Uri packageURI = Uri.parse("package:org.thoughtcrime.redphone");
                            Intent uninstallIntent = new Intent("android.intent.action.DELETE", packageURI);
                            Security.this.startActivity(uninstallIntent);
                        }
                    });
                    alertDialog92.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.Security.1.44
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Security.this.startActivity(new Intent("android.intent.action.INFO_REDPHONE"));
                        }
                    });
                    alertDialog92.setNegativeButton("Launch", new DialogInterface.OnClickListener() { // from class: com.bugtroid.Security.1.45
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Intent LaunchIntent = Security.this.getPackageManager().getLaunchIntentForPackage("org.thoughtcrime.redphone");
                            Security.this.startActivity(LaunchIntent);
                        }
                    });
                    alertDialog92.show();
                    return;
                case MotionEventCompat.ACTION_HOVER_ENTER /* 9 */:
                    if (Security.this.estado[9].equals("Status: Not installed")) {
                        AlertDialog.Builder alertDialog10 = new AlertDialog.Builder(Security.this);
                        alertDialog10.setTitle("DroidSheep Guard Actions...");
                        alertDialog10.setMessage("What do you want?");
                        alertDialog10.setIcon(R.drawable.droidsheepguard);
                        alertDialog10.setNeutralButton("Install", new AnonymousClass46());
                        alertDialog10.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.Security.1.47
                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(DialogInterface dialog, int which) {
                                Security.this.startActivity(new Intent("android.intent.action.INFO_DROIDSHEEP"));
                            }
                        });
                        alertDialog10.show();
                        return;
                    }
                    AlertDialog.Builder alertDialog102 = new AlertDialog.Builder(Security.this);
                    alertDialog102.setTitle("DroidSheep Guard Actions...");
                    alertDialog102.setMessage("What do you want?");
                    alertDialog102.setIcon(R.drawable.droidsheepguard);
                    alertDialog102.setNeutralButton("Uninstall", new DialogInterface.OnClickListener() { // from class: com.bugtroid.Security.1.48
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Uri packageURI = Uri.parse("package:de.trier.infsec.koch.droidsheep.guard.free");
                            Intent uninstallIntent = new Intent("android.intent.action.DELETE", packageURI);
                            Security.this.startActivity(uninstallIntent);
                        }
                    });
                    alertDialog102.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.Security.1.49
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Security.this.startActivity(new Intent("android.intent.action.INFO_DROIDSHEEP"));
                        }
                    });
                    alertDialog102.setNegativeButton("Launch", new DialogInterface.OnClickListener() { // from class: com.bugtroid.Security.1.50
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Intent LaunchIntent = Security.this.getPackageManager().getLaunchIntentForPackage("de.trier.infsec.koch.droidsheep.guard.free");
                            Security.this.startActivity(LaunchIntent);
                        }
                    });
                    alertDialog102.show();
                    return;
                default:
                    return;
            }
        }

        /* renamed from: com.bugtroid.Security$1$1  reason: invalid class name and collision with other inner class name */
        /* loaded from: classes.dex */
        class DialogInterface$OnClickListenerC01091 implements DialogInterface.OnClickListener {
            DialogInterface$OnClickListenerC01091() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                File getcache = Security.this.getCacheDir();
                Security.this.cachedir1 = getcache.getAbsolutePath();
                Security.this.dlDialog1 = new ProgressDialog(Security.this);
                Security.this.dlDialog1.setProgressStyle(0);
                Security.this.dlDialog1.setTitle("Downloading Stripg Guard");
                Security.this.dlDialog1.setMessage("Connecting");
                Security.this.dlDialog1.show();
                new Thread(new Runnable() { // from class: com.bugtroid.Security.1.1.1
                    @Override // java.lang.Runnable
                    public void run() {
                        String filePath = Security.this.path1;
                        final int ByteWritten = 0;
                        try {
                            URL fileUrl = new URL(Security.this.inet1);
                            URLConnection URLConn = fileUrl.openConnection();
                            InputStream is = URLConn.getInputStream();
                            String fileName = Security.this.inet1.substring(Security.this.inet1.lastIndexOf("/") + 1);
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
                                        Security.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.Security.1.1.1.2
                                            @Override // java.lang.Runnable
                                            public void run() {
                                                Security.this.dlDialog1.setTitle("Starting...");
                                            }
                                        });
                                        is.close();
                                        os.flush();
                                        os.close();
                                        Thread.sleep(200L);
                                        Security.this.dlDialog1.dismiss();
                                        Intent intent = new Intent("android.intent.action.VIEW");
                                        intent.setDataAndType(Uri.fromFile(new File(abs)), "application/vnd.android.package-archive");
                                        Security.this.startActivity(intent);
                                        Security.this.finish();
                                        return;
                                    }
                                    os.write(buf, 0, ByteRead);
                                    ByteWritten += ByteRead;
                                    Security.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.Security.1.1.1.1
                                        @Override // java.lang.Runnable
                                        public void run() {
                                            Security.this.dlDialog1.setMessage(ByteWritten + " Bytes");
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

        /* renamed from: com.bugtroid.Security$1$6  reason: invalid class name */
        /* loaded from: classes.dex */
        class AnonymousClass6 implements DialogInterface.OnClickListener {
            AnonymousClass6() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                File getcache = Security.this.getCacheDir();
                Security.this.cachedir2 = getcache.getAbsolutePath();
                Security.this.dlDialog2 = new ProgressDialog(Security.this);
                Security.this.dlDialog2.setProgressStyle(0);
                Security.this.dlDialog2.setTitle("Downloading Keepass");
                Security.this.dlDialog2.setMessage("Connecting");
                Security.this.dlDialog2.show();
                new Thread(new Runnable() { // from class: com.bugtroid.Security.1.6.1
                    @Override // java.lang.Runnable
                    public void run() {
                        String filePath = Security.this.path2;
                        final int ByteWritten = 0;
                        try {
                            URL fileUrl = new URL(Security.this.inet2);
                            URLConnection URLConn = fileUrl.openConnection();
                            InputStream is = URLConn.getInputStream();
                            String fileName = Security.this.inet2.substring(Security.this.inet2.lastIndexOf("/") + 1);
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
                                        Security.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.Security.1.6.1.2
                                            @Override // java.lang.Runnable
                                            public void run() {
                                                Security.this.dlDialog2.setTitle("Starting...");
                                            }
                                        });
                                        is.close();
                                        os.flush();
                                        os.close();
                                        Thread.sleep(200L);
                                        Security.this.dlDialog2.dismiss();
                                        Intent intent = new Intent("android.intent.action.VIEW");
                                        intent.setDataAndType(Uri.fromFile(new File(abs)), "application/vnd.android.package-archive");
                                        Security.this.startActivity(intent);
                                        Security.this.finish();
                                        return;
                                    }
                                    os.write(buf, 0, ByteRead);
                                    ByteWritten += ByteRead;
                                    Security.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.Security.1.6.1.1
                                        @Override // java.lang.Runnable
                                        public void run() {
                                            Security.this.dlDialog2.setMessage(ByteWritten + " Bytes");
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

        /* renamed from: com.bugtroid.Security$1$11  reason: invalid class name */
        /* loaded from: classes.dex */
        class AnonymousClass11 implements DialogInterface.OnClickListener {
            AnonymousClass11() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                File getcache = Security.this.getCacheDir();
                Security.this.cachedir3 = getcache.getAbsolutePath();
                Security.this.dlDialog3 = new ProgressDialog(Security.this);
                Security.this.dlDialog3.setProgressStyle(0);
                Security.this.dlDialog3.setTitle("Downloading Droidwall");
                Security.this.dlDialog3.setMessage("Connecting");
                Security.this.dlDialog3.show();
                new Thread(new Runnable() { // from class: com.bugtroid.Security.1.11.1
                    @Override // java.lang.Runnable
                    public void run() {
                        String filePath = Security.this.path3;
                        final int ByteWritten = 0;
                        try {
                            URL fileUrl = new URL(Security.this.inet3);
                            URLConnection URLConn = fileUrl.openConnection();
                            InputStream is = URLConn.getInputStream();
                            String fileName = Security.this.inet3.substring(Security.this.inet3.lastIndexOf("/") + 1);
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
                                        Security.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.Security.1.11.1.2
                                            @Override // java.lang.Runnable
                                            public void run() {
                                                Security.this.dlDialog3.setTitle("Starting...");
                                            }
                                        });
                                        is.close();
                                        os.flush();
                                        os.close();
                                        Thread.sleep(200L);
                                        Security.this.dlDialog3.dismiss();
                                        Intent intent = new Intent("android.intent.action.VIEW");
                                        intent.setDataAndType(Uri.fromFile(new File(abs)), "application/vnd.android.package-archive");
                                        Security.this.startActivity(intent);
                                        Security.this.finish();
                                        return;
                                    }
                                    os.write(buf, 0, ByteRead);
                                    ByteWritten += ByteRead;
                                    Security.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.Security.1.11.1.1
                                        @Override // java.lang.Runnable
                                        public void run() {
                                            Security.this.dlDialog3.setMessage(ByteWritten + " Bytes");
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

        /* renamed from: com.bugtroid.Security$1$16  reason: invalid class name */
        /* loaded from: classes.dex */
        class AnonymousClass16 implements DialogInterface.OnClickListener {
            AnonymousClass16() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                File getcache = Security.this.getCacheDir();
                Security.this.cachedir4 = getcache.getAbsolutePath();
                Security.this.dlDialog4 = new ProgressDialog(Security.this);
                Security.this.dlDialog4.setProgressStyle(0);
                Security.this.dlDialog4.setTitle("Downloading Wifi Protector");
                Security.this.dlDialog4.setMessage("Connecting");
                Security.this.dlDialog4.show();
                new Thread(new Runnable() { // from class: com.bugtroid.Security.1.16.1
                    @Override // java.lang.Runnable
                    public void run() {
                        String filePath = Security.this.path4;
                        final int ByteWritten = 0;
                        try {
                            URL fileUrl = new URL(Security.this.inet4);
                            URLConnection URLConn = fileUrl.openConnection();
                            InputStream is = URLConn.getInputStream();
                            String fileName = Security.this.inet4.substring(Security.this.inet4.lastIndexOf("/") + 1);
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
                                        Security.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.Security.1.16.1.2
                                            @Override // java.lang.Runnable
                                            public void run() {
                                                Security.this.dlDialog4.setTitle("Starting...");
                                            }
                                        });
                                        is.close();
                                        os.flush();
                                        os.close();
                                        Thread.sleep(200L);
                                        Security.this.dlDialog4.dismiss();
                                        Intent intent = new Intent("android.intent.action.VIEW");
                                        intent.setDataAndType(Uri.fromFile(new File(abs)), "application/vnd.android.package-archive");
                                        Security.this.startActivity(intent);
                                        Security.this.finish();
                                        return;
                                    }
                                    os.write(buf, 0, ByteRead);
                                    ByteWritten += ByteRead;
                                    Security.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.Security.1.16.1.1
                                        @Override // java.lang.Runnable
                                        public void run() {
                                            Security.this.dlDialog4.setMessage(ByteWritten + " Bytes");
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

        /* renamed from: com.bugtroid.Security$1$21  reason: invalid class name */
        /* loaded from: classes.dex */
        class AnonymousClass21 implements DialogInterface.OnClickListener {
            AnonymousClass21() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                File getcache = Security.this.getCacheDir();
                Security.this.cachedir5 = getcache.getAbsolutePath();
                Security.this.dlDialog5 = new ProgressDialog(Security.this);
                Security.this.dlDialog5.setProgressStyle(0);
                Security.this.dlDialog5.setTitle("Downloading Mercury 1");
                Security.this.dlDialog5.setMessage("Connecting");
                Security.this.dlDialog5.show();
                new Thread(new Runnable() { // from class: com.bugtroid.Security.1.21.1
                    @Override // java.lang.Runnable
                    public void run() {
                        String filePath = Security.this.path5;
                        final int ByteWritten = 0;
                        try {
                            URL fileUrl = new URL(Security.this.inet5);
                            URLConnection URLConn = fileUrl.openConnection();
                            InputStream is = URLConn.getInputStream();
                            String fileName = Security.this.inet5.substring(Security.this.inet5.lastIndexOf("/") + 1);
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
                                        Security.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.Security.1.21.1.2
                                            @Override // java.lang.Runnable
                                            public void run() {
                                                Security.this.dlDialog5.setTitle("Starting...");
                                            }
                                        });
                                        is.close();
                                        os.flush();
                                        os.close();
                                        Thread.sleep(200L);
                                        Security.this.dlDialog5.dismiss();
                                        Intent intent = new Intent("android.intent.action.VIEW");
                                        intent.setDataAndType(Uri.fromFile(new File(abs)), "application/vnd.android.package-archive");
                                        Security.this.startActivity(intent);
                                        Security.this.finish();
                                        return;
                                    }
                                    os.write(buf, 0, ByteRead);
                                    ByteWritten += ByteRead;
                                    Security.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.Security.1.21.1.1
                                        @Override // java.lang.Runnable
                                        public void run() {
                                            Security.this.dlDialog5.setMessage(ByteWritten + " Bytes");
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

        /* renamed from: com.bugtroid.Security$1$26  reason: invalid class name */
        /* loaded from: classes.dex */
        class AnonymousClass26 implements DialogInterface.OnClickListener {
            AnonymousClass26() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                File getcache = Security.this.getCacheDir();
                Security.this.cachedir6 = getcache.getAbsolutePath();
                Security.this.dlDialog6 = new ProgressDialog(Security.this);
                Security.this.dlDialog6.setProgressStyle(0);
                Security.this.dlDialog6.setTitle("Downloading Mercury 2");
                Security.this.dlDialog6.setMessage("Connecting");
                Security.this.dlDialog6.show();
                new Thread(new Runnable() { // from class: com.bugtroid.Security.1.26.1
                    @Override // java.lang.Runnable
                    public void run() {
                        String filePath = Security.this.path6;
                        final int ByteWritten = 0;
                        try {
                            URL fileUrl = new URL(Security.this.inet6);
                            URLConnection URLConn = fileUrl.openConnection();
                            InputStream is = URLConn.getInputStream();
                            String fileName = Security.this.inet6.substring(Security.this.inet6.lastIndexOf("/") + 1);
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
                                        Security.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.Security.1.26.1.2
                                            @Override // java.lang.Runnable
                                            public void run() {
                                                Security.this.dlDialog6.setTitle("Starting...");
                                            }
                                        });
                                        is.close();
                                        os.flush();
                                        os.close();
                                        Thread.sleep(200L);
                                        Security.this.dlDialog6.dismiss();
                                        Intent intent = new Intent("android.intent.action.VIEW");
                                        intent.setDataAndType(Uri.fromFile(new File(abs)), "application/vnd.android.package-archive");
                                        Security.this.startActivity(intent);
                                        Security.this.finish();
                                        return;
                                    }
                                    os.write(buf, 0, ByteRead);
                                    ByteWritten += ByteRead;
                                    Security.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.Security.1.26.1.1
                                        @Override // java.lang.Runnable
                                        public void run() {
                                            Security.this.dlDialog6.setMessage(ByteWritten + " Bytes");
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

        /* renamed from: com.bugtroid.Security$1$31  reason: invalid class name */
        /* loaded from: classes.dex */
        class AnonymousClass31 implements DialogInterface.OnClickListener {
            AnonymousClass31() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                File getcache = Security.this.getCacheDir();
                Security.this.cachedir7 = getcache.getAbsolutePath();
                Security.this.dlDialog7 = new ProgressDialog(Security.this);
                Security.this.dlDialog7.setProgressStyle(0);
                Security.this.dlDialog7.setTitle("Downloading Security key Generator");
                Security.this.dlDialog7.setMessage("Connecting");
                Security.this.dlDialog7.show();
                new Thread(new Runnable() { // from class: com.bugtroid.Security.1.31.1
                    @Override // java.lang.Runnable
                    public void run() {
                        String filePath = Security.this.path7;
                        final int ByteWritten = 0;
                        try {
                            URL fileUrl = new URL(Security.this.inet7);
                            URLConnection URLConn = fileUrl.openConnection();
                            InputStream is = URLConn.getInputStream();
                            String fileName = Security.this.inet7.substring(Security.this.inet7.lastIndexOf("/") + 1);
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
                                        Security.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.Security.1.31.1.2
                                            @Override // java.lang.Runnable
                                            public void run() {
                                                Security.this.dlDialog7.setTitle("Starting...");
                                            }
                                        });
                                        is.close();
                                        os.flush();
                                        os.close();
                                        Thread.sleep(200L);
                                        Security.this.dlDialog7.dismiss();
                                        Intent intent = new Intent("android.intent.action.VIEW");
                                        intent.setDataAndType(Uri.fromFile(new File(abs)), "application/vnd.android.package-archive");
                                        Security.this.startActivity(intent);
                                        Security.this.finish();
                                        return;
                                    }
                                    os.write(buf, 0, ByteRead);
                                    ByteWritten += ByteRead;
                                    Security.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.Security.1.31.1.1
                                        @Override // java.lang.Runnable
                                        public void run() {
                                            Security.this.dlDialog7.setMessage(ByteWritten + " Bytes");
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

        /* renamed from: com.bugtroid.Security$1$36  reason: invalid class name */
        /* loaded from: classes.dex */
        class AnonymousClass36 implements DialogInterface.OnClickListener {
            AnonymousClass36() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                File getcache = Security.this.getCacheDir();
                Security.this.cachedir8 = getcache.getAbsolutePath();
                Security.this.dlDialog8 = new ProgressDialog(Security.this);
                Security.this.dlDialog8.setProgressStyle(0);
                Security.this.dlDialog8.setTitle("Downloading Blacklist");
                Security.this.dlDialog8.setMessage("Connecting");
                Security.this.dlDialog8.show();
                new Thread(new Runnable() { // from class: com.bugtroid.Security.1.36.1
                    @Override // java.lang.Runnable
                    public void run() {
                        String filePath = Security.this.path8;
                        final int ByteWritten = 0;
                        try {
                            URL fileUrl = new URL(Security.this.inet8);
                            URLConnection URLConn = fileUrl.openConnection();
                            InputStream is = URLConn.getInputStream();
                            String fileName = Security.this.inet8.substring(Security.this.inet8.lastIndexOf("/") + 1);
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
                                        Security.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.Security.1.36.1.2
                                            @Override // java.lang.Runnable
                                            public void run() {
                                                Security.this.dlDialog8.setTitle("Starting...");
                                            }
                                        });
                                        is.close();
                                        os.flush();
                                        os.close();
                                        Thread.sleep(200L);
                                        Security.this.dlDialog8.dismiss();
                                        Intent intent = new Intent("android.intent.action.VIEW");
                                        intent.setDataAndType(Uri.fromFile(new File(abs)), "application/vnd.android.package-archive");
                                        Security.this.startActivity(intent);
                                        Security.this.finish();
                                        return;
                                    }
                                    os.write(buf, 0, ByteRead);
                                    ByteWritten += ByteRead;
                                    Security.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.Security.1.36.1.1
                                        @Override // java.lang.Runnable
                                        public void run() {
                                            Security.this.dlDialog8.setMessage(ByteWritten + " Bytes");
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

        /* renamed from: com.bugtroid.Security$1$41  reason: invalid class name */
        /* loaded from: classes.dex */
        class AnonymousClass41 implements DialogInterface.OnClickListener {
            AnonymousClass41() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                File getcache = Security.this.getCacheDir();
                Security.this.cachedir9 = getcache.getAbsolutePath();
                Security.this.dlDialog9 = new ProgressDialog(Security.this);
                Security.this.dlDialog9.setProgressStyle(0);
                Security.this.dlDialog9.setTitle("Downloading RedPhone");
                Security.this.dlDialog9.setMessage("Connecting");
                Security.this.dlDialog9.show();
                new Thread(new Runnable() { // from class: com.bugtroid.Security.1.41.1
                    @Override // java.lang.Runnable
                    public void run() {
                        String filePath = Security.this.path9;
                        final int ByteWritten = 0;
                        try {
                            URL fileUrl = new URL(Security.this.inet9);
                            URLConnection URLConn = fileUrl.openConnection();
                            InputStream is = URLConn.getInputStream();
                            String fileName = Security.this.inet9.substring(Security.this.inet9.lastIndexOf("/") + 1);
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
                                        Security.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.Security.1.41.1.2
                                            @Override // java.lang.Runnable
                                            public void run() {
                                                Security.this.dlDialog9.setTitle("Starting...");
                                            }
                                        });
                                        is.close();
                                        os.flush();
                                        os.close();
                                        Thread.sleep(200L);
                                        Security.this.dlDialog9.dismiss();
                                        Intent intent = new Intent("android.intent.action.VIEW");
                                        intent.setDataAndType(Uri.fromFile(new File(abs)), "application/vnd.android.package-archive");
                                        Security.this.startActivity(intent);
                                        Security.this.finish();
                                        return;
                                    }
                                    os.write(buf, 0, ByteRead);
                                    ByteWritten += ByteRead;
                                    Security.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.Security.1.41.1.1
                                        @Override // java.lang.Runnable
                                        public void run() {
                                            Security.this.dlDialog9.setMessage(ByteWritten + " Bytes");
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

        /* renamed from: com.bugtroid.Security$1$46  reason: invalid class name */
        /* loaded from: classes.dex */
        class AnonymousClass46 implements DialogInterface.OnClickListener {
            AnonymousClass46() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                File getcache = Security.this.getCacheDir();
                Security.this.cachedir10 = getcache.getAbsolutePath();
                Security.this.dlDialog10 = new ProgressDialog(Security.this);
                Security.this.dlDialog10.setProgressStyle(0);
                Security.this.dlDialog10.setTitle("Downloading DroidSheep Guard");
                Security.this.dlDialog10.setMessage("Connecting");
                Security.this.dlDialog10.show();
                new Thread(new Runnable() { // from class: com.bugtroid.Security.1.46.1
                    @Override // java.lang.Runnable
                    public void run() {
                        String filePath = Security.this.path10;
                        final int ByteWritten = 0;
                        try {
                            URL fileUrl = new URL(Security.this.inet10);
                            URLConnection URLConn = fileUrl.openConnection();
                            InputStream is = URLConn.getInputStream();
                            String fileName = Security.this.inet10.substring(Security.this.inet10.lastIndexOf("/") + 1);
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
                                        Security.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.Security.1.46.1.2
                                            @Override // java.lang.Runnable
                                            public void run() {
                                                Security.this.dlDialog10.setTitle("Starting...");
                                            }
                                        });
                                        is.close();
                                        os.flush();
                                        os.close();
                                        Thread.sleep(200L);
                                        Security.this.dlDialog10.dismiss();
                                        Intent intent = new Intent("android.intent.action.VIEW");
                                        intent.setDataAndType(Uri.fromFile(new File(abs)), "application/vnd.android.package-archive");
                                        Security.this.startActivity(intent);
                                        Security.this.finish();
                                        return;
                                    }
                                    os.write(buf, 0, ByteRead);
                                    ByteWritten += ByteRead;
                                    Security.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.Security.1.46.1.1
                                        @Override // java.lang.Runnable
                                        public void run() {
                                            Security.this.dlDialog10.setMessage(ByteWritten + " Bytes");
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
