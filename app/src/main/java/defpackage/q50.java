package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final /* synthetic */ class q50 implements Runnable {
    public final /* synthetic */ List a;
    public final /* synthetic */ aj3 b;
    public final /* synthetic */ String c;

    public /* synthetic */ q50(List list, aj3 aj3Var, String str) {
        this.a = list;
        this.b = aj3Var;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        r50.b(this.a, this.b, this.c);
    }
}
