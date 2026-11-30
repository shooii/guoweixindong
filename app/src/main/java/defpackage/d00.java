package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final /* synthetic */ class d00 implements Runnable {
    public final /* synthetic */ l00 a;
    public final /* synthetic */ List b;

    public /* synthetic */ d00(l00 l00Var, List list) {
        this.a = l00Var;
        this.b = list;
    }

    @Override // java.lang.Runnable
    public final void run() {
        l00.J(this.a, this.b);
    }
}
