package com.iflytek.sparkchain.core.ist;

import android.util.Log;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class IST$a implements Runnable {
    final /* synthetic */ int a;
    final /* synthetic */ IST b;

    public IST$a(IST ist, int i) {
        this.b = ist;
        this.a = i;
    }

    @Override // java.lang.Runnable
    public void run() {
        Log.v("IST", "raasrDestroy:index:" + this.a);
        IST.access$000(this.b, this.a);
    }
}
