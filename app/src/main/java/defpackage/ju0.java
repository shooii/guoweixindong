package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final /* synthetic */ class ju0 implements Runnable {
    public final /* synthetic */ List a;
    public final /* synthetic */ sk4$c b;
    public final /* synthetic */ qu0 c;

    public /* synthetic */ ju0(List list, sk4$c sk4_c, qu0 qu0Var) {
        this.a = list;
        this.b = sk4_c;
        this.c = qu0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        qu0.u(this.a, this.b, this.c);
    }
}
