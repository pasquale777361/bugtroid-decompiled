package com.google.ads.mediation.admob;

import com.google.ads.mediation.MediationServerParameters;
import com.google.android.vending.licensing.util.Base64;
/* loaded from: classes.dex */
public final class AdMobAdapterServerParameters extends MediationServerParameters {
    @MediationServerParameters.Parameter(name = "pubid")
    public String adUnitId;
    @MediationServerParameters.Parameter(name = "mad_hac", required = Base64.DECODE)
    public String allowHouseAds = null;
}
