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
public class People_search extends Activity {
    ProgressDialog dlDialog1;
    ProgressDialog dlDialog2;
    ProgressDialog dlDialog3;
    ProgressDialog dlDialog4;
    ProgressDialog dlDialog5;
    ProgressDialog dlDialog6;
    ProgressDialog dlDialog7;
    ProgressDialog dlDialog8;
    String path1 = Environment.getExternalStorageDirectory() + "/";
    String inet1 = "http://www.bugtraq-team.com:6013/android/tools/people/com.yelster.one23people.android-1.apk";
    String cachedir1 = "";
    String filename1 = "com.yelster.one23people.android-1.apk";
    String path2 = Environment.getExternalStorageDirectory() + "/";
    String inet2 = "http://www.bugtraq-team.com:6013/android/tools/people/de.carknue.gmon2-1.apk";
    String cachedir2 = "";
    String filename2 = "de.carknue.gmon2-1.apk";
    String path3 = Environment.getExternalStorageDirectory() + "/";
    String inet3 = "http://www.bugtraq-team.com:6013/android/tools/people/net.wigle.wigleandroid-1.apk";
    String cachedir3 = "";
    String filename3 = "net.wigle.wigleandroid-1.apk";
    String path4 = Environment.getExternalStorageDirectory() + "/";
    String inet4 = "http://www.bugtraq-team.com:6013/android/tools/people/org.mikebannion.tineyesearch-1.apk";
    String cachedir4 = "";
    String filename4 = "org.mikebannion.tineyesearch-1.apk";
    String path5 = Environment.getExternalStorageDirectory() + "/";
    String inet5 = "http://www.bugtraq-team.com:6013/android/tools/people/rl.datosde-1.apk";
    String cachedir5 = "";
    String filename5 = "rl.datosde-1.apk";
    String path6 = Environment.getExternalStorageDirectory() + "/";
    String inet6 = "http://www.bugtraq-team.com:6013/android/tools/people/com.andromo.dev10290.app217329-1.apk";
    String cachedir6 = "";
    String filename6 = "com.andromo.dev10290.app217329-1.apk";
    String path7 = Environment.getExternalStorageDirectory() + "/";
    String inet7 = "http://www.bugtraq-team.com:6013/android/tools/people/com.centroidmedia.wow-1.apk";
    String cachedir7 = "";
    String filename7 = "com.centroidmedia.wow-1.apk";
    String path8 = Environment.getExternalStorageDirectory() + "/";
    String inet8 = "http://www.bugtraq-team.com:6013/android/tools/people/com.macrosoft.android.monsterspider-1.apk";
    String cachedir8 = "";
    String filename8 = "com.macrosoft.android.monsterspider-1.apk";
    String[] countries = {"123people", "Gmon2", "Wigle Wifi Wardriving", "MB Search for TinEye", "People Search", "Search People", "KGB People", "Monster Spyder"};
    int[] flags = {R.drawable.people, R.drawable.gmon, R.drawable.wiglewifiwardriving, R.drawable.mbsearch, R.drawable.peoplesearch, R.drawable.peoplesearchh, R.drawable.kgbpeople, R.drawable.monsterspider};
    String[] estado = {"", "", "", "", "", "", "", ""};

