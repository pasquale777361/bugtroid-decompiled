package com.google.ads;

import android.text.TextUtils;
import android.webkit.WebView;
import java.util.HashMap;
/* loaded from: classes.dex */
public class u implements o {
    @Override // com.google.ads.o
    public void a(com.google.ads.internal.d dVar, HashMap<String, String> hashMap, WebView webView) {
        String str = hashMap.get(AdActivity.URL_PARAM);
        if (TextUtils.isEmpty(str)) {
            com.google.ads.util.b.e("Could not get URL from track gmsg.");
        } else {
            new Thread(new ae(str, dVar.i().f.a())).start();
        }
    }
}
