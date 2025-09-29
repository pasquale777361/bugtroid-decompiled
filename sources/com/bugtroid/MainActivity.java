package com.bugtroid;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
/* loaded from: classes.dex */
public class MainActivity extends Activity {
    @Override // android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.splash);
        Thread LogoTimer = new Thread() { // from class: com.bugtroid.MainActivity.1
            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                try {
                    try {
                        sleep(1000L);
                        Intent menuIntent = new Intent("android.intent.action.MAIN_BUGTRAQ");
                        MainActivity.this.startActivity(menuIntent);
                        MainActivity.this.finish();
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                        MainActivity.this.finish();
                    }
                } catch (Throwable th) {
                    MainActivity.this.finish();
                    throw th;
                }
            }
        };
        LogoTimer.start();
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.main, menu);
        return true;
    }
}
