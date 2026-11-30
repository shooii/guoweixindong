package defpackage;

import java.util.Map$Entry;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final /* synthetic */ class c51 implements Runnable {
    public final /* synthetic */ d51 a;
    public final /* synthetic */ b50 b;
    public final /* synthetic */ b50 c;
    public final /* synthetic */ at4 d;
    public final /* synthetic */ at4 e;
    public final /* synthetic */ Map$Entry f;

    public /* synthetic */ c51(d51 d51Var, b50 b50Var, b50 b50Var2, at4 at4Var, at4 at4Var2, Map$Entry map$Entry) {
        this.a = d51Var;
        this.b = b50Var;
        this.c = b50Var2;
        this.d = at4Var;
        this.e = at4Var2;
        this.f = map$Entry;
    }

    @Override // java.lang.Runnable
    public final void run() {
        d51.b(this.a, this.b, this.c, this.d, this.e, this.f);
    }
}
