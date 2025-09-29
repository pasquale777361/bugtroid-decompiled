package com.bugtroid;

import android.app.Activity;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.SimpleAdapter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
/* loaded from: classes.dex */
public class status_req extends Activity {
    String[] countries = {"BusyBox installer", "ConnectBot installer", "ADW Lanucher"};
    int[] flags = {R.drawable.busybox, R.drawable.connectbot, R.drawable.adw};
    String[] estado = {"", "", ""};

    @Override // android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.anonimato);
        String[] tools = {"stericson.busybox", "org.connectbot", "org.adw.launcher"};
        for (int num = 0; num < tools.length; num++) {
            boolean installed = appInstalledOrNot(tools[num]);
            if (installed) {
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
        AdapterView.OnItemClickListener itemClickListener = new AdapterView.OnItemClickListener() { // from class: com.bugtroid.status_req.1
            @Override // android.widget.AdapterView.OnItemClickListener
            public void onItemClick(AdapterView<?> parent, View container, int position, long id) {
                switch (position) {
                    case 0:
                    case 1:
                    default:
                        return;
                }
            }
        };
        listView.setOnItemClickListener(itemClickListener);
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
