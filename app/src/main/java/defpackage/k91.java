package defpackage;

import java.util.Map$Entry;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final /* synthetic */ class k91 implements Runnable {
    public final Map$Entry a;

    public k91(Map$Entry map$Entry, i91 i91Var) {
        this.a = map$Entry;
    }

    public static Runnable a(Map$Entry map$Entry, i91 i91Var) {
        return new k91(map$Entry, i91Var);
    }

    @Override // java.lang.Runnable
    public void run() {
        m91.c(this.a, null);
    }
}
