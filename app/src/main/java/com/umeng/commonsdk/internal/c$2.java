package com.umeng.commonsdk.internal;

import android.content.Context;
import com.umeng.analytics.pro.bg;
import com.umeng.commonsdk.listener.OnGetOaidListener;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class c$2 implements Runnable {
    final /* synthetic */ Context a;
    final /* synthetic */ OnGetOaidListener b;

    public c$2(Context context, OnGetOaidListener onGetOaidListener) {
        this.a = context;
        this.b = onGetOaidListener;
    }

    @Override // java.lang.Runnable
    public void run() {
        String strA = bg.a(this.a);
        OnGetOaidListener onGetOaidListener = this.b;
        if (onGetOaidListener != null) {
            onGetOaidListener.onGetOaid(strA);
        }
    }
}
