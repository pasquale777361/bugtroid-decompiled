package com.google.ads.internal;

import com.google.ads.m;
import com.google.ads.n;
import com.google.ads.util.AdUtil;
/* loaded from: classes.dex */
public class ActivationOverlay extends AdWebView {
    private volatile boolean b;
    private boolean c;
    private int d;
    private int e;
    private final i f;

    public ActivationOverlay(n slotState) {
        super(slotState, null);
        this.b = true;
        this.c = true;
        this.d = 0;
        this.e = 0;
        if (AdUtil.a < slotState.d.a().b.a().c.a().intValue()) {
            com.google.ads.util.b.a("Disabling hardware acceleration for an activation overlay.");
            g();
        }
        this.f = i.a(slotState.b.a(), a.c, true, true);
        setWebViewClient(this.f);
    }

    public void setOverlayEnabled(boolean overlayEnabled) {
        if (!overlayEnabled) {
            m.a().c.a().post(new Runnable() { // from class: com.google.ads.internal.ActivationOverlay.1
                @Override // java.lang.Runnable
                public void run() {
                    ActivationOverlay.this.a.j.a().removeView(this);
                }
            });
        }
        this.b = overlayEnabled;
    }

    public void setOverlayActivated(boolean overlayActivated) {
        this.c = overlayActivated;
    }

    public boolean a() {
        return this.b;
    }

    public boolean b() {
        return this.c;
    }

    public int c() {
        return this.e;
    }

    public void setYPosition(int yPosition) {
        this.e = yPosition;
    }

    public int d() {
        return this.d;
    }

    public void setXPosition(int xPosition) {
        this.d = xPosition;
    }

    public i e() {
        return this.f;
    }

    @Override // android.view.View
    public boolean canScrollHorizontally(int direction) {
        return false;
    }

    @Override // android.view.View
    public boolean canScrollVertically(int direction) {
        return false;
    }
}
