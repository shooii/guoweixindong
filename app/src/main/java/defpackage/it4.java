package defpackage;

import java.util.Map$Entry;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final /* synthetic */ class it4 implements Runnable {
    public final /* synthetic */ lt4 a;
    public final /* synthetic */ at4 b;
    public final /* synthetic */ Map$Entry c;

    public /* synthetic */ it4(lt4 lt4Var, at4 at4Var, Map$Entry map$Entry) {
        this.a = lt4Var;
        this.b = at4Var;
        this.c = map$Entry;
    }

    @Override // java.lang.Runnable
    public final void run() {
        lt4.a(this.a, this.b, this.c);
    }
}
