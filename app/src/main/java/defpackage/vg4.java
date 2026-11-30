package defpackage;

import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class vg4 {
    public final AtomicBoolean a = new AtomicBoolean(false);
    public final v84 b;
    public volatile gs4 c;

    public vg4(v84 v84Var) {
        this.b = v84Var;
    }

    public final gs4 a() {
        return this.b.compileStatement(createQuery());
    }

    public gs4 acquire() {
        assertNotMainThread();
        return b(this.a.compareAndSet(false, true));
    }

    public void assertNotMainThread() {
        this.b.assertNotMainThread();
    }

    public final gs4 b(boolean z) {
        if (!z) {
            return a();
        }
        if (this.c == null) {
            this.c = a();
        }
        return this.c;
    }

    public abstract String createQuery();

    public void release(gs4 gs4Var) {
        if (gs4Var == this.c) {
            this.a.set(false);
        }
    }
}
