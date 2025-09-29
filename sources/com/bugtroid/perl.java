package com.bugtroid;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.AlertDialog;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.SimpleAdapter;
import android.widget.Toast;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
@SuppressLint({"SdCardPath"})
/* loaded from: classes.dex */
public class perl extends Activity {
    private Context context;
    String[] countries = {"Perl Binary", "Perl extra libs-1", "Perl extra libs-2"};
    int[] flags = {R.drawable.perl, R.drawable.perl, R.drawable.perl};
    String[] estado = {"", "", ""};
    AsyncTask<Void, Void, Void> perl_binary = new AsyncTask<Void, Void, Void>() { // from class: com.bugtroid.perl.1
        private ProgressDialog pd;

        @Override // android.os.AsyncTask
        protected void onPreExecute() {
            this.pd = new ProgressDialog(perl.this.context);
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
                Process perl_install = Runtime.getRuntime().exec(new String[]{"su", "-c", "mkdir /data/data/com.bugtroid/tmp/ && cd /data/data/com.bugtroid/tmp/ && wget http://www.bugtraq-team.com:6013/android/interpretes/perl/install.sh && chmod 777 /data/data/com.bugtroid/tmp/install.sh && sh /data/data/com.bugtroid/tmp/./install.sh"});
                perl_install.waitFor();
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
    AsyncTask<Void, Void, Void> perl_libs1 = new AsyncTask<Void, Void, Void>() { // from class: com.bugtroid.perl.2
        private ProgressDialog pd;

        @Override // android.os.AsyncTask
        protected void onPreExecute() {
            this.pd = new ProgressDialog(perl.this.context);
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
                Process perl_libs1 = Runtime.getRuntime().exec(new String[]{"su", "-c", "mkdir /data/data/com.bugtroid/tmp/ && cd /data/data/com.bugtroid/tmp/ && wget http://www.bugtraq-team.com:6013/android/interpretes/perl/install-libs.sh && chmod 777 /data/data/com.bugtroid/tmp/install-libs.sh && sh /data/data/com.bugtroid/tmp/./install-libs.sh"});
                perl_libs1.waitFor();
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
    AsyncTask<Void, Void, Void> perl_libs2 = new AsyncTask<Void, Void, Void>() { // from class: com.bugtroid.perl.3
        private ProgressDialog pd;

        @Override // android.os.AsyncTask
        protected void onPreExecute() {
            this.pd = new ProgressDialog(perl.this.context);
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
                Process perl_libs2 = Runtime.getRuntime().exec(new String[]{"su", "-c", "mkdir /data/data/com.bugtroid/tmp/ && cd /data/data/com.bugtroid/tmp/ && wget http://www.bugtraq-team.com:6013/android/interpretes/perl/install-libs2.sh && chmod 777 /data/data/com.bugtroid/tmp/install-libs2.sh && sh /data/data/com.bugtroid/tmp/./install-libs2.sh"});
                perl_libs2.waitFor();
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
    AsyncTask<Void, Void, Void> perl_libs1_unins = new AsyncTask<Void, Void, Void>() { // from class: com.bugtroid.perl.4
        private ProgressDialog pd;

        @Override // android.os.AsyncTask
        protected void onPreExecute() {
            this.pd = new ProgressDialog(perl.this.context);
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
                Process perl_libs1_unins = Runtime.getRuntime().exec(new String[]{"su", "-c", "rm /data/data/com.googlecode.perlforandroid/.libs1"});
                perl_libs1_unins.waitFor();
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
    AsyncTask<Void, Void, Void> perl_libs2_unins = new AsyncTask<Void, Void, Void>() { // from class: com.bugtroid.perl.5
        private ProgressDialog pd;

        @Override // android.os.AsyncTask
        protected void onPreExecute() {
            this.pd = new ProgressDialog(perl.this.context);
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
                Process perl_libs2_unins = Runtime.getRuntime().exec(new String[]{"su", "-c", "rm /data/data/com.googlecode.perlforandroid/.libs2"});
                perl_libs2_unins.waitFor();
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
        String[] tools = {"/data/data/com.googlecode.perlforandroid", "/data/data/com.googlecode.perlforandroid/.libs1", "/data/data/com.googlecode.perlforandroid/.libs2"};
        for (int num = 0; num < tools.length; num++) {
            File file = new File(tools[num]);
            if (file.exists()) {
                this.estado[num] = "Status: Installed";
            } else {
                this.estado[num] = "Status: Not installed";
            }
        }
        List<HashMap<String, String>> aList = new ArrayList<>();
        for (int i = 0; i < 3; i++) {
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
        AdapterView.OnItemClickListener itemClickListener = new AdapterView.OnItemClickListener() { // from class: com.bugtroid.perl.6
            @Override // android.widget.AdapterView.OnItemClickListener
            public void onItemClick(AdapterView<?> parent, View container, int position, long id) {
                switch (position) {
                    case 0:
                        AlertDialog.Builder alertDialog1 = new AlertDialog.Builder(perl.this);
                        alertDialog1.setTitle("Perl Binary Actions...");
                        alertDialog1.setMessage("What do you want?");
                        alertDialog1.setIcon(R.drawable.perl);
                        alertDialog1.setNeutralButton("Install", new DialogInterface.OnClickListener() { // from class: com.bugtroid.perl.6.1
                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(DialogInterface dialog, int which) {
                                try {
                                    perl.this.perl_binary.execute((Void[]) null);
                                } catch (Exception ex) {
                                    Log.i(null, "Error", ex);
                                }
                            }
                        });
                        alertDialog1.setPositiveButton("Uninstall", new DialogInterface.OnClickListener() { // from class: com.bugtroid.perl.6.2
                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(DialogInterface dialog, int which) {
                                Uri packageURI = Uri.parse("package:com.googlecode.perlforandroid");
                                Intent uninstallIntent = new Intent("android.intent.action.DELETE", packageURI);
                                perl.this.startActivity(uninstallIntent);
                            }
                        });
                        alertDialog1.show();
                        return;
                    case 1:
                        AlertDialog.Builder alertDialog2 = new AlertDialog.Builder(perl.this);
                        alertDialog2.setTitle("Perl extra libs-1 Actions...");
                        alertDialog2.setMessage("What do you want?");
                        alertDialog2.setIcon(R.drawable.perl);
                        alertDialog2.setNeutralButton("Install", new DialogInterface.OnClickListener() { // from class: com.bugtroid.perl.6.3
                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(DialogInterface dialog, int which) {
                                if (perl.this.estado[0].equals("Status: Not installed")) {
                                    Toast.makeText(perl.this.getBaseContext(), "Please install Perl Binary before install Perl libs", 1).show();
                                    return;
                                }
                                try {
                                    perl.this.perl_libs1.execute((Void[]) null);
                                } catch (Exception ex) {
                                    Log.i(null, "Error", ex);
                                }
                            }
                        });
                        alertDialog2.setPositiveButton("Uninstall", new DialogInterface.OnClickListener() { // from class: com.bugtroid.perl.6.4
                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(DialogInterface dialog, int which) {
                                perl.this.perl_libs1_unins.execute((Void[]) null);
                            }
                        });
                        alertDialog2.show();
                        return;
                    case 2:
                        AlertDialog.Builder alertDialog3 = new AlertDialog.Builder(perl.this);
                        alertDialog3.setTitle("Perl extra libs-2 Actions...");
                        alertDialog3.setMessage("What do you want?");
                        alertDialog3.setIcon(R.drawable.perl);
                        alertDialog3.setNeutralButton("Install", new DialogInterface.OnClickListener() { // from class: com.bugtroid.perl.6.5
                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(DialogInterface dialog, int which) {
                                if (perl.this.estado[0].equals("Status: Not installed")) {
                                    Toast.makeText(perl.this.getBaseContext(), "Please install Perl Binary before install Perl libs", 1).show();
                                    return;
                                }
                                try {
                                    perl.this.perl_libs2.execute((Void[]) null);
                                } catch (Exception ex) {
                                    Log.i(null, "Error", ex);
                                }
                            }
                        });
                        alertDialog3.setPositiveButton("Uninstall", new DialogInterface.OnClickListener() { // from class: com.bugtroid.perl.6.6
                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(DialogInterface dialog, int which) {
                                perl.this.perl_libs2_unins.execute((Void[]) null);
                            }
                        });
                        alertDialog3.show();
                        return;
                    default:
                        return;
                }
            }
        };
        listView.setOnItemClickListener(itemClickListener);
    }
}
