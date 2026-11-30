package com.amap.api.col.s;

import android.os.HandlerThread;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class s$1 extends HandlerThread {
    final /* synthetic */ s a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s$1(s sVar, String str) {
        super(str);
        this.a = sVar;
    }

    @Override // android.os.HandlerThread, java.lang.Thread, java.lang.Runnable
    public final void run() {
        Thread.currentThread().setName("ManifestConfigThread");
        cc ccVarA = i.a(false);
        s.b(s.a());
        bs.a(s.a(), ccVarA, "11K;001;184;185", new s$1$1(this));
        try {
            Thread.sleep(10000L);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}
