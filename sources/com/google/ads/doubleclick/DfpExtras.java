package com.google.ads.doubleclick;

import com.google.ads.mediation.admob.AdMobAdapterExtras;
import java.util.Map;
/* loaded from: classes.dex */
public class DfpExtras extends AdMobAdapterExtras {
    private String a;

    @Override // com.google.ads.mediation.admob.AdMobAdapterExtras
    public /* bridge */ /* synthetic */ AdMobAdapterExtras setExtras(Map x0) {
        return setExtras((Map<String, Object>) x0);
    }

    public DfpExtras() {
    }

    public DfpExtras(DfpExtras original) {
        super(original);
        if (original != null) {
            this.a = original.a;
        }
    }

    public String getPublisherProvidedId() {
        return this.a;
    }

    public DfpExtras setPublisherProvidedId(String publisherProvidedId) {
        this.a = publisherProvidedId;
        return this;
    }

    @Override // com.google.ads.mediation.admob.AdMobAdapterExtras
    public DfpExtras setPlusOneOptOut(boolean plusOneOptOut) {
        super.setPlusOneOptOut(plusOneOptOut);
        return this;
    }

    @Override // com.google.ads.mediation.admob.AdMobAdapterExtras
    public DfpExtras setUseExactAdSize(boolean useExactAdSize) {
        super.setUseExactAdSize(useExactAdSize);
        return this;
    }

    @Override // com.google.ads.mediation.admob.AdMobAdapterExtras
    public DfpExtras setExtras(Map<String, Object> extras) {
        super.setExtras(extras);
        return this;
    }

    @Override // com.google.ads.mediation.admob.AdMobAdapterExtras
    public DfpExtras clearExtras() {
        super.clearExtras();
        return this;
    }

    @Override // com.google.ads.mediation.admob.AdMobAdapterExtras
    public DfpExtras addExtra(String key, Object value) {
        super.addExtra(key, value);
        return this;
    }
}
