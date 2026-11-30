package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class iq3 {
    public hq3 a;
    public hq3 b;

    public synchronized void a(hq3 hq3Var) {
        try {
            if (hq3Var == null) {
                throw new NullPointerException("null cannot be enqueued");
            }
            hq3 hq3Var2 = this.b;
            if (hq3Var2 != null) {
                hq3Var2.c = hq3Var;
                this.b = hq3Var;
            } else {
                if (this.a != null) {
                    throw new IllegalStateException("Head present, but no tail");
                }
                this.b = hq3Var;
                this.a = hq3Var;
            }
            notifyAll();
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized hq3 b() {
        hq3 hq3Var;
        hq3Var = this.a;
        if (hq3Var != null) {
            hq3 hq3Var2 = hq3Var.c;
            this.a = hq3Var2;
            if (hq3Var2 == null) {
                this.b = null;
            }
        }
        return hq3Var;
    }

    public synchronized hq3 c(int i) {
        try {
            if (this.a == null) {
                wait(i);
            }
        } catch (Throwable th) {
            throw th;
        }
        return b();
    }
}
