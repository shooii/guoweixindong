package com.iflytek.sparkchain.core.rtasr;

import android.util.Log;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class RTASR$a implements Runnable {
    final /* synthetic */ int a;
    final /* synthetic */ RTASR b;

    public RTASR$a(RTASR rtasr, int i) {
        this.b = rtasr;
        this.a = i;
    }

    @Override // java.lang.Runnable
    public void run() {
        Log.v("RTASR", "rtasrDestroy:index:" + this.a);
        RTASR.access$000(this.b, this.a);
    }
}
