package defpackage;

import android.os.CancellationSignal;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class d70 {
    public boolean a;
    public d70$a b;
    public Object c;
    public boolean d;

    public void a() {
        synchronized (this) {
            try {
                if (this.a) {
                    return;
                }
                this.a = true;
                this.d = true;
                d70$a d70_a = this.b;
                Object obj = this.c;
                if (d70_a != null) {
                    try {
                        d70_a.onCancel();
                    } catch (Throwable th) {
                        synchronized (this) {
                            this.d = false;
                            notifyAll();
                            throw th;
                        }
                    }
                }
                if (obj != null) {
                    ((CancellationSignal) obj).cancel();
                }
                synchronized (this) {
                    this.d = false;
                    notifyAll();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public void b(d70$a d70_a) {
        synchronized (this) {
            try {
                c();
                if (this.b == d70_a) {
                    return;
                }
                this.b = d70_a;
                if (this.a && d70_a != null) {
                    d70_a.onCancel();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void c() {
        while (this.d) {
            try {
                wait();
            } catch (InterruptedException unused) {
            }
        }
    }
}
