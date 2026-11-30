package com.umeng.umzid;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class ZIDManager$c implements Runnable {
    public final /* synthetic */ Context a;
    public final /* synthetic */ ZIDManager b;

    public ZIDManager$c(ZIDManager zIDManager, Context context) {
        this.b = zIDManager;
        this.a = context;
    }

    @Override // java.lang.Runnable
    public void run() {
        ZIDManager.a(this.b, this.a);
    }
}
