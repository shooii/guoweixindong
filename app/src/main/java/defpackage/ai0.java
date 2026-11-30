package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class ai0 {
    public final jc0 a;
    public boolean b;

    public ai0() {
        this(jc0.a);
    }

    public synchronized void a() {
        while (!this.b) {
            this.a.e();
            wait();
        }
    }

    public synchronized void b() {
        boolean z = false;
        while (!this.b) {
            try {
                this.a.e();
                wait();
            } catch (InterruptedException unused) {
                z = true;
            }
        }
        if (z) {
            Thread.currentThread().interrupt();
        }
    }

    public synchronized boolean c(long j) {
        try {
            if (j <= 0) {
                return this.b;
            }
            long jD = this.a.d();
            long j2 = j + jD;
            if (j2 < jD) {
                b();
            } else {
                boolean z = false;
                while (!this.b && jD < j2) {
                    try {
                        this.a.e();
                        wait(j2 - jD);
                    } catch (InterruptedException unused) {
                        z = true;
                    }
                    jD = this.a.d();
                }
                if (z) {
                    Thread.currentThread().interrupt();
                }
            }
            return this.b;
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized boolean d() {
        boolean z;
        z = this.b;
        this.b = false;
        return z;
    }

    public synchronized boolean e() {
        return this.b;
    }

    public synchronized boolean f() {
        if (this.b) {
            return false;
        }
        this.b = true;
        notifyAll();
        return true;
    }

    public ai0(jc0 jc0Var) {
        this.a = jc0Var;
    }
}
