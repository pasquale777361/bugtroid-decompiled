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
public class Scripting extends Activity {
    ProgressDialog dlDialog1;
    ProgressDialog dlDialog2;
    ProgressDialog dlDialog3;
    ProgressDialog dlDialog4;
    ProgressDialog dlDialog5;
    ProgressDialog dlDialog6;
    ProgressDialog dlDialog7;
    String path1 = Environment.getExternalStorageDirectory() + "/";
    String inet1 = "http://www.bugtraq-team.com:6013/android/tools/scripting/com.googlecode.android_scripting-1.apk";
    String cachedir1 = "";
    String filename1 = "com.googlecode.android_scripting-1.apk";
    String path2 = Environment.getExternalStorageDirectory() + "/";
    String inet2 = "http://www.bugtraq-team.com:6013/android/tools/scripting/com.googlecode.perlforandroid-1.apk";
    String cachedir2 = "";
    String filename2 = "com.googlecode.perlforandroid-1.apk";
    String path3 = Environment.getExternalStorageDirectory() + "/";
    String inet3 = "http://www.bugtraq-team.com:6013/android/tools/scripting/com.googlecode.python3forandroid-1.apk";
    String cachedir3 = "";
    String filename3 = "com.googlecode.python3forandroid-1.apk";
    String path4 = Environment.getExternalStorageDirectory() + "/";
    String inet4 = "http://www.bugtraq-team.com:6013/android/tools/scripting/com.googlecode.pythonforandroid-1.apk";
    String cachedir4 = "";
    String filename4 = "com.googlecode.pythonforandroid-1.apk";
    String path5 = Environment.getExternalStorageDirectory() + "/";
    String inet5 = "http://www.bugtraq-team.com:6013/android/tools/scripting/com.kebab.Llama-1.apk";
    String cachedir5 = "";
    String filename5 = "com.kebab.Llama-1.apk";
    String path6 = Environment.getExternalStorageDirectory() + "/";
    String inet6 = "http://www.bugtraq-team.com:6013/android/tools/scripting/org.androidideas.scriptlauncher-1.apk";
    String cachedir6 = "";
    String filename6 = "org.androidideas.scriptlauncher-1.apk";
    String path7 = Environment.getExternalStorageDirectory() + "/";
    String inet7 = "http://www.bugtraq-team.com:6013/android/tools/scripting/org.androidideas.taskbomb-1.apk";
    String cachedir7 = "";
    String filename7 = "org.androidideas.taskbomb-1.apk";
    String[] countries = {"Scripting for android", "Perl4android", "Python3 for android", "Python for android", "Llama", "Script Launcher", "TaskBomb"};
    int[] flags = {R.drawable.perlforandroid, R.drawable.perl, R.drawable.python, R.drawable.python, R.drawable.lama, R.drawable.slaa, R.drawable.taskbomb};
    String[] estado = {"", "", "", "", "", "", ""};

