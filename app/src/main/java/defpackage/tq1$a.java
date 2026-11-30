package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class tq1$a extends tq1 {
    public final /* synthetic */ Iterable[] b;

    public tq1$a(Iterable[] iterableArr) {
        this.b = iterableArr;
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        return id2.d(new tq1$a$a(this, this.b.length));
    }
}
