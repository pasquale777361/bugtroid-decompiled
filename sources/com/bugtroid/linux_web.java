package com.bugtroid;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.AlertDialog;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.AssetManager;
import android.os.AsyncTask;
import android.os.Bundle;
import android.os.Environment;
import android.support.v4.view.MotionEventCompat;
import android.util.Log;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.SimpleAdapter;
import android.widget.Toast;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
@SuppressLint({"SdCardPath"})
/* loaded from: classes.dex */
public class linux_web extends Activity {
    private Context context;
    String[] countries = {"Dnsenum", "Admin CP finder", "Admin finder", "Bugtraq Spyder", "SQLninja", "Curl", "Iodine", "Git"};
    int[] flags = {R.drawable.terminal, R.drawable.terminal, R.drawable.terminal, R.drawable.terminal, R.drawable.terminal, R.drawable.terminal, R.drawable.terminal, R.drawable.terminal};
    String[] estado = {"", "", "", "", "", "", "", "", ""};
    AsyncTask<Void, Void, Void> dnsenum = new AsyncTask<Void, Void, Void>() { // from class: com.bugtroid.linux_web.1
        private ProgressDialog pd;

        @Override // android.os.AsyncTask
        protected void onPreExecute() {
            this.pd = new ProgressDialog(linux_web.this.context);
            this.pd.setTitle("Processing...");
            this.pd.setMessage("Installing...");
            this.pd.setCancelable(false);
            this.pd.setIndeterminate(true);
            this.pd.show();
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        public Void doInBackground(Void... arg0) {
            try {
                Process move_file = Runtime.getRuntime().exec(new String[]{"su", "-c", "cp /sdcard/Download/dnsenum /data/data/com.bugtroid/ && chmod 777 /data/data/com.bugtroid/dnsenum"});
                move_file.waitFor();
                Process ruby_install = Runtime.getRuntime().exec(new String[]{"su", "-c", "sh /data/data/com.bugtroid/dnsenum"});
                ruby_install.waitFor();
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
    AsyncTask<Void, Void, Void> admin_cp_finder = new AsyncTask<Void, Void, Void>() { // from class: com.bugtroid.linux_web.2
        private ProgressDialog pd;

        @Override // android.os.AsyncTask
        protected void onPreExecute() {
            this.pd = new ProgressDialog(linux_web.this.context);
            this.pd.setTitle("Processing...");
            this.pd.setMessage("Installing...");
            this.pd.setCancelable(false);
            this.pd.setIndeterminate(true);
            this.pd.show();
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        public Void doInBackground(Void... arg0) {
            try {
                Process move_file = Runtime.getRuntime().exec(new String[]{"su", "-c", "cp /sdcard/Download/admin_finder /data/data/com.bugtroid/ && chmod 777 /data/data/com.bugtroid/admin_finder"});
                move_file.waitFor();
                Process ruby_install = Runtime.getRuntime().exec(new String[]{"su", "-c", "sh /data/data/com.bugtroid/admin_finder"});
                ruby_install.waitFor();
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
    AsyncTask<Void, Void, Void> admin_finder2 = new AsyncTask<Void, Void, Void>() { // from class: com.bugtroid.linux_web.3
        private ProgressDialog pd;

        @Override // android.os.AsyncTask
        protected void onPreExecute() {
            this.pd = new ProgressDialog(linux_web.this.context);
            this.pd.setTitle("Processing...");
            this.pd.setMessage("Installing...");
            this.pd.setCancelable(false);
            this.pd.setIndeterminate(true);
            this.pd.show();
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        public Void doInBackground(Void... arg0) {
            try {
                Process move_file = Runtime.getRuntime().exec(new String[]{"su", "-c", "cp /sdcard/Download/admin_finder2 /data/data/com.bugtroid/ && chmod 777 /data/data/com.bugtroid/admin_finder2"});
                move_file.waitFor();
                Process ruby_install = Runtime.getRuntime().exec(new String[]{"su", "-c", "sh /data/data/com.bugtroid/admin_finder2"});
                ruby_install.waitFor();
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
    AsyncTask<Void, Void, Void> bugtraq_spyder = new AsyncTask<Void, Void, Void>() { // from class: com.bugtroid.linux_web.4
        private ProgressDialog pd;

        @Override // android.os.AsyncTask
        protected void onPreExecute() {
            this.pd = new ProgressDialog(linux_web.this.context);
            this.pd.setTitle("Processing...");
            this.pd.setMessage("Installing...");
            this.pd.setCancelable(false);
            this.pd.setIndeterminate(true);
            this.pd.show();
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        public Void doInBackground(Void... arg0) {
            try {
                Process move_file = Runtime.getRuntime().exec(new String[]{"su", "-c", "cp /sdcard/Download/bugtraq_spyder /data/data/com.bugtroid/ && chmod 777 /data/data/com.bugtroid/bugtraq_spyder"});
                move_file.waitFor();
                Process ruby_install = Runtime.getRuntime().exec(new String[]{"su", "-c", "sh /data/data/com.bugtroid/bugtraq_spyder"});
                ruby_install.waitFor();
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
    AsyncTask<Void, Void, Void> sqlninja = new AsyncTask<Void, Void, Void>() { // from class: com.bugtroid.linux_web.5
        private ProgressDialog pd;

        @Override // android.os.AsyncTask
        protected void onPreExecute() {
            this.pd = new ProgressDialog(linux_web.this.context);
            this.pd.setTitle("Processing...");
            this.pd.setMessage("Installing...");
            this.pd.setCancelable(false);
            this.pd.setIndeterminate(true);
            this.pd.show();
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        public Void doInBackground(Void... arg0) {
            try {
                Process move_file = Runtime.getRuntime().exec(new String[]{"su", "-c", "cp /sdcard/Download/sqlninja /data/data/com.bugtroid/ && chmod 777 /data/data/com.bugtroid/sqlninja"});
                move_file.waitFor();
                Process ruby_install = Runtime.getRuntime().exec(new String[]{"su", "-c", "sh /data/data/com.bugtroid/sqlninja"});
                ruby_install.waitFor();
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
    AsyncTask<Void, Void, Void> curl = new AsyncTask<Void, Void, Void>() { // from class: com.bugtroid.linux_web.6
        private ProgressDialog pd;

        @Override // android.os.AsyncTask
        protected void onPreExecute() {
            this.pd = new ProgressDialog(linux_web.this.context);
            this.pd.setTitle("Processing...");
            this.pd.setMessage("Installing...");
            this.pd.setCancelable(false);
            this.pd.setIndeterminate(true);
            this.pd.show();
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        public Void doInBackground(Void... arg0) {
            try {
                Process move_file = Runtime.getRuntime().exec(new String[]{"su", "-c", "cp /sdcard/Download/curl /data/data/com.bugtroid/ && chmod 777 /data/data/com.bugtroid/curl"});
                move_file.waitFor();
                Process ruby_install = Runtime.getRuntime().exec(new String[]{"su", "-c", "sh /data/data/com.bugtroid/curl"});
                ruby_install.waitFor();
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
    AsyncTask<Void, Void, Void> iodine = new AsyncTask<Void, Void, Void>() { // from class: com.bugtroid.linux_web.7
        private ProgressDialog pd;

        @Override // android.os.AsyncTask
        protected void onPreExecute() {
            this.pd = new ProgressDialog(linux_web.this.context);
            this.pd.setTitle("Processing...");
            this.pd.setMessage("Installing...");
            this.pd.setCancelable(false);
            this.pd.setIndeterminate(true);
            this.pd.show();
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        public Void doInBackground(Void... arg0) {
            try {
                Process move_file = Runtime.getRuntime().exec(new String[]{"su", "-c", "cp /sdcard/Download/iodine /data/data/com.bugtroid/ && chmod 777 /data/data/com.bugtroid/iodine"});
                move_file.waitFor();
                Process ruby_install = Runtime.getRuntime().exec(new String[]{"su", "-c", "sh /data/data/com.bugtroid/iodine"});
                ruby_install.waitFor();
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
    AsyncTask<Void, Void, Void> git = new AsyncTask<Void, Void, Void>() { // from class: com.bugtroid.linux_web.8
        private ProgressDialog pd;

        @Override // android.os.AsyncTask
        protected void onPreExecute() {
            this.pd = new ProgressDialog(linux_web.this.context);
            this.pd.setTitle("Processing...");
            this.pd.setMessage("Installing...");
            this.pd.setCancelable(false);
            this.pd.setIndeterminate(true);
            this.pd.show();
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        public Void doInBackground(Void... arg0) {
            try {
                Process move_file = Runtime.getRuntime().exec(new String[]{"su", "-c", "cp /sdcard/Download/git /data/data/com.bugtroid/ && chmod 777 /data/data/com.bugtroid/git"});
                move_file.waitFor();
                Process ruby_install = Runtime.getRuntime().exec(new String[]{"su", "-c", "sh /data/data/com.bugtroid/git"});
                ruby_install.waitFor();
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

    @Override // android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.anonimato);
        this.context = this;
        String[] tools = {"/data/data/com.bugtroid/.dnsenum", "/data/data/com.bugtroid/.admin_finder", "/data/data/com.bugtroid/.admin_finder2", "/data/data/com.bugtroid/.bugtraq_spyder", "/data/data/com.bugtroid/.sqlninja", "/data/data/com.bugtroid/.curl", "/data/data/com.bugtroid/.iodine", "/data/data/com.bugtroid/.git", "/data/data/org.connectbot"};
        for (int num = 0; num < tools.length; num++) {
            File file = new File(tools[num]);
            if (file.exists()) {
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
        AdapterView.OnItemClickListener itemClickListener = new AdapterView.OnItemClickListener() { // from class: com.bugtroid.linux_web.9
            @Override // android.widget.AdapterView.OnItemClickListener
            public void onItemClick(AdapterView<?> parent, View container, int position, long id) {
                switch (position) {
                    case 0:
                        if (linux_web.this.estado[0].equals("Status: Not installed")) {
                            AlertDialog.Builder alertDialog1 = new AlertDialog.Builder(linux_web.this);
                            alertDialog1.setTitle("Dnsenum Actions...");
                            alertDialog1.setMessage("What do you want?");
                            alertDialog1.setIcon(R.drawable.terminal);
                            alertDialog1.setNeutralButton("Install", new DialogInterface.OnClickListener() { // from class: com.bugtroid.linux_web.9.1
                                @Override // android.content.DialogInterface.OnClickListener
                                public void onClick(DialogInterface dialog, int which) {
                                    linux_web.this.file_install_dnsenum();
                                    linux_web.this.dnsenum.execute((Void[]) null);
                                    Toast.makeText(linux_web.this.getBaseContext(), "Installed succesfully", 0).show();
                                }
                            });
                            alertDialog1.setNegativeButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.linux_web.9.2
                                @Override // android.content.DialogInterface.OnClickListener
                                public void onClick(DialogInterface dialog, int which) {
                                    linux_web.this.startActivity(new Intent("android.intent.action.INFO_DNSENUM"));
                                }
                            });
                            alertDialog1.show();
                            return;
                        }
                        AlertDialog.Builder alertDialog12 = new AlertDialog.Builder(linux_web.this);
                        alertDialog12.setTitle("Dnsenum Actions...");
                        alertDialog12.setMessage("What do you want?");
                        alertDialog12.setIcon(R.drawable.terminal);
                        alertDialog12.setNeutralButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.linux_web.9.3
                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(DialogInterface dialog, int which) {
                                linux_web.this.startActivity(new Intent("android.intent.action.INFO_DNSENUM"));
                            }
                        });
                        alertDialog12.setPositiveButton("Uninstall", new DialogInterface.OnClickListener() { // from class: com.bugtroid.linux_web.9.4
                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(DialogInterface dialog, int which) {
                                try {
                                    Process move_file = Runtime.getRuntime().exec(new String[]{"su", "-c", "rm /data/data/com.bugtroid/.dnsenum && rm /data/data/com.bugtroid/tools/web/dnsenum.pl"});
                                    move_file.waitFor();
                                    Toast.makeText(linux_web.this.getBaseContext(), "Uninstalled succesfully", 0).show();
                                } catch (Exception ex) {
                                    Log.i(null, "Error uninstalling", ex);
                                }
                            }
                        });
                        alertDialog12.setNegativeButton("Launch", new DialogInterface.OnClickListener() { // from class: com.bugtroid.linux_web.9.5
                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(DialogInterface dialog, int which) {
                                if (linux_web.this.estado[8].equals("Status: Not installed")) {
                                    Toast.makeText(linux_web.this.getApplicationContext(), "Please install requeriments, ConnectBot needs to be installed to work with this option! ", 1).show();
                                    return;
                                }
                                Intent LaunchIntent = linux_web.this.getPackageManager().getLaunchIntentForPackage("org.connectbot");
                                linux_web.this.startActivity(LaunchIntent);
                            }
                        });
                        alertDialog12.show();
                        return;
                    case 1:
                        if (linux_web.this.estado[1].equals("Status: Not installed")) {
                            AlertDialog.Builder alertDialog2 = new AlertDialog.Builder(linux_web.this);
                            alertDialog2.setTitle("Admin CP finder Actions...");
                            alertDialog2.setMessage("What do you want?");
                            alertDialog2.setIcon(R.drawable.terminal);
                            alertDialog2.setNeutralButton("Install", new DialogInterface.OnClickListener() { // from class: com.bugtroid.linux_web.9.6
                                @Override // android.content.DialogInterface.OnClickListener
                                public void onClick(DialogInterface dialog, int which) {
                                    linux_web.this.file_install_admin_cp_finder();
                                    linux_web.this.admin_cp_finder.execute((Void[]) null);
                                    Toast.makeText(linux_web.this.getBaseContext(), "Installed succesfully", 0).show();
                                }
                            });
                            alertDialog2.setNegativeButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.linux_web.9.7
                                @Override // android.content.DialogInterface.OnClickListener
                                public void onClick(DialogInterface dialog, int which) {
                                    linux_web.this.startActivity(new Intent("android.intent.action.INFO_ADMINCPFINDER"));
                                }
                            });
                            alertDialog2.show();
                            return;
                        }
                        AlertDialog.Builder alertDialog22 = new AlertDialog.Builder(linux_web.this);
                        alertDialog22.setTitle("Admin CP finder Actions...");
                        alertDialog22.setMessage("What do you want?");
                        alertDialog22.setIcon(R.drawable.terminal);
                        alertDialog22.setNeutralButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.linux_web.9.8
                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(DialogInterface dialog, int which) {
                                linux_web.this.startActivity(new Intent("android.intent.action.INFO_ADMINCPFINDER"));
                            }
                        });
                        alertDialog22.setPositiveButton("Uninstall", new DialogInterface.OnClickListener() { // from class: com.bugtroid.linux_web.9.9
                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(DialogInterface dialog, int which) {
                                try {
                                    Process move_file = Runtime.getRuntime().exec(new String[]{"su", "-c", "rm /data/data/com.bugtroid/tools/web/admin_finders/admin_CP_finder.pl"});
                                    move_file.waitFor();
                                    Process move_file1 = Runtime.getRuntime().exec(new String[]{"su", "-c", "rm /data/data/com.bugtroid/.admin_finder"});
                                    move_file1.waitFor();
                                    Toast.makeText(linux_web.this.getBaseContext(), "Uninstalled succesfully", 0).show();
                                } catch (Exception ex) {
                                    Log.i(null, "Error uninstalling", ex);
                                }
                            }
                        });
                        alertDialog22.setNegativeButton("Launch", new DialogInterface.OnClickListener() { // from class: com.bugtroid.linux_web.9.10
                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(DialogInterface dialog, int which) {
                                Intent LaunchIntent = linux_web.this.getPackageManager().getLaunchIntentForPackage("org.connectbot");
                                linux_web.this.startActivity(LaunchIntent);
                            }
                        });
                        alertDialog22.show();
                        return;
                    case 2:
                        if (linux_web.this.estado[2].equals("Status: Not installed")) {
                            AlertDialog.Builder alertDialog3 = new AlertDialog.Builder(linux_web.this);
                            alertDialog3.setTitle("Admin finder Actions...");
                            alertDialog3.setMessage("What do you want?");
                            alertDialog3.setIcon(R.drawable.terminal);
                            alertDialog3.setNeutralButton("Install", new DialogInterface.OnClickListener() { // from class: com.bugtroid.linux_web.9.11
                                @Override // android.content.DialogInterface.OnClickListener
                                public void onClick(DialogInterface dialog, int which) {
                                    linux_web.this.file_install_admin_finder2();
                                    linux_web.this.admin_finder2.execute((Void[]) null);
                                    Toast.makeText(linux_web.this.getBaseContext(), "Installed succesfully", 0).show();
                                }
                            });
                            alertDialog3.setNegativeButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.linux_web.9.12
                                @Override // android.content.DialogInterface.OnClickListener
                                public void onClick(DialogInterface dialog, int which) {
                                    linux_web.this.startActivity(new Intent("android.intent.action.INFO_ADMINFINDER"));
                                }
                            });
                            alertDialog3.show();
                            return;
                        }
                        AlertDialog.Builder alertDialog32 = new AlertDialog.Builder(linux_web.this);
                        alertDialog32.setTitle("Admin finder Actions...");
                        alertDialog32.setMessage("What do you want?");
                        alertDialog32.setIcon(R.drawable.terminal);
                        alertDialog32.setNeutralButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.linux_web.9.13
                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(DialogInterface dialog, int which) {
                                linux_web.this.startActivity(new Intent("android.intent.action.INFO_ADMINFINDER"));
                            }
                        });
                        alertDialog32.setPositiveButton("Uninstall", new DialogInterface.OnClickListener() { // from class: com.bugtroid.linux_web.9.14
                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(DialogInterface dialog, int which) {
                                try {
                                    Process move_file = Runtime.getRuntime().exec(new String[]{"su", "-c", "rm /data/data/com.bugtroid/.admin_finder2 && rm /data/data/com.bugtroid/tools/web/admin_finders/Admin_finder.pl"});
                                    move_file.waitFor();
                                    Toast.makeText(linux_web.this.getBaseContext(), "Uninstalled succesfully", 0).show();
                                } catch (Exception ex) {
                                    Log.i(null, "Error uninstalling", ex);
                                }
                            }
                        });
                        alertDialog32.setNegativeButton("Launch", new DialogInterface.OnClickListener() { // from class: com.bugtroid.linux_web.9.15
                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(DialogInterface dialog, int which) {
                                Intent LaunchIntent = linux_web.this.getPackageManager().getLaunchIntentForPackage("org.connectbot");
                                linux_web.this.startActivity(LaunchIntent);
                            }
                        });
                        alertDialog32.show();
                        return;
                    case 3:
                        if (linux_web.this.estado[3].equals("Status: Not installed")) {
                            AlertDialog.Builder alertDialog4 = new AlertDialog.Builder(linux_web.this);
                            alertDialog4.setTitle("Bugtraq Spyder Actions...");
                            alertDialog4.setMessage("What do you want?");
                            alertDialog4.setIcon(R.drawable.terminal);
                            alertDialog4.setNeutralButton("Install", new DialogInterface.OnClickListener() { // from class: com.bugtroid.linux_web.9.16
                                @Override // android.content.DialogInterface.OnClickListener
                                public void onClick(DialogInterface dialog, int which) {
                                    linux_web.this.file_install_bugtraq_spyder();
                                    linux_web.this.bugtraq_spyder.execute((Void[]) null);
                                    Toast.makeText(linux_web.this.getBaseContext(), "Installed succesfully", 0).show();
                                }
                            });
                            alertDialog4.setNegativeButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.linux_web.9.17
                                @Override // android.content.DialogInterface.OnClickListener
                                public void onClick(DialogInterface dialog, int which) {
                                    linux_web.this.startActivity(new Intent("android.intent.action.INFO_BUGTRAQSPYDER"));
                                }
                            });
                            alertDialog4.show();
                            return;
                        }
                        AlertDialog.Builder alertDialog42 = new AlertDialog.Builder(linux_web.this);
                        alertDialog42.setTitle("Bugtraq Spyder Actions...");
                        alertDialog42.setMessage("What do you want?");
                        alertDialog42.setIcon(R.drawable.terminal);
                        alertDialog42.setNeutralButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.linux_web.9.18
                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(DialogInterface dialog, int which) {
                                linux_web.this.startActivity(new Intent("android.intent.action.INFO_BUGTRAQSPYDER"));
                            }
                        });
                        alertDialog42.setPositiveButton("Uninstall", new DialogInterface.OnClickListener() { // from class: com.bugtroid.linux_web.9.19
                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(DialogInterface dialog, int which) {
                                try {
                                    Process move_file = Runtime.getRuntime().exec(new String[]{"su", "-c", "rm /data/data/com.bugtroid/.bugtraq_spyder && rm -r /data/data/com.bugtroid/tools/web/bugtraq_spyder"});
                                    move_file.waitFor();
                                    Toast.makeText(linux_web.this.getBaseContext(), "Uninstalled succesfully", 0).show();
                                } catch (Exception ex) {
                                    Log.i(null, "Error uninstalling", ex);
                                }
                            }
                        });
                        alertDialog42.setNegativeButton("Launch", new DialogInterface.OnClickListener() { // from class: com.bugtroid.linux_web.9.20
                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(DialogInterface dialog, int which) {
                                Intent LaunchIntent = linux_web.this.getPackageManager().getLaunchIntentForPackage("org.connectbot");
                                linux_web.this.startActivity(LaunchIntent);
                            }
                        });
                        alertDialog42.show();
                        return;
                    case 4:
                        if (linux_web.this.estado[4].equals("Status: Not installed")) {
                            AlertDialog.Builder alertDialog5 = new AlertDialog.Builder(linux_web.this);
                            alertDialog5.setTitle("SQLninja Actions...");
                            alertDialog5.setMessage("What do you want?");
                            alertDialog5.setIcon(R.drawable.terminal);
                            alertDialog5.setNeutralButton("Install", new DialogInterface.OnClickListener() { // from class: com.bugtroid.linux_web.9.21
                                @Override // android.content.DialogInterface.OnClickListener
                                public void onClick(DialogInterface dialog, int which) {
                                    linux_web.this.file_install_sqlninja();
                                    linux_web.this.sqlninja.execute((Void[]) null);
                                    Toast.makeText(linux_web.this.getBaseContext(), "Installed succesfully", 0).show();
                                }
                            });
                            alertDialog5.setNegativeButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.linux_web.9.22
                                @Override // android.content.DialogInterface.OnClickListener
                                public void onClick(DialogInterface dialog, int which) {
                                    linux_web.this.startActivity(new Intent("android.intent.action.INFO_SQLNINJA"));
                                }
                            });
                            alertDialog5.show();
                            return;
                        }
                        AlertDialog.Builder alertDialog52 = new AlertDialog.Builder(linux_web.this);
                        alertDialog52.setTitle("SQLninja Actions...");
                        alertDialog52.setMessage("What do you want?");
                        alertDialog52.setIcon(R.drawable.terminal);
                        alertDialog52.setNeutralButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.linux_web.9.23
                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(DialogInterface dialog, int which) {
                                linux_web.this.startActivity(new Intent("android.intent.action.INFO_SQLNINJA"));
                            }
                        });
                        alertDialog52.setPositiveButton("Uninstall", new DialogInterface.OnClickListener() { // from class: com.bugtroid.linux_web.9.24
                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(DialogInterface dialog, int which) {
                                try {
                                    Process move_file = Runtime.getRuntime().exec(new String[]{"su", "-c", "rm /data/data/com.bugtroid/.sqlninja && rm -r /data/data/com.bugtroid/tools/web/sqlninja"});
                                    move_file.waitFor();
                                    Toast.makeText(linux_web.this.getBaseContext(), "Uninstalled succesfully", 0).show();
                                } catch (Exception ex) {
                                    Log.i(null, "Error uninstalling", ex);
                                }
                            }
                        });
                        alertDialog52.setNegativeButton("Launch", new DialogInterface.OnClickListener() { // from class: com.bugtroid.linux_web.9.25
                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(DialogInterface dialog, int which) {
                                Intent LaunchIntent = linux_web.this.getPackageManager().getLaunchIntentForPackage("org.connectbot");
                                linux_web.this.startActivity(LaunchIntent);
                            }
                        });
                        alertDialog52.show();
                        return;
                    case 5:
                        if (linux_web.this.estado[5].equals("Status: Not installed")) {
                            AlertDialog.Builder alertDialog6 = new AlertDialog.Builder(linux_web.this);
                            alertDialog6.setTitle("Curl Actions...");
                            alertDialog6.setMessage("What do you want?");
                            alertDialog6.setIcon(R.drawable.terminal);
                            alertDialog6.setNeutralButton("Install", new DialogInterface.OnClickListener() { // from class: com.bugtroid.linux_web.9.26
                                @Override // android.content.DialogInterface.OnClickListener
                                public void onClick(DialogInterface dialog, int which) {
                                    linux_web.this.file_install_curl();
                                    linux_web.this.curl.execute((Void[]) null);
                                    Toast.makeText(linux_web.this.getBaseContext(), "Installed succesfully", 0).show();
                                }
                            });
                            alertDialog6.setNegativeButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.linux_web.9.27
                                @Override // android.content.DialogInterface.OnClickListener
                                public void onClick(DialogInterface dialog, int which) {
                                    linux_web.this.startActivity(new Intent("android.intent.action.INFO_CURL"));
                                }
                            });
                            alertDialog6.show();
                            return;
                        }
                        AlertDialog.Builder alertDialog62 = new AlertDialog.Builder(linux_web.this);
                        alertDialog62.setTitle("Curl Actions...");
                        alertDialog62.setMessage("What do you want?");
                        alertDialog62.setIcon(R.drawable.terminal);
                        alertDialog62.setNeutralButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.linux_web.9.28
                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(DialogInterface dialog, int which) {
                                linux_web.this.startActivity(new Intent("android.intent.action.INFO_CURL"));
                            }
                        });
                        alertDialog62.setPositiveButton("Uninstall", new DialogInterface.OnClickListener() { // from class: com.bugtroid.linux_web.9.29
                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(DialogInterface dialog, int which) {
                                try {
                                    Process move_file = Runtime.getRuntime().exec(new String[]{"su", "-c", "rm /data/data/com.bugtroid/.curl && rm -r /data/data/com.bugtroid/tools/web/curl"});
                                    move_file.waitFor();
                                    Toast.makeText(linux_web.this.getBaseContext(), "Uninstalled succesfully", 0).show();
                                } catch (Exception ex) {
                                    Log.i(null, "Error uninstalling", ex);
                                }
                            }
                        });
                        alertDialog62.setNegativeButton("Launch", new DialogInterface.OnClickListener() { // from class: com.bugtroid.linux_web.9.30
                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(DialogInterface dialog, int which) {
                                Intent LaunchIntent = linux_web.this.getPackageManager().getLaunchIntentForPackage("org.connectbot");
                                linux_web.this.startActivity(LaunchIntent);
                            }
                        });
                        alertDialog62.show();
                        return;
                    case 6:
                        if (linux_web.this.estado[6].equals("Status: Not installed")) {
                            AlertDialog.Builder alertDialog7 = new AlertDialog.Builder(linux_web.this);
                            alertDialog7.setTitle("Iodine Actions...");
                            alertDialog7.setMessage("What do you want?");
                            alertDialog7.setIcon(R.drawable.terminal);
                            alertDialog7.setNeutralButton("Install", new DialogInterface.OnClickListener() { // from class: com.bugtroid.linux_web.9.31
                                @Override // android.content.DialogInterface.OnClickListener
                                public void onClick(DialogInterface dialog, int which) {
                                    linux_web.this.file_install_iodine();
                                    linux_web.this.iodine.execute((Void[]) null);
                                    Toast.makeText(linux_web.this.getBaseContext(), "Installed succesfully", 0).show();
                                }
                            });
                            alertDialog7.setNegativeButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.linux_web.9.32
                                @Override // android.content.DialogInterface.OnClickListener
                                public void onClick(DialogInterface dialog, int which) {
                                    linux_web.this.startActivity(new Intent("android.intent.action.INFO_IODINE"));
                                }
                            });
                            alertDialog7.show();
                            return;
                        }
                        AlertDialog.Builder alertDialog72 = new AlertDialog.Builder(linux_web.this);
                        alertDialog72.setTitle("Iodine Actions...");
                        alertDialog72.setMessage("What do you want?");
                        alertDialog72.setIcon(R.drawable.terminal);
                        alertDialog72.setNeutralButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.linux_web.9.33
                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(DialogInterface dialog, int which) {
                                linux_web.this.startActivity(new Intent("android.intent.action.INFO_IODINE"));
                            }
                        });
                        alertDialog72.setPositiveButton("Uninstall", new DialogInterface.OnClickListener() { // from class: com.bugtroid.linux_web.9.34
                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(DialogInterface dialog, int which) {
                                try {
                                    Process move_file = Runtime.getRuntime().exec(new String[]{"su", "-c", "  rm /data/data/com.bugtroid/.iodine && rm -r /data/data/com.bugtroid/tools/web/iodine_4_android"});
                                    move_file.waitFor();
                                    Toast.makeText(linux_web.this.getBaseContext(), "Uninstalled succesfully", 0).show();
                                } catch (Exception ex) {
                                    Log.i(null, "Error uninstalling", ex);
                                }
                            }
                        });
                        alertDialog72.setNegativeButton("Launch", new DialogInterface.OnClickListener() { // from class: com.bugtroid.linux_web.9.35
                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(DialogInterface dialog, int which) {
                                Intent LaunchIntent = linux_web.this.getPackageManager().getLaunchIntentForPackage("org.connectbot");
                                linux_web.this.startActivity(LaunchIntent);
                            }
                        });
                        alertDialog72.show();
                        return;
                    case MotionEventCompat.ACTION_HOVER_MOVE /* 7 */:
                        if (linux_web.this.estado[7].equals("Status: Not installed")) {
                            AlertDialog.Builder alertDialog8 = new AlertDialog.Builder(linux_web.this);
                            alertDialog8.setTitle("Git Actions...");
                            alertDialog8.setMessage("What do you want?");
                            alertDialog8.setIcon(R.drawable.terminal);
                            alertDialog8.setNeutralButton("Install", new DialogInterface.OnClickListener() { // from class: com.bugtroid.linux_web.9.36
                                @Override // android.content.DialogInterface.OnClickListener
                                public void onClick(DialogInterface dialog, int which) {
                                    linux_web.this.file_install_git();
                                    linux_web.this.git.execute((Void[]) null);
                                    Toast.makeText(linux_web.this.getBaseContext(), "Installed succesfully", 0).show();
                                }
                            });
                            alertDialog8.setNegativeButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.linux_web.9.37
                                @Override // android.content.DialogInterface.OnClickListener
                                public void onClick(DialogInterface dialog, int which) {
                                    linux_web.this.startActivity(new Intent("android.intent.action.INFO_GIT"));
                                }
                            });
                            alertDialog8.show();
                            return;
                        }
                        AlertDialog.Builder alertDialog82 = new AlertDialog.Builder(linux_web.this);
                        alertDialog82.setTitle("Git Actions...");
                        alertDialog82.setMessage("What do you want?");
                        alertDialog82.setIcon(R.drawable.terminal);
                        alertDialog82.setNeutralButton("Information", new DialogInterface.OnClickListener() { // from class: com.bugtroid.linux_web.9.38
                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(DialogInterface dialog, int which) {
                                linux_web.this.startActivity(new Intent("android.intent.action.INFO_GIT"));
                            }
                        });
                        alertDialog82.setPositiveButton("Uninstall", new DialogInterface.OnClickListener() { // from class: com.bugtroid.linux_web.9.39
                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(DialogInterface dialog, int which) {
                                try {
                                    Process move_file = Runtime.getRuntime().exec(new String[]{"su", "-c", " rm /data/data/com.bugtroid/.git && rm -r /data/data/com.bugtroid/tools/web/git"});
                                    move_file.waitFor();
                                    Toast.makeText(linux_web.this.getBaseContext(), "Uninstalled succesfully", 0).show();
                                } catch (Exception ex) {
                                    Log.i(null, "Error uninstalling", ex);
                                }
                            }
                        });
                        alertDialog82.setNegativeButton("Launch", new DialogInterface.OnClickListener() { // from class: com.bugtroid.linux_web.9.40
                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(DialogInterface dialog, int which) {
                                Intent LaunchIntent = linux_web.this.getPackageManager().getLaunchIntentForPackage("org.connectbot");
                                linux_web.this.startActivity(LaunchIntent);
                            }
                        });
                        alertDialog82.show();
                        return;
                    default:
                        return;
                }
            }
        };
        listView.setOnItemClickListener(itemClickListener);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void file_install_dnsenum() {
        InputStream in;
        OutputStream out;
        AssetManager assetManager = getAssets();
        String[] files = null;
        try {
            files = assetManager.list("dnsenum");
        } catch (IOException e) {
            Log.e("tag", e.getMessage());
        }
        for (String filename : files) {
            try {
                in = assetManager.open("dnsenum/" + filename);
                out = new FileOutputStream(String.valueOf(Environment.getExternalStorageDirectory().toString()) + "/Download/" + filename);
            } catch (Exception e2) {
                e = e2;
            }
            try {
                copyFile_dnsenum(in, out);
                in.close();
                out.flush();
                out.close();
            } catch (Exception e3) {
                e = e3;
                Log.e("tag", e.getMessage());
            }
        }
    }

    private void copyFile_dnsenum(InputStream in, OutputStream out) throws IOException {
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
    public void file_install_admin_cp_finder() {
        InputStream in;
        OutputStream out;
        AssetManager assetManager = getAssets();
        String[] files = null;
        try {
            files = assetManager.list("admin_finder");
        } catch (IOException e) {
            Log.e("tag", e.getMessage());
        }
        for (String filename : files) {
            try {
                in = assetManager.open("admin_finder/" + filename);
                out = new FileOutputStream(String.valueOf(Environment.getExternalStorageDirectory().toString()) + "/Download/" + filename);
            } catch (Exception e2) {
                e = e2;
            }
            try {
                copyFile_admin_cp_finder(in, out);
                in.close();
                out.flush();
                out.close();
            } catch (Exception e3) {
                e = e3;
                Log.e("tag", e.getMessage());
            }
        }
    }

    private void copyFile_admin_cp_finder(InputStream in, OutputStream out) throws IOException {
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
    public void file_install_admin_finder2() {
        InputStream in;
        OutputStream out;
        AssetManager assetManager = getAssets();
        String[] files = null;
        try {
            files = assetManager.list("admin_finder2");
        } catch (IOException e) {
            Log.e("tag", e.getMessage());
        }
        for (String filename : files) {
            try {
                in = assetManager.open("admin_finder2/" + filename);
                out = new FileOutputStream(String.valueOf(Environment.getExternalStorageDirectory().toString()) + "/Download/" + filename);
            } catch (Exception e2) {
                e = e2;
            }
            try {
                copyFile_admin_finder2(in, out);
                in.close();
                out.flush();
                out.close();
            } catch (Exception e3) {
                e = e3;
                Log.e("tag", e.getMessage());
            }
        }
    }

    private void copyFile_admin_finder2(InputStream in, OutputStream out) throws IOException {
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
    public void file_install_bugtraq_spyder() {
        InputStream in;
        OutputStream out;
        AssetManager assetManager = getAssets();
        String[] files = null;
        try {
            files = assetManager.list("bugtraq_spyder");
        } catch (IOException e) {
            Log.e("tag", e.getMessage());
        }
        for (String filename : files) {
            try {
                in = assetManager.open("bugtraq_spyder/" + filename);
                out = new FileOutputStream(String.valueOf(Environment.getExternalStorageDirectory().toString()) + "/Download/" + filename);
            } catch (Exception e2) {
                e = e2;
            }
            try {
                copyFile_bugtraq_spyder(in, out);
                in.close();
                out.flush();
                out.close();
            } catch (Exception e3) {
                e = e3;
                Log.e("tag", e.getMessage());
            }
        }
    }

    private void copyFile_bugtraq_spyder(InputStream in, OutputStream out) throws IOException {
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
    public void file_install_sqlninja() {
        InputStream in;
        OutputStream out;
        AssetManager assetManager = getAssets();
        String[] files = null;
        try {
            files = assetManager.list("sqlninja");
        } catch (IOException e) {
            Log.e("tag", e.getMessage());
        }
        for (String filename : files) {
            try {
                in = assetManager.open("sqlninja/" + filename);
                out = new FileOutputStream(String.valueOf(Environment.getExternalStorageDirectory().toString()) + "/Download/" + filename);
            } catch (Exception e2) {
                e = e2;
            }
            try {
                copyFile_sqlninja(in, out);
                in.close();
                out.flush();
                out.close();
            } catch (Exception e3) {
                e = e3;
                Log.e("tag", e.getMessage());
            }
        }
    }

    private void copyFile_sqlninja(InputStream in, OutputStream out) throws IOException {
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
    public void file_install_curl() {
        InputStream in;
        OutputStream out;
        AssetManager assetManager = getAssets();
        String[] files = null;
        try {
            files = assetManager.list("curl");
        } catch (IOException e) {
            Log.e("tag", e.getMessage());
        }
        for (String filename : files) {
            try {
                in = assetManager.open("curl/" + filename);
                out = new FileOutputStream(String.valueOf(Environment.getExternalStorageDirectory().toString()) + "/Download/" + filename);
            } catch (Exception e2) {
                e = e2;
            }
            try {
                copyFile_curl(in, out);
                in.close();
                out.flush();
                out.close();
            } catch (Exception e3) {
                e = e3;
                Log.e("tag", e.getMessage());
            }
        }
    }

    private void copyFile_curl(InputStream in, OutputStream out) throws IOException {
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
    public void file_install_iodine() {
        InputStream in;
        OutputStream out;
        AssetManager assetManager = getAssets();
        String[] files = null;
        try {
            files = assetManager.list("iodine");
        } catch (IOException e) {
            Log.e("tag", e.getMessage());
        }
        for (String filename : files) {
            try {
                in = assetManager.open("iodine/" + filename);
                out = new FileOutputStream(String.valueOf(Environment.getExternalStorageDirectory().toString()) + "/Download/" + filename);
            } catch (Exception e2) {
                e = e2;
            }
            try {
                copyFile_iodine(in, out);
                in.close();
                out.flush();
                out.close();
            } catch (Exception e3) {
                e = e3;
                Log.e("tag", e.getMessage());
            }
        }
    }

    private void copyFile_iodine(InputStream in, OutputStream out) throws IOException {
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
    public void file_install_git() {
        InputStream in;
        OutputStream out;
        AssetManager assetManager = getAssets();
        String[] files = null;
        try {
            files = assetManager.list("git");
        } catch (IOException e) {
            Log.e("tag", e.getMessage());
        }
        for (String filename : files) {
            try {
                in = assetManager.open("git/" + filename);
                out = new FileOutputStream(String.valueOf(Environment.getExternalStorageDirectory().toString()) + "/Download/" + filename);
            } catch (Exception e2) {
                e = e2;
            }
            try {
                copyFile_git(in, out);
                in.close();
                out.flush();
                out.close();
            } catch (Exception e3) {
                e = e3;
                Log.e("tag", e.getMessage());
            }
        }
    }

    private void copyFile_git(InputStream in, OutputStream out) throws IOException {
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
}
