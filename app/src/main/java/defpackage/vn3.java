package defpackage;

import android.os.SystemClock;
import android.util.Log;
import java.util.Arrays;
import java.util.Queue;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class vn3 {
    public final Queue a;
    public final Queue b;
    public final AtomicBoolean c = new AtomicBoolean(false);
    public Thread d;
    public Thread e;

    public vn3(Queue queue, Queue queue2) {
        this.a = queue;
        this.b = queue2;
    }

    public static /* synthetic */ void a(vn3 vn3Var) {
        vn3Var.e();
    }

    public static /* synthetic */ void b(vn3 vn3Var) {
        vn3Var.d();
    }

    public final void c(byte[] bArr, boolean z) {
        try {
            int length = (bArr.length / 640) + 1;
            for (int i = 0; i < length; i++) {
                int i2 = i * 640;
                byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, i2, Math.min(i2 + 640, bArr.length));
                if (bArrCopyOfRange.length < 640) {
                    byte[] bArr2 = new byte[640];
                    System.arraycopy(bArrCopyOfRange, 0, bArr2, 0, bArrCopyOfRange.length);
                    bArrCopyOfRange = bArr2;
                }
                ug2 ug2Var = us.g;
                if (ug2Var != null) {
                    if (z) {
                        ug2Var.h(bArrCopyOfRange);
                    } else {
                        ug2Var.i(bArrCopyOfRange);
                    }
                }
                SystemClock.sleep(20L);
            }
        } catch (Exception e) {
            Log.w("AABB", "encodeAudioData failed", e);
        }
    }

    public final /* synthetic */ void d() {
        g(this.a, true);
    }

    public final /* synthetic */ void e() {
        g(this.b, false);
    }

    public final void f(Queue queue, boolean z) {
        byte[] bArr;
        synchronized (queue) {
            bArr = (byte[]) queue.poll();
        }
        if (bArr != null) {
            c(bArr, z);
            return;
        }
        ug2 ug2Var = us.g;
        if (ug2Var != null) {
            if (z) {
                ug2Var.h(new byte[640]);
            } else {
                ug2Var.i(new byte[640]);
            }
        }
    }

    public final void g(Queue queue, boolean z) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        while (this.c.get()) {
            f(queue, z);
            jElapsedRealtime += 20;
            long jElapsedRealtime2 = jElapsedRealtime - SystemClock.elapsedRealtime();
            if (jElapsedRealtime2 > 0) {
                SystemClock.sleep(jElapsedRealtime2);
            } else {
                jElapsedRealtime = SystemClock.elapsedRealtime();
            }
        }
    }

    public synchronized void h() {
        if (this.c.get()) {
            return;
        }
        this.c.set(true);
        this.d = new Thread(new tn3(this), "OpusMicEncoder");
        this.e = new Thread(new un3(this), "OpusPhoneEncoder");
        this.d.start();
        this.e.start();
    }

    public synchronized void i() {
        try {
            this.c.set(false);
            Thread thread = this.d;
            if (thread != null) {
                thread.interrupt();
                this.d = null;
            }
            Thread thread2 = this.e;
            if (thread2 != null) {
                thread2.interrupt();
                this.e = null;
            }
            ug2 ug2Var = us.g;
            if (ug2Var != null) {
                ug2Var.p();
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
