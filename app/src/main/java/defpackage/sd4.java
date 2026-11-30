package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class sd4 implements i62$i {
    public static final sd4$a e = new sd4$a(null);
    public final i62$i a;
    public final Object b;
    public boolean c;
    public i62$j d;

    public sd4(i62$i i62_i) {
        this.a = i62_i;
        this.b = new Object();
    }

    public static void b(sd4 sd4Var) {
        synchronized (sd4Var.b) {
            try {
                if (sd4Var.d == null) {
                    wn2.l("ScreenFlashWrapper", "apply: pendingListener is null!");
                }
                sd4Var.d();
                y55 y55Var = y55.a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static final sd4 f(i62$i i62_i) {
        return e.a(i62_i);
    }

    @Override // defpackage.i62$i
    public void a(long j, i62$j i62_j) {
        i62_j.getClass();
        synchronized (this.b) {
            this.c = true;
            this.d = i62_j;
            y55 y55Var = y55.a;
        }
        i62$i i62_i = this.a;
        if (i62_i != null) {
            i62_i.a(j, new rd4(this));
        } else {
            wn2.c("ScreenFlashWrapper", "apply: screenFlash is null!");
            d();
        }
    }

    public final void c() {
        synchronized (this.b) {
            try {
                if (this.c) {
                    i62$i i62_i = this.a;
                    if (i62_i != null) {
                        i62_i.clear();
                    } else {
                        wn2.c("ScreenFlashWrapper", "completePendingScreenFlashClear: screenFlash is null!");
                    }
                } else {
                    wn2.l("ScreenFlashWrapper", "completePendingScreenFlashClear: none pending!");
                }
                this.c = false;
                y55 y55Var = y55.a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.i62$i
    public void clear() {
        c();
    }

    public final void d() {
        synchronized (this.b) {
            try {
                i62$j i62_j = this.d;
                if (i62_j != null) {
                    i62_j.onCompleted();
                }
                this.d = null;
                y55 y55Var = y55.a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void e() {
        d();
        c();
    }

    public final i62$i g() {
        return this.a;
    }

    public /* synthetic */ sd4(i62$i i62_i, ts0 ts0Var) {
        this(i62_i);
    }
}
