package com.bugtroid;

import android.app.ListActivity;
import android.content.Intent;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.support.v4.view.MotionEventCompat;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ListView;
/* loaded from: classes.dex */
public class menu_linux extends ListActivity {
    String[] section = {"Web", "Anonymity", "802.11", "Brute Force", "DDOS", "Networking", "Pentesting", "Remote", "Security", "Sniffers", "Crypto", "System"};

    @Override // android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setListAdapter(new ArrayAdapter(this, (int) R.layout.linux_menu, (int) R.id.spyder, this.section));
        ListView lv = getListView();
        lv.setBackgroundResource(R.drawable.background_bluech);
        lv.setSelector(R.drawable.list_item_selector);
        ColorDrawable white = new ColorDrawable(getResources().getColor(R.drawable.white));
        lv.setDivider(white);
        lv.setDividerHeight(1);
        lv.setOnItemClickListener(new AdapterView.OnItemClickListener() { // from class: com.bugtroid.menu_linux.1
            @Override // android.widget.AdapterView.OnItemClickListener
            public void onItemClick(AdapterView<?> arg0, View arg1, int position, long arg3) {
                switch (position) {
                    case 0:
                        menu_linux.this.startActivity(new Intent("android.intent.action.LINUX_WEB"));
                        return;
                    case 1:
                        menu_linux.this.startActivity(new Intent("android.intent.action.LINUX_ANONIMATO"));
                        return;
                    case 2:
                        menu_linux.this.startActivity(new Intent("android.intent.action.LINUX_WIRELESS"));
                        return;
                    case 3:
                        menu_linux.this.startActivity(new Intent("android.intent.action.LINUX_BRUTEFORCE"));
                        return;
                    case 4:
                        menu_linux.this.startActivity(new Intent("android.intent.action.LINUX_DDOS"));
                        return;
                    case 5:
                        menu_linux.this.startActivity(new Intent("android.intent.action.LINUX_NETWORKING"));
                        return;
                    case 6:
                        menu_linux.this.startActivity(new Intent("android.intent.action.LINUX_PENTESTING"));
                        return;
                    case MotionEventCompat.ACTION_HOVER_MOVE /* 7 */:
                        menu_linux.this.startActivity(new Intent("android.intent.action.LINUX_REMOTE"));
                        return;
                    case 8:
                        menu_linux.this.startActivity(new Intent("android.intent.action.LINUX_SECURITY"));
                        return;
                    case MotionEventCompat.ACTION_HOVER_ENTER /* 9 */:
                        menu_linux.this.startActivity(new Intent("android.intent.action.LINUX_SNIFFERS"));
                        return;
                    case MotionEventCompat.ACTION_HOVER_EXIT /* 10 */:
                        menu_linux.this.startActivity(new Intent("android.intent.action.LINUX_CRYPTO"));
                        return;
                    case 11:
                        menu_linux.this.startActivity(new Intent("android.intent.action.LINUX_SYSTEM"));
                        return;
                    default:
                        return;
                }
            }
        });
    }
}
