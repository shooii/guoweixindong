package defpackage;

import java.io.Closeable;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class hf7 implements Closeable {
    public final /* synthetic */ pw4 a;

    public /* synthetic */ hf7(pw4 pw4Var, ae7 ae7Var) {
        this.a = pw4Var;
        ew3.m(((Thread) pw4.b(pw4Var).getAndSet(Thread.currentThread())) == null);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        pw4.b(this.a).set(null);
        pw4.c(this.a);
    }
}
