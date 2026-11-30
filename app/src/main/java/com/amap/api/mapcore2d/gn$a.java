package com.amap.api.mapcore2d;

import android.os.HandlerThread;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class gn$a extends HandlerThread {
    final /* synthetic */ gn a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gn$a(gn gnVar, String str) {
        super(str);
        this.a = gnVar;
    }

    @Override // android.os.HandlerThread
    public final void onLooperPrepared() {
        try {
            super.onLooperPrepared();
            synchronized (gn.a(this.a)) {
                try {
                    if (!gn.b(this.a)) {
                        gn.c(this.a);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (Throwable unused) {
        }
    }

    @Override // android.os.HandlerThread, java.lang.Thread, java.lang.Runnable
    public final void run() {
        try {
            try {
                super.run();
            } catch (Throwable unused) {
                this.a.c.listen(this.a.g, 0);
                this.a.g = null;
                quit();
            }
        } catch (Throwable unused2) {
        }
    }
}
