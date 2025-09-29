package com.google.ads;

import com.google.ads.util.i;
/* loaded from: classes.dex */
public final class l extends com.google.ads.util.i {
    public final i.b<n> a;
    public final i.c<Boolean> c = new i.c<>("disableNativeScroll", false);
    public final i.c<com.google.ads.internal.c> b = new i.c<>("adLoader", new com.google.ads.internal.c(this));

    public l(n nVar) {
        this.a = new i.b<>("slotState", nVar);
    }
}
