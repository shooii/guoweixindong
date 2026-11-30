package com.amap.api.col.s;

import android.os.Looper;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class cs$1 extends el {
    final /* synthetic */ cc a;
    final /* synthetic */ boolean b;
    final /* synthetic */ cs c;

    public cs$1(cs csVar, cc ccVar, boolean z) {
        this.c = csVar;
        this.a = ccVar;
        this.b = z;
    }

    @Override // com.amap.api.col.s.el
    public final void a() {
        try {
            synchronized (Looper.getMainLooper()) {
                cq.a(this.a);
            }
            if (this.b) {
                ct.a(cs.a(this.c));
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }
}
