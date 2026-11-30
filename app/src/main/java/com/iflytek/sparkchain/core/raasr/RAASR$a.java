package com.iflytek.sparkchain.core.raasr;

import android.util.Log;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class RAASR$a implements Runnable {
    final /* synthetic */ int a;
    final /* synthetic */ RAASR b;

    public RAASR$a(RAASR raasr, int i) {
        this.b = raasr;
        this.a = i;
    }

    @Override // java.lang.Runnable
    public void run() {
        Log.v("RAASR", "raasrDestroy:index:" + this.a);
        RAASR.access$000(this.b, this.a);
    }
}
