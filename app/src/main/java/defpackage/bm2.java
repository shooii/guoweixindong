package defpackage;

import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final /* synthetic */ class bm2 implements Runnable {
    public final /* synthetic */ CopyOnWriteArraySet a;
    public final /* synthetic */ int b;
    public final /* synthetic */ cm2$a c;

    public /* synthetic */ bm2(CopyOnWriteArraySet copyOnWriteArraySet, int i, cm2$a cm2_a) {
        this.a = copyOnWriteArraySet;
        this.b = i;
        this.c = cm2_a;
    }

    @Override // java.lang.Runnable
    public final void run() {
        cm2.a(this.a, this.b, this.c);
    }
}
