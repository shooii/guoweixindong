package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final /* synthetic */ class e00 implements Runnable {
    public final /* synthetic */ l00 a;
    public final /* synthetic */ String b;
    public final /* synthetic */ mf4 c;
    public final /* synthetic */ j75 d;
    public final /* synthetic */ nn4 e;
    public final /* synthetic */ List f;

    public /* synthetic */ e00(l00 l00Var, String str, mf4 mf4Var, j75 j75Var, nn4 nn4Var, List list) {
        this.a = l00Var;
        this.b = str;
        this.c = mf4Var;
        this.d = j75Var;
        this.e = nn4Var;
        this.f = list;
    }

    @Override // java.lang.Runnable
    public final void run() {
        l00.y(this.a, this.b, this.c, this.d, this.e, this.f);
    }
}
