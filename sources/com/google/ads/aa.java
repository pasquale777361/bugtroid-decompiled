package com.google.ads;

import android.text.TextUtils;
import android.webkit.WebView;
import com.google.ads.internal.ActivationOverlay;
import java.util.HashMap;
/* loaded from: classes.dex */
public class aa implements o {
    @Override // com.google.ads.o
    public void a(com.google.ads.internal.d dVar, HashMap<String, String> hashMap, WebView webView) {
        if (webView instanceof ActivationOverlay) {
            try {
                int parseInt = !TextUtils.isEmpty(hashMap.get("w")) ? Integer.parseInt(hashMap.get("w")) : -1;
                int parseInt2 = !TextUtils.isEmpty(hashMap.get("h")) ? Integer.parseInt(hashMap.get("h")) : -1;
                int parseInt3 = !TextUtils.isEmpty(hashMap.get("x")) ? Integer.parseInt(hashMap.get("x")) : -1;
                int parseInt4 = TextUtils.isEmpty(hashMap.get("y")) ? -1 : Integer.parseInt(hashMap.get("y"));
                if (hashMap.get("a") != null && hashMap.get("a").equals("1")) {
                    dVar.a(null, true, parseInt3, parseInt4, parseInt, parseInt2);
                    return;
                } else if (hashMap.get("a") != null && hashMap.get("a").equals("0")) {
                    dVar.a(null, false, parseInt3, parseInt4, parseInt, parseInt2);
                    return;
                } else {
                    dVar.a(parseInt3, parseInt4, parseInt, parseInt2);
                    return;
                }
            } catch (NumberFormatException e) {
                com.google.ads.util.b.d("Invalid number format in activation overlay response.", e);
                return;
            }
        }
        com.google.ads.util.b.b("Trying to activate an overlay when this is not an overlay.");
    }
}
