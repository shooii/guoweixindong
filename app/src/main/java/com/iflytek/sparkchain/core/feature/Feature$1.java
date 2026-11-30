package com.iflytek.sparkchain.core.feature;

import android.util.Log;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class Feature$1 implements Runnable {
    final /* synthetic */ Feature this$0;
    final /* synthetic */ int val$sidFinal;

    public Feature$1(Feature feature, int i) {
        this.this$0 = feature;
        this.val$sidFinal = i;
    }

    @Override // java.lang.Runnable
    public void run() {
        Log.v("Feature", "featureDestroy:index:" + this.val$sidFinal);
        Feature.access$000(this.this$0, this.val$sidFinal);
    }
}
