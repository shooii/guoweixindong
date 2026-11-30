package androidx.media3.exoplayer;

import android.content.Context;
import defpackage.mz1;
import defpackage.pc1;
import defpackage.qc1;
import java.lang.ref.WeakReference;
import java.util.Objects;
import java.util.function.IntConsumer;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class h$g {
    public final WeakReference a;
    public final IntConsumer b;
    public final /* synthetic */ h c;

    public h$g(h hVar, Context context) {
        this.c = hVar;
        this.a = new WeakReference(context);
        pc1 pc1Var = new pc1(this);
        this.b = pc1Var;
        mz1 mz1VarC = h.o1(hVar).c(h.n1(hVar), null);
        Objects.requireNonNull(mz1VarC);
        context.registerDeviceIdChangeListener(new qc1(mz1VarC), pc1Var);
    }

    public static /* synthetic */ void a(h$g h_g, int i) {
        h_g.c(i);
    }

    public static /* synthetic */ void b(h$g h_g) {
        h_g.d();
    }

    public final void c(int i) {
        if (h.p1(this.c)) {
            return;
        }
        h.q1(this.c, 1, 19, Integer.valueOf(i));
    }

    public final void d() {
        Context context = (Context) this.a.get();
        if (context == null) {
            return;
        }
        context.unregisterDeviceIdChangeListener(this.b);
    }

    public /* synthetic */ h$g(h hVar, Context context, h$a h_a) {
        this(hVar, context);
    }
}
