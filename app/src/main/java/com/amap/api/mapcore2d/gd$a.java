package com.amap.api.mapcore2d;

import android.os.HandlerThread;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class gd$a extends HandlerThread {
    gd a;

    public gd$a(String str, gd gdVar) {
        super(str);
        this.a = gdVar;
    }

    @Override // android.os.HandlerThread
    public final void onLooperPrepared() {
        try {
            gd gdVar = this.a;
            gd gdVar2 = this.a;
            gdVar.h = new gh(gdVar2.a, gdVar2.d);
            super.onLooperPrepared();
        } catch (Throwable unused) {
        }
    }

    @Override // android.os.HandlerThread, java.lang.Thread, java.lang.Runnable
    public final void run() {
        try {
            super.run();
        } catch (Throwable unused) {
        }
    }
}
