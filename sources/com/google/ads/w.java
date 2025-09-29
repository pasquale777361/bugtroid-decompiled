package com.google.ads;

import android.text.TextUtils;
import android.webkit.WebView;
import com.google.ads.internal.c;
import com.google.ads.util.AdUtil;
import java.math.BigInteger;
import java.util.HashMap;
import java.util.Locale;
/* loaded from: classes.dex */
public class w implements o {
    @Override // com.google.ads.o
    public void a(com.google.ads.internal.d dVar, HashMap<String, String> hashMap, WebView webView) {
        c.d dVar2;
        String str = hashMap.get("url");
        String str2 = hashMap.get("type");
        String str3 = hashMap.get("afma_notify_dt");
        String str4 = hashMap.get("activation_overlay_url");
        String str5 = hashMap.get("check_packages");
        boolean equals = "1".equals(hashMap.get("drt_include"));
        String str6 = hashMap.get("request_scenario");
        boolean equals2 = "1".equals(hashMap.get("use_webview_loadurl"));
        if (c.d.OFFLINE_EMPTY.e.equals(str6)) {
            dVar2 = c.d.OFFLINE_EMPTY;
        } else if (c.d.OFFLINE_USING_BUFFERED_ADS.e.equals(str6)) {
            dVar2 = c.d.OFFLINE_USING_BUFFERED_ADS;
        } else if (c.d.ONLINE_USING_BUFFERED_ADS.e.equals(str6)) {
            dVar2 = c.d.ONLINE_USING_BUFFERED_ADS;
        } else {
            dVar2 = c.d.ONLINE_SERVER_REQUEST;
        }
        com.google.ads.util.b.c("Received ad url: <url: \"" + str + "\" type: \"" + str2 + "\" afmaNotifyDt: \"" + str3 + "\" activationOverlayUrl: \"" + str4 + "\" useWebViewLoadUrl: \"" + equals2 + "\">");
        if (!TextUtils.isEmpty(str5) && !TextUtils.isEmpty(str)) {
            BigInteger bigInteger = new BigInteger(new byte[1]);
            String[] split = str5.split(",");
            BigInteger bigInteger2 = bigInteger;
            for (int i = 0; i < split.length; i++) {
                if (AdUtil.a(dVar.i().c.a(), split[i])) {
                    bigInteger2 = bigInteger2.setBit(i);
                }
            }
            String format = String.format(Locale.US, "%X", bigInteger2);
            str = str.replaceAll("%40installed_markets%40", format);
            m.a().a.a(format);
            com.google.ads.util.b.c("Ad url modified to " + str);
        }
        com.google.ads.internal.c k = dVar.k();
        if (k != null) {
            k.d(equals);
            k.a(dVar2);
            k.e(equals2);
            k.e(str4);
            k.d(str);
        }
    }
}
