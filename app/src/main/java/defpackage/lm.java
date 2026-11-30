package defpackage;

import java.util.logging.Level;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class lm implements Runnable, yv3 {
    public final iq3 a = new iq3();
    public final l91 b;
    public volatile boolean c;

    public lm(l91 l91Var) {
        this.b = l91Var;
    }

    @Override // defpackage.yv3
    public void a(sp4 sp4Var, Object obj) {
        hq3 hq3VarA = hq3.a(sp4Var, obj);
        synchronized (this) {
            try {
                this.a.a(hq3VarA);
                if (!this.c) {
                    this.c = true;
                    this.b.d().execute(this);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        while (true) {
            try {
                try {
                    hq3 hq3VarC = this.a.c(1000);
                    if (hq3VarC == null) {
                        synchronized (this) {
                            hq3VarC = this.a.b();
                            if (hq3VarC == null) {
                                this.c = false;
                                this.c = false;
                                return;
                            }
                        }
                    }
                    this.b.g(hq3VarC);
                } catch (InterruptedException e) {
                    this.b.e().a(Level.WARNING, Thread.currentThread().getName() + " was interruppted", e);
                    this.c = false;
                    return;
                }
            } catch (Throwable th) {
                this.c = false;
                throw th;
            }
        }
    }
}