    @Override // android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.anonimato);
        String[] tools = {"com.googlecode.android_scripting", "com.googlecode.perlforandroid", "com.googlecode.python3forandroid", "com.googlecode.pythonforandroid", "com.kebab.Llama", "org.androidideas.scriptlauncher", "org.androidideas.taskbomb"};
        for (int num = 0; num < tools.length; num++) {
            boolean installed = appInstalledOrNot(tools[num]);
            if (installed) {
                this.estado[num] = "Status: Installed";
            } else {
                this.estado[num] = "Status: Not installed";
            }
        }
        List<HashMap<String, String>> aList = new ArrayList<>();
        for (int i = 0; i < 7; i++) {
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

    /* renamed from: com.bugtroid.Scripting$1  reason: invalid class name */
    /* loaded from: classes.dex */
    class AnonymousClass1 implements AdapterView.OnItemClickListener {
        AnonymousClass1() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> parent, View container, int position, long id) {
            switch (position) {
                case 0:
                    if (Scripting.this.estado[0].equals("Status: Not installed")) {
                        AlertDialog.Builder alertDialog1 = new AlertDialog.Builder(Scripting.this);
                        alertDialog1.setTitle("Scripting for android Actions...");
                        alertDialog1.setMessage("What do you want?");
                        alertDialog1.setIcon(R.drawable.perlforandroid);
                        alertDialog1.setNeutralButton("Install", new DialogInterface$OnClickListenerC00941());
                        alertDialog1.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.Scripting.1.2
                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(DialogInterface dialog, int which) {
                                Scripting.this.startActivity(new Intent("android.intent.action.INFO_SCRIPTINGFORANDROID"));
                            }
                        });
                        alertDialog1.show();
                        return;
                    }
                    AlertDialog.Builder alertDialog12 = new AlertDialog.Builder(Scripting.this);
                    alertDialog12.setTitle("Scripting for android Actions...");
                    alertDialog12.setMessage("What do you want?");
                    alertDialog12.setIcon(R.drawable.perlforandroid);
                    alertDialog12.setNeutralButton("Uninstall", new DialogInterface.OnClickListener() { // from class: com.bugtroid.Scripting.1.3
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Uri packageURI = Uri.parse("package:com.googlecode.android_scripting");
                            Intent uninstallIntent = new Intent("android.intent.action.DELETE", packageURI);
                            Scripting.this.startActivity(uninstallIntent);
                        }
                    });
                    alertDialog12.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.Scripting.1.4
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Scripting.this.startActivity(new Intent("android.intent.action.INFO_SCRIPTINGFORANDROID"));
                        }
                    });
                    alertDialog12.setNegativeButton("Launch", new DialogInterface.OnClickListener() { // from class: com.bugtroid.Scripting.1.5
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Intent LaunchIntent = Scripting.this.getPackageManager().getLaunchIntentForPackage("com.googlecode.android_scripting");
                            Scripting.this.startActivity(LaunchIntent);
                        }
                    });
                    alertDialog12.show();
                    return;
                case 1:
                    if (Scripting.this.estado[1].equals("Status: Not installed")) {
                        AlertDialog.Builder alertDialog2 = new AlertDialog.Builder(Scripting.this);
                        alertDialog2.setTitle("Perl4android Actions...");
                        alertDialog2.setMessage("What do you want?");
                        alertDialog2.setIcon(R.drawable.perl);
                        alertDialog2.setNeutralButton("Install", new AnonymousClass6());
                        alertDialog2.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.Scripting.1.7
                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(DialogInterface dialog, int which) {
                                Scripting.this.startActivity(new Intent("android.intent.action.INFO_PERL4ANDROID"));
                            }
                        });
                        alertDialog2.show();
                        return;
                    }
                    AlertDialog.Builder alertDialog22 = new AlertDialog.Builder(Scripting.this);
                    alertDialog22.setTitle("Perl4android Actions...");
                    alertDialog22.setMessage("What do you want?");
                    alertDialog22.setIcon(R.drawable.perlforandroid);
                    alertDialog22.setNeutralButton("Uninstall", new DialogInterface.OnClickListener() { // from class: com.bugtroid.Scripting.1.8
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Uri packageURI = Uri.parse("package:com.googlecode.perlforandroid");
                            Intent uninstallIntent = new Intent("android.intent.action.DELETE", packageURI);
                            Scripting.this.startActivity(uninstallIntent);
                        }
                    });
                    alertDialog22.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.Scripting.1.9
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Scripting.this.startActivity(new Intent("android.intent.action.INFO_PERL4ANDROID"));
                        }
                    });
                    alertDialog22.setNegativeButton("Launch", new DialogInterface.OnClickListener() { // from class: com.bugtroid.Scripting.1.10
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Intent LaunchIntent = Scripting.this.getPackageManager().getLaunchIntentForPackage("com.googlecode.perlforandroid");
                            Scripting.this.startActivity(LaunchIntent);
                        }
                    });
                    alertDialog22.show();
                    return;
                case 2:
                    if (Scripting.this.estado[2].equals("Status: Not installed")) {
                        AlertDialog.Builder alertDialog3 = new AlertDialog.Builder(Scripting.this);
                        alertDialog3.setTitle("Python3 for android  Actions...");
                        alertDialog3.setMessage("What do you want?");
                        alertDialog3.setIcon(R.drawable.python);
                        alertDialog3.setNeutralButton("Install", new AnonymousClass11());
                        alertDialog3.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.Scripting.1.12
                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(DialogInterface dialog, int which) {
                                Scripting.this.startActivity(new Intent("android.intent.action.INFO_PYTHON3"));
                            }
                        });
                        alertDialog3.show();
                        return;
                    }
                    AlertDialog.Builder alertDialog32 = new AlertDialog.Builder(Scripting.this);
                    alertDialog32.setTitle("Python3 for android  Actions...");
                    alertDialog32.setMessage("What do you want?");
                    alertDialog32.setIcon(R.drawable.python);
                    alertDialog32.setNeutralButton("Uninstall", new DialogInterface.OnClickListener() { // from class: com.bugtroid.Scripting.1.13
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Uri packageURI = Uri.parse("package:com.googlecode.python3forandroid");
                            Intent uninstallIntent = new Intent("android.intent.action.DELETE", packageURI);
                            Scripting.this.startActivity(uninstallIntent);
                        }
                    });
                    alertDialog32.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.Scripting.1.14
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Scripting.this.startActivity(new Intent("android.intent.action.INFO_PYTHON3"));
                        }
                    });
                    alertDialog32.setNegativeButton("Launch", new DialogInterface.OnClickListener() { // from class: com.bugtroid.Scripting.1.15
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Intent LaunchIntent = Scripting.this.getPackageManager().getLaunchIntentForPackage("com.googlecode.python3forandroid");
                            Scripting.this.startActivity(LaunchIntent);
                        }
                    });
                    alertDialog32.show();
                    return;
                case 3:
                    if (Scripting.this.estado[3].equals("Status: Not installed")) {
                        AlertDialog.Builder alertDialog4 = new AlertDialog.Builder(Scripting.this);
                        alertDialog4.setTitle("python for android Actions...");
                        alertDialog4.setMessage("What do you want?");
                        alertDialog4.setIcon(R.drawable.python);
                        alertDialog4.setNeutralButton("Install", new AnonymousClass16());
                        alertDialog4.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.Scripting.1.17
                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(DialogInterface dialog, int which) {
                                Scripting.this.startActivity(new Intent("android.intent.action.INFO_PYTHON"));
                            }
                        });
                        alertDialog4.show();
                        return;
                    }
                    AlertDialog.Builder alertDialog42 = new AlertDialog.Builder(Scripting.this);
                    alertDialog42.setTitle("python for android Actions...");
                    alertDialog42.setMessage("What do you want?");
                    alertDialog42.setIcon(R.drawable.python);
                    alertDialog42.setNeutralButton("Uninstall", new DialogInterface.OnClickListener() { // from class: com.bugtroid.Scripting.1.18
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Uri packageURI = Uri.parse("package:com.googlecode.pythonforandroid");
                            Intent uninstallIntent = new Intent("android.intent.action.DELETE", packageURI);
                            Scripting.this.startActivity(uninstallIntent);
                        }
                    });
                    alertDialog42.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.Scripting.1.19
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Scripting.this.startActivity(new Intent("android.intent.action.INFO_PYTHON"));
                        }
                    });
                    alertDialog42.setNegativeButton("Launch", new DialogInterface.OnClickListener() { // from class: com.bugtroid.Scripting.1.20
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Intent LaunchIntent = Scripting.this.getPackageManager().getLaunchIntentForPackage("com.googlecode.pythonforandroid");
                            Scripting.this.startActivity(LaunchIntent);
                        }
                    });
                    alertDialog42.show();
                    return;
                case 4:
                    if (Scripting.this.estado[4].equals("Status: Not installed")) {
                        AlertDialog.Builder alertDialog5 = new AlertDialog.Builder(Scripting.this);
                        alertDialog5.setTitle("Llama Actions...");
                        alertDialog5.setMessage("What do you want?");
                        alertDialog5.setIcon(R.drawable.lama);
                        alertDialog5.setNeutralButton("Install", new AnonymousClass21());
                        alertDialog5.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.Scripting.1.22
                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(DialogInterface dialog, int which) {
                                Scripting.this.startActivity(new Intent("android.intent.action.INFO_LLAMA"));
                            }
                        });
                        alertDialog5.show();
                        return;
                    }
                    AlertDialog.Builder alertDialog52 = new AlertDialog.Builder(Scripting.this);
                    alertDialog52.setTitle("Llama Actions...");
                    alertDialog52.setMessage("What do you want?");
                    alertDialog52.setIcon(R.drawable.lama);
                    alertDialog52.setNeutralButton("Uninstall", new DialogInterface.OnClickListener() { // from class: com.bugtroid.Scripting.1.23
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Uri packageURI = Uri.parse("package:com.kebab.Llama");
                            Intent uninstallIntent = new Intent("android.intent.action.DELETE", packageURI);
                            Scripting.this.startActivity(uninstallIntent);
                        }
                    });
                    alertDialog52.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.Scripting.1.24
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Scripting.this.startActivity(new Intent("android.intent.action.INFO_LLAMA"));
                        }
                    });
                    alertDialog52.setNegativeButton("Launch", new DialogInterface.OnClickListener() { // from class: com.bugtroid.Scripting.1.25
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Intent LaunchIntent = Scripting.this.getPackageManager().getLaunchIntentForPackage("com.kebab.Llama");
                            Scripting.this.startActivity(LaunchIntent);
                        }
                    });
                    alertDialog52.show();
                    return;
                case 5:
                    if (Scripting.this.estado[5].equals("Status: Not installed")) {
                        AlertDialog.Builder alertDialog6 = new AlertDialog.Builder(Scripting.this);
                        alertDialog6.setTitle("Script Launcher Actions...");
                        alertDialog6.setMessage("What do you want?");
                        alertDialog6.setIcon(R.drawable.slaa);
                        alertDialog6.setNeutralButton("Install", new AnonymousClass26());
                        alertDialog6.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.Scripting.1.27
                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(DialogInterface dialog, int which) {
                                Scripting.this.startActivity(new Intent("android.intent.action.INFO_SCRIPTLAUNCHER"));
                            }
                        });
                        alertDialog6.show();
                        return;
                    }
                    AlertDialog.Builder alertDialog62 = new AlertDialog.Builder(Scripting.this);
                    alertDialog62.setTitle("Script Launcher Actions...");
                    alertDialog62.setMessage("What do you want?");
                    alertDialog62.setIcon(R.drawable.slaa);
                    alertDialog62.setNeutralButton("Uninstall", new DialogInterface.OnClickListener() { // from class: com.bugtroid.Scripting.1.28
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Uri packageURI = Uri.parse("package:org.androidideas.scriptlauncher");
                            Intent uninstallIntent = new Intent("android.intent.action.DELETE", packageURI);
                            Scripting.this.startActivity(uninstallIntent);
                        }
                    });
                    alertDialog62.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.Scripting.1.29
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Scripting.this.startActivity(new Intent("android.intent.action.INFO_SCRIPTLAUNCHER"));
                        }
                    });
                    alertDialog62.setNegativeButton("Launch", new DialogInterface.OnClickListener() { // from class: com.bugtroid.Scripting.1.30
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Intent LaunchIntent = Scripting.this.getPackageManager().getLaunchIntentForPackage("org.androidideas.scriptlauncher");
                            Scripting.this.startActivity(LaunchIntent);
                        }
                    });
                    alertDialog62.show();
                    return;
                case 6:
                    if (Scripting.this.estado[6].equals("Status: Not installed")) {
                        AlertDialog.Builder alertDialog7 = new AlertDialog.Builder(Scripting.this);
                        alertDialog7.setTitle("TaskBomb Actions...");
                        alertDialog7.setMessage("What do you want?");
                        alertDialog7.setIcon(R.drawable.taskbomb);
                        alertDialog7.setNeutralButton("Install", new AnonymousClass31());
                        alertDialog7.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.Scripting.1.32
                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(DialogInterface dialog, int which) {
                                Scripting.this.startActivity(new Intent("android.intent.action.INFO_TASKBOMB"));
                            }
                        });
                        alertDialog7.show();
                        return;
                    }
                    AlertDialog.Builder alertDialog72 = new AlertDialog.Builder(Scripting.this);
                    alertDialog72.setTitle("TaskBomb Actions...");
                    alertDialog72.setMessage("What do you want?");
                    alertDialog72.setIcon(R.drawable.taskbomb);
                    alertDialog72.setNeutralButton("Uninstall", new DialogInterface.OnClickListener() { // from class: com.bugtroid.Scripting.1.33
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Uri packageURI = Uri.parse("package:org.androidideas.taskbomb");
                            Intent uninstallIntent = new Intent("android.intent.action.DELETE", packageURI);
                            Scripting.this.startActivity(uninstallIntent);
                        }
                    });
                    alertDialog72.setPositiveButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.Scripting.1.34
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Scripting.this.startActivity(new Intent("android.intent.action.INFO_TASKBOMB"));
                        }
                    });
                    alertDialog72.setNegativeButton("Launch", new DialogInterface.OnClickListener() { // from class: com.bugtroid.Scripting.1.35
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            Intent LaunchIntent = Scripting.this.getPackageManager().getLaunchIntentForPackage("org.androidideas.taskbomb");
                            Scripting.this.startActivity(LaunchIntent);
                        }
                    });
                    alertDialog72.show();
                    return;
                default:
                    return;
            }
        }

        /* renamed from: com.bugtroid.Scripting$1$1  reason: invalid class name and collision with other inner class name */
        /* loaded from: classes.dex */
        class DialogInterface$OnClickListenerC00941 implements DialogInterface.OnClickListener {
            DialogInterface$OnClickListenerC00941() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                File getcache = Scripting.this.getCacheDir();
                Scripting.this.cachedir1 = getcache.getAbsolutePath();
                Scripting.this.dlDialog1 = new ProgressDialog(Scripting.this);
                Scripting.this.dlDialog1.setProgressStyle(0);
                Scripting.this.dlDialog1.setTitle("Downloading Scripting for android");
                Scripting.this.dlDialog1.setMessage("Connecting");
                Scripting.this.dlDialog1.show();
                new Thread(new Runnable() { // from class: com.bugtroid.Scripting.1.1.1
                    @Override // java.lang.Runnable
                    public void run() {
                        String filePath = Scripting.this.path1;
                        final int ByteWritten = 0;
                        try {
                            URL fileUrl = new URL(Scripting.this.inet1);
                            URLConnection URLConn = fileUrl.openConnection();
                            InputStream is = URLConn.getInputStream();
                            String fileName = Scripting.this.inet1.substring(Scripting.this.inet1.lastIndexOf("/") + 1);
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
                                        Scripting.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.Scripting.1.1.1.2
                                            @Override // java.lang.Runnable
                                            public void run() {
                                                Scripting.this.dlDialog1.setTitle("Starting...");
                                            }
                                        });
                                        is.close();
                                        os.flush();
                                        os.close();
                                        Thread.sleep(200L);
                                        Scripting.this.dlDialog1.dismiss();
                                        Intent intent = new Intent("android.intent.action.VIEW");
                                        intent.setDataAndType(Uri.fromFile(new File(abs)), "application/vnd.android.package-archive");
                                        Scripting.this.startActivity(intent);
                                        Scripting.this.finish();
                                        return;
                                    }
                                    os.write(buf, 0, ByteRead);
                                    ByteWritten += ByteRead;
                                    Scripting.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.Scripting.1.1.1.1
                                        @Override // java.lang.Runnable
                                        public void run() {
                                            Scripting.this.dlDialog1.setMessage(ByteWritten + " Bytes");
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

        /* renamed from: com.bugtroid.Scripting$1$6  reason: invalid class name */
        /* loaded from: classes.dex */
        class AnonymousClass6 implements DialogInterface.OnClickListener {
            AnonymousClass6() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                File getcache = Scripting.this.getCacheDir();
                Scripting.this.cachedir2 = getcache.getAbsolutePath();
                Scripting.this.dlDialog2 = new ProgressDialog(Scripting.this);
                Scripting.this.dlDialog2.setProgressStyle(0);
                Scripting.this.dlDialog2.setTitle("Downloading Perl4android");
                Scripting.this.dlDialog2.setMessage("Connecting");
                Scripting.this.dlDialog2.show();
                new Thread(new Runnable() { // from class: com.bugtroid.Scripting.1.6.1
                    @Override // java.lang.Runnable
                    public void run() {
                        String filePath = Scripting.this.path2;
                        final int ByteWritten = 0;
                        try {
                            URL fileUrl = new URL(Scripting.this.inet2);
                            URLConnection URLConn = fileUrl.openConnection();
                            InputStream is = URLConn.getInputStream();
                            String fileName = Scripting.this.inet2.substring(Scripting.this.inet2.lastIndexOf("/") + 1);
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
                                        Scripting.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.Scripting.1.6.1.2
                                            @Override // java.lang.Runnable
                                            public void run() {
                                                Scripting.this.dlDialog2.setTitle("Starting...");
                                            }
                                        });
                                        is.close();
                                        os.flush();
                                        os.close();
                                        Thread.sleep(200L);
                                        Scripting.this.dlDialog2.dismiss();
                                        Intent intent = new Intent("android.intent.action.VIEW");
                                        intent.setDataAndType(Uri.fromFile(new File(abs)), "application/vnd.android.package-archive");
                                        Scripting.this.startActivity(intent);
                                        Scripting.this.finish();
                                        return;
                                    }
                                    os.write(buf, 0, ByteRead);
                                    ByteWritten += ByteRead;
                                    Scripting.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.Scripting.1.6.1.1
                                        @Override // java.lang.Runnable
                                        public void run() {
                                            Scripting.this.dlDialog2.setMessage(ByteWritten + " Bytes");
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

        /* renamed from: com.bugtroid.Scripting$1$11  reason: invalid class name */
        /* loaded from: classes.dex */
        class AnonymousClass11 implements DialogInterface.OnClickListener {
            AnonymousClass11() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                File getcache = Scripting.this.getCacheDir();
                Scripting.this.cachedir3 = getcache.getAbsolutePath();
                Scripting.this.dlDialog3 = new ProgressDialog(Scripting.this);
                Scripting.this.dlDialog3.setProgressStyle(0);
                Scripting.this.dlDialog3.setTitle("Downloading Python3 for android");
                Scripting.this.dlDialog3.setMessage("Connecting");
                Scripting.this.dlDialog3.show();
                new Thread(new Runnable() { // from class: com.bugtroid.Scripting.1.11.1
                    @Override // java.lang.Runnable
                    public void run() {
                        String filePath = Scripting.this.path3;
                        final int ByteWritten = 0;
                        try {
                            URL fileUrl = new URL(Scripting.this.inet3);
                            URLConnection URLConn = fileUrl.openConnection();
                            InputStream is = URLConn.getInputStream();
                            String fileName = Scripting.this.inet3.substring(Scripting.this.inet3.lastIndexOf("/") + 1);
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
                                        Scripting.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.Scripting.1.11.1.2
                                            @Override // java.lang.Runnable
                                            public void run() {
                                                Scripting.this.dlDialog3.setTitle("Starting");
                                            }
                                        });
                                        is.close();
                                        os.flush();
                                        os.close();
                                        Thread.sleep(200L);
                                        Scripting.this.dlDialog3.dismiss();
                                        Intent intent = new Intent("android.intent.action.VIEW");
                                        intent.setDataAndType(Uri.fromFile(new File(abs)), "application/vnd.android.package-archive");
                                        Scripting.this.startActivity(intent);
                                        Scripting.this.finish();
                                        return;
                                    }
                                    os.write(buf, 0, ByteRead);
                                    ByteWritten += ByteRead;
                                    Scripting.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.Scripting.1.11.1.1
                                        @Override // java.lang.Runnable
                                        public void run() {
                                            Scripting.this.dlDialog3.setMessage(ByteWritten + " Bytes");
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

        /* renamed from: com.bugtroid.Scripting$1$16  reason: invalid class name */
        /* loaded from: classes.dex */
        class AnonymousClass16 implements DialogInterface.OnClickListener {
            AnonymousClass16() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                File getcache = Scripting.this.getCacheDir();
                Scripting.this.cachedir4 = getcache.getAbsolutePath();
                Scripting.this.dlDialog4 = new ProgressDialog(Scripting.this);
                Scripting.this.dlDialog4.setProgressStyle(0);
                Scripting.this.dlDialog4.setTitle("Downloading python for android");
                Scripting.this.dlDialog4.setMessage("Connecting");
                Scripting.this.dlDialog4.show();
                new Thread(new Runnable() { // from class: com.bugtroid.Scripting.1.16.1
                    @Override // java.lang.Runnable
                    public void run() {
                        String filePath = Scripting.this.path4;
                        final int ByteWritten = 0;
                        try {
                            URL fileUrl = new URL(Scripting.this.inet4);
                            URLConnection URLConn = fileUrl.openConnection();
                            InputStream is = URLConn.getInputStream();
                            String fileName = Scripting.this.inet4.substring(Scripting.this.inet4.lastIndexOf("/") + 1);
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
                                        Scripting.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.Scripting.1.16.1.2
                                            @Override // java.lang.Runnable
                                            public void run() {
                                                Scripting.this.dlDialog4.setTitle("Starting...");
                                            }
                                        });
                                        is.close();
                                        os.flush();
                                        os.close();
                                        Thread.sleep(200L);
                                        Scripting.this.dlDialog4.dismiss();
                                        Intent intent = new Intent("android.intent.action.VIEW");
                                        intent.setDataAndType(Uri.fromFile(new File(abs)), "application/vnd.android.package-archive");
                                        Scripting.this.startActivity(intent);
                                        Scripting.this.finish();
                                        return;
                                    }
                                    os.write(buf, 0, ByteRead);
                                    ByteWritten += ByteRead;
                                    Scripting.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.Scripting.1.16.1.1
                                        @Override // java.lang.Runnable
                                        public void run() {
                                            Scripting.this.dlDialog4.setMessage(ByteWritten + " Bytes");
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

        /* renamed from: com.bugtroid.Scripting$1$21  reason: invalid class name */
        /* loaded from: classes.dex */
        class AnonymousClass21 implements DialogInterface.OnClickListener {
            AnonymousClass21() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                File getcache = Scripting.this.getCacheDir();
                Scripting.this.cachedir5 = getcache.getAbsolutePath();
                Scripting.this.dlDialog5 = new ProgressDialog(Scripting.this);
                Scripting.this.dlDialog5.setProgressStyle(0);
                Scripting.this.dlDialog5.setTitle("Downloading Llama");
                Scripting.this.dlDialog5.setMessage("Connecting");
                Scripting.this.dlDialog5.show();
                new Thread(new Runnable() { // from class: com.bugtroid.Scripting.1.21.1
                    @Override // java.lang.Runnable
                    public void run() {
                        String filePath = Scripting.this.path5;
                        final int ByteWritten = 0;
                        try {
                            URL fileUrl = new URL(Scripting.this.inet5);
                            URLConnection URLConn = fileUrl.openConnection();
                            InputStream is = URLConn.getInputStream();
                            String fileName = Scripting.this.inet5.substring(Scripting.this.inet5.lastIndexOf("/") + 1);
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
                                        Scripting.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.Scripting.1.21.1.2
                                            @Override // java.lang.Runnable
                                            public void run() {
                                                Scripting.this.dlDialog5.setTitle("Starting...");
                                            }
                                        });
                                        is.close();
                                        os.flush();
                                        os.close();
                                        Thread.sleep(200L);
                                        Scripting.this.dlDialog5.dismiss();
                                        Intent intent = new Intent("android.intent.action.VIEW");
                                        intent.setDataAndType(Uri.fromFile(new File(abs)), "application/vnd.android.package-archive");
                                        Scripting.this.startActivity(intent);
                                        Scripting.this.finish();
                                        return;
                                    }
                                    os.write(buf, 0, ByteRead);
                                    ByteWritten += ByteRead;
                                    Scripting.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.Scripting.1.21.1.1
                                        @Override // java.lang.Runnable
                                        public void run() {
                                            Scripting.this.dlDialog5.setMessage(ByteWritten + " Bytes");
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

        /* renamed from: com.bugtroid.Scripting$1$26  reason: invalid class name */
        /* loaded from: classes.dex */
        class AnonymousClass26 implements DialogInterface.OnClickListener {
            AnonymousClass26() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                File getcache = Scripting.this.getCacheDir();
                Scripting.this.cachedir6 = getcache.getAbsolutePath();
                Scripting.this.dlDialog6 = new ProgressDialog(Scripting.this);
                Scripting.this.dlDialog6.setProgressStyle(0);
                Scripting.this.dlDialog6.setTitle("Downloading Script Launcher");
                Scripting.this.dlDialog6.setMessage("Connecting");
                Scripting.this.dlDialog6.show();
                new Thread(new Runnable() { // from class: com.bugtroid.Scripting.1.26.1
                    @Override // java.lang.Runnable
                    public void run() {
                        String filePath = Scripting.this.path6;
                        final int ByteWritten = 0;
                        try {
                            URL fileUrl = new URL(Scripting.this.inet6);
                            URLConnection URLConn = fileUrl.openConnection();
                            InputStream is = URLConn.getInputStream();
                            String fileName = Scripting.this.inet6.substring(Scripting.this.inet6.lastIndexOf("/") + 1);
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
                                        Scripting.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.Scripting.1.26.1.2
                                            @Override // java.lang.Runnable
                                            public void run() {
                                                Scripting.this.dlDialog6.setTitle("Starting...");
                                            }
                                        });
                                        is.close();
                                        os.flush();
                                        os.close();
                                        Thread.sleep(200L);
                                        Scripting.this.dlDialog6.dismiss();
                                        Intent intent = new Intent("android.intent.action.VIEW");
                                        intent.setDataAndType(Uri.fromFile(new File(abs)), "application/vnd.android.package-archive");
                                        Scripting.this.startActivity(intent);
                                        Scripting.this.finish();
                                        return;
                                    }
                                    os.write(buf, 0, ByteRead);
                                    ByteWritten += ByteRead;
                                    Scripting.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.Scripting.1.26.1.1
                                        @Override // java.lang.Runnable
                                        public void run() {
                                            Scripting.this.dlDialog6.setMessage(ByteWritten + " Bytes");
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

        /* renamed from: com.bugtroid.Scripting$1$31  reason: invalid class name */
        /* loaded from: classes.dex */
        class AnonymousClass31 implements DialogInterface.OnClickListener {
            AnonymousClass31() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                File getcache = Scripting.this.getCacheDir();
                Scripting.this.cachedir7 = getcache.getAbsolutePath();
                Scripting.this.dlDialog7 = new ProgressDialog(Scripting.this);
                Scripting.this.dlDialog7.setProgressStyle(0);
                Scripting.this.dlDialog7.setTitle("Downloading TaskBomb");
                Scripting.this.dlDialog7.setMessage("Connecting");
                Scripting.this.dlDialog7.show();
                new Thread(new Runnable() { // from class: com.bugtroid.Scripting.1.31.1
                    @Override // java.lang.Runnable
                    public void run() {
                        String filePath = Scripting.this.path7;
                        final int ByteWritten = 0;
                        try {
                            URL fileUrl = new URL(Scripting.this.inet7);
                            URLConnection URLConn = fileUrl.openConnection();
                            InputStream is = URLConn.getInputStream();
                            String fileName = Scripting.this.inet7.substring(Scripting.this.inet7.lastIndexOf("/") + 1);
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
                                        Scripting.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.Scripting.1.31.1.2
                                            @Override // java.lang.Runnable
                                            public void run() {
                                                Scripting.this.dlDialog7.setTitle("Starting...");
                                            }
                                        });
                                        is.close();
                                        os.flush();
                                        os.close();
                                        Thread.sleep(200L);
                                        Scripting.this.dlDialog7.dismiss();
                                        Intent intent = new Intent("android.intent.action.VIEW");
                                        intent.setDataAndType(Uri.fromFile(new File(abs)), "application/vnd.android.package-archive");
                                        Scripting.this.startActivity(intent);
                                        Scripting.this.finish();
                                        return;
                                    }
                                    os.write(buf, 0, ByteRead);
                                    ByteWritten += ByteRead;
                                    Scripting.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.Scripting.1.31.1.1
                                        @Override // java.lang.Runnable
                                        public void run() {
                                            Scripting.this.dlDialog7.setMessage(ByteWritten + " Bytes");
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
