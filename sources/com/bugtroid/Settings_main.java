package com.bugtroid;

import android.annotation.SuppressLint;
import android.app.AlertDialog;
import android.app.ProgressDialog;
import android.app.WallpaperManager;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.res.AssetManager;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Bundle;
import android.os.Environment;
import android.preference.CheckBoxPreference;
import android.preference.Preference;
import android.preference.PreferenceActivity;
import android.util.Log;
import android.widget.Toast;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.URL;
import java.net.URLConnection;
/* loaded from: classes.dex */
public class Settings_main extends PreferenceActivity {
    private Context context;
    ProgressDialog dlDialog1;
    ProgressDialog dlDialog2;
    ProgressDialog dlDialog3;
    String path1 = Environment.getExternalStorageDirectory() + "/";
    String inet1 = "http://www.bugtraq-team.com:6013/android/conf/busybox/stericson.busybox-1.apk";
    String cachedir1 = "";
    String filename1 = "stericson.busybox-1.apk";
    String path2 = Environment.getExternalStorageDirectory() + "/";
    String inet2 = "http://www.bugtraq-team.com:6013/android/conf/adw/org.adw.launcher-1.apk";
    String cachedir2 = "";
    String filename2 = "org.adw.launcher-1.apk";
    String path3 = Environment.getExternalStorageDirectory() + "/";
    String inet3 = "http://www.bugtraq-team.com:6013/android/tools/system/org.connectbot-1.apk";
    String cachedir3 = "";
    String filename3 = "org.connectbot-1.apk";
    String[] estado = {"", "", ""};
    AsyncTask<Void, Void, Void> toolshurcuts_off = new AsyncTask<Void, Void, Void>() { // from class: com.bugtroid.Settings_main.1
        private ProgressDialog pd;

        @Override // android.os.AsyncTask
        protected void onPreExecute() {
            this.pd = new ProgressDialog(Settings_main.this.context);
            this.pd.setTitle("Processing...");
            this.pd.setMessage("Loading configuration...");
            this.pd.setCancelable(false);
            this.pd.setIndeterminate(true);
            this.pd.show();
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        public Void doInBackground(Void... arg0) {
            try {
                Settings_main.this.shorcuts_desktop_off();
                Process menuOFF = Runtime.getRuntime().exec(new String[]{"su", "-c", "cp /sdcard/Download/shorcuts_desktop_off /data/data/com.bugtroid/ && chmod 777 /data/data/com.bugtroid/shorcuts_desktop_off"});
                menuOFF.waitFor();
                Process menuOFF2 = Runtime.getRuntime().exec(new String[]{"su", "-c", "sh /data/data/com.bugtroid/shorcuts_desktop_off"});
                menuOFF2.waitFor();
                return null;
            } catch (Exception ex) {
                Log.i(null, "Error", ex);
                return null;
            }
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        public void onPostExecute(Void result) {
            this.pd.dismiss();
        }
    };
    AsyncTask<Void, Void, Void> toolshurcuts_on = new AsyncTask<Void, Void, Void>() { // from class: com.bugtroid.Settings_main.2
        private ProgressDialog pd;

        @Override // android.os.AsyncTask
        protected void onPreExecute() {
            this.pd = new ProgressDialog(Settings_main.this.context);
            this.pd.setTitle("Processing...");
            this.pd.setMessage("Loading configuration...");
            this.pd.setCancelable(false);
            this.pd.setIndeterminate(true);
            this.pd.show();
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        public Void doInBackground(Void... arg0) {
            try {
                Settings_main.this.app_catalog();
                Settings_main.this.app_catalog1();
                Settings_main.this.launcher();
                Settings_main.this.shortcuts_desktop();
                Process menuON = Runtime.getRuntime().exec(new String[]{"su", "-c", "cp /sdcard/Download/shorcuts_desktop /data/data/com.bugtroid/ && chmod 777 /data/data/com.bugtroid/shorcuts_desktop"});
                menuON.waitFor();
                Process tftpbrute_install = Runtime.getRuntime().exec(new String[]{"su", "-c", "sh /data/data/com.bugtroid/shorcuts_desktop"});
                tftpbrute_install.waitFor();
                return null;
            } catch (Exception ex) {
                Log.i(null, "Error", ex);
                return null;
            }
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        public void onPostExecute(Void result) {
            this.pd.dismiss();
        }
    };
    AsyncTask<Void, Void, Void> toolshurcuts_connectbot_off = new AsyncTask<Void, Void, Void>() { // from class: com.bugtroid.Settings_main.3
        private ProgressDialog pd;

        @Override // android.os.AsyncTask
        protected void onPreExecute() {
            this.pd = new ProgressDialog(Settings_main.this.context);
            this.pd.setTitle("Processing...");
            this.pd.setMessage("Loading configuration...");
            this.pd.setCancelable(false);
            this.pd.setIndeterminate(true);
            this.pd.show();
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        public Void doInBackground(Void... arg0) {
            try {
                Settings_main.this.shorcuts_db_off();
                Process db_off = Runtime.getRuntime().exec(new String[]{"su", "-c", "cp /sdcard/Download/db_off /data/data/com.bugtroid/ && chmod 777 /data/data/com.bugtroid/db_off"});
                db_off.waitFor();
                Process db_off2 = Runtime.getRuntime().exec(new String[]{"su", "-c", "sh /data/data/com.bugtroid/db_off"});
                db_off2.waitFor();
                return null;
            } catch (Exception ex) {
                Log.i(null, "Error", ex);
                return null;
            }
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        public void onPostExecute(Void result) {
            this.pd.dismiss();
        }
    };
    AsyncTask<Void, Void, Void> toolshurcuts_connectbot_on = new AsyncTask<Void, Void, Void>() { // from class: com.bugtroid.Settings_main.4
        private ProgressDialog pd;

        @Override // android.os.AsyncTask
        protected void onPreExecute() {
            this.pd = new ProgressDialog(Settings_main.this.context);
            this.pd.setTitle("Processing...");
            this.pd.setMessage("Loading configuration...");
            this.pd.setCancelable(false);
            this.pd.setIndeterminate(true);
            this.pd.show();
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        public Void doInBackground(Void... arg0) {
            try {
                Settings_main.this.shorcuts_hosts();
                Settings_main.this.shorcuts_db_on();
                Process db_on = Runtime.getRuntime().exec(new String[]{"su", "-c", "cp /sdcard/Download/db_on /data/data/com.bugtroid/ && chmod 777 /data/data/com.bugtroid/db_on"});
                db_on.waitFor();
                Process db_on2 = Runtime.getRuntime().exec(new String[]{"su", "-c", "sh /data/data/com.bugtroid/db_on"});
                db_on2.waitFor();
                return null;
            } catch (Exception ex) {
                Log.i(null, "Error", ex);
                return null;
            }
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        public void onPostExecute(Void result) {
            this.pd.dismiss();
        }
    };

    @Override // android.preference.PreferenceActivity, android.app.Activity
    @SuppressLint({"NewApi"})
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.listview_setting);
        addPreferencesFromResource(R.layout.preferences);
        this.context = this;
        String[] tools = {"stericson.busybox", "org.adw.launcher", "org.connectbot"};
        for (int num = 0; num < tools.length; num++) {
            boolean installed = appInstalledOrNot(tools[num]);
            if (installed) {
                this.estado[num] = "Status: Installed";
            } else {
                this.estado[num] = "Status: Not installed";
            }
        }
        final CheckBoxPreference wallpa = (CheckBoxPreference) findPreference("set_wallpaper");
        Preference busybox = findPreference("busybox_install");
        Preference adwlauncher = findPreference("adw_install");
        Preference connectbot = findPreference("bot_install");
        Preference perl = findPreference("perl");
        Preference python = findPreference("python");
        Preference ruby = findPreference("ruby");
        Preference phpmysql = findPreference("phpmysql");
        final CheckBoxPreference toolshurcuts = (CheckBoxPreference) findPreference("tool_shurcuts");
        final CheckBoxPreference toolshurcuts_connectbot = (CheckBoxPreference) findPreference("connectbot_shurcuts");
        Preference status_req = findPreference("status_req");
        wallpa.setOnPreferenceChangeListener(new Preference.OnPreferenceChangeListener() { // from class: com.bugtroid.Settings_main.5
            @Override // android.preference.Preference.OnPreferenceChangeListener
            public boolean onPreferenceChange(Preference preference, Object newValue) {
                if (!wallpa.isChecked()) {
                    WallpaperManager myWallpaperManager = WallpaperManager.getInstance(Settings_main.this.getApplicationContext());
                    try {
                        myWallpaperManager.setResource(R.drawable.splash);
                        Toast.makeText(Settings_main.this.getBaseContext(), "Success set as wallpaper", 0).show();
                        return true;
                    } catch (IOException e) {
                        Toast.makeText(Settings_main.this.getBaseContext(), "Error set as wallpaper", 0).show();
                        return true;
                    }
                }
                WallpaperManager myWallpaperManager2 = WallpaperManager.getInstance(Settings_main.this.getApplicationContext());
                try {
                    myWallpaperManager2.clear();
                    Toast.makeText(Settings_main.this.getBaseContext(), "Wallpaper removed succesfully", 0).show();
                    return true;
                } catch (IOException e2) {
                    Toast.makeText(Settings_main.this.getBaseContext(), "Upps!! something wrong", 0).show();
                    return true;
                }
            }
        });
        busybox.setOnPreferenceClickListener(new AnonymousClass6());
        adwlauncher.setOnPreferenceClickListener(new AnonymousClass7());
        connectbot.setOnPreferenceClickListener(new AnonymousClass8());
        perl.setOnPreferenceClickListener(new Preference.OnPreferenceClickListener() { // from class: com.bugtroid.Settings_main.9
            @Override // android.preference.Preference.OnPreferenceClickListener
            public boolean onPreferenceClick(Preference arg0) {
                Settings_main.this.startActivity(new Intent("android.intent.action.PERL"));
                return false;
            }
        });
        python.setOnPreferenceClickListener(new Preference.OnPreferenceClickListener() { // from class: com.bugtroid.Settings_main.10
            @Override // android.preference.Preference.OnPreferenceClickListener
            public boolean onPreferenceClick(Preference arg0) {
                Settings_main.this.startActivity(new Intent("android.intent.action.PYTHON"));
                return false;
            }
        });
        ruby.setOnPreferenceClickListener(new Preference.OnPreferenceClickListener() { // from class: com.bugtroid.Settings_main.11
            @Override // android.preference.Preference.OnPreferenceClickListener
            public boolean onPreferenceClick(Preference arg0) {
                Settings_main.this.startActivity(new Intent("android.intent.action.RUBY"));
                return false;
            }
        });
        phpmysql.setOnPreferenceClickListener(new Preference.OnPreferenceClickListener() { // from class: com.bugtroid.Settings_main.12
            @Override // android.preference.Preference.OnPreferenceClickListener
            public boolean onPreferenceClick(Preference arg0) {
                Settings_main.this.startActivity(new Intent("android.intent.action.PHP_MYSQL"));
                return false;
            }
        });
        toolshurcuts.setOnPreferenceClickListener(new Preference.OnPreferenceClickListener() { // from class: com.bugtroid.Settings_main.13
            @Override // android.preference.Preference.OnPreferenceClickListener
            public boolean onPreferenceClick(Preference arg0) {
                if (!toolshurcuts.isChecked()) {
                    Settings_main.this.toolshurcuts_off.execute((Void[]) null);
                } else if (Settings_main.this.estado[1].equals("Status: Not installed")) {
                    AlertDialog alertDialog = new AlertDialog.Builder(Settings_main.this).create();
                    alertDialog.setTitle("Warning!");
                    alertDialog.setMessage("Please install requeriments, ADW launcher needs to be installed to work with this option! ");
                    final CheckBoxPreference checkBoxPreference = toolshurcuts;
                    alertDialog.setButton("Accept", new DialogInterface.OnClickListener() { // from class: com.bugtroid.Settings_main.13.1
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            checkBoxPreference.setChecked(false);
                        }
                    });
                    alertDialog.setIcon(R.drawable.warning);
                    alertDialog.show();
                } else {
                    Settings_main.this.toolshurcuts_on.execute((Void[]) null);
                }
                return true;
            }
        });
        toolshurcuts_connectbot.setOnPreferenceClickListener(new Preference.OnPreferenceClickListener() { // from class: com.bugtroid.Settings_main.14
            @Override // android.preference.Preference.OnPreferenceClickListener
            public boolean onPreferenceClick(Preference arg0) {
                if (!toolshurcuts_connectbot.isChecked()) {
                    Settings_main.this.toolshurcuts_connectbot_off.execute((Void[]) null);
                    return true;
                } else if (Settings_main.this.estado[2].equals("Status: Not installed")) {
                    AlertDialog alertDialog = new AlertDialog.Builder(Settings_main.this).create();
                    alertDialog.setTitle("Warning!");
                    alertDialog.setMessage("Please install requeriments, ConnectBot needs to be installed to work with this option! ");
                    final CheckBoxPreference checkBoxPreference = toolshurcuts_connectbot;
                    alertDialog.setButton("Accept", new DialogInterface.OnClickListener() { // from class: com.bugtroid.Settings_main.14.1
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            checkBoxPreference.setChecked(false);
                        }
                    });
                    alertDialog.setIcon(R.drawable.warning);
                    alertDialog.show();
                    return true;
                } else {
                    Settings_main.this.toolshurcuts_connectbot_on.execute((Void[]) null);
                    return true;
                }
            }
        });
        status_req.setOnPreferenceClickListener(new Preference.OnPreferenceClickListener() { // from class: com.bugtroid.Settings_main.15
            @Override // android.preference.Preference.OnPreferenceClickListener
            public boolean onPreferenceClick(Preference arg0) {
                Settings_main.this.startActivity(new Intent("android.intent.action.STATUS_REQ"));
                return false;
            }
        });
    }

    /* renamed from: com.bugtroid.Settings_main$6  reason: invalid class name */
    /* loaded from: classes.dex */
    class AnonymousClass6 implements Preference.OnPreferenceClickListener {
        AnonymousClass6() {
        }

        @Override // android.preference.Preference.OnPreferenceClickListener
        public boolean onPreferenceClick(Preference arg0) {
            AlertDialog.Builder alertDialog1 = new AlertDialog.Builder(Settings_main.this);
            alertDialog1.setTitle("Busybox Actions...");
            alertDialog1.setMessage("What do you want?");
            alertDialog1.setIcon(R.drawable.busybox);
            alertDialog1.setNeutralButton("Install", new AnonymousClass1());
            alertDialog1.setPositiveButton("Uninstall", new DialogInterface.OnClickListener() { // from class: com.bugtroid.Settings_main.6.2
                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialog, int which) {
                    Uri packageURI = Uri.parse("package:stericson.busybox");
                    Intent uninstallIntent = new Intent("android.intent.action.DELETE", packageURI);
                    Settings_main.this.startActivity(uninstallIntent);
                }
            });
            alertDialog1.show();
            return false;
        }

        /* renamed from: com.bugtroid.Settings_main$6$1  reason: invalid class name */
        /* loaded from: classes.dex */
        class AnonymousClass1 implements DialogInterface.OnClickListener {
            AnonymousClass1() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                File getcache = Settings_main.this.getCacheDir();
                Settings_main.this.cachedir1 = getcache.getAbsolutePath();
                Settings_main.this.dlDialog1 = new ProgressDialog(Settings_main.this);
                Settings_main.this.dlDialog1.setProgressStyle(0);
                Settings_main.this.dlDialog1.setTitle("Downloading Busybox");
                Settings_main.this.dlDialog1.setMessage("Connecting");
                Settings_main.this.dlDialog1.show();
                new Thread(new Runnable() { // from class: com.bugtroid.Settings_main.6.1.1
                    @Override // java.lang.Runnable
                    public void run() {
                        String filePath = Settings_main.this.path1;
                        final int ByteWritten = 0;
                        try {
                            URL fileUrl = new URL(Settings_main.this.inet1);
                            URLConnection URLConn = fileUrl.openConnection();
                            InputStream is = URLConn.getInputStream();
                            String fileName = Settings_main.this.inet1.substring(Settings_main.this.inet1.lastIndexOf("/") + 1);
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
                                        Settings_main.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.Settings_main.6.1.1.2
                                            @Override // java.lang.Runnable
                                            public void run() {
                                                Settings_main.this.dlDialog1.setTitle("Starting...");
                                            }
                                        });
                                        is.close();
                                        os.flush();
                                        os.close();
                                        Thread.sleep(200L);
                                        Settings_main.this.dlDialog1.dismiss();
                                        Intent intent = new Intent("android.intent.action.VIEW");
                                        intent.setDataAndType(Uri.fromFile(new File(abs)), "application/vnd.android.package-archive");
                                        Settings_main.this.startActivity(intent);
                                        Settings_main.this.finish();
                                        return;
                                    }
                                    os.write(buf, 0, ByteRead);
                                    ByteWritten += ByteRead;
                                    Settings_main.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.Settings_main.6.1.1.1
                                        @Override // java.lang.Runnable
                                        public void run() {
                                            Settings_main.this.dlDialog1.setMessage(ByteWritten + " Bytes");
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

    /* renamed from: com.bugtroid.Settings_main$7  reason: invalid class name */
    /* loaded from: classes.dex */
    class AnonymousClass7 implements Preference.OnPreferenceClickListener {
        AnonymousClass7() {
        }

        @Override // android.preference.Preference.OnPreferenceClickListener
        public boolean onPreferenceClick(Preference arg0) {
            AlertDialog.Builder alertDialog2 = new AlertDialog.Builder(Settings_main.this);
            alertDialog2.setTitle("Adw launcher Actions...");
            alertDialog2.setMessage("What do you want?");
            alertDialog2.setIcon(R.drawable.adw);
            alertDialog2.setNeutralButton("Install", new AnonymousClass1());
            alertDialog2.setPositiveButton("Uninstall", new DialogInterface.OnClickListener() { // from class: com.bugtroid.Settings_main.7.2
                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialog, int which) {
                    Uri packageURI = Uri.parse("package:org.adw.launcher");
                    Intent uninstallIntent = new Intent("android.intent.action.DELETE", packageURI);
                    Settings_main.this.startActivity(uninstallIntent);
                }
            });
            alertDialog2.show();
            return false;
        }

        /* renamed from: com.bugtroid.Settings_main$7$1  reason: invalid class name */
        /* loaded from: classes.dex */
        class AnonymousClass1 implements DialogInterface.OnClickListener {
            AnonymousClass1() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                File getcache = Settings_main.this.getCacheDir();
                Settings_main.this.cachedir2 = getcache.getAbsolutePath();
                Settings_main.this.dlDialog2 = new ProgressDialog(Settings_main.this);
                Settings_main.this.dlDialog2.setProgressStyle(0);
                Settings_main.this.dlDialog2.setTitle("Downloading Adw launcher");
                Settings_main.this.dlDialog2.setMessage("Connecting");
                Settings_main.this.dlDialog2.show();
                new Thread(new Runnable() { // from class: com.bugtroid.Settings_main.7.1.1
                    @Override // java.lang.Runnable
                    public void run() {
                        String filePath = Settings_main.this.path2;
                        final int ByteWritten = 0;
                        try {
                            URL fileUrl = new URL(Settings_main.this.inet2);
                            URLConnection URLConn = fileUrl.openConnection();
                            InputStream is = URLConn.getInputStream();
                            String fileName = Settings_main.this.inet2.substring(Settings_main.this.inet2.lastIndexOf("/") + 1);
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
                                        Settings_main.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.Settings_main.7.1.1.2
                                            @Override // java.lang.Runnable
                                            public void run() {
                                                Settings_main.this.dlDialog2.setTitle("Starting...");
                                            }
                                        });
                                        is.close();
                                        os.flush();
                                        os.close();
                                        Thread.sleep(200L);
                                        Settings_main.this.dlDialog2.dismiss();
                                        Intent intent = new Intent("android.intent.action.VIEW");
                                        intent.setDataAndType(Uri.fromFile(new File(abs)), "application/vnd.android.package-archive");
                                        Settings_main.this.startActivity(intent);
                                        Settings_main.this.finish();
                                        return;
                                    }
                                    os.write(buf, 0, ByteRead);
                                    ByteWritten += ByteRead;
                                    Settings_main.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.Settings_main.7.1.1.1
                                        @Override // java.lang.Runnable
                                        public void run() {
                                            Settings_main.this.dlDialog2.setMessage(ByteWritten + " Bytes");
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

    /* renamed from: com.bugtroid.Settings_main$8  reason: invalid class name */
    /* loaded from: classes.dex */
    class AnonymousClass8 implements Preference.OnPreferenceClickListener {
        AnonymousClass8() {
        }

        @Override // android.preference.Preference.OnPreferenceClickListener
        public boolean onPreferenceClick(Preference arg0) {
            AlertDialog.Builder alertDialog3 = new AlertDialog.Builder(Settings_main.this);
            alertDialog3.setTitle("Connectbot Actions...");
            alertDialog3.setMessage("What do you want?");
            alertDialog3.setIcon(R.drawable.connectbot);
            alertDialog3.setNeutralButton("Install", new AnonymousClass1());
            alertDialog3.setPositiveButton("Uninstall", new DialogInterface.OnClickListener() { // from class: com.bugtroid.Settings_main.8.2
                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialog, int which) {
                    Uri packageURI = Uri.parse("package:org.connectbot");
                    Intent uninstallIntent = new Intent("android.intent.action.DELETE", packageURI);
                    Settings_main.this.startActivity(uninstallIntent);
                }
            });
            alertDialog3.show();
            return false;
        }

        /* renamed from: com.bugtroid.Settings_main$8$1  reason: invalid class name */
        /* loaded from: classes.dex */
        class AnonymousClass1 implements DialogInterface.OnClickListener {
            AnonymousClass1() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                File getcache = Settings_main.this.getCacheDir();
                Settings_main.this.cachedir3 = getcache.getAbsolutePath();
                Settings_main.this.dlDialog3 = new ProgressDialog(Settings_main.this);
                Settings_main.this.dlDialog3.setProgressStyle(0);
                Settings_main.this.dlDialog3.setTitle("Downloading Connectbot");
                Settings_main.this.dlDialog3.setMessage("Connecting");
                Settings_main.this.dlDialog3.show();
                new Thread(new Runnable() { // from class: com.bugtroid.Settings_main.8.1.1
                    @Override // java.lang.Runnable
                    public void run() {
                        String filePath = Settings_main.this.path3;
                        final int ByteWritten = 0;
                        try {
                            URL fileUrl = new URL(Settings_main.this.inet3);
                            URLConnection URLConn = fileUrl.openConnection();
                            InputStream is = URLConn.getInputStream();
                            String fileName = Settings_main.this.inet3.substring(Settings_main.this.inet3.lastIndexOf("/") + 1);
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
                                        Settings_main.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.Settings_main.8.1.1.2
                                            @Override // java.lang.Runnable
                                            public void run() {
                                                Settings_main.this.dlDialog3.setTitle("Starting...");
                                            }
                                        });
                                        is.close();
                                        os.flush();
                                        os.close();
                                        Thread.sleep(200L);
                                        Settings_main.this.dlDialog3.dismiss();
                                        Intent intent = new Intent("android.intent.action.VIEW");
                                        intent.setDataAndType(Uri.fromFile(new File(abs)), "application/vnd.android.package-archive");
                                        Settings_main.this.startActivity(intent);
                                        Settings_main.this.finish();
                                        return;
                                    }
                                    os.write(buf, 0, ByteRead);
                                    ByteWritten += ByteRead;
                                    Settings_main.this.runOnUiThread(new Runnable() { // from class: com.bugtroid.Settings_main.8.1.1.1
                                        @Override // java.lang.Runnable
                                        public void run() {
                                            Settings_main.this.dlDialog3.setMessage(ByteWritten + " Bytes");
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

    /* JADX INFO: Access modifiers changed from: private */
    public void shortcuts_desktop() {
        InputStream in;
        OutputStream out;
        AssetManager assetManager = getAssets();
        String[] files = null;
        try {
            files = assetManager.list("shorcuts_desktop");
        } catch (IOException e) {
            Log.e("tag", e.getMessage());
        }
        for (String filename : files) {
            try {
                in = assetManager.open("shorcuts_desktop/" + filename);
                out = new FileOutputStream(String.valueOf(Environment.getExternalStorageDirectory().toString()) + "/Download/" + filename);
            } catch (Exception e2) {
                e = e2;
            }
            try {
                copyFile_tftpbrute(in, out);
                in.close();
                out.flush();
                out.close();
            } catch (Exception e3) {
                e = e3;
                Log.e("tag", e.getMessage());
            }
        }
    }

    private void copyFile_tftpbrute(InputStream in, OutputStream out) throws IOException {
        byte[] buffer = new byte[1024];
        while (true) {
            int read = in.read(buffer);
            if (read != -1) {
                out.write(buffer, 0, read);
            } else {
                return;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void launcher() {
        InputStream in;
        OutputStream out;
        AssetManager assetManager = getAssets();
        String[] files = null;
        try {
            files = assetManager.list("launcher");
        } catch (IOException e) {
            Log.e("tag", e.getMessage());
        }
        for (String filename : files) {
            try {
                in = assetManager.open("launcher/" + filename);
                out = new FileOutputStream(String.valueOf(Environment.getExternalStorageDirectory().toString()) + "/Download/" + filename);
            } catch (Exception e2) {
                e = e2;
            }
            try {
                copyFile_launcher(in, out);
                in.close();
                out.flush();
                out.close();
            } catch (Exception e3) {
                e = e3;
                Log.e("tag", e.getMessage());
            }
        }
    }

    private void copyFile_launcher(InputStream in, OutputStream out) throws IOException {
        byte[] buffer = new byte[1024];
        while (true) {
            int read = in.read(buffer);
            if (read != -1) {
                out.write(buffer, 0, read);
            } else {
                return;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void app_catalog() {
        InputStream in;
        OutputStream out;
        AssetManager assetManager = getAssets();
        String[] files = null;
        try {
            files = assetManager.list("app_catalog");
        } catch (IOException e) {
            Log.e("tag", e.getMessage());
        }
        for (String filename : files) {
            try {
                in = assetManager.open("app_catalog/" + filename);
                out = new FileOutputStream(String.valueOf(Environment.getExternalStorageDirectory().toString()) + "/Download/" + filename);
            } catch (Exception e2) {
                e = e2;
            }
            try {
                copyFile_app_catalog(in, out);
                in.close();
                out.flush();
                out.close();
            } catch (Exception e3) {
                e = e3;
                Log.e("tag", e.getMessage());
            }
        }
    }

    private void copyFile_app_catalog(InputStream in, OutputStream out) throws IOException {
        byte[] buffer = new byte[1024];
        while (true) {
            int read = in.read(buffer);
            if (read != -1) {
                out.write(buffer, 0, read);
            } else {
                return;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void shorcuts_desktop_off() {
        InputStream in;
        OutputStream out;
        AssetManager assetManager = getAssets();
        String[] files = null;
        try {
            files = assetManager.list("shorcuts_desktop_off");
        } catch (IOException e) {
            Log.e("tag", e.getMessage());
        }
        for (String filename : files) {
            try {
                in = assetManager.open("shorcuts_desktop_off/" + filename);
                out = new FileOutputStream(String.valueOf(Environment.getExternalStorageDirectory().toString()) + "/Download/" + filename);
            } catch (Exception e2) {
                e = e2;
            }
            try {
                copyFile_shorcuts_desktop_off(in, out);
                in.close();
                out.flush();
                out.close();
            } catch (Exception e3) {
                e = e3;
                Log.e("tag", e.getMessage());
            }
        }
    }

    private void copyFile_shorcuts_desktop_off(InputStream in, OutputStream out) throws IOException {
        byte[] buffer = new byte[1024];
        while (true) {
            int read = in.read(buffer);
            if (read != -1) {
                out.write(buffer, 0, read);
            } else {
                return;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void shorcuts_hosts() {
        InputStream in;
        OutputStream out;
        AssetManager assetManager = getAssets();
        String[] files = null;
        try {
            files = assetManager.list("hosts");
        } catch (IOException e) {
            Log.e("tag", e.getMessage());
        }
        for (String filename : files) {
            try {
                in = assetManager.open("hosts/" + filename);
                out = new FileOutputStream(String.valueOf(Environment.getExternalStorageDirectory().toString()) + "/Download/" + filename);
            } catch (Exception e2) {
                e = e2;
            }
            try {
                copyFile_hosts(in, out);
                in.close();
                out.flush();
                out.close();
            } catch (Exception e3) {
                e = e3;
                Log.e("tag", e.getMessage());
            }
        }
    }

    private void copyFile_hosts(InputStream in, OutputStream out) throws IOException {
        byte[] buffer = new byte[1024];
        while (true) {
            int read = in.read(buffer);
            if (read != -1) {
                out.write(buffer, 0, read);
            } else {
                return;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void shorcuts_db_on() {
        InputStream in;
        OutputStream out;
        AssetManager assetManager = getAssets();
        String[] files = null;
        try {
            files = assetManager.list("db_on");
        } catch (IOException e) {
            Log.e("tag", e.getMessage());
        }
        for (String filename : files) {
            try {
                in = assetManager.open("db_on/" + filename);
                out = new FileOutputStream(String.valueOf(Environment.getExternalStorageDirectory().toString()) + "/Download/" + filename);
            } catch (Exception e2) {
                e = e2;
            }
            try {
                copyFile_db_on(in, out);
                in.close();
                out.flush();
                out.close();
            } catch (Exception e3) {
                e = e3;
                Log.e("tag", e.getMessage());
            }
        }
    }

    private void copyFile_db_on(InputStream in, OutputStream out) throws IOException {
        byte[] buffer = new byte[1024];
        while (true) {
            int read = in.read(buffer);
            if (read != -1) {
                out.write(buffer, 0, read);
            } else {
                return;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void shorcuts_db_off() {
        InputStream in;
        OutputStream out;
        AssetManager assetManager = getAssets();
        String[] files = null;
        try {
            files = assetManager.list("db_off");
        } catch (IOException e) {
            Log.e("tag", e.getMessage());
        }
        for (String filename : files) {
            try {
                in = assetManager.open("db_off/" + filename);
                out = new FileOutputStream(String.valueOf(Environment.getExternalStorageDirectory().toString()) + "/Download/" + filename);
            } catch (Exception e2) {
                e = e2;
            }
            try {
                copyFile_db_off(in, out);
                in.close();
                out.flush();
                out.close();
            } catch (Exception e3) {
                e = e3;
                Log.e("tag", e.getMessage());
            }
        }
    }

    private void copyFile_db_off(InputStream in, OutputStream out) throws IOException {
        byte[] buffer = new byte[1024];
        while (true) {
            int read = in.read(buffer);
            if (read != -1) {
                out.write(buffer, 0, read);
            } else {
                return;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void app_catalog1() {
        InputStream in;
        OutputStream out;
        AssetManager assetManager = getAssets();
        String[] files = null;
        try {
            files = assetManager.list("app_catalog1");
        } catch (IOException e) {
            Log.e("tag", e.getMessage());
        }
        for (String filename : files) {
            try {
                in = assetManager.open("app_catalog1/" + filename);
                out = new FileOutputStream(String.valueOf(Environment.getExternalStorageDirectory().toString()) + "/Download/" + filename);
            } catch (Exception e2) {
                e = e2;
            }
            try {
                copyFile_app_catalog1(in, out);
                in.close();
                out.flush();
                out.close();
            } catch (Exception e3) {
                e = e3;
                Log.e("tag", e.getMessage());
            }
        }
    }

    private void copyFile_app_catalog1(InputStream in, OutputStream out) throws IOException {
        byte[] buffer = new byte[1024];
        while (true) {
            int read = in.read(buffer);
            if (read != -1) {
                out.write(buffer, 0, read);
            } else {
                return;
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
