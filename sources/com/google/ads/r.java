package com.google.ads;

import android.content.Context;
import android.net.Uri;
import android.webkit.WebView;
import java.util.HashMap;
import java.util.Locale;
/* loaded from: classes.dex */
public class r implements o {
    @Override // com.google.ads.o
    public void a(com.google.ads.internal.d dVar, HashMap<String, String> hashMap, WebView webView) {
        Uri uri;
        al a;
        Uri parse;
        String host;
        String[] split;
        String str = hashMap.get(AdActivity.URL_PARAM);
        if (str == null) {
            com.google.ads.util.b.e("Could not get URL from click gmsg.");
            return;
        }
        com.google.ads.internal.g n = dVar.n();
        if (n != null && (host = (parse = Uri.parse(str)).getHost()) != null && host.toLowerCase(Locale.US).endsWith(".admob.com")) {
            String str2 = null;
            String path = parse.getPath();
            if (path != null) {
                if (path.split("/").length >= 4) {
                    str2 = split[2] + "/" + split[3];
                }
            }
            n.a(str2);
        }
        n i = dVar.i();
        Context a2 = i.f.a();
        Uri parse2 = Uri.parse(str);
        try {
            a = i.s.a();
        } catch (am e) {
            com.google.ads.util.b.e("Unable to append parameter to URL: " + str);
        }
        if (a != null && a.a(parse2)) {
            uri = a.a(parse2, a2);
            new Thread(new ae(uri.toString(), a2)).start();
        }
        uri = parse2;
        new Thread(new ae(uri.toString(), a2)).start();
    }
}
