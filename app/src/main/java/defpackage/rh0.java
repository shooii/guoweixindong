package defpackage;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class rh0 implements q21 {
    public volatile boolean a;

    @Override // defpackage.q21
    public void a() {
        if (this.a) {
            return;
        }
        synchronized (this) {
            try {
                if (this.a) {
                    return;
                }
                this.a = true;
                c(null);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public boolean b(q21 q21Var) {
        Objects.requireNonNull(q21Var, "disposable is null");
        if (this.a) {
            return false;
        }
        synchronized (this) {
            try {
                return this.a ? false : false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public boolean d(q21 q21Var) {
        if (!b(q21Var)) {
            return false;
        }
        q21Var.a();
        return true;
    }

    public void c(vm3 vm3Var) {
    }
}
