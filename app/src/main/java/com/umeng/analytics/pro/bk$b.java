package com.umeng.analytics.pro;

import android.os.Bundle;
import android.os.RemoteException;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class bk$b extends c$b {
    public /* synthetic */ bk$b(bk$1 bk_1) {
        this();
    }

    @Override // com.umeng.analytics.pro.c
    public void a(int i, Bundle bundle) throws RemoteException {
        if (i != 0 || bundle == null) {
            return;
        }
        String string = bundle.getString(bk$c.b);
        if (bk.a(string)) {
            bk.b(string);
        }
    }

    private bk$b() {
    }

    @Override // com.umeng.analytics.pro.c
    public void a(int i, long j, boolean z, float f, double d, String str) throws RemoteException {
    }
}
