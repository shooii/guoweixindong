package defpackage;

import java.lang.ref.WeakReference;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class p43$d {
    public final WeakReference a;
    public final Executor b;
    public final /* synthetic */ p43 c;

    public p43$d(p43 p43Var, p43$c p43_c, Executor executor) {
        this.c = p43Var;
        this.a = new WeakReference(p43_c);
        this.b = executor;
    }

    public static /* synthetic */ void a(p43$d p43_d) {
        p43$c p43_c = (p43$c) p43_d.a.get();
        if (p43_c != null) {
            p43_c.a(p43_d.c.g());
        }
    }

    public void b() {
        this.b.execute(new q43(this));
    }

    public boolean c() {
        return this.a.get() == null;
    }
}
