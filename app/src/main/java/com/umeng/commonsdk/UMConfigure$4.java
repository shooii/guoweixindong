package com.umeng.commonsdk;

import android.content.Context;
import com.umeng.analytics.pro.bg;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class UMConfigure$4 implements Runnable {
    final /* synthetic */ Context a;

    public UMConfigure$4(Context context) {
        this.a = context;
    }

    @Override // java.lang.Runnable
    public void run() {
        String strB = bg.b(this.a);
        if (UMConfigure.access$000() != null) {
            UMConfigure.access$000().onGetOaid(strB);
        }
    }
}
