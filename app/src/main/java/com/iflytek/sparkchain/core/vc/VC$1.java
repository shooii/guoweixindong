package com.iflytek.sparkchain.core.vc;

import android.util.Log;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class VC$1 implements Runnable {
    final /* synthetic */ VC this$0;
    final /* synthetic */ int val$sidFinal;

    public VC$1(VC vc, int i) {
        this.this$0 = vc;
        this.val$sidFinal = i;
    }

    @Override // java.lang.Runnable
    public void run() {
        Log.v("VC", "vcDestroy:index:" + this.val$sidFinal);
        VC.access$000(this.this$0, this.val$sidFinal);
    }
}