    @Override // android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.anonimato);
        String[] tools = {"com.yelster.one23people.android", "de.carknue.gmon2", "net.wigle.wigleandroid", "org.mikebannion.tineyesearch", "rl.datosde", "com.andromo.dev10290.app217329", "com.centroidmedia.wow", "com.macrosoft.android.monsterspider"};
        for (int num = 0; num < tools.length; num++) {
            boolean installed = appInstalledOrNot(tools[num]);
            if (installed) {
                this.estado[num] = "Status: Installed";
            } else {
                this.estado[num] = "Status: Not installed";
            }
        }
        List<HashMap<String, String>> aList = new ArrayList<>();
        for (int i = 0; i < 8; i++) {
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

    /* renamed from: com.bugtroid.People_search$1  reason: invalid class name */
    /* loaded from: classes.dex */
    class AnonymousClass1 implements AdapterView.OnItemClickListener {
        AnonymousClass1() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> parent, View container, int position, long id) {
            switch (position) {
                case 0:
                    if (People_search.this.estado[0].equals("Status: Not installed")) {
                        AlertDialog.Builder alertDialog1 = new AlertDialog.Builder(People_search.this);
                        alertDialog1.setTitle("123people Actions...");
                        alertDialog1.setMessage("What do you want?");
                        alertDialog1.setIcon(R.drawable.people);
                        alertDialog1.setNeutralButton("Install", new DialogInterface$OnClickListenerC00541());
                        alertDialog1.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.People_search.1.2
                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(DialogInterface dialog, int which) {
                                People_search.this.startActivity(new Intent("android.intent.action.INFO_123PEOPLE"));
                            }
                        });
                        alertDialog1.show();
                        return;
                    }
                    AlertDialog.Builder alertDialog12 = new AlertDialog.Builder(People_search.this);
                    alertDialog12.setTitle("123people Actions...");
                    alertDialog12.setMessage("What do you want?");
                    alertDialog12.setIcon(R.drawable.people);
                    alertDialog12.setNeutralButton("Uninstall", new DialogInterface.OnClickListener() { // from class: com.bugtroid.People_search.1.3
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Uri packageURI = Uri.parse("package:com.yelster.one23people.android");
                            Intent uninstallIntent = new Intent("android.intent.action.DELETE", packageURI);
                            People_search.this.startActivity(uninstallIntent);
                        }
                    });
                    alertDialog12.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.People_search.1.4
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            People_search.this.startActivity(new Intent("android.intent.action.INFO_123PEOPLE"));
                        }
                    });
                    alertDialog12.setNegativeButton("Launch", new DialogInterface.OnClickListener() { // from class: com.bugtroid.People_search.1.5
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Intent LaunchIntent = People_search.this.getPackageManager().getLaunchIntentForPackage("com.yelster.one23people.android");
                            People_search.this.startActivity(LaunchIntent);
                        }
                    });
                    alertDialog12.show();
                    return;
                case 1:
                    if (People_search.this.estado[1].equals("Status: Not installed")) {
                        AlertDialog.Builder alertDialog2 = new AlertDialog.Builder(People_search.this);
                        alertDialog2.setTitle("Gmon2 Actions...");
                        alertDialog2.setMessage("What do you want?");
                        alertDialog2.setIcon(R.drawable.gmon);
                        alertDialog2.setNeutralButton("Install", new AnonymousClass6());
                        alertDialog2.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.People_search.1.7
                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(DialogInterface dialog, int which) {
                                People_search.this.startActivity(new Intent("android.intent.action.INFO_GMON2"));
                            }
                        });
                        alertDialog2.show();
                        return;
                    }
                    AlertDialog.Builder alertDialog22 = new AlertDialog.Builder(People_search.this);
                    alertDialog22.setTitle("Gmon2 Actions...");
                    alertDialog22.setMessage("What do you want?");
                    alertDialog22.setIcon(R.drawable.gmon);
                    alertDialog22.setNeutralButton("Uninstall", new DialogInterface.OnClickListener() { // from class: com.bugtroid.People_search.1.8
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Uri packageURI = Uri.parse("package:de.carknue.gmon2");
                            Intent uninstallIntent = new Intent("android.intent.action.DELETE", packageURI);
                            People_search.this.startActivity(uninstallIntent);
                        }
                    });
                    alertDialog22.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.People_search.1.9
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            People_search.this.startActivity(new Intent("android.intent.action.INFO_GMON2"));
                        }
                    });
                    alertDialog22.setNegativeButton("Launch", new DialogInterface.OnClickListener() { // from class: com.bugtroid.People_search.1.10
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Intent LaunchIntent = People_search.this.getPackageManager().getLaunchIntentForPackage("de.carknue.gmon2");
                            People_search.this.startActivity(LaunchIntent);
                        }
                    });
                    alertDialog22.show();
                    return;
                case 2:
                    if (People_search.this.estado[2].equals("Status: Not installed")) {
                        AlertDialog.Builder alertDialog3 = new AlertDialog.Builder(People_search.this);
                        alertDialog3.setTitle("Wigle Wifi Wardriving Actions...");
                        alertDialog3.setMessage("What do you want?");
                        alertDialog3.setIcon(R.drawable.wiglewifiwardriving);
                        alertDialog3.setNeutralButton("Install", new AnonymousClass11());
                        alertDialog3.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.People_search.1.12
                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(DialogInterface dialog, int which) {
                                People_search.this.startActivity(new Intent("android.intent.action.INFO_WIGLEWIFI"));
                            }
                        });
                        alertDialog3.show();
                        return;
                    }
                    AlertDialog.Builder alertDialog32 = new AlertDialog.Builder(People_search.this);
                    alertDialog32.setTitle("Wigle Wifi Wardriving Actions...");
                    alertDialog32.setMessage("What do you want?");
                    alertDialog32.setIcon(R.drawable.wiglewifiwardriving);
                    alertDialog32.setNeutralButton("Uninstall", new DialogInterface.OnClickListener() { // from class: com.bugtroid.People_search.1.13
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Uri packageURI = Uri.parse("package:net.wigle.wigleandroid");
                            Intent uninstallIntent = new Intent("android.intent.action.DELETE", packageURI);
                            People_search.this.startActivity(uninstallIntent);
                        }
                    });
                    alertDialog32.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.People_search.1.14
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            People_search.this.startActivity(new Intent("android.intent.action.INFO_WIGLEWIFI"));
                        }
                    });
                    alertDialog32.setNegativeButton("Launch", new DialogInterface.OnClickListener() { // from class: com.bugtroid.People_search.1.15
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Intent LaunchIntent = People_search.this.getPackageManager().getLaunchIntentForPackage("net.wigle.wigleandroid");
                            People_search.this.startActivity(LaunchIntent);
                        }
                    });
                    alertDialog32.show();
                    return;
                case 3:
                    if (People_search.this.estado[3].equals("Status: Not installed")) {
                        AlertDialog.Builder alertDialog4 = new AlertDialog.Builder(People_search.this);
                        alertDialog4.setTitle("MB Search for TinEye Actions...");
                        alertDialog4.setMessage("What do you want?");
                        alertDialog4.setIcon(R.drawable.mbsearch);
                        alertDialog4.setNeutralButton("Install", new AnonymousClass16());
                        alertDialog4.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.People_search.1.17
                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(DialogInterface dialog, int which) {
                                People_search.this.startActivity(new Intent("android.intent.action.INFO_MBSEARCH"));
                            }
                        });
                        alertDialog4.show();
                        return;
                    }
                    AlertDialog.Builder alertDialog42 = new AlertDialog.Builder(People_search.this);
                    alertDialog42.setTitle("MB Search for TinEye Actions...");
                    alertDialog42.setMessage("What do you want?");
                    alertDialog42.setIcon(R.drawable.mbsearch);
                    alertDialog42.setNeutralButton("Uninstall", new DialogInterface.OnClickListener() { // from class: com.bugtroid.People_search.1.18
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Uri packageURI = Uri.parse("package:org.mikebannion.tineyesearch");
                            Intent uninstallIntent = new Intent("android.intent.action.DELETE", packageURI);
                            People_search.this.startActivity(uninstallIntent);
                        }
                    });
                    alertDialog42.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.People_search.1.19
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            People_search.this.startActivity(new Intent("android.intent.action.INFO_MBSEARCH"));
                        }
                    });
                    alertDialog42.setNegativeButton("Launch", new DialogInterface.OnClickListener() { // from class: com.bugtroid.People_search.1.20
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Intent LaunchIntent = People_search.this.getPackageManager().getLaunchIntentForPackage("org.mikebannion.tineyesearch");
                            People_search.this.startActivity(LaunchIntent);
                        }
                    });
                    alertDialog42.show();
                    return;
                case 4:
                    if (People_search.this.estado[4].equals("Status: Not installed")) {
                        AlertDialog.Builder alertDialog5 = new AlertDialog.Builder(People_search.this);
                        alertDialog5.setTitle("People Search Actions...");
                        alertDialog5.setMessage("What do you want?");
                        alertDialog5.setIcon(R.drawable.peoplesearch);
                        alertDialog5.setNeutralButton("Install", new AnonymousClass21());
                        alertDialog5.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.People_search.1.22
                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(DialogInterface dialog, int which) {
                                People_search.this.startActivity(new Intent("android.intent.action.INFO_PEOPLESEARCH"));
                            }
                        });
                        alertDialog5.show();
                        return;
                    }
                    AlertDialog.Builder alertDialog52 = new AlertDialog.Builder(People_search.this);
                    alertDialog52.setTitle("People Search Actions...");
                    alertDialog52.setMessage("What do you want?");
                    alertDialog52.setIcon(R.drawable.peoplesearch);
                    alertDialog52.setNeutralButton("Uninstall", new DialogInterface.OnClickListener() { // from class: com.bugtroid.People_search.1.23
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Uri packageURI = Uri.parse("package:rl.datosde");
                            Intent uninstallIntent = new Intent("android.intent.action.DELETE", packageURI);
                            People_search.this.startActivity(uninstallIntent);
                        }
                    });
                    alertDialog52.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.People_search.1.24
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            People_search.this.startActivity(new Intent("android.intent.action.INFO_PEOPLESEARCH"));
                        }
                    });
                    alertDialog52.setNegativeButton("Launch", new DialogInterface.OnClickListener() { // from class: com.bugtroid.People_search.1.25
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Intent LaunchIntent = People_search.this.getPackageManager().getLaunchIntentForPackage("rl.datosde");
                            People_search.this.startActivity(LaunchIntent);
                        }
                    });
                    alertDialog52.show();
                    return;
                case 5:
                    if (People_search.this.estado[5].equals("Status: Not installed")) {
                        AlertDialog.Builder alertDialog6 = new AlertDialog.Builder(People_search.this);
                        alertDialog6.setTitle("Search People Actions...");
                        alertDialog6.setMessage("What do you want?");
                        alertDialog6.setIcon(R.drawable.peoplesearchh);
                        alertDialog6.setNeutralButton("Install", new AnonymousClass26());
                        alertDialog6.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.People_search.1.27
                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(DialogInterface dialog, int which) {
                                People_search.this.startActivity(new Intent("android.intent.action.INFO_SEARCHPEOPLE"));
                            }
                        });
                        alertDialog6.show();
                        return;
                    }
                    AlertDialog.Builder alertDialog62 = new AlertDialog.Builder(People_search.this);
                    alertDialog62.setTitle("Search People Actions...");
                    alertDialog62.setMessage("What do you want?");
                    alertDialog62.setIcon(R.drawable.peoplesearchh);
                    alertDialog62.setNeutralButton("Uninstall", new DialogInterface.OnClickListener() { // from class: com.bugtroid.People_search.1.28
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Uri packageURI = Uri.parse("package:com.andromo.dev10290.app217329");
                            Intent uninstallIntent = new Intent("android.intent.action.DELETE", packageURI);
                            People_search.this.startActivity(uninstallIntent);
                        }
                    });
                    alertDialog62.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.People_search.1.29
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            People_search.this.startActivity(new Intent("android.intent.action.INFO_SEARCHPEOPLE"));
                        }
                    });
                    alertDialog62.setNegativeButton("Launch", new DialogInterface.OnClickListener() { // from class: com.bugtroid.People_search.1.30
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Intent LaunchIntent = People_search.this.getPackageManager().getLaunchIntentForPackage("com.andromo.dev10290.app217329");
                            People_search.this.startActivity(LaunchIntent);
                        }
                    });
                    alertDialog62.show();
                    return;
                case 6:
                    if (People_search.this.estado[0].equals("Status: Not installed")) {
                        AlertDialog.Builder alertDialog7 = new AlertDialog.Builder(People_search.this);
                        alertDialog7.setTitle("KGB People Actions...");
                        alertDialog7.setMessage("What do you want?");
                        alertDialog7.setIcon(R.drawable.kgbpeople);
                        alertDialog7.setNeutralButton("Install", new AnonymousClass31());
                        alertDialog7.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.People_search.1.32
                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(DialogInterface dialog, int which) {
                                People_search.this.startActivity(new Intent("android.intent.action.INFO_KGBPEOPLE"));
                            }
                        });
                        alertDialog7.show();
                        return;
                    }
                    AlertDialog.Builder alertDialog72 = new AlertDialog.Builder(People_search.this);
                    alertDialog72.setTitle("KGB People Actions...");
                    alertDialog72.setMessage("What do you want?");
                    alertDialog72.setIcon(R.drawable.kgbpeople);
                    alertDialog72.setNeutralButton("Uninstall", new DialogInterface.OnClickListener() { // from class: com.bugtroid.People_search.1.33
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Uri packageURI = Uri.parse("package:com.centroidmedia.wow");
                            Intent uninstallIntent = new Intent("android.intent.action.DELETE", packageURI);
                            People_search.this.startActivity(uninstallIntent);
                        }
                    });
                    alertDialog72.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.People_search.1.34
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            People_search.this.startActivity(new Intent("android.intent.action.INFO_KGBPEOPLE"));
                        }
                    });
                    alertDialog72.setNegativeButton("Launch", new DialogInterface.OnClickListener() { // from class: com.bugtroid.People_search.1.35
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Intent LaunchIntent = People_search.this.getPackageManager().getLaunchIntentForPackage("com.centroidmedia.wow");
                            People_search.this.startActivity(LaunchIntent);
                        }
                    });
                    alertDialog72.show();
                    return;
                case MotionEventCompat.ACTION_HOVER_MOVE /* 7 */:
                    if (People_search.this.estado[7].equals("Status: Not installed")) {
                        AlertDialog.Builder alertDialog8 = new AlertDialog.Builder(People_search.this);
                        alertDialog8.setTitle("Monster Spyder Actions...");
                        alertDialog8.setMessage("What do you want?");
                        alertDialog8.setIcon(R.drawable.monsterspider);
                        alertDialog8.setNeutralButton("Install", new AnonymousClass36());
                        alertDialog8.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.People_search.1.37
                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(DialogInterface dialog, int which) {
                                People_search.this.startActivity(new Intent("android.intent.action.INFO_MONSTERSPYDER"));
                            }
                        });
                        alertDialog8.show();
                        return;
                    }
                    AlertDialog.Builder alertDialog82 = new AlertDialog.Builder(People_search.this);
                    alertDialog82.setTitle("Monster Spyder Actions...");
                    alertDialog82.setMessage("What do you want?");
                    alertDialog82.setIcon(R.drawable.monsterspider);
                    alertDialog82.setNeutralButton("Uninstall", new DialogInterface.OnClickListener() { // from class: com.bugtroid.People_search.1.38
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Uri packageURI = Uri.parse("package:com.macrosoft.android.monsterspider");
                            Intent uninstallIntent = new Intent("android.intent.action.DELETE", packageURI);
                            People_search.this.startActivity(uninstallIntent);
                        }
                    });
                    alertDialog82.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.People_search.1.39
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            People_search.this.startActivity(new Intent("android.intent.action.INFO_MONSTERSPYDER"));
                        }
                    });
                    alertDialog82.setNegativeButton("Launch", new DialogInterface.OnClickListener() { // from class: com.bugtroid.People_search.1.40
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Intent LaunchIntent = People_search.this.getPackageManager().getLaunchIntentForPackage("com.macrosoft.android.monsterspider");
                            People_search.this.startActivity(LaunchIntent);
                        }
                    });
                    alertDialog82.show();
                    return;
                default:
                    return;
            }
        }

        /* renamed from: com.bugtroid.People_search$1$1  reason: invalid class name and collision with other inner class name */
        /* loaded from: classes.dex */
        class DialogInterface$OnClickListenerC00541 implements DialogInterface.OnClickListener {
            DialogInterface$OnClickListenerC00541() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                File getcache = People_search.this.getCacheDir();
                People_search.this.cachedir1 = getcache.getAbsolutePath();
                People_search.this.dlDialog1 = new ProgressDialog(People_search.this);
                People_search.this.dlDialog1.setProgressStyle(0);
                People_search.this.dlDialog1.setTitle("Downloading 123people");
                People_search.this.dlDialog1.setMessage("Connecting");
                People_search.this.dlDialog1.show();
                new Thread(new Runnable() { // from class: com.bugtroid.People_search.1.1.1
                    @Override // java.lang.Runnable
                    public void run() {
                        String filePath = People_search.this.path1;
                        final int ByteWritten = 0;
                        try {
                            URL fileUrl = new URL(People_search.this.inet1);
                            URLConnection URLConn = fileUrl.openConnection();
                            InputStream is = URLConn.getInputStream();
                            String fileName = People_search.this.inet1.substring(People_search.this.inet1.lastIndexOf("/") + 1);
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
                                        People_search.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.People_search.1.1.1.2
                                            @Override // java.lang.Runnable
                                            public void run() {
                                                People_search.this.dlDialog1.setTitle("Starting...");
                                            }
                                        });
                                        is.close();
                                        os.flush();
                                        os.close();
                                        Thread.sleep(200L);
                                        People_search.this.dlDialog1.dismiss();
                                        Intent intent = new Intent("android.intent.action.VIEW");
                                        intent.setDataAndType(Uri.fromFile(new File(abs)), "application/vnd.android.package-archive");
                                        People_search.this.startActivity(intent);
                                        People_search.this.finish();
                                        return;
                                    }
                                    os.write(buf, 0, ByteRead);
                                    ByteWritten += ByteRead;
                                    People_search.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.People_search.1.1.1.1
                                        @Override // java.lang.Runnable
                                        public void run() {
                                            People_search.this.dlDialog1.setMessage(ByteWritten + " Bytes");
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

        /* renamed from: com.bugtroid.People_search$1$6  reason: invalid class name */
        /* loaded from: classes.dex */
        class AnonymousClass6 implements DialogInterface.OnClickListener {
            AnonymousClass6() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                File getcache = People_search.this.getCacheDir();
                People_search.this.cachedir2 = getcache.getAbsolutePath();
                People_search.this.dlDialog2 = new ProgressDialog(People_search.this);
                People_search.this.dlDialog2.setProgressStyle(0);
                People_search.this.dlDialog2.setTitle("Downloading Gmon2");
                People_search.this.dlDialog2.setMessage("Connecting");
                People_search.this.dlDialog2.show();
                new Thread(new Runnable() { // from class: com.bugtroid.People_search.1.6.1
                    @Override // java.lang.Runnable
                    public void run() {
                        String filePath = People_search.this.path2;
                        final int ByteWritten = 0;
                        try {
                            URL fileUrl = new URL(People_search.this.inet2);
                            URLConnection URLConn = fileUrl.openConnection();
                            InputStream is = URLConn.getInputStream();
                            String fileName = People_search.this.inet2.substring(People_search.this.inet2.lastIndexOf("/") + 1);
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
                                        People_search.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.People_search.1.6.1.2
                                            @Override // java.lang.Runnable
                                            public void run() {
                                                People_search.this.dlDialog2.setTitle("Starting...");
                                            }
                                        });
                                        is.close();
                                        os.flush();
                                        os.close();
                                        Thread.sleep(200L);
                                        People_search.this.dlDialog2.dismiss();
                                        Intent intent = new Intent("android.intent.action.VIEW");
                                        intent.setDataAndType(Uri.fromFile(new File(abs)), "application/vnd.android.package-archive");
                                        People_search.this.startActivity(intent);
                                        People_search.this.finish();
                                        return;
                                    }
                                    os.write(buf, 0, ByteRead);
                                    ByteWritten += ByteRead;
                                    People_search.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.People_search.1.6.1.1
                                        @Override // java.lang.Runnable
                                        public void run() {
                                            People_search.this.dlDialog2.setMessage(ByteWritten + " Bytes");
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

        /* renamed from: com.bugtroid.People_search$1$11  reason: invalid class name */
        /* loaded from: classes.dex */
        class AnonymousClass11 implements DialogInterface.OnClickListener {
            AnonymousClass11() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                File getcache = People_search.this.getCacheDir();
                People_search.this.cachedir3 = getcache.getAbsolutePath();
                People_search.this.dlDialog3 = new ProgressDialog(People_search.this);
                People_search.this.dlDialog3.setProgressStyle(0);
                People_search.this.dlDialog3.setTitle("Downloading Wigle Wifi Wardriving");
                People_search.this.dlDialog3.setMessage("Connecting");
                People_search.this.dlDialog3.show();
                new Thread(new Runnable() { // from class: com.bugtroid.People_search.1.11.1
                    @Override // java.lang.Runnable
                    public void run() {
                        String filePath = People_search.this.path3;
                        final int ByteWritten = 0;
                        try {
                            URL fileUrl = new URL(People_search.this.inet3);
                            URLConnection URLConn = fileUrl.openConnection();
                            InputStream is = URLConn.getInputStream();
                            String fileName = People_search.this.inet3.substring(People_search.this.inet3.lastIndexOf("/") + 1);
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
                                        People_search.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.People_search.1.11.1.2
                                            @Override // java.lang.Runnable
                                            public void run() {
                                                People_search.this.dlDialog3.setTitle("Starting");
                                            }
                                        });
                                        is.close();
                                        os.flush();
                                        os.close();
                                        Thread.sleep(200L);
                                        People_search.this.dlDialog3.dismiss();
                                        Intent intent = new Intent("android.intent.action.VIEW");
                                        intent.setDataAndType(Uri.fromFile(new File(abs)), "application/vnd.android.package-archive");
                                        People_search.this.startActivity(intent);
                                        People_search.this.finish();
                                        return;
                                    }
                                    os.write(buf, 0, ByteRead);
                                    ByteWritten += ByteRead;
                                    People_search.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.People_search.1.11.1.1
                                        @Override // java.lang.Runnable
                                        public void run() {
                                            People_search.this.dlDialog3.setMessage(ByteWritten + " Bytes");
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

        /* renamed from: com.bugtroid.People_search$1$16  reason: invalid class name */
        /* loaded from: classes.dex */
        class AnonymousClass16 implements DialogInterface.OnClickListener {
            AnonymousClass16() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                File getcache = People_search.this.getCacheDir();
                People_search.this.cachedir4 = getcache.getAbsolutePath();
                People_search.this.dlDialog4 = new ProgressDialog(People_search.this);
                People_search.this.dlDialog4.setProgressStyle(0);
                People_search.this.dlDialog4.setTitle("Downloading MB Search for TinEye");
                People_search.this.dlDialog4.setMessage("Connecting");
                People_search.this.dlDialog4.show();
                new Thread(new Runnable() { // from class: com.bugtroid.People_search.1.16.1
                    @Override // java.lang.Runnable
                    public void run() {
                        String filePath = People_search.this.path4;
                        final int ByteWritten = 0;
                        try {
                            URL fileUrl = new URL(People_search.this.inet4);
                            URLConnection URLConn = fileUrl.openConnection();
                            InputStream is = URLConn.getInputStream();
                            String fileName = People_search.this.inet4.substring(People_search.this.inet4.lastIndexOf("/") + 1);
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
                                        People_search.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.People_search.1.16.1.2
                                            @Override // java.lang.Runnable
                                            public void run() {
                                                People_search.this.dlDialog4.setTitle("Starting...");
                                            }
                                        });
                                        is.close();
                                        os.flush();
                                        os.close();
                                        Thread.sleep(200L);
                                        People_search.this.dlDialog4.dismiss();
                                        Intent intent = new Intent("android.intent.action.VIEW");
                                        intent.setDataAndType(Uri.fromFile(new File(abs)), "application/vnd.android.package-archive");
                                        People_search.this.startActivity(intent);
                                        People_search.this.finish();
                                        return;
                                    }
                                    os.write(buf, 0, ByteRead);
                                    ByteWritten += ByteRead;
                                    People_search.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.People_search.1.16.1.1
                                        @Override // java.lang.Runnable
                                        public void run() {
                                            People_search.this.dlDialog4.setMessage(ByteWritten + " Bytes");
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

        /* renamed from: com.bugtroid.People_search$1$21  reason: invalid class name */
        /* loaded from: classes.dex */
        class AnonymousClass21 implements DialogInterface.OnClickListener {
            AnonymousClass21() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                File getcache = People_search.this.getCacheDir();
                People_search.this.cachedir5 = getcache.getAbsolutePath();
                People_search.this.dlDialog5 = new ProgressDialog(People_search.this);
                People_search.this.dlDialog5.setProgressStyle(0);
                People_search.this.dlDialog5.setTitle("Downloading People Search");
                People_search.this.dlDialog5.setMessage("Connecting");
                People_search.this.dlDialog5.show();
                new Thread(new Runnable() { // from class: com.bugtroid.People_search.1.21.1
                    @Override // java.lang.Runnable
                    public void run() {
                        String filePath = People_search.this.path5;
                        final int ByteWritten = 0;
                        try {
                            URL fileUrl = new URL(People_search.this.inet5);
                            URLConnection URLConn = fileUrl.openConnection();
                            InputStream is = URLConn.getInputStream();
                            String fileName = People_search.this.inet5.substring(People_search.this.inet5.lastIndexOf("/") + 1);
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
                                        People_search.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.People_search.1.21.1.2
                                            @Override // java.lang.Runnable
                                            public void run() {
                                                People_search.this.dlDialog5.setTitle("Starting...");
                                            }
                                        });
                                        is.close();
                                        os.flush();
                                        os.close();
                                        Thread.sleep(200L);
                                        People_search.this.dlDialog5.dismiss();
                                        Intent intent = new Intent("android.intent.action.VIEW");
                                        intent.setDataAndType(Uri.fromFile(new File(abs)), "application/vnd.android.package-archive");
                                        People_search.this.startActivity(intent);
                                        People_search.this.finish();
                                        return;
                                    }
                                    os.write(buf, 0, ByteRead);
                                    ByteWritten += ByteRead;
                                    People_search.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.People_search.1.21.1.1
                                        @Override // java.lang.Runnable
                                        public void run() {
                                            People_search.this.dlDialog5.setMessage(ByteWritten + " Bytes");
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

        /* renamed from: com.bugtroid.People_search$1$26  reason: invalid class name */
        /* loaded from: classes.dex */
        class AnonymousClass26 implements DialogInterface.OnClickListener {
            AnonymousClass26() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                File getcache = People_search.this.getCacheDir();
                People_search.this.cachedir6 = getcache.getAbsolutePath();
                People_search.this.dlDialog6 = new ProgressDialog(People_search.this);
                People_search.this.dlDialog6.setProgressStyle(0);
                People_search.this.dlDialog6.setTitle("Downloading Search People");
                People_search.this.dlDialog6.setMessage("Connecting");
                People_search.this.dlDialog6.show();
                new Thread(new Runnable() { // from class: com.bugtroid.People_search.1.26.1
                    @Override // java.lang.Runnable
                    public void run() {
                        String filePath = People_search.this.path6;
                        final int ByteWritten = 0;
                        try {
                            URL fileUrl = new URL(People_search.this.inet6);
                            URLConnection URLConn = fileUrl.openConnection();
                            InputStream is = URLConn.getInputStream();
                            String fileName = People_search.this.inet6.substring(People_search.this.inet6.lastIndexOf("/") + 1);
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
                                        People_search.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.People_search.1.26.1.2
                                            @Override // java.lang.Runnable
                                            public void run() {
                                                People_search.this.dlDialog6.setTitle("Starting...");
                                            }
                                        });
                                        is.close();
                                        os.flush();
                                        os.close();
                                        Thread.sleep(200L);
                                        People_search.this.dlDialog6.dismiss();
                                        Intent intent = new Intent("android.intent.action.VIEW");
                                        intent.setDataAndType(Uri.fromFile(new File(abs)), "application/vnd.android.package-archive");
                                        People_search.this.startActivity(intent);
                                        People_search.this.finish();
                                        return;
                                    }
                                    os.write(buf, 0, ByteRead);
                                    ByteWritten += ByteRead;
                                    People_search.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.People_search.1.26.1.1
                                        @Override // java.lang.Runnable
                                        public void run() {
                                            People_search.this.dlDialog6.setMessage(ByteWritten + " Bytes");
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

        /* renamed from: com.bugtroid.People_search$1$31  reason: invalid class name */
        /* loaded from: classes.dex */
        class AnonymousClass31 implements DialogInterface.OnClickListener {
            AnonymousClass31() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                File getcache = People_search.this.getCacheDir();
                People_search.this.cachedir7 = getcache.getAbsolutePath();
                People_search.this.dlDialog7 = new ProgressDialog(People_search.this);
                People_search.this.dlDialog7.setProgressStyle(0);
                People_search.this.dlDialog7.setTitle("Downloading KGB People");
                People_search.this.dlDialog7.setMessage("Connecting");
                People_search.this.dlDialog7.show();
                new Thread(new Runnable() { // from class: com.bugtroid.People_search.1.31.1
                    @Override // java.lang.Runnable
                    public void run() {
                        String filePath = People_search.this.path7;
                        final int ByteWritten = 0;
                        try {
                            URL fileUrl = new URL(People_search.this.inet7);
                            URLConnection URLConn = fileUrl.openConnection();
                            InputStream is = URLConn.getInputStream();
                            String fileName = People_search.this.inet7.substring(People_search.this.inet7.lastIndexOf("/") + 1);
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
                                        People_search.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.People_search.1.31.1.2
                                            @Override // java.lang.Runnable
                                            public void run() {
                                                People_search.this.dlDialog7.setTitle("Starting...");
                                            }
                                        });
                                        is.close();
                                        os.flush();
                                        os.close();
                                        Thread.sleep(200L);
                                        People_search.this.dlDialog7.dismiss();
                                        Intent intent = new Intent("android.intent.action.VIEW");
                                        intent.setDataAndType(Uri.fromFile(new File(abs)), "application/vnd.android.package-archive");
                                        People_search.this.startActivity(intent);
                                        People_search.this.finish();
                                        return;
                                    }
                                    os.write(buf, 0, ByteRead);
                                    ByteWritten += ByteRead;
                                    People_search.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.People_search.1.31.1.1
                                        @Override // java.lang.Runnable
                                        public void run() {
                                            People_search.this.dlDialog7.setMessage(ByteWritten + " Bytes");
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

        /* renamed from: com.bugtroid.People_search$1$36  reason: invalid class name */
        /* loaded from: classes.dex */
        class AnonymousClass36 implements DialogInterface.OnClickListener {
            AnonymousClass36() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                File getcache = People_search.this.getCacheDir();
                People_search.this.cachedir8 = getcache.getAbsolutePath();
                People_search.this.dlDialog8 = new ProgressDialog(People_search.this);
                People_search.this.dlDialog8.setProgressStyle(0);
                People_search.this.dlDialog8.setTitle("Downloading Monster Spyder");
                People_search.this.dlDialog8.setMessage("Connecting");
                People_search.this.dlDialog8.show();
                new Thread(new Runnable() { // from class: com.bugtroid.People_search.1.36.1
                    @Override // java.lang.Runnable
                    public void run() {
                        String filePath = People_search.this.path8;
                        final int ByteWritten = 0;
                        try {
                            URL fileUrl = new URL(People_search.this.inet8);
                            URLConnection URLConn = fileUrl.openConnection();
                            InputStream is = URLConn.getInputStream();
                            String fileName = People_search.this.inet8.substring(People_search.this.inet8.lastIndexOf("/") + 1);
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
                                        People_search.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.People_search.1.36.1.2
                                            @Override // java.lang.Runnable
                                            public void run() {
                                                People_search.this.dlDialog8.setTitle("Starting...");
                                            }
                                        });
                                        is.close();
                                        os.flush();
                                        os.close();
                                        Thread.sleep(200L);
                                        People_search.this.dlDialog8.dismiss();
                                        Intent intent = new Intent("android.intent.action.VIEW");
                                        intent.setDataAndType(Uri.fromFile(new File(abs)), "application/vnd.android.package-archive");
                                        People_search.this.startActivity(intent);
                                        People_search.this.finish();
                                        return;
                                    }
                                    os.write(buf, 0, ByteRead);
                                    ByteWritten += ByteRead;
                                    People_search.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.People_search.1.36.1.1
                                        @Override // java.lang.Runnable
                                        public void run() {
                                            People_search.this.dlDialog8.setMessage(ByteWritten + " Bytes");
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
