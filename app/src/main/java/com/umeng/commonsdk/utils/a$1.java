package com.umeng.commonsdk.utils;

import android.os.Handler$Callback;
import android.os.Message;
import android.os.SystemClock;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class a$1 implements Handler$Callback {
    final /* synthetic */ a a;

    public a$1(a aVar) {
        this.a = aVar;
    }

    @Override // android.os.Handler$Callback
    public boolean handleMessage(Message message) {
        a aVar;
        synchronized (this.a) {
            try {
                if (a.a(this.a)) {
                    return true;
                }
                long jB = a.b(this.a) - SystemClock.elapsedRealtime();
                a aVar2 = this.a;
                if (jB <= 0) {
                    aVar2.c();
                    if (a.c(this.a) != null) {
                        a.c(this.a).quit();
                    }
                } else if (jB < a.d(aVar2)) {
                    a.e(this.a).sendMessageDelayed(a.e(this.a).obtainMessage(1), jB);
                } else {
                    long jElapsedRealtime = SystemClock.elapsedRealtime();
                    this.a.a(jB);
                    long jD = (jElapsedRealtime + a.d(this.a)) - SystemClock.elapsedRealtime();
                    while (true) {
                        aVar = this.a;
                        if (jD >= 0) {
                            break;
                        }
                        jD += a.d(aVar);
                    }
                    a.e(aVar).sendMessageDelayed(a.e(this.a).obtainMessage(1), jD);
                }
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
