package defpackage;

import java.util.LinkedHashSet;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final /* synthetic */ class s80 implements Runnable {
    public final /* synthetic */ LinkedHashSet a;
    public final /* synthetic */ int b;

    public /* synthetic */ s80(LinkedHashSet linkedHashSet, int i) {
        this.a = linkedHashSet;
        this.b = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        t80$a.a(this.a, this.b);
    }
}
