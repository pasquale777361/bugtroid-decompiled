package com.bugtroid;

import android.app.ListActivity;
import android.content.Intent;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.support.v4.view.MotionEventCompat;
import android.support.v4.widget.ViewDragHelper;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import com.google.ads.AdView;
/* loaded from: classes.dex */
public class menu_bugtraq extends ListActivity {
    private AdView adView;
    String[] section = {"Anonymity", "802.11", "Brute Force", "DDOS", "Crypto", "Forensics", "Networking", "Pentesting", "People search", "Remote", "Scripting", "Security", "Sniffers", "System", "Web", "Av's"};

    @Override // android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setListAdapter(new ArrayAdapter(this, (int) R.layout.btq_menu, (int) R.id.spyder, this.section));
        ListView lv = getListView();
        lv.setBackgroundResource(R.drawable.background_bluech);
        lv.setSelector(R.drawable.list_item_selector);
        ColorDrawable white = new ColorDrawable(getResources().getColor(R.drawable.white));
        lv.setDivider(white);
        lv.setDividerHeight(1);
        lv.setOnItemClickListener(new AdapterView.OnItemClickListener() { // from class: com.bugtroid.menu_bugtraq.1
            @Override // android.widget.AdapterView.OnItemClickListener
            public void onItemClick(AdapterView<?> arg0, View arg1, int position, long arg3) {
                switch (position) {
                    case 0:
                        menu_bugtraq.this.startActivity(new Intent("android.intent.action.ANONIMATO"));
                        return;
                    case 1:
                        menu_bugtraq.this.startActivity(new Intent("android.intent.action.WIRELESS"));
                        return;
                    case 2:
                        menu_bugtraq.this.startActivity(new Intent("android.intent.action.BRUTEFORCE"));
                        return;
                    case 3:
                        menu_bugtraq.this.startActivity(new Intent("android.intent.action.DDOS"));
                        return;
                    case 4:
                        menu_bugtraq.this.startActivity(new Intent("android.intent.action.CRYPTO"));
                        return;
                    case 5:
                        menu_bugtraq.this.startActivity(new Intent("android.intent.action.FORENSE"));
                        return;
                    case 6:
                        menu_bugtraq.this.startActivity(new Intent("android.intent.action.NETWORKING"));
                        return;
                    case MotionEventCompat.ACTION_HOVER_MOVE /* 7 */:
                        menu_bugtraq.this.startActivity(new Intent("android.intent.action.PENTESTING"));
                        return;
                    case 8:
                        menu_bugtraq.this.startActivity(new Intent("android.intent.action.PEOPLE_SEARCH"));
                        return;
                    case MotionEventCompat.ACTION_HOVER_ENTER /* 9 */:
                        menu_bugtraq.this.startActivity(new Intent("android.intent.action.REMOTE"));
                        return;
                    case MotionEventCompat.ACTION_HOVER_EXIT /* 10 */:
                        menu_bugtraq.this.startActivity(new Intent("android.intent.action.SCRIPTING"));
                        return;
                    case 11:
                        menu_bugtraq.this.startActivity(new Intent("android.intent.action.SECURITY"));
                        return;
                    case 12:
                        menu_bugtraq.this.startActivity(new Intent("android.intent.action.SNIFFERS"));
                        return;
                    case 13:
                        menu_bugtraq.this.startActivity(new Intent("android.intent.action.SYSTEM"));
                        return;
                    case 14:
                        menu_bugtraq.this.startActivity(new Intent("android.intent.action.WEB"));
                        return;
                    case ViewDragHelper.EDGE_ALL /* 15 */:
                        menu_bugtraq.this.startActivity(new Intent("android.intent.action.AV"));
                        return;
                    default:
                        return;
                }
            }
        });
    }
}
