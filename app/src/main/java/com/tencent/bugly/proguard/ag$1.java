package com.tencent.bugly.proguard;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class ag$1 implements Runnable {
    final /* synthetic */ List a;
    final /* synthetic */ ag b;

    public ag$1(ag agVar, List list) {
        this.b = agVar;
        this.a = list;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ag.c(this.a);
    }
}
