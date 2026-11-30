package com.tencent.bugly.proguard;

import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class bg extends Thread {
    public bf a;
    private bg$a g;
    private boolean c = false;
    private boolean d = true;
    private boolean e = false;
    private int f = 1;
    public boolean b = true;

    private synchronized void a(bf bfVar) {
        if (this.d) {
            return;
        }
        if (this.e && !bfVar.a()) {
            al.c("Restart getting main stack trace.", new Object[0]);
            this.d = true;
            this.e = false;
        }
    }

    public final boolean b() {
        Handler handler = new Handler(Looper.getMainLooper());
        bf bfVar = this.a;
        if (bfVar != null) {
            bfVar.b = 5000L;
        } else {
            this.a = new bf(handler, handler.getLooper().getThread().getName());
        }
        if (isAlive()) {
            return false;
        }
        try {
            start();
            return true;
        } catch (Exception e) {
            al.b(e);
            return false;
        }
    }

    public final synchronized void c() {
        this.d = false;
        al.c("Record stack trace is disabled.", new Object[0]);
    }

    public final synchronized void d() {
        this.e = true;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        while (!this.c) {
            try {
                bf bfVar = this.a;
                boolean z = false;
                if (bfVar == null) {
                    al.c("Main handler checker is null. Stop thread monitor.", new Object[0]);
                    return;
                }
                if (bfVar.c) {
                    bfVar.c = false;
                    bfVar.d = SystemClock.uptimeMillis();
                    bfVar.a.post(bfVar);
                }
                a(bfVar);
                if (this.b && this.d) {
                    long jB = bfVar.b();
                    if (jB > 1510 && jB < 199990) {
                        boolean z2 = true;
                        if (jB <= 5010) {
                            this.f = 1;
                            al.c("timeSinceMsgSent in [2s, 5s], record stack", new Object[0]);
                        } else {
                            int i = this.f;
                            int i2 = i + 1;
                            this.f = i2;
                            if ((i & i2) != 0) {
                                z2 = false;
                            }
                            if (z2) {
                                al.c("timeSinceMsgSent in (5s, 200s), should record stack:true", new Object[0]);
                            }
                        }
                        z = z2;
                    }
                }
                if (z) {
                    bfVar.d();
                }
                if (this.g != null && this.d) {
                    bfVar.a();
                    bfVar.b();
                }
                ap.b(500 - ((System.currentTimeMillis() - jCurrentTimeMillis) % 500));
            } catch (Exception e) {
                al.b(e);
            } catch (OutOfMemoryError e2) {
                al.b(e2);
            }
        }
    }

    public final boolean a() {
        this.c = true;
        if (!isAlive()) {
            return false;
        }
        try {
            interrupt();
        } catch (Exception e) {
            al.b(e);
        }
        al.d("MainHandlerChecker is reset to null.", new Object[0]);
        this.a = null;
        return true;
    }
}
