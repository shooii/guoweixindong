package defpackage;

import java.util.Locale;
import java.util.concurrent.LinkedBlockingQueue;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class o3 extends an3 {
    public final int e;
    public final LinkedBlockingQueue f;
    public volatile boolean g;
    public volatile boolean h;

    public o3(ao aoVar, int i, jm3 jm3Var, lm3 lm3Var) {
        super("AddStreamDataThread", aoVar, jm3Var, lm3Var);
        this.f = new LinkedBlockingQueue();
        this.e = i;
    }

    public void f(byte[] bArr) {
        if (bArr == null) {
            return;
        }
        try {
            this.f.put(bArr);
            i();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    public final void g() {
        synchronized (this.f) {
            if (this.h) {
                return;
            }
            try {
                this.h = true;
                this.f.wait();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            this.h = false;
        }
    }

    public void h() {
        this.g = false;
        i();
    }

    public final void i() {
        synchronized (this.f) {
            if (this.h) {
                try {
                    this.f.notifyAll();
                } catch (Exception e) {
                    e.printStackTrace();
                    this.h = false;
                }
            }
        }
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        if (this.a != null) {
            synchronized (this.f) {
                while (this.g) {
                    try {
                        if (this.f.isEmpty()) {
                            g();
                        } else {
                            byte[] bArr = (byte[]) this.f.poll();
                            if (bArr != null && bArr.length != 0) {
                                try {
                                    if (!this.a.nativeAddAudioStream(this.e, bArr)) {
                                        this.g = false;
                                        c(-1004);
                                        break;
                                    }
                                } catch (Exception e) {
                                    e.printStackTrace();
                                    d(-2000, String.format(Locale.ENGLISH, "%s: %s", z81.a(-2000), e.getMessage()));
                                    this.g = false;
                                }
                            }
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        } else {
            c(-1);
        }
        this.g = false;
        this.h = false;
        this.f.clear();
        e();
    }

    @Override // java.lang.Thread
    public synchronized void start() {
        this.g = true;
        super.start();
    }
}
